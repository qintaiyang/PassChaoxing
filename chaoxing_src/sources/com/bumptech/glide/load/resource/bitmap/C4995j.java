package com.bumptech.glide.load.resource.bitmap;

import a4.c;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.AbstractC4890l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4995j extends AbstractC4890l<C4995j, Bitmap> {
    @NonNull
    /* renamed from: o */
    public static C4995j m14736o(@NonNull a4.g<Bitmap> gVar) {
        return new C4995j().m14335f(gVar);
    }

    @NonNull
    /* renamed from: p */
    public static C4995j m14737p() {
        return new C4995j().m14742j();
    }

    @NonNull
    /* renamed from: q */
    public static C4995j m14738q(int i9) {
        return new C4995j().m14743k(i9);
    }

    @NonNull
    /* renamed from: r */
    public static C4995j m14739r(@NonNull c.a aVar) {
        return new C4995j().m14744l(aVar);
    }

    @NonNull
    /* renamed from: s */
    public static C4995j m14740s(@NonNull a4.c cVar) {
        return new C4995j().m14745m(cVar);
    }

    @NonNull
    /* renamed from: t */
    public static C4995j m14741t(@NonNull a4.g<Drawable> gVar) {
        return new C4995j().m14746n(gVar);
    }

    @Override // com.bumptech.glide.AbstractC4890l
    public boolean equals(Object obj) {
        return (obj instanceof C4995j) && super.equals(obj);
    }

    @NonNull
    /* renamed from: j */
    public C4995j m14742j() {
        return m14744l(new c.a());
    }

    @NonNull
    /* renamed from: k */
    public C4995j m14743k(int i9) {
        return m14744l(new c.a(i9));
    }

    @NonNull
    /* renamed from: n */
    public C4995j m14746n(@NonNull a4.g<Drawable> gVar) {
        return m14335f(new a4.b(gVar));
    }

    @Override // com.bumptech.glide.AbstractC4890l
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    /* renamed from: l */
    public C4995j m14744l(@NonNull c.a aVar) {
        return m14746n(aVar.a());
    }

    @NonNull
    /* renamed from: m */
    public C4995j m14745m(@NonNull a4.c cVar) {
        return m14746n(cVar);
    }
}
