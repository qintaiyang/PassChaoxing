package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p028c4.C2666i;
import p028c4.C2671n;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4958u implements InterfaceC6223b {

    /* renamed from: k */
    public static final C2666i<Class<?>, byte[]> f14392k = new C2666i<>(50);

    /* renamed from: c */
    public final InterfaceC4918b f14393c;

    /* renamed from: d */
    public final InterfaceC6223b f14394d;

    /* renamed from: e */
    public final InterfaceC6223b f14395e;

    /* renamed from: f */
    public final int f14396f;

    /* renamed from: g */
    public final int f14397g;

    /* renamed from: h */
    public final Class<?> f14398h;

    /* renamed from: i */
    public final C6226e f14399i;

    /* renamed from: j */
    public final InterfaceC6229h<?> f14400j;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14393c.mo14426d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14396f).putInt(this.f14397g).array();
        this.f14395e.mo1932b(messageDigest);
        this.f14394d.mo1932b(messageDigest);
        messageDigest.update(bArr);
        InterfaceC6229h<?> interfaceC6229h = this.f14400j;
        if (interfaceC6229h != null) {
            interfaceC6229h.mo1932b(messageDigest);
        }
        this.f14399i.mo1932b(messageDigest);
        messageDigest.update(m14644c());
        this.f14393c.put(bArr);
    }

    /* renamed from: c */
    public final byte[] m14644c() {
        C2666i<Class<?>, byte[]> c2666i = f14392k;
        byte[] bArrM2137j = c2666i.m2137j(this.f14398h);
        if (bArrM2137j != null) {
            return bArrM2137j;
        }
        byte[] bytes = this.f14398h.getName().getBytes(InterfaceC6223b.f19139b);
        c2666i.m2141n(this.f14398h, bytes);
        return bytes;
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C4958u) {
            C4958u c4958u = (C4958u) obj;
            if (this.f14397g == c4958u.f14397g && this.f14396f == c4958u.f14396f && C2671n.m2156d(this.f14400j, c4958u.f14400j) && this.f14398h.equals(c4958u.f14398h) && this.f14394d.equals(c4958u.f14394d) && this.f14395e.equals(c4958u.f14395e) && this.f14399i.equals(c4958u.f14399i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        int iHashCode = (((((this.f14394d.hashCode() * 31) + this.f14395e.hashCode()) * 31) + this.f14396f) * 31) + this.f14397g;
        InterfaceC6229h<?> interfaceC6229h = this.f14400j;
        if (interfaceC6229h != null) {
            iHashCode = (iHashCode * 31) + interfaceC6229h.hashCode();
        }
        return (((iHashCode * 31) + this.f14398h.hashCode()) * 31) + this.f14399i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14394d + ", signature=" + this.f14395e + ", width=" + this.f14396f + ", height=" + this.f14397g + ", decodedResourceClass=" + this.f14398h + ", transformation='" + this.f14400j + "', options=" + this.f14399i + '}';
    }

    public C4958u(InterfaceC4918b interfaceC4918b, InterfaceC6223b interfaceC6223b, InterfaceC6223b interfaceC6223b2, int i9, int i10, InterfaceC6229h<?> interfaceC6229h, Class<?> cls, C6226e c6226e) {
        this.f14393c = interfaceC4918b;
        this.f14394d = interfaceC6223b;
        this.f14395e = interfaceC6223b2;
        this.f14396f = i9;
        this.f14397g = i10;
        this.f14400j = interfaceC6229h;
        this.f14398h = cls;
        this.f14399i = c6226e;
    }
}
