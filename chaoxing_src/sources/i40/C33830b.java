package i40;

import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import k40.AbstractC35250a;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33830b extends AbstractC35250a {

    /* renamed from: a */
    public final String f129218a;

    /* renamed from: b */
    public final InterfaceC33831c f129219b;

    /* renamed from: c */
    public final SpannableStringBuilder f129220c;

    @Override // k40.AbstractC35250a
    /* renamed from: b */
    public void mo136898b(@NonNull C35258i.d dVar) {
        int length = this.f129220c.length();
        mo140266a(dVar.mo140323b());
        int length2 = this.f129220c.length();
        if (length2 != length) {
            this.f129219b.mo136901b(this.f129218a, dVar, this.f129220c, length, length2);
        }
    }

    @Override // k40.AbstractC35250a
    /* renamed from: c */
    public void mo136899c(@NonNull C35258i.e eVar) {
        this.f129220c.append((CharSequence) eVar.mo140327f());
    }

    public C33830b(@NonNull String str, @NonNull InterfaceC33831c interfaceC33831c, @NonNull SpannableStringBuilder spannableStringBuilder) {
        this.f129218a = str;
        this.f129219b = interfaceC33831c;
        this.f129220c = spannableStringBuilder;
    }
}
