package p1116ya;

import com.chaoxing.core.util.C6782k;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ya.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41618a extends AbstractC41621d {
    @Override // p1116ya.AbstractC41621d
    /* renamed from: b */
    public byte[] mo168520b(byte[] input) {
        return mo168519a(new String(input)).getBytes();
    }

    /* renamed from: i */
    public final byte[] m168523i() {
        Random random = new Random();
        byte[] bArr = new byte[8];
        int iNextInt = 0;
        while (iNextInt % 10 == 0) {
            iNextInt = random.nextInt();
        }
        if (iNextInt <= 0) {
            iNextInt = -iNextInt;
        }
        byte[] bytes = String.valueOf(iNextInt).getBytes();
        int i11 = 7;
        for (int length = bytes.length - 1; i11 >= 0 && length >= 0; length--) {
            bArr[i11] = bytes[length];
            i11--;
        }
        return bArr;
    }

    @Override // p1116ya.AbstractC41621d
    /* renamed from: a */
    public String mo168519a(String input) {
        int length = input.length();
        int i11 = length - 16;
        byte[] bArrM24734i = C6782k.m24734i(input.substring(i11, length));
        byte[] bArrM24734i2 = C6782k.m24734i(input.substring(0, i11));
        for (int i12 = 0; i12 < bArrM24734i2.length; i12++) {
            bArrM24734i2[i12] = (byte) (bArrM24734i2[i12] - bArrM24734i[bArrM24734i.length - 1]);
        }
        try {
            return new String(bArrM24734i2, "GBK");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrM24734i2);
        }
    }

    @Override // p1116ya.AbstractC41621d
    /* renamed from: e */
    public byte[] mo168521e(byte[] input) {
        return C6782k.m24726a(m168522h(input)).getBytes();
    }

    /* renamed from: h */
    public final byte[] m168522h(byte[] bySrc) {
        byte[] bArrM168523i = m168523i();
        byte[] bArr = new byte[bySrc.length + bArrM168523i.length];
        System.arraycopy(bySrc, 0, bArr, 0, bySrc.length);
        System.arraycopy(bArrM168523i, 0, bArr, bySrc.length, bArrM168523i.length);
        for (int i11 = 0; i11 < bySrc.length; i11++) {
            bArr[i11] = (byte) (bArr[i11] + bArrM168523i[bArrM168523i.length - 1]);
        }
        return bArr;
    }
}
