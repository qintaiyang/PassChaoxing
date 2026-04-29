package com.umeng.p465ut.p466a.p469c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31509d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ut.a.c.d$a */
    public static class a {

        /* renamed from: a */
        public int[] f120938a;

        /* renamed from: x */
        public int f120939x;

        /* renamed from: y */
        public int f120940y;

        private a() {
            this.f120938a = new int[256];
        }
    }

    /* renamed from: a */
    private static a m127258a(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a();
        for (int i11 = 0; i11 < 256; i11++) {
            aVar.f120938a[i11] = i11;
        }
        aVar.f120939x = 0;
        aVar.f120940y = 0;
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = aVar.f120938a;
                int i14 = iArr[i13];
                i12 = ((cCharAt + i14) + i12) % 256;
                iArr[i13] = iArr[i12];
                iArr[i12] = i14;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public static byte[] m127260b(byte[] bArr) {
        a aVarM127258a;
        if (bArr == null || (aVarM127258a = m127258a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m127259a(bArr, aVarM127258a);
    }

    /* renamed from: a */
    private static byte[] m127259a(byte[] bArr, a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i11 = aVar.f120939x;
        int i12 = aVar.f120940y;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) % 256;
            int[] iArr = aVar.f120938a;
            int i14 = iArr[i11];
            i12 = (i12 + i14) % 256;
            iArr[i11] = iArr[i12];
            iArr[i12] = i14;
            int i15 = (iArr[i11] + i14) % 256;
            bArr[i13] = (byte) (iArr[i15] ^ bArr[i13]);
        }
        aVar.f120939x = i11;
        aVar.f120940y = i12;
        return bArr;
    }
}
