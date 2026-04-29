package com.landicorp.mpos.updata;

import androidx.core.internal.view.SupportMenu;
import kotlin.C35467d2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TLV implements Cloneable {
    public int len;
    public short tag;
    public byte[] value;

    public TLV() {
        this.tag = (short) 0;
        this.len = 0;
        this.value = null;
    }

    public static int Asc2Len(byte[] bArr, int i11, int i12) {
        int iPow = 0;
        if (bArr == null || i12 == 0) {
            return 0;
        }
        int i13 = bArr[i11];
        if ((i13 & (-128)) == 0) {
            return i13;
        }
        int i14 = i13 & 127;
        if (i12 < i14 + 1) {
            return 0;
        }
        while (i14 > 0) {
            iPow += (int) (bArr[i14 + i11] * Math.pow(256.0d, (r2 - i14) - 1));
            i14--;
        }
        return iPow;
    }

    public static int ToTLV(byte[] bArr, int i11, int i12, TLV tlv) {
        if (bArr == null || i12 == 0 || tlv == null || i12 < 3) {
            return 0;
        }
        short sMAKEWORD = MAKEWORD(bArr[i11 + 1], bArr[i11]);
        int i13 = i11 + 2;
        int i14 = i12 - 2;
        int iAsc2Len = Asc2Len(bArr, i13, i14);
        int iCountOfAsc = CountOfAsc(bArr, i13, i14);
        int i15 = i13 + iCountOfAsc;
        int i16 = iCountOfAsc + 2 + iAsc2Len;
        if (i16 > i12) {
            return 0;
        }
        tlv.tag = sMAKEWORD;
        tlv.len = iAsc2Len;
        byte[] bArr2 = new byte[iAsc2Len];
        tlv.value = bArr2;
        System.arraycopy(bArr, i15, bArr2, 0, iAsc2Len);
        return i16;
    }

    public static int CountOfAsc(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11];
        if ((b11 & Byte.MIN_VALUE) != 0) {
            return (b11 & Byte.MAX_VALUE) + 1;
        }
        return 1;
    }

    public static byte HIBYTE(short s11) {
        return (byte) ((s11 >> 8) & 255);
    }

    public static byte LOBYTE(short s11) {
        return (byte) (s11 & 255);
    }

    public static byte[] Len2Asc(int i11) {
        int i12;
        int i13;
        if (i11 >= 128) {
            i13 = 1;
            int i14 = i11;
            while (true) {
                i14 /= 256;
                if (i14 == 0) {
                    break;
                }
                i13++;
            }
            i12 = i13 + 1;
        } else {
            i12 = 1;
            i13 = 1;
        }
        byte[] bArr = new byte[i12];
        if (i12 <= 1) {
            bArr[0] = (byte) i11;
        } else {
            bArr[0] = (byte) (128 | i13);
            for (int i15 = i12 - 1; i15 > 0; i15--) {
                bArr[i15] = (byte) (i11 % 256);
                i11 /= 256;
            }
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, 0, bArr2, 0, i12);
        return bArr2;
    }

    public static int MAKELONG(short s11, short s12) {
        return (s11 & C35467d2.f133506d) | ((s12 << 16) & SupportMenu.CATEGORY_MASK);
    }

    public static short MAKEWORD(byte b11, byte b12) {
        return (short) ((b11 & 255) | ((b12 << 8) & 65280));
    }

    public byte[] ToBuffer() {
        byte[] bArrLen2Asc = Len2Asc(this.len);
        byte[] bArr = new byte[bArrLen2Asc.length + 2 + this.len];
        bArr[0] = HIBYTE(this.tag);
        bArr[1] = LOBYTE(this.tag);
        System.arraycopy(bArrLen2Asc, 0, bArr, 2, bArrLen2Asc.length);
        int length = 2 + bArrLen2Asc.length;
        byte[] bArr2 = this.value;
        System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
        return bArr;
    }

    public void init(TLV tlv, short s11, int i11, byte[] bArr) {
        tlv.tag = s11;
        tlv.len = i11;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            tlv.value = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public Object clone() throws CloneNotSupportedException {
        TLV tlv = (TLV) super.clone();
        init(tlv, this.tag, this.len, this.value);
        return tlv;
    }

    public TLV(short s11, int i11, byte[] bArr) {
        init(this, s11, i11, bArr);
    }

    public TLV(TLV tlv) {
        init(this, tlv.tag, tlv.len, tlv.value);
    }
}
