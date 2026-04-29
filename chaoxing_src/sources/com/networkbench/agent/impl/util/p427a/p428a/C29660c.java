package com.networkbench.agent.impl.util.p427a.p428a;

import java.io.RandomAccessFile;
import java.math.BigInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29660c implements InterfaceC29657a {

    /* renamed from: a */
    private static final String f112061a = "sn.dat";

    /* renamed from: b */
    private static String f112062b = C29660c.class.getClassLoader().getResource(f112061a).getPath();

    /* renamed from: b */
    private BigInteger m119321b() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th2;
        try {
            randomAccessFile = new RandomAccessFile(f112062b, "r");
            try {
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.read(bArr);
                BigInteger bigInteger = new BigInteger(new String(bArr));
                randomAccessFile.close();
                return bigInteger;
            } catch (Throwable th3) {
                th2 = th3;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th2;
            }
        } catch (Throwable th4) {
            randomAccessFile = null;
            th2 = th4;
        }
    }

    @Override // com.networkbench.agent.impl.util.p427a.p428a.InterfaceC29657a
    /* renamed from: a */
    public synchronized BigInteger mo119315a() throws Exception {
        BigInteger bigIntegerM119321b;
        bigIntegerM119321b = m119321b();
        m119320a(bigIntegerM119321b.add(BigInteger.ONE));
        return bigIntegerM119321b;
    }

    /* renamed from: a */
    private void m119320a(BigInteger bigInteger) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(f112062b, "rw");
            try {
                randomAccessFile2.writeBytes(bigInteger.toString(10));
                randomAccessFile2.close();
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
}
