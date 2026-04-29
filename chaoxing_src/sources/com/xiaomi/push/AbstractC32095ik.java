package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ik */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32095ik {
    /* renamed from: a */
    public abstract int mo130543a(byte[] bArr, int i11, int i12);

    /* renamed from: a */
    public void mo130546a(int i11) {
    }

    /* renamed from: a */
    public abstract void mo130544a(byte[] bArr, int i11, int i12);

    /* renamed from: a_ */
    public int mo130549a_() {
        return 0;
    }

    /* renamed from: b */
    public int mo130550b() {
        return -1;
    }

    /* renamed from: a */
    public byte[] mo130548a() {
        return null;
    }

    /* renamed from: b */
    public int m130552b(byte[] bArr, int i11, int i12) throws C32096il {
        int i13 = 0;
        while (i13 < i12) {
            int iMo130543a = mo130543a(bArr, i11 + i13, i12 - i13);
            if (iMo130543a <= 0) {
                throw new C32096il("Cannot read. Remote side has closed. Tried to read " + i12 + " bytes, but only got " + i13 + " bytes.");
            }
            i13 += iMo130543a;
        }
        return i13;
    }
}
