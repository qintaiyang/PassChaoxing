package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p028c4.C2669l;
import p028c4.C2671n;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4994i0 extends AbstractC4993i {

    /* renamed from: d */
    public static final String f14536d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: e */
    public static final byte[] f14537e = f14536d.getBytes(InterfaceC6223b.f19139b);

    /* renamed from: c */
    public final int f14538c;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14537e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14538c).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC4993i
    /* renamed from: c */
    public Bitmap mo14694c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        return C4998k0.m14769q(interfaceC4921e, bitmap, this.f14538c);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        return (obj instanceof C4994i0) && this.f14538c == ((C4994i0) obj).f14538c;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return C2671n.m2168p(-569625254, C2671n.m2167o(this.f14538c));
    }

    public C4994i0(int i9) {
        boolean z9;
        if (i9 > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        C2669l.m2148a(z9, "roundingRadius must be greater than 0.");
        this.f14538c = i9;
    }
}
