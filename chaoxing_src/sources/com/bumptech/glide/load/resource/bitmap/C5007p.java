package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.security.MessageDigest;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5007p extends AbstractC4993i {

    /* renamed from: c */
    public static final int f14563c = 1;

    /* renamed from: d */
    public static final String f14564d = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1";

    /* renamed from: e */
    public static final byte[] f14565e = f14564d.getBytes(InterfaceC6223b.f19139b);

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14565e);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        return obj instanceof C5007p;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC4993i
    /* renamed from: c */
    public Bitmap mo14694c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        return C4998k0.m14756d(interfaceC4921e, bitmap, i9, i10);
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return 1101716364;
    }
}
