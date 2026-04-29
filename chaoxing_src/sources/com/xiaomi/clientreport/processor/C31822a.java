package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Base64;
import com.liulishuo.okdownload.core.download.C28841g;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.C31820a;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.manager.C31821a;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C31907bl;
import com.xiaomi.push.C32057h;
import com.xiaomi.push.C32217w;
import com.xiaomi.push.C32219y;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.clientreport.processor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31822a implements IEventProcessor {

    /* renamed from: a */
    protected Context f121756a;

    /* renamed from: a */
    private HashMap<String, ArrayList<C31820a>> f121757a;

    /* renamed from: a */
    public void m128279a(Context context) {
        this.f121756a = context;
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC31825d
    /* renamed from: b */
    public void mo128283b() throws Throwable {
        HashMap<String, ArrayList<C31820a>> map = this.f121757a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f121757a.keySet().iterator();
            while (it.hasNext()) {
                ArrayList<C31820a> arrayList = this.f121757a.get(it.next());
                if (arrayList != null && arrayList.size() > 0) {
                    C31820a[] c31820aArr = new C31820a[arrayList.size()];
                    arrayList.toArray(c31820aArr);
                    m128282a(c31820aArr);
                }
            }
        }
        this.f121757a.clear();
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public String bytesToString(byte[] bArr) {
        byte[] bArrM128805a;
        if (bArr != null && bArr.length >= 1) {
            if (!C31821a.m128246a(this.f121756a).m128261a().isEventEncrypted()) {
                return C31897bb.m128770b(bArr);
            }
            String strM128799a = C31907bl.m128799a(this.f121756a);
            if (!TextUtils.isEmpty(strM128799a) && (bArrM128805a = C31907bl.m128805a(strM128799a)) != null && bArrM128805a.length > 0) {
                try {
                    return C31897bb.m128770b(Base64.decode(C32057h.m130122a(bArrM128805a, bArr), 2));
                } catch (InvalidAlgorithmParameterException e11) {
                    AbstractC31818b.m128231a(e11);
                } catch (InvalidKeyException e12) {
                    AbstractC31818b.m128231a(e12);
                } catch (NoSuchAlgorithmException e13) {
                    AbstractC31818b.m128231a(e13);
                } catch (BadPaddingException e14) {
                    AbstractC31818b.m128231a(e14);
                } catch (IllegalBlockSizeException e15) {
                    AbstractC31818b.m128231a(e15);
                } catch (NoSuchPaddingException e16) {
                    AbstractC31818b.m128231a(e16);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m128272a(C31820a c31820a) {
        return String.valueOf(c31820a.production);
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public void setEventMap(HashMap<String, ArrayList<C31820a>> map) {
        this.f121757a = map;
    }

    public C31822a(Context context) {
        m128279a(context);
    }

    /* renamed from: a */
    public void mo128281a(List<String> list) {
        C31907bl.m128802a(this.f121756a, list);
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public byte[] stringToBytes(String str) {
        byte[] bArrM128805a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!C31821a.m128246a(this.f121756a).m128261a().isEventEncrypted()) {
            return C31897bb.m128768a(str);
        }
        String strM128799a = C31907bl.m128799a(this.f121756a);
        byte[] bArrM128768a = C31897bb.m128768a(str);
        if (!TextUtils.isEmpty(strM128799a) && bArrM128768a != null && bArrM128768a.length > 1 && (bArrM128805a = C31907bl.m128805a(strM128799a)) != null) {
            try {
                if (bArrM128805a.length > 1) {
                    return C32057h.m130123b(bArrM128805a, Base64.encode(bArrM128768a, 2));
                }
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[PHI: r2 r3 r4
  0x0039: PHI (r2v11 java.nio.channels.FileLock) = (r2v4 java.nio.channels.FileLock), (r2v2 java.nio.channels.FileLock), (r2v2 java.nio.channels.FileLock) binds: [B:68:0x0111, B:32:0x0096, B:19:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r3v15 java.io.RandomAccessFile) = (r3v4 java.io.RandomAccessFile), (r3v2 java.io.RandomAccessFile), (r3v2 java.io.RandomAccessFile) binds: [B:68:0x0111, B:32:0x0096, B:19:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r4v9 java.io.File) = (r4v3 java.io.File), (r4v1 java.io.File), (r4v1 java.io.File) binds: [B:68:0x0111, B:32:0x0096, B:19:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.xiaomi.clientreport.processor.InterfaceC31824c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo128278a() throws Throwable {
        RandomAccessFile randomAccessFile;
        C31907bl.m128801a(this.f121756a, "event", "eventUploading");
        File[] fileArrM128806a = C31907bl.m128806a(this.f121756a, "eventUploading");
        if (fileArrM128806a == null || fileArrM128806a.length <= 0) {
            return;
        }
        FileLock fileLockLock = null;
        RandomAccessFile randomAccessFile2 = null;
        File file = null;
        for (File file2 : fileArrM128806a) {
            if (file2 == null) {
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e11) {
                        AbstractC31818b.m128231a(e11);
                    }
                }
                C32217w.m131249a(randomAccessFile2);
                if (file != null) {
                    file.delete();
                }
            } else {
                try {
                    try {
                        if (file2.length() > C28841g.f108546e) {
                            AbstractC31818b.m128241d("eventData read from cache file failed because " + file2.getName() + " is too big, length " + file2.length());
                            m128275a(file2.getName(), Formatter.formatFileSize(this.f121756a, file2.length()));
                            file2.delete();
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e12) {
                                    AbstractC31818b.m128231a(e12);
                                }
                            }
                            C32217w.m131249a(randomAccessFile2);
                            if (file != null) {
                            }
                        } else {
                            String absolutePath = file2.getAbsolutePath();
                            File file3 = new File(absolutePath + ".lock");
                            try {
                                C32217w.m131253a(file3);
                                randomAccessFile = new RandomAccessFile(file3, "rw");
                            } catch (Exception e13) {
                                e = e13;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            try {
                                fileLockLock = randomAccessFile.getChannel().lock();
                                mo128281a(m128273a(absolutePath));
                                file2.delete();
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e14) {
                                        AbstractC31818b.m128231a(e14);
                                    }
                                }
                                C32217w.m131249a(randomAccessFile);
                                file3.delete();
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                            } catch (Exception e15) {
                                e = e15;
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                                AbstractC31818b.m128231a(e);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e16) {
                                        AbstractC31818b.m128231a(e16);
                                    }
                                }
                                C32217w.m131249a(randomAccessFile2);
                                if (file != null) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                randomAccessFile2 = randomAccessFile;
                                file = file3;
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e17) {
                                        AbstractC31818b.m128231a(e17);
                                    }
                                }
                                C32217w.m131249a(randomAccessFile2);
                                if (file != null) {
                                    file.delete();
                                    throw th;
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e18) {
                        e = e18;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
    }

    /* renamed from: b */
    private String m128277b(C31820a c31820a) {
        File file = new File(this.f121756a.getFilesDir(), "event");
        String str = file.getAbsolutePath() + File.separator + m128272a(c31820a);
        for (int i11 = 0; i11 < 100; i11++) {
            String str2 = str + i11;
            if (C31907bl.m128804a(this.f121756a, str2)) {
                return str2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m128275a(String str, String str2) {
        EventClientReport eventClientReportM128262a = C31821a.m128246a(this.f121756a).m128262a(5001, "24:" + str + "," + str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(eventClientReportM128262a.toJsonString());
        mo128281a(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        com.xiaomi.channel.commonutils.logger.AbstractC31818b.m128241d("eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> m128273a(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(str));
                while (true) {
                    try {
                        int i11 = fileInputStream2.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        if (i11 != 4) {
                            AbstractC31818b.m128241d("eventData read from cache file failed because magicNumber error");
                            break;
                        }
                        if (C32219y.m131261a(bArr) != -573785174) {
                            AbstractC31818b.m128241d("eventData read from cache file failed because magicNumber error");
                            break;
                        }
                        int i12 = fileInputStream2.read(bArr2);
                        if (i12 == -1) {
                            break;
                        }
                        if (i12 != 4) {
                            AbstractC31818b.m128241d("eventData read from cache file failed cause lengthBuffer error");
                            break;
                        }
                        int iM131261a = C32219y.m131261a(bArr2);
                        if (iM131261a < 1 || iM131261a > 4096) {
                            break;
                        }
                        byte[] bArr3 = new byte[iM131261a];
                        if (fileInputStream2.read(bArr3) != iM131261a) {
                            AbstractC31818b.m128241d("eventData read from cache file failed cause buffer size not equal length");
                            break;
                        }
                        String strBytesToString = bytesToString(bArr3);
                        if (!TextUtils.isEmpty(strBytesToString)) {
                            arrayList.add(strBytesToString);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileInputStream = fileInputStream2;
                        AbstractC31818b.m128231a(e);
                        C32217w.m131249a((Closeable) fileInputStream);
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        C32217w.m131249a((Closeable) fileInputStream);
                        throw th;
                    }
                }
                C32217w.m131249a((Closeable) fileInputStream2);
                return arrayList;
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public void m128282a(C31820a[] c31820aArr) throws Throwable {
        if (c31820aArr == null || c31820aArr.length == 0 || c31820aArr[0] == null) {
            AbstractC31818b.m128227a("event data write to cache file failed because data null");
            return;
        }
        do {
            c31820aArr = m128276a(c31820aArr);
            if (c31820aArr == null || c31820aArr.length <= 0) {
                return;
            }
        } while (c31820aArr[0] != null);
    }

    /* renamed from: a */
    private C31820a[] m128276a(C31820a[] c31820aArr) throws Throwable {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        String strM128277b = m128277b(c31820aArr[0]);
        BufferedOutputStream bufferedOutputStream2 = null;
        if (TextUtils.isEmpty(strM128277b)) {
            return null;
        }
        try {
            File file = new File(strM128277b + ".lock");
            C32217w.m131253a(file);
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
            } catch (Exception e11) {
                e = e11;
                fileLockLock = null;
                bufferedOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileLockLock = null;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(strM128277b), true));
                try {
                    try {
                        int i11 = 0;
                        for (C31820a c31820a : c31820aArr) {
                            if (c31820a != null) {
                                byte[] bArrStringToBytes = stringToBytes(c31820a.toJsonString());
                                if (bArrStringToBytes != null && bArrStringToBytes.length >= 1 && bArrStringToBytes.length <= 4096) {
                                    if (!C31907bl.m128804a(this.f121756a, strM128277b)) {
                                        int length = c31820aArr.length - i11;
                                        C31820a[] c31820aArr2 = new C31820a[length];
                                        System.arraycopy(c31820aArr, i11, c31820aArr2, 0, length);
                                        C32217w.m131249a(bufferedOutputStream);
                                        m128274a(randomAccessFile, fileLockLock);
                                        return c31820aArr2;
                                    }
                                    bufferedOutputStream.write(C32219y.m131262a(-573785174));
                                    bufferedOutputStream.write(C32219y.m131262a(bArrStringToBytes.length));
                                    bufferedOutputStream.write(bArrStringToBytes);
                                    bufferedOutputStream.flush();
                                    i11++;
                                } else {
                                    AbstractC31818b.m128241d("event data throw a invalid item ");
                                }
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                        AbstractC31818b.m128229a("event data write to cache file failed cause exception", e);
                        C32217w.m131249a(bufferedOutputStream);
                        m128274a(randomAccessFile, fileLockLock);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream2 = bufferedOutputStream;
                    C32217w.m131249a(bufferedOutputStream2);
                    m128274a(randomAccessFile, fileLockLock);
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                C32217w.m131249a(bufferedOutputStream2);
                m128274a(randomAccessFile, fileLockLock);
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileLockLock = null;
            randomAccessFile = null;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileLockLock = null;
            randomAccessFile = null;
        }
        C32217w.m131249a(bufferedOutputStream);
        m128274a(randomAccessFile, fileLockLock);
        return null;
    }

    /* renamed from: a */
    private void m128274a(RandomAccessFile randomAccessFile, FileLock fileLock) throws IOException {
        if (fileLock != null && fileLock.isValid()) {
            try {
                fileLock.release();
            } catch (IOException e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
        C32217w.m131249a(randomAccessFile);
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC31825d
    /* renamed from: a */
    public void mo128280a(C31820a c31820a) {
        if ((c31820a instanceof EventClientReport) && this.f121757a != null) {
            EventClientReport eventClientReport = (EventClientReport) c31820a;
            String strM128272a = m128272a((C31820a) eventClientReport);
            ArrayList<C31820a> arrayList = this.f121757a.get(strM128272a);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(eventClientReport);
            this.f121757a.put(strM128272a, arrayList);
        }
    }
}
