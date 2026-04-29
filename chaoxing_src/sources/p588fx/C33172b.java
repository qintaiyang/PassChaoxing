package p588fx;

import kotlin.text.C36700v0;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33172b extends AbstractC33177g {

    /* renamed from: c */
    public final int f127526c;

    /* renamed from: d */
    public final int f127527d;

    @Override // p588fx.AbstractC33177g
    /* renamed from: c */
    public void mo134786c(C33701a c33701a, byte[] bArr) {
        int i11 = this.f127527d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 == 0 || (i12 == 31 && i11 <= 62)) {
                c33701a.m136441c(31, 5);
                if (i11 > 62) {
                    c33701a.m136441c(i11 - 31, 16);
                } else if (i12 == 0) {
                    c33701a.m136441c(Math.min(i11, 31), 5);
                } else {
                    c33701a.m136441c(i11 - 31, 5);
                }
            }
            c33701a.m136441c(bArr[this.f127526c + i12], 8);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(this.f127526c);
        sb2.append("::");
        sb2.append((this.f127526c + this.f127527d) - 1);
        sb2.append(C36700v0.f136562f);
        return sb2.toString();
    }

    public C33172b(AbstractC33177g abstractC33177g, int i11, int i12) {
        super(abstractC33177g);
        this.f127526c = i11;
        this.f127527d = i12;
    }
}
