package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p058c4.C3114l;
import p058c4.C3116n;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5520i0 extends AbstractC5519i {

    /* renamed from: d */
    public static final String f16263d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: e */
    public static final byte[] f16264e = f16263d.getBytes(InterfaceC37612b.f138636b);

    /* renamed from: c */
    public final int f16265c;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f16264e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f16265c).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC5519i
    /* renamed from: c */
    public Bitmap mo17964c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        return C5524k0.m18039q(interfaceC5447e, bitmap, this.f16265c);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        return (obj instanceof C5520i0) && this.f16265c == ((C5520i0) obj).f16265c;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return C3116n.m5099p(-569625254, C3116n.m5098o(this.f16265c));
    }

    public C5520i0(int i11) {
        boolean z11;
        if (i11 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        C3114l.m5079a(z11, "roundingRadius must be greater than 0.");
        this.f16265c = i11;
    }
}
