package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import kotlin.text.C36673i;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BerTlv {
    private byte[] mRawData;
    private int mTag;
    private int mValueIndex;
    private int mValueLength;

    public static BerTlv decode(byte[] bArr, int i11) throws ParserException {
        return decode(bArr, i11, true);
    }

    public int hashCode() {
        return 0;
    }

    public static BerTlv decode(byte[] bArr, int i11, boolean z11) throws ParserException {
        if (bArr == null || bArr.length == 0) {
            throw new ParserException("No data given!");
        }
        if (i11 >= bArr.length) {
            throw new ParserException("Index " + i11 + " out of range! [0..[" + bArr.length);
        }
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        int i13 = b11 & 255;
        if (i13 == 223 || i13 == 255) {
            if (i12 >= bArr.length) {
                throw new ParserException("Index " + i12 + " out of range! [0..[" + bArr.length);
            }
            i13 = ((b11 & 255) << 8) | (bArr[i12] & 255);
            i12 = i11 + 2;
        }
        if (i12 >= bArr.length) {
            throw new ParserException("Index " + i12 + " out of range! [0..[" + bArr.length);
        }
        int i14 = i12 + 1;
        int i15 = bArr[i12] & 255;
        if (i15 >= 128) {
            if (i15 == 129) {
                if (i14 >= bArr.length) {
                    throw new ParserException("Index " + i14 + " out of range! [0..[" + bArr.length);
                }
                int i16 = i12 + 2;
                i15 = bArr[i14] & 255;
                if (i15 < 128) {
                    throw new ParserException("Invalid TLV length encoding!");
                }
                if (z11 && bArr.length < i15 + i16) {
                    throw new ParserException("Not enough data provided!");
                }
                i14 = i16;
            } else if (i15 == 130) {
                int i17 = i12 + 2;
                if (i17 >= bArr.length) {
                    throw new ParserException("Index out of range! [0..[" + bArr.length);
                }
                i15 = ((bArr[i14] & 255) << 8) | (bArr[i17] & 255);
                i14 = i12 + 3;
                if (i15 < 256) {
                    throw new ParserException("Invalid TLV length encoding!");
                }
                if (z11 && bArr.length < i15 + i14) {
                    throw new ParserException("Not enough data provided!");
                }
            } else {
                if (i15 != 131) {
                    throw new ParserException("Unsupported TLV length encoding!");
                }
                int i18 = i12 + 3;
                if (i18 >= bArr.length) {
                    throw new ParserException("Index out of range! [0..[" + bArr.length);
                }
                i15 = ((bArr[i14] & 255) << 16) | ((bArr[i12 + 2] & 255) << 8) | (bArr[i18] & 255);
                i14 = i12 + 4;
                if (i15 < 65536) {
                    throw new ParserException("Invalid TLV length encoding!");
                }
                if (z11 && bArr.length < i15 + i14) {
                    throw new ParserException("Not enough data provided!");
                }
            }
        }
        return new BerTlv(bArr, i13, i14, i15);
    }

    public static String toHex(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            sb2.append(C36673i.f136455a.charAt((b11 & 255) >> 4));
            sb2.append(C36673i.f136455a.charAt(b11 & 15));
        }
        return sb2.toString();
    }

    public void build(ByteArrayOutputStream byteArrayOutputStream) throws DO_Exception {
        int i11 = this.mTag;
        if (i11 > 255) {
            byteArrayOutputStream.write((i11 & 65280) >> 8);
            byteArrayOutputStream.write(this.mTag & 255);
        } else {
            byteArrayOutputStream.write(i11 & 255);
        }
        encodeLength(this.mValueLength, byteArrayOutputStream);
        int i12 = this.mValueLength;
        if (i12 > 0) {
            byteArrayOutputStream.write(this.mRawData, this.mValueIndex, i12);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof BerTlv) {
            BerTlv berTlv = (BerTlv) obj;
            z = this.mTag == berTlv.mTag;
            if (z) {
                byte[] value = getValue();
                byte[] value2 = berTlv.getValue();
                if (value != null) {
                    return Arrays.equals(value, value2) & z;
                }
            }
        }
        return z;
    }

    public byte[] getRawData() {
        return this.mRawData;
    }

    public int getTag() {
        return this.mTag;
    }

    public byte[] getValue() {
        int i11;
        int i12;
        byte[] bArr = this.mRawData;
        if (bArr == null || (i11 = this.mValueLength) == 0 || (i12 = this.mValueIndex) < 0 || i12 > bArr.length || i12 + i11 > bArr.length) {
            return null;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i12, bArr2, 0, i11);
        return bArr2;
    }

    public int getValueIndex() {
        return this.mValueIndex;
    }

    public int getValueLength() {
        return this.mValueLength;
    }

    public BerTlv(byte[] bArr, int i11, int i12, int i13) {
        this.mRawData = bArr;
        this.mTag = i11;
        this.mValueIndex = i12;
        this.mValueLength = i13;
    }

    public static void encodeLength(int i11, ByteArrayOutputStream byteArrayOutputStream) {
        if (i11 > 65535) {
            byteArrayOutputStream.write(131);
            byteArrayOutputStream.write((16711680 & i11) >> 16);
            byteArrayOutputStream.write((i11 & 65280) >> 8);
            byteArrayOutputStream.write(i11 & 255);
            return;
        }
        if (i11 > 255) {
            byteArrayOutputStream.write(130);
            byteArrayOutputStream.write((i11 & 65280) >> 8);
            byteArrayOutputStream.write(i11 & 255);
        } else if (i11 > 127) {
            byteArrayOutputStream.write(InterfaceC32369r.f125233q0);
            byteArrayOutputStream.write(i11 & 255);
        } else {
            byteArrayOutputStream.write(i11 & 255);
        }
    }

    public void interpret() throws ParserException {
    }
}
