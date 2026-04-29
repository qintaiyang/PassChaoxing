package cn.fly.tools.utils;

import cn.fly.commons.C3391r;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FlyRSA implements PublicMemberKeeper {

    /* renamed from: a */
    private int f6049a;

    /* renamed from: a */
    private byte[] m8128a(byte[] bArr, int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2, int i13) throws Throwable {
        if (bArr.length != i12 || i11 != 0) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            bArr = bArr2;
        }
        BigInteger bigInteger3 = new BigInteger(m8127a(bArr, i13));
        if (bigInteger3.compareTo(bigInteger2) <= 0) {
            return bigInteger3.modPow(bigInteger, bigInteger2).toByteArray();
        }
        throw new Throwable("the message must be smaller than the modulue");
    }

    public byte[] encode(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        Throwable th2;
        int i11 = this.f6049a / 8;
        int i12 = i11 - 11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
            int i13 = 0;
            while (bArr.length > i13) {
                try {
                    int iMin = Math.min(bArr.length - i13, i12);
                    byte[] bArrM8128a = m8128a(bArr, i13, iMin, bigInteger, bigInteger2, i11);
                    dataOutputStream2.writeInt(bArrM8128a.length);
                    dataOutputStream2.write(bArrM8128a);
                    i13 += iMin;
                } catch (Throwable th3) {
                    th2 = th3;
                    dataOutputStream = dataOutputStream2;
                    C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                    throw th2;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C3391r.m6924a(dataOutputStream2, byteArrayOutputStream);
            return byteArray;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public FlyRSA(int i11) {
        this.f6049a = i11;
    }

    /* renamed from: a */
    private byte[] m8127a(byte[] bArr, int i11) throws Throwable {
        if (bArr.length <= i11 - 1) {
            byte[] bArr2 = new byte[i11];
            bArr2[0] = 1;
            int length = bArr.length;
            bArr2[1] = (byte) (length >> 24);
            bArr2[2] = (byte) (length >> 16);
            bArr2[3] = (byte) (length >> 8);
            bArr2[4] = (byte) length;
            SecureRandom secureRandom = new SecureRandom();
            int i12 = 5;
            while (true) {
                int i13 = i11 - length;
                if (i12 < i13) {
                    bArr2[i12] = (byte) (secureRandom.nextInt(256) - 128);
                    i12++;
                } else {
                    System.arraycopy(bArr, 0, bArr2, i13, length);
                    return bArr2;
                }
            }
        } else {
            throw new Throwable("Message too large");
        }
    }
}
