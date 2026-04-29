package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p028c4.C2671n;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4978a0 extends AbstractC4993i {

    /* renamed from: g */
    public static final String f14475g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* renamed from: h */
    public static final byte[] f14476h = f14475g.getBytes(InterfaceC6223b.f19139b);

    /* renamed from: c */
    public final float f14477c;

    /* renamed from: d */
    public final float f14478d;

    /* renamed from: e */
    public final float f14479e;

    /* renamed from: f */
    public final float f14480f;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14476h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f14477c).putFloat(this.f14478d).putFloat(this.f14479e).putFloat(this.f14480f).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC4993i
    /* renamed from: c */
    public Bitmap mo14694c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        return C4998k0.m14768p(interfaceC4921e, bitmap, this.f14477c, this.f14478d, this.f14479e, this.f14480f);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C4978a0) {
            C4978a0 c4978a0 = (C4978a0) obj;
            if (this.f14477c == c4978a0.f14477c && this.f14478d == c4978a0.f14478d && this.f14479e == c4978a0.f14479e && this.f14480f == c4978a0.f14480f) {
                return true;
            }
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return C2671n.m2166n(this.f14480f, C2671n.m2166n(this.f14479e, C2671n.m2166n(this.f14478d, C2671n.m2168p(-2013597734, C2671n.m2165m(this.f14477c)))));
    }

    public C4978a0(float f10, float f11, float f12, float f13) {
        this.f14477c = f10;
        this.f14478d = f11;
        this.f14479e = f12;
        this.f14480f = f13;
    }
}
