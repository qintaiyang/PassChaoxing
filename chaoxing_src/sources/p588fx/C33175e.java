package p588fx;

import kotlin.text.C36700v0;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fx.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33175e extends AbstractC33177g {

    /* renamed from: c */
    public final short f127545c;

    /* renamed from: d */
    public final short f127546d;

    @Override // p588fx.AbstractC33177g
    /* renamed from: c */
    public void mo134786c(C33701a c33701a, byte[] bArr) {
        c33701a.m136441c(this.f127545c, this.f127546d);
    }

    public String toString() {
        short s11 = this.f127545c;
        short s12 = this.f127546d;
        return C36700v0.f136561e + Integer.toBinaryString((s11 & ((1 << s12) - 1)) | (1 << s12) | (1 << this.f127546d)).substring(1) + C36700v0.f136562f;
    }

    public C33175e(AbstractC33177g abstractC33177g, int i11, int i12) {
        super(abstractC33177g);
        this.f127545c = (short) i11;
        this.f127546d = (short) i12;
    }
}
