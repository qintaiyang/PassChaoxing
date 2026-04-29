package com.chaoxing.download.book.old;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.InterfaceRunnableC6777f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.book.old.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6852a implements InterfaceC6853b, InterfaceRunnableC6777f {
    private static final int DEFAULT_NUM_THREAD = 1;
    static final int DL_TYPE_MASK = 2;
    public static final int DL_TYPE_PAGE = 1;
    public static final int DL_TYPE_PDZ = 0;
    static final int STATIC_INFO_LEN = 256;
    private static final String TAG = "a";
    String bookProtocol;
    File booksFolder;
    String certurl;
    ExecutorService executor;
    AtomicInteger existCount;
    File findex;
    RandomAccessFile indexRW;
    int totalCount;
    long flag = 0;
    volatile boolean shutdown = true;
    boolean clear = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.old.a$b */
    public static class b extends AbstractC6852a implements InterfaceC6854c {
        @Override // com.chaoxing.download.book.old.InterfaceC6853b
        public int getType() {
            return 1;
        }

        @Override // com.chaoxing.download.book.old.AbstractC6852a
        public void createIndex(String ssid) throws IOException {
            RandomAccessFile randomAccessFile = this.indexRW;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            File file = new File(this.booksFolder, String.valueOf(ssid));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "dl.index");
            this.findex = file2;
            if (!file2.exists()) {
                this.findex.createNewFile();
            }
            this.indexRW = new RandomAccessFile(this.findex, "rw");
            this.existCount = new AtomicInteger();
            this.totalCount = 0;
            this.flag |= 1;
            flush();
        }

        @Override // com.chaoxing.download.book.old.AbstractC6852a
        public void flush() throws IOException {
            this.indexRW.seek(0L);
            this.indexRW.writeLong(this.flag);
            this.indexRW.writeInt(this.existCount.get());
            this.indexRW.writeInt(this.totalCount);
            this.indexRW.seek(256L);
            this.indexRW.writeUTF(this.bookProtocol);
            this.indexRW.writeUTF(this.certurl);
        }

        @Override // com.chaoxing.download.book.old.InterfaceC6854c
        public int getExistPages() {
            AtomicInteger atomicInteger = this.existCount;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        @Override // com.chaoxing.download.book.old.InterfaceC6854c
        public int getTotalPages() {
            return this.totalCount;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.old.a$c */
    public static class c extends AbstractC6852a implements InterfaceC6855d {
        private static final long ACCEPT_RANG_MASK = 1;
        private d[] infos = new d[1];
        private int sizeofInfo;

        @Override // com.chaoxing.download.book.old.AbstractC6852a
        public void createIndex(String ssid) throws IOException {
            allocateThreadTask(ssid, 0, false);
        }

        @Override // com.chaoxing.download.book.old.AbstractC6852a
        public synchronized void flush() throws IOException {
            this.indexRW.seek(0L);
            this.indexRW.writeLong(this.flag);
            this.indexRW.writeInt(this.existCount.get());
            this.indexRW.writeInt(this.totalCount);
            this.indexRW.seek(256L);
            this.indexRW.writeUTF(this.bookProtocol);
            this.indexRW.writeUTF(this.certurl);
            for (int i11 = 0; i11 < this.sizeofInfo; i11++) {
                this.indexRW.writeInt(this.infos[i11].f21463a.get());
                this.indexRW.writeInt(this.infos[i11].f21464b);
            }
        }

        @Override // com.chaoxing.download.book.old.InterfaceC6853b
        public int getType() {
            return 0;
        }

        private void allocateThreadTask(String ssid, int totalBytesLen, boolean acceptRange) throws IOException {
            RandomAccessFile randomAccessFile = this.indexRW;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            File file = new File(this.booksFolder, ssid);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "dl.index");
            this.findex = file2;
            if (!file2.exists()) {
                this.findex.createNewFile();
            }
            this.indexRW = new RandomAccessFile(this.findex, "rw");
            this.existCount = new AtomicInteger();
            this.totalCount = totalBytesLen;
            if (acceptRange) {
                this.flag |= 1;
            }
            this.flag = this.flag;
            if (acceptRange) {
                int i11 = totalBytesLen + 1;
                int i12 = 0;
                int i13 = i11;
                do {
                    if (i13 > totalBytesLen) {
                        i13 = totalBytesLen;
                    }
                    d dVar = new d();
                    dVar.f21463a = new AtomicInteger(i12);
                    dVar.f21464b = i13;
                    d[] dVarArr = this.infos;
                    int i14 = this.sizeofInfo;
                    this.sizeofInfo = i14 + 1;
                    dVarArr[i14] = dVar;
                    i12 = i13 + 1;
                    i13 += i11;
                } while (i12 < totalBytesLen);
                flush();
            }
        }

        @Override // com.chaoxing.download.book.old.InterfaceC6855d
        public int getExistBytes() {
            AtomicInteger atomicInteger = this.existCount;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        @Override // com.chaoxing.download.book.old.InterfaceC6855d
        public int getTotalBytes() {
            return this.totalCount;
        }

        public boolean isAcceptRange() {
            return (this.flag & 1) != 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.old.a$d */
    public static class d {

        /* renamed from: a */
        public AtomicInteger f21463a;

        /* renamed from: b */
        public int f21464b;

        public d() {
        }
    }

    public abstract void createIndex(String ssid) throws IOException;

    public abstract void flush() throws IOException;

    @Override // com.chaoxing.core.util.InterfaceRunnableC6777f
    public int getPriority() {
        return 5;
    }

    @Override // com.chaoxing.core.util.InterfaceRunnableC6777f
    public boolean isDaemon() {
        return true;
    }

    public void shutdown() {
        shutdown(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC6852a getIndex(File file, String str, boolean z11) throws IOException {
        RandomAccessFile randomAccessFile;
        b bVar;
        d dVar;
        int i11;
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return null;
        }
        File file3 = new File(file2, "dl.index");
        if (!file3.exists()) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(file3, "rw");
        } catch (FileNotFoundException unused) {
        }
        try {
            try {
                long j11 = randomAccessFile.readLong();
                AtomicInteger atomicInteger = new AtomicInteger(randomAccessFile.readInt());
                int i12 = randomAccessFile.readInt();
                try {
                    randomAccessFile.seek(256L);
                    try {
                        String utf = randomAccessFile.readUTF();
                        String utf2 = randomAccessFile.readUTF();
                        if ((((int) j11) & 2) == 0) {
                            d[] dVarArr = new d[1];
                            int i13 = 0;
                            while (true) {
                                try {
                                    dVar = new d();
                                    dVar.f21463a = new AtomicInteger(randomAccessFile.readInt());
                                    dVar.f21464b = randomAccessFile.readInt();
                                    i11 = i13 + 1;
                                } catch (Exception unused2) {
                                }
                                try {
                                    dVarArr[i13] = dVar;
                                    i13 = i11;
                                } catch (Exception unused3) {
                                    i13 = i11;
                                    c cVar = new c();
                                    cVar.sizeofInfo = i13;
                                    cVar.infos = dVarArr;
                                    bVar = cVar;
                                    bVar.bookProtocol = utf;
                                    bVar.certurl = utf2;
                                    bVar.flag = j11;
                                    bVar.existCount = atomicInteger;
                                    bVar.totalCount = i12;
                                    bVar.findex = file3;
                                    bVar.booksFolder = file;
                                    bVar.indexRW = randomAccessFile;
                                    return bVar;
                                }
                            }
                        } else {
                            bVar = new b();
                        }
                        bVar.bookProtocol = utf;
                        bVar.certurl = utf2;
                        bVar.flag = j11;
                        bVar.existCount = atomicInteger;
                        bVar.totalCount = i12;
                        bVar.findex = file3;
                        bVar.booksFolder = file;
                        bVar.indexRW = randomAccessFile;
                        return bVar;
                    } catch (IOException unused4) {
                        if (!z11) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (IOException unused5) {
                    if (!z11) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return null;
                }
            } finally {
                if (!z11) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
            }
        } catch (IOException unused6) {
            if (!z11) {
                try {
                    randomAccessFile.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return null;
        }
    }

    @Override // com.chaoxing.download.book.old.InterfaceC6853b
    public String getBookProtocol() {
        return this.bookProtocol;
    }

    public void ifNotStartThenStart() {
        if (this.shutdown) {
            this.shutdown = false;
            this.executor.execute(this);
        }
    }

    public void release(boolean clear) throws IOException {
        RandomAccessFile randomAccessFile = this.indexRW;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        if (clear) {
            this.findex.delete();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().mo22908e(com.chaoxing.download.book.old.AbstractC6852a.TAG, (java.lang.String) null, r0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws InterruptedException {
        while (!this.shutdown) {
            do {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e11) {
                    C6335d.m22919d().mo22908e(TAG, (String) null, e11);
                }
            } while (!this.shutdown);
            if (this.indexRW != null) {
                flush();
            }
        }
        try {
            release(this.clear);
        } catch (IOException e12) {
            C6335d.m22919d().mo22908e(TAG, (String) null, e12);
        }
    }

    public void setBookCertUrl(String url) {
        if (url == null) {
            url = "";
        }
        this.certurl = url;
    }

    @Override // com.chaoxing.download.book.old.InterfaceC6853b
    public void setBookProtocol(String bookProtocol) {
        if (bookProtocol == null) {
            bookProtocol = "";
        }
        this.bookProtocol = bookProtocol;
    }

    public void setBooksFolder(File booksFolder) {
        this.booksFolder = booksFolder;
    }

    public void setExecutor(ExecutorService executor) {
        this.executor = executor;
    }

    public synchronized void shutdown(boolean clear) {
        if (!this.shutdown) {
            this.shutdown = true;
            this.clear = clear;
        }
    }
}
