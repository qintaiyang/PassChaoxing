package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.security.MessageDigest;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5541x implements InterfaceC37618h<Drawable> {

    /* renamed from: c */
    public final InterfaceC37618h<Bitmap> f16312c;

    /* renamed from: d */
    public final boolean f16313d;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        this.f16312c.mo3184b(messageDigest);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5541x) {
            return this.f16312c.equals(((C5541x) obj).f16312c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f16312c.hashCode();
    }

    public C5541x(InterfaceC37618h<Bitmap> interfaceC37618h, boolean z11) {
        this.f16312c = interfaceC37618h;
        this.f16313d = z11;
    }

    @Override // p758m3.InterfaceC37618h
    @NonNull
    /* renamed from: a */
    public InterfaceC5482s<Drawable> mo17987a(@NonNull Context context, @NonNull InterfaceC5482s<Drawable> interfaceC5482s, int i11, int i12) {
        InterfaceC5447e interfaceC5447eM17376h = ComponentCallbacks2C5403c.m17360e(context).m17376h();
        Drawable drawable = interfaceC5482s.get();
        InterfaceC5482s<Bitmap> interfaceC5482sM18086a = C5540w.m18086a(interfaceC5447eM17376h, drawable, i11, i12);
        if (interfaceC5482sM18086a == null) {
            if (!this.f16313d) {
                return interfaceC5482s;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        InterfaceC5482s<Bitmap> interfaceC5482sMo17987a = this.f16312c.mo17987a(context, interfaceC5482sM18086a, i11, i12);
        if (interfaceC5482sMo17987a.equals(interfaceC5482sM18086a)) {
            interfaceC5482sMo17987a.recycle();
            return interfaceC5482s;
        }
        return m18089d(context, interfaceC5482sMo17987a);
    }

    /* renamed from: d */
    public final InterfaceC5482s<Drawable> m18089d(Context context, InterfaceC5482s<Bitmap> interfaceC5482s) {
        return C5512e0.m17992c(context.getResources(), interfaceC5482s);
    }

    /* renamed from: c */
    public InterfaceC37618h<BitmapDrawable> m18088c() {
        return this;
    }
}
