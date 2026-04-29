package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.security.MessageDigest;
import p028c4.C2669l;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4983d implements InterfaceC6229h<BitmapDrawable> {

    /* renamed from: c */
    public final InterfaceC6229h<Drawable> f14517c;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        this.f14517c.mo1932b(messageDigest);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C4983d) {
            return this.f14517c.equals(((C4983d) obj).f14517c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f14517c.hashCode();
    }

    public C4983d(InterfaceC6229h<Bitmap> interfaceC6229h) {
        this.f14517c = (InterfaceC6229h) C2669l.m2151d(new C5015x(interfaceC6229h, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static InterfaceC4956s<BitmapDrawable> m14715c(InterfaceC4956s<Drawable> interfaceC4956s) {
        if (interfaceC4956s.get() instanceof BitmapDrawable) {
            return interfaceC4956s;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + interfaceC4956s.get());
    }

    @Override // p275m3.InterfaceC6229h
    @NonNull
    /* renamed from: a */
    public InterfaceC4956s<BitmapDrawable> mo14717a(@NonNull Context context, @NonNull InterfaceC4956s<BitmapDrawable> interfaceC4956s, int i9, int i10) {
        return m14715c(this.f14517c.mo14717a(context, m14716d(interfaceC4956s), i9, i10));
    }

    /* renamed from: d */
    public static InterfaceC4956s<Drawable> m14716d(InterfaceC4956s<BitmapDrawable> interfaceC4956s) {
        return interfaceC4956s;
    }
}
