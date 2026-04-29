package com.xiaomi.push;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31976e {
    /* renamed from: a */
    public abstract int mo129195a();

    /* renamed from: a */
    public abstract AbstractC31976e mo129197a(C31895b c31895b);

    /* renamed from: a */
    public abstract void mo129201a(C31922c c31922c);

    /* renamed from: a */
    public byte[] m129471a() {
        int iMo129203b = mo129203b();
        byte[] bArr = new byte[iMo129203b];
        m129469a(bArr, 0, iMo129203b);
        return bArr;
    }

    /* renamed from: b */
    public abstract int mo129203b();

    /* renamed from: a */
    public void m129469a(byte[] bArr, int i11, int i12) {
        try {
            C31922c c31922cM128873a = C31922c.m128873a(bArr, i11, i12);
            mo129201a(c31922cM128873a);
            c31922cM128873a.m128899b();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    /* renamed from: a */
    public AbstractC31976e m129467a(byte[] bArr) {
        return m129468a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public AbstractC31976e m129468a(byte[] bArr, int i11, int i12) throws C31949d {
        try {
            C31895b c31895bM128730a = C31895b.m128730a(bArr, i11, i12);
            mo129197a(c31895bM128730a);
            c31895bM128730a.m128740a(0);
            return this;
        } catch (C31949d e11) {
            throw e11;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    /* renamed from: a */
    public boolean m129470a(C31895b c31895b, int i11) {
        return c31895b.m128743a(i11);
    }
}
