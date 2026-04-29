package com.umeng.message.proguard;

import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31176n0 {
    /* renamed from: a */
    public static File m126787a(String str) {
        String lowerCase = UMUtils.MD5(str).toLowerCase();
        File file = new File(AbstractC31236s5.m126817a().getExternalFilesDir(null), "UMCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, lowerCase);
    }

    /* renamed from: a */
    public static void m126788a(File file) {
        RandomAccessFile randomAccessFile;
        if (!file.exists()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - file.lastModified() < 60000 || file.setLastModified(jCurrentTimeMillis)) {
            return;
        }
        long length = file.length();
        if (length == 0) {
            file.delete();
            return;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "rwd");
            long j11 = length - 1;
            try {
                randomAccessFile.seek(j11);
                byte b11 = randomAccessFile.readByte();
                randomAccessFile.seek(j11);
                randomAccessFile.write(b11);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FileUtils"), AbstractC31242t0.m126822a(th.getMessage()));
                } finally {
                    AbstractC31194o7.m126793a(randomAccessFile);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }
}
