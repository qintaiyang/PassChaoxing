package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.security.MessageDigest;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5015x implements InterfaceC6229h<Drawable> {

    /* renamed from: c */
    public final InterfaceC6229h<Bitmap> f14585c;

    /* renamed from: d */
    public final boolean f14586d;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        this.f14585c.mo1932b(messageDigest);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C5015x) {
            return this.f14585c.equals(((C5015x) obj).f14585c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f14585c.hashCode();
    }

    public C5015x(InterfaceC6229h<Bitmap> interfaceC6229h, boolean z9) {
        this.f14585c = interfaceC6229h;
        this.f14586d = z9;
    }

    @Override // p275m3.InterfaceC6229h
    @NonNull
    /* renamed from: a */
    public InterfaceC4956s<Drawable> mo14717a(@NonNull Context context, @NonNull InterfaceC4956s<Drawable> interfaceC4956s, int i9, int i10) {
        InterfaceC4921e interfaceC4921eM14106h = ComponentCallbacks2C4877c.m14090e(context).m14106h();
        Drawable drawable = interfaceC4956s.get();
        InterfaceC4956s<Bitmap> interfaceC4956sM14816a = C5014w.m14816a(interfaceC4921eM14106h, drawable, i9, i10);
        if (interfaceC4956sM14816a == null) {
            if (!this.f14586d) {
                return interfaceC4956s;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        InterfaceC4956s<Bitmap> interfaceC4956sMo14717a = this.f14585c.mo14717a(context, interfaceC4956sM14816a, i9, i10);
        if (interfaceC4956sMo14717a.equals(interfaceC4956sM14816a)) {
            interfaceC4956sMo14717a.recycle();
            return interfaceC4956s;
        }
        return m14819d(context, interfaceC4956sMo14717a);
    }

    /* renamed from: d */
    public final InterfaceC4956s<Drawable> m14819d(Context context, InterfaceC4956s<Bitmap> interfaceC4956s) {
        return C4986e0.m14722c(context.getResources(), interfaceC4956s);
    }

    /* renamed from: c */
    public InterfaceC6229h<BitmapDrawable> m14818c() {
        return this;
    }
}
