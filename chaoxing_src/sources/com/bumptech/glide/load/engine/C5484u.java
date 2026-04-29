package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p058c4.C3111i;
import p058c4.C3116n;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5484u implements InterfaceC37612b {

    /* renamed from: k */
    public static final C3111i<Class<?>, byte[]> f16119k = new C3111i<>(50);

    /* renamed from: c */
    public final InterfaceC5444b f16120c;

    /* renamed from: d */
    public final InterfaceC37612b f16121d;

    /* renamed from: e */
    public final InterfaceC37612b f16122e;

    /* renamed from: f */
    public final int f16123f;

    /* renamed from: g */
    public final int f16124g;

    /* renamed from: h */
    public final Class<?> f16125h;

    /* renamed from: i */
    public final C37615e f16126i;

    /* renamed from: j */
    public final InterfaceC37618h<?> f16127j;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f16120c.mo17696d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f16123f).putInt(this.f16124g).array();
        this.f16122e.mo3184b(messageDigest);
        this.f16121d.mo3184b(messageDigest);
        messageDigest.update(bArr);
        InterfaceC37618h<?> interfaceC37618h = this.f16127j;
        if (interfaceC37618h != null) {
            interfaceC37618h.mo3184b(messageDigest);
        }
        this.f16126i.mo3184b(messageDigest);
        messageDigest.update(m17914c());
        this.f16120c.put(bArr);
    }

    /* renamed from: c */
    public final byte[] m17914c() {
        C3111i<Class<?>, byte[]> c3111i = f16119k;
        byte[] bArrM5068j = c3111i.m5068j(this.f16125h);
        if (bArrM5068j != null) {
            return bArrM5068j;
        }
        byte[] bytes = this.f16125h.getName().getBytes(InterfaceC37612b.f138636b);
        c3111i.m5072n(this.f16125h, bytes);
        return bytes;
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5484u) {
            C5484u c5484u = (C5484u) obj;
            if (this.f16124g == c5484u.f16124g && this.f16123f == c5484u.f16123f && C3116n.m5087d(this.f16127j, c5484u.f16127j) && this.f16125h.equals(c5484u.f16125h) && this.f16121d.equals(c5484u.f16121d) && this.f16122e.equals(c5484u.f16122e) && this.f16126i.equals(c5484u.f16126i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        int iHashCode = (((((this.f16121d.hashCode() * 31) + this.f16122e.hashCode()) * 31) + this.f16123f) * 31) + this.f16124g;
        InterfaceC37618h<?> interfaceC37618h = this.f16127j;
        if (interfaceC37618h != null) {
            iHashCode = (iHashCode * 31) + interfaceC37618h.hashCode();
        }
        return (((iHashCode * 31) + this.f16125h.hashCode()) * 31) + this.f16126i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f16121d + ", signature=" + this.f16122e + ", width=" + this.f16123f + ", height=" + this.f16124g + ", decodedResourceClass=" + this.f16125h + ", transformation='" + this.f16127j + "', options=" + this.f16126i + '}';
    }

    public C5484u(InterfaceC5444b interfaceC5444b, InterfaceC37612b interfaceC37612b, InterfaceC37612b interfaceC37612b2, int i11, int i12, InterfaceC37618h<?> interfaceC37618h, Class<?> cls, C37615e c37615e) {
        this.f16120c = interfaceC5444b;
        this.f16121d = interfaceC37612b;
        this.f16122e = interfaceC37612b2;
        this.f16123f = i11;
        this.f16124g = i12;
        this.f16127j = interfaceC37618h;
        this.f16125h = cls;
        this.f16126i = c37615e;
    }
}
