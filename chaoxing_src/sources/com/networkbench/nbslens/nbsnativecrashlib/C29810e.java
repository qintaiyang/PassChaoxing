package com.networkbench.nbslens.nbsnativecrashlib;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29810e {

    /* renamed from: m */
    private static final C29810e f112882m = new C29810e();

    /* renamed from: a */
    private String f112883a = "placeholder";

    /* renamed from: b */
    private String f112884b = ".clean.nbscrash";

    /* renamed from: c */
    private String f112885c = ".dirty.nbscrash";

    /* renamed from: d */
    private String f112886d = null;

    /* renamed from: e */
    private int f112887e = 0;

    /* renamed from: f */
    private int f112888f = 0;

    /* renamed from: g */
    private int f112889g = 0;

    /* renamed from: h */
    private int f112890h = 1;

    /* renamed from: i */
    private int f112891i = 0;

    /* renamed from: j */
    private int f112892j = 0;

    /* renamed from: k */
    private int f112893k = 0;

    /* renamed from: l */
    private AtomicInteger f112894l = new AtomicInteger();

    /* renamed from: a */
    public static C29810e m120563a() {
        return f112882m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m120571d() {
        if (C29818m.m120633a(this.f112886d)) {
            File file = new File(this.f112886d);
            try {
                m120567b(file);
            } catch (Exception e11) {
                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager doMaintainTombstone failed", e11);
            }
            try {
                m120569c(file);
            } catch (Exception e12) {
                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager doMaintainPlaceholder failed", e12);
            }
        }
    }

    /* renamed from: e */
    private int m120573e() {
        int iIncrementAndGet = this.f112894l.incrementAndGet();
        if (iIncrementAndGet >= 999) {
            this.f112894l.set(0);
        }
        return iIncrementAndGet;
    }

    /* renamed from: b */
    public void m120578b() {
        int i11;
        if (this.f112886d == null || (i11 = this.f112893k) < 0) {
            return;
        }
        try {
            if (i11 == 0) {
                new Thread(new Runnable() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C29810e.this.m120571d();
                    }
                }, "nbscrash_file_mgr").start();
            } else {
                new Timer("nbscrash_file_mgr").schedule(new TimerTask() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.3
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C29810e.this.m120571d();
                    }
                }, this.f112893k);
            }
        } catch (Exception e11) {
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager maintain start failed", e11);
        }
    }

    /* renamed from: c */
    public boolean m120579c() {
        if (!C29818m.m120633a(this.f112886d)) {
            return false;
        }
        try {
            return m120565a(new File(this.f112886d), ".anr.nbscrash", this.f112889g);
        } catch (Exception e11) {
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager maintainAnr failed", e11);
            return false;
        }
    }

    private C29810e() {
    }

    /* renamed from: a */
    public void m120575a(String str, int i11, int i12, int i13, int i14, int i15, int i16) {
        File[] fileArrListFiles;
        this.f112886d = str;
        this.f112887e = i11;
        this.f112888f = i12;
        this.f112889g = i13;
        this.f112891i = i14;
        this.f112892j = i15;
        this.f112893k = i16;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith(this.f112883a + "_")) {
                                if (name.endsWith(this.f112884b)) {
                                    i22++;
                                } else if (name.endsWith(this.f112885c)) {
                                    i23++;
                                }
                            }
                        } else if (name.endsWith(".java.nbscrash")) {
                            i17++;
                        } else if (name.endsWith(".native.nbscrash")) {
                            i18++;
                        } else if (name.endsWith(".anr.nbscrash")) {
                            i19++;
                        } else if (name.endsWith(".trace.nbscrash")) {
                            i21++;
                        }
                    }
                }
                int i24 = this.f112887e;
                if (i17 <= i24 && i18 <= this.f112888f && i19 <= this.f112889g && i21 <= this.f112890h && i22 == this.f112891i && i23 == 0) {
                    this.f112893k = -1;
                    return;
                }
                if (i17 <= i24 + 10) {
                    int i25 = this.f112888f;
                    if (i18 <= i25 + 10) {
                        int i26 = this.f112889g;
                        if (i19 <= i26 + 10) {
                            int i27 = this.f112890h;
                            if (i21 <= i27 + 10) {
                                int i28 = this.f112891i;
                                if (i22 <= i28 + 10 && i23 <= 10) {
                                    if (i17 > i24 || i18 > i25 || i19 > i26 || i21 > i27 || i22 > i28 || i23 > 0) {
                                        this.f112893k = 0;
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                m120571d();
                this.f112893k = -1;
            }
        } catch (Exception e11) {
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager init failed", e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009c A[EDGE_INSN: B:55:0x009c->B:32:0x009c BREAK  A[LOOP:0: B:9:0x0021->B:56:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:0: B:9:0x0021->B:56:?, LOOP_END, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m120569c(File file) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.8
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C29810e.this.f112883a);
                sb2.append("_");
                return str.startsWith(sb2.toString()) && str.endsWith(C29810e.this.f112884b);
            }
        });
        if (fileArrListFiles2 == null || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.9
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C29810e.this.f112883a);
                sb2.append("_");
                return str.startsWith(sb2.toString()) && str.endsWith(C29810e.this.f112885c);
            }
        })) == null) {
            return;
        }
        int length = fileArrListFiles2.length;
        int length2 = fileArrListFiles.length;
        int i11 = 0;
        while (length < this.f112891i) {
            if (length2 > 0) {
                if (m120572d(fileArrListFiles[length2 - 1])) {
                    length++;
                }
                length2--;
            } else {
                try {
                } catch (Exception unused) {
                    i11++;
                    if (i11 > this.f112891i * 2) {
                    }
                }
                try {
                    File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f112886d, this.f112883a, Long.valueOf((new Date().getTime() * 1000) + m120573e()), this.f112885c));
                    if (file2.createNewFile() && m120572d(file2)) {
                        length++;
                    }
                } catch (Exception unused2) {
                    i11++;
                    if (i11 > this.f112891i * 2) {
                    }
                }
            }
            i11++;
            if (i11 > this.f112891i * 2) {
                break;
            }
        }
        if (i11 > 0) {
            fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.10
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C29810e.this.f112883a);
                    sb2.append("_");
                    return str.startsWith(sb2.toString()) && str.endsWith(C29810e.this.f112884b);
                }
            });
            fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C29810e.this.f112883a);
                    sb2.append("_");
                    return str.startsWith(sb2.toString()) && str.endsWith(C29810e.this.f112885c);
                }
            });
        }
        if (fileArrListFiles2 != null && fileArrListFiles2.length > this.f112891i) {
            for (int i12 = 0; i12 < fileArrListFiles2.length - this.f112891i; i12++) {
                fileArrListFiles2[i12].delete();
            }
        }
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                file3.delete();
            }
        }
    }

    /* renamed from: b */
    private void m120567b(File file) {
        m120565a(file, ".native.nbscrash", this.f112888f);
        m120565a(file, ".java.nbscrash", this.f112887e);
        m120565a(file, ".anr.nbscrash", this.f112889g);
        m120565a(file, ".trace.nbscrash", this.f112890h);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[Catch: Exception -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a9, blocks: (B:37:0x00bc, B:30:0x00a5), top: B:55:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m120572d(File file) throws Throwable {
        File file2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        boolean zRenameTo = false;
        try {
            try {
                byte[] bArr = new byte[1024];
                Arrays.fill(bArr, (byte) 0);
                long j11 = this.f112892j;
                long length = file.length();
                if (length > this.f112892j * 1024) {
                    j11 = length / 1024;
                    if (length % 1024 != 0) {
                        j11++;
                    }
                }
                fileOutputStream = new FileOutputStream(file.getAbsoluteFile(), false);
                int i11 = 0;
                while (i11 < j11) {
                    i11++;
                    if (i11 == j11) {
                        try {
                            try {
                                if (length % 1024 != 0) {
                                    fileOutputStream.write(bArr, 0, (int) (length % 1024));
                                }
                            } catch (Exception e11) {
                                e = e11;
                                file2 = file;
                                fileOutputStream2 = fileOutputStream;
                                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager cleanTheDirtyFile failed", e);
                                if (fileOutputStream2 != null) {
                                }
                                if (!zRenameTo) {
                                }
                                return zRenameTo;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    fileOutputStream.write(bArr);
                }
                fileOutputStream.flush();
                file2 = file;
            } catch (Exception e12) {
                e = e12;
                file2 = file;
            }
            try {
                zRenameTo = file2.renameTo(new File(String.format(Locale.US, "%s/%s_%020d%s", this.f112886d, this.f112883a, Long.valueOf((new Date().getTime() * 1000) + m120573e()), this.f112884b)));
                fileOutputStream.close();
            } catch (Exception e13) {
                e = e13;
                fileOutputStream2 = fileOutputStream;
                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager cleanTheDirtyFile failed", e);
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (!zRenameTo) {
                }
                return zRenameTo;
            }
            if (!zRenameTo) {
                try {
                    file2.delete();
                } catch (Exception unused2) {
                }
            }
            return zRenameTo;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File m120574a(String str) {
        String str2 = this.f112886d;
        if (str2 == null || !C29818m.m120633a(str2)) {
            return null;
        }
        File file = new File(str);
        File[] fileArrListFiles = new File(this.f112886d).listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C29810e.this.f112883a);
                sb2.append("_");
                return str3.startsWith(sb2.toString()) && str3.endsWith(C29810e.this.f112884b);
            }
        });
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            while (true) {
                if (length > 0) {
                    File file2 = fileArrListFiles[length - 1];
                    try {
                    } catch (Exception e11) {
                        NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager createLogFile by renameTo failed", e11);
                    }
                    if (file2.renameTo(file)) {
                        break;
                    }
                    file2.delete();
                    length--;
                } else {
                    try {
                        if (!file.createNewFile()) {
                            NBSNativeCrash.m120494d().mo120561e("NBSAgent", "FileManager createLogFile by createNewFile failed, file already exists");
                            return null;
                        }
                    } catch (Exception e12) {
                        NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager createLogFile by createNewFile failed", e12);
                        return null;
                    }
                }
            }
        }
        return file;
    }

    /* renamed from: a */
    public boolean m120577a(String str, String str2) throws Throwable {
        Exception exc;
        Throwable th2;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "rws");
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Exception e11) {
            exc = e11;
        }
        try {
            long j11 = 0;
            if (randomAccessFile.length() > 0) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                long length = randomAccessFile.length();
                while (length > 0 && map.get(((int) length) - 1) == 0) {
                    length--;
                }
                j11 = length;
            }
            randomAccessFile.seek(j11);
            randomAccessFile.write(str2.getBytes("UTF-8"));
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            return true;
        } catch (Exception e12) {
            exc = e12;
            randomAccessFile2 = randomAccessFile;
            NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager appendText failed", exc);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        } catch (Throwable th4) {
            th2 = th4;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                    throw th2;
                } catch (Exception unused3) {
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public boolean m120576a(File file) {
        if (file == null) {
            return false;
        }
        if (this.f112886d != null && this.f112891i > 0) {
            try {
                File[] fileArrListFiles = new File(this.f112886d).listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.5
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file2, String str) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(C29810e.this.f112883a);
                        sb2.append("_");
                        return str.startsWith(sb2.toString()) && str.endsWith(C29810e.this.f112884b);
                    }
                });
                if (fileArrListFiles != null && fileArrListFiles.length >= this.f112891i) {
                    try {
                        return file.delete();
                    } catch (Exception unused) {
                        return false;
                    }
                }
                File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f112886d, this.f112883a, Long.valueOf((new Date().getTime() * 1000) + m120573e()), this.f112885c));
                if (!file.renameTo(file2)) {
                    try {
                        return file.delete();
                    } catch (Exception unused2) {
                        return false;
                    }
                }
                return m120572d(file2);
            } catch (Exception e11) {
                NBSNativeCrash.m120494d().mo120562e("NBSAgent", "FileManager recycleLogFile failed", e11);
                try {
                    return file.delete();
                } catch (Exception unused3) {
                    return false;
                }
            }
        }
        try {
            return file.delete();
        } catch (Exception unused4) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m120565a(File file, final String str, int i11) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.6
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                if (str2.startsWith("tombstone_") && str2.endsWith(str)) {
                    return true;
                }
                return false;
            }
        });
        boolean z11 = true;
        if (fileArrListFiles != null && fileArrListFiles.length > i11) {
            if (i11 > 0) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.networkbench.nbslens.nbsnativecrashlib.e.7
                    @Override // java.util.Comparator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        return file2.getName().compareTo(file3.getName());
                    }
                });
            }
            for (int i12 = 0; i12 < fileArrListFiles.length - i11; i12++) {
                if (!m120576a(fileArrListFiles[i12])) {
                    z11 = false;
                }
            }
        }
        return z11;
    }
}
