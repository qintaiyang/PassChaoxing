package com.meizu.p337d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C28908d {

    /* renamed from: d */
    private static final char[] f108773d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: e */
    private static final char f108774e = (char) Integer.parseInt("00000011", 2);

    /* renamed from: f */
    private static final char f108775f = (char) Integer.parseInt("00001111", 2);

    /* renamed from: g */
    private static final char f108776g = (char) Integer.parseInt("00111111", 2);

    /* renamed from: a */
    private final String f108777a;

    /* renamed from: b */
    private char[] f108778b;

    /* renamed from: c */
    private int f108779c = 0;

    /* renamed from: a */
    public String m115556a(byte[] bArr) {
        String str;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(((bArr.length + 2) / 3) * 4);
        int length = bArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            int i13 = bArr[i11] & 255;
            if (i12 == length) {
                sb2.append(this.f108778b[i13 >>> 2]);
                sb2.append(this.f108778b[(f108774e & i13) << 4]);
                str = "==";
            } else {
                int i14 = i11 + 2;
                int i15 = bArr[i12] & 255;
                if (i14 == length) {
                    sb2.append(this.f108778b[i13 >>> 2]);
                    sb2.append(this.f108778b[((f108774e & i13) << 4) | (i15 >>> 4)]);
                    sb2.append(this.f108778b[(f108775f & i15) << 2]);
                    str = "=";
                } else {
                    i11 += 3;
                    int i16 = bArr[i14] & 255;
                    sb2.append(this.f108778b[i13 >>> 2]);
                    sb2.append(this.f108778b[((i13 & f108774e) << 4) | (i15 >>> 4)]);
                    sb2.append(this.f108778b[((i15 & f108775f) << 2) | (i16 >>> 6)]);
                    sb2.append(this.f108778b[f108776g & i16]);
                }
            }
            sb2.append(str);
            break;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private void m115555a() {
        char[] cArr = new char[f108773d.length];
        int i11 = 0;
        this.f108779c = this.f108777a.charAt(0) % '\r';
        while (true) {
            char[] cArr2 = f108773d;
            if (i11 >= cArr2.length) {
                this.f108778b = cArr;
                return;
            } else {
                cArr[i11] = cArr2[(this.f108779c + i11) % cArr2.length];
                i11++;
            }
        }
    }

    public C28908d(String str) {
        this.f108777a = str;
        m115555a();
    }
}
