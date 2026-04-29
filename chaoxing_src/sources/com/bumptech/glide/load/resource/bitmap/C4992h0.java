package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p028c4.C2671n;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4992h0 extends AbstractC4993i {

    /* renamed from: d */
    public static final String f14533d = "com.bumptech.glide.load.resource.bitmap.Rotate";

    /* renamed from: e */
    public static final byte[] f14534e = f14533d.getBytes(InterfaceC6223b.f19139b);

    /* renamed from: c */
    public final int f14535c;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14534e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14535c).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC4993i
    /* renamed from: c */
    public Bitmap mo14694c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        return C4998k0.m14766n(bitmap, this.f14535c);
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        return (obj instanceof C4992h0) && this.f14535c == ((C4992h0) obj).f14535c;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return C2671n.m2168p(-950519196, C2671n.m2167o(this.f14535c));
    }

    public C4992h0(int i9) {
        this.f14535c = i9;
    }
}
