package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p028c4.C2671n;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4993i implements InterfaceC6229h<Bitmap> {
    /* renamed from: c */
    public abstract Bitmap mo14694c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10);

    @Override // p275m3.InterfaceC6229h
    @NonNull
    /* renamed from: a */
    public final InterfaceC4956s<Bitmap> mo14717a(@NonNull Context context, @NonNull InterfaceC4956s<Bitmap> interfaceC4956s, int i9, int i10) {
        if (C2671n.m2175w(i9, i10)) {
            InterfaceC4921e interfaceC4921eM14106h = ComponentCallbacks2C4877c.m14090e(context).m14106h();
            Bitmap bitmap = interfaceC4956s.get();
            if (i9 == Integer.MIN_VALUE) {
                i9 = bitmap.getWidth();
            }
            if (i10 == Integer.MIN_VALUE) {
                i10 = bitmap.getHeight();
            }
            Bitmap bitmapMo14694c = mo14694c(interfaceC4921eM14106h, bitmap, i9, i10);
            if (bitmap.equals(bitmapMo14694c)) {
                return interfaceC4956s;
            }
            return C4991h.m14734c(bitmapMo14694c, interfaceC4921eM14106h);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i9 + " or height: " + i10 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
