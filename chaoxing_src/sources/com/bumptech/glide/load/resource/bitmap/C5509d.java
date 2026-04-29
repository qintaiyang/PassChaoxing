package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.security.MessageDigest;
import p058c4.C3114l;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5509d implements InterfaceC37618h<BitmapDrawable> {

    /* renamed from: c */
    public final InterfaceC37618h<Drawable> f16244c;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        this.f16244c.mo3184b(messageDigest);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5509d) {
            return this.f16244c.equals(((C5509d) obj).f16244c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f16244c.hashCode();
    }

    public C5509d(InterfaceC37618h<Bitmap> interfaceC37618h) {
        this.f16244c = (InterfaceC37618h) C3114l.m5082d(new C5541x(interfaceC37618h, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static InterfaceC5482s<BitmapDrawable> m17985c(InterfaceC5482s<Drawable> interfaceC5482s) {
        if (interfaceC5482s.get() instanceof BitmapDrawable) {
            return interfaceC5482s;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + interfaceC5482s.get());
    }

    @Override // p758m3.InterfaceC37618h
    @NonNull
    /* renamed from: a */
    public InterfaceC5482s<BitmapDrawable> mo17987a(@NonNull Context context, @NonNull InterfaceC5482s<BitmapDrawable> interfaceC5482s, int i11, int i12) {
        return m17985c(this.f16244c.mo17987a(context, m17986d(interfaceC5482s), i11, i12));
    }

    /* renamed from: d */
    public static InterfaceC5482s<Drawable> m17986d(InterfaceC5482s<BitmapDrawable> interfaceC5482s) {
        return interfaceC5482s;
    }
}
