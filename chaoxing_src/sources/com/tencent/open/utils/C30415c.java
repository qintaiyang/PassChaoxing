package com.tencent.open.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Properties;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30415c {

    /* renamed from: a */
    private static final C30427o f115788a = new C30427o(101010256);

    /* renamed from: b */
    private static final C30428p f115789b = new C30428p(38651);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.utils.c$a */
    public static class a {

        /* renamed from: a */
        Properties f115790a;

        /* renamed from: b */
        byte[] f115791b;

        private a() {
            this.f115790a = new Properties();
        }

        /* renamed from: a */
        public void m123194a(byte[] bArr) throws IOException {
            if (bArr == null) {
                return;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int length = C30415c.f115789b.m123325a().length;
            byte[] bArr2 = new byte[length];
            byteBufferWrap.get(bArr2);
            if (!C30415c.f115789b.equals(new C30428p(bArr2))) {
                throw new ProtocolException("unknow protocl [" + Arrays.toString(bArr) + "]");
            }
            if (bArr.length - length <= 2) {
                return;
            }
            byte[] bArr3 = new byte[2];
            byteBufferWrap.get(bArr3);
            int iM123326b = new C30428p(bArr3).m123326b();
            if ((bArr.length - length) - 2 < iM123326b) {
                return;
            }
            byte[] bArr4 = new byte[iM123326b];
            byteBufferWrap.get(bArr4);
            this.f115790a.load(new ByteArrayInputStream(bArr4));
            int length2 = ((bArr.length - length) - iM123326b) - 2;
            if (length2 > 0) {
                byte[] bArr5 = new byte[length2];
                this.f115791b = bArr5;
                byteBufferWrap.get(bArr5);
            }
        }

        public String toString() {
            return "ApkExternalInfo [p=" + this.f115790a + ", otherData=" + Arrays.toString(this.f115791b) + "]";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static String m123192a(File file, String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        Object[] objArr = 0;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                byte[] bArrM123193a = m123193a(randomAccessFile2);
                if (bArrM123193a == null) {
                    randomAccessFile2.close();
                    return null;
                }
                a aVar = new a();
                aVar.m123194a(bArrM123193a);
                String property = aVar.f115790a.getProperty(str);
                randomAccessFile2.close();
                return property;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static String m123191a(File file) throws IOException {
        return m123192a(file, "channelNo");
    }

    /* renamed from: a */
    private static byte[] m123193a(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        randomAccessFile.seek(length);
        byte[] bArrM123323a = f115788a.m123323a();
        int i11 = randomAccessFile.read();
        while (i11 != -1) {
            if (i11 == bArrM123323a[0] && randomAccessFile.read() == bArrM123323a[1] && randomAccessFile.read() == bArrM123323a[2] && randomAccessFile.read() == bArrM123323a[3]) {
                randomAccessFile.seek(length + 20);
                byte[] bArr = new byte[2];
                randomAccessFile.readFully(bArr);
                int iM123326b = new C30428p(bArr).m123326b();
                if (iM123326b == 0) {
                    return null;
                }
                byte[] bArr2 = new byte[iM123326b];
                randomAccessFile.read(bArr2);
                return bArr2;
            }
            length--;
            randomAccessFile.seek(length);
            i11 = randomAccessFile.read();
        }
        throw new ZipException("archive is not a ZIP archive");
    }
}
