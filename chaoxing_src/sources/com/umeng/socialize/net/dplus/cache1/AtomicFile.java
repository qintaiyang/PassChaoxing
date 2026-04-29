package com.umeng.socialize.net.dplus.cache1;

import android.util.Log;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.SyncFailedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AtomicFile {

    /* renamed from: a */
    private final File f120788a;

    /* renamed from: b */
    private final File f120789b;

    /* renamed from: a */
    private static void m127141a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i11 = fileInputStream2.read(bArr);
                        if (i11 <= 0) {
                            fileInputStream2.close();
                            fileOutputStream.close();
                            Log.d("AtomicFile", "comsum time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        Log.d("AtomicFile", i11 + "");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public void delete() {
        this.f120788a.delete();
        this.f120789b.delete();
    }

    public void failWrite(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream != null) {
            m127142a(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f120788a.delete();
                this.f120789b.renameTo(this.f120788a);
            } catch (IOException e11) {
                SLog.error(UmengText.CACHE.CACHEFILE, e11);
            }
        }
    }

    public void finishWrite(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream != null) {
            m127142a(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f120789b.delete();
            } catch (IOException e11) {
                SLog.error(UmengText.CACHE.CACHEFILE, e11);
            }
        }
    }

    public File getBaseFile() {
        return this.f120788a;
    }

    public FileInputStream openRead() throws FileNotFoundException {
        if (this.f120789b.exists()) {
            this.f120788a.delete();
            this.f120789b.renameTo(this.f120788a);
        }
        return new FileInputStream(this.f120788a);
    }

    public FileOutputStream startWrite(boolean z11) throws Throwable {
        if (this.f120788a.exists()) {
            if (this.f120789b.exists()) {
                this.f120788a.delete();
            } else if (this.f120788a.renameTo(this.f120789b)) {
                m127141a(this.f120789b, this.f120788a);
            } else {
                Log.w("AtomicFile", "Couldn't rename file " + this.f120788a + " to backup file " + this.f120789b);
            }
        }
        try {
            return new FileOutputStream(this.f120788a, z11);
        } catch (FileNotFoundException e11) {
            if (!this.f120788a.getParentFile().mkdirs()) {
                SLog.error(UmengText.CACHE.CACHEFILE, e11);
            }
            try {
                return new FileOutputStream(this.f120788a, z11);
            } catch (FileNotFoundException unused) {
                SLog.error(UmengText.CACHE.CACHEFILE, e11);
                return null;
            }
        }
    }

    public AtomicFile(File file) {
        this.f120788a = file;
        this.f120789b = new File(file.getPath() + ".bak");
    }

    public byte[] readFully() throws IOException {
        FileInputStream fileInputStreamOpenRead = openRead();
        try {
            byte[] bArr = new byte[fileInputStreamOpenRead.available()];
            int i11 = 0;
            while (true) {
                int i12 = fileInputStreamOpenRead.read(bArr, i11, bArr.length - i11);
                if (i12 <= 0) {
                    return bArr;
                }
                i11 += i12;
                int iAvailable = fileInputStreamOpenRead.available();
                if (iAvailable > bArr.length - i11) {
                    byte[] bArr2 = new byte[iAvailable + i11];
                    System.arraycopy(bArr, 0, bArr2, 0, i11);
                    bArr = bArr2;
                }
            }
        } finally {
            fileInputStreamOpenRead.close();
        }
    }

    /* renamed from: a */
    public static boolean m127142a(FileOutputStream fileOutputStream) throws SyncFailedException {
        if (fileOutputStream == null) {
            return true;
        }
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
            return false;
        }
    }
}
