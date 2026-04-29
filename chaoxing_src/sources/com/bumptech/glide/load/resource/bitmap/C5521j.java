package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.AbstractC5416l;
import p005a4.C0066b;
import p005a4.C0067c;
import p005a4.InterfaceC0071g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5521j extends AbstractC5416l<C5521j, Bitmap> {
    @NonNull
    /* renamed from: o */
    public static C5521j m18006o(@NonNull InterfaceC0071g<Bitmap> interfaceC0071g) {
        return new C5521j().m17605f(interfaceC0071g);
    }

    @NonNull
    /* renamed from: p */
    public static C5521j m18007p() {
        return new C5521j().m18012j();
    }

    @NonNull
    /* renamed from: q */
    public static C5521j m18008q(int i11) {
        return new C5521j().m18013k(i11);
    }

    @NonNull
    /* renamed from: r */
    public static C5521j m18009r(@NonNull C0067c.a aVar) {
        return new C5521j().m18014l(aVar);
    }

    @NonNull
    /* renamed from: s */
    public static C5521j m18010s(@NonNull C0067c c0067c) {
        return new C5521j().m18015m(c0067c);
    }

    @NonNull
    /* renamed from: t */
    public static C5521j m18011t(@NonNull InterfaceC0071g<Drawable> interfaceC0071g) {
        return new C5521j().m18016n(interfaceC0071g);
    }

    @Override // com.bumptech.glide.AbstractC5416l
    public boolean equals(Object obj) {
        return (obj instanceof C5521j) && super.equals(obj);
    }

    @NonNull
    /* renamed from: j */
    public C5521j m18012j() {
        return m18014l(new C0067c.a());
    }

    @NonNull
    /* renamed from: k */
    public C5521j m18013k(int i11) {
        return m18014l(new C0067c.a(i11));
    }

    @NonNull
    /* renamed from: n */
    public C5521j m18016n(@NonNull InterfaceC0071g<Drawable> interfaceC0071g) {
        return m17605f(new C0066b(interfaceC0071g));
    }

    @Override // com.bumptech.glide.AbstractC5416l
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    /* renamed from: l */
    public C5521j m18014l(@NonNull C0067c.a aVar) {
        return m18016n(aVar.m260a());
    }

    @NonNull
    /* renamed from: m */
    public C5521j m18015m(@NonNull C0067c c0067c) {
        return m18016n(c0067c);
    }
}
