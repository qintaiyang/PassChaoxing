package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;
import p028c4.C2669l;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4945l implements InterfaceC6223b {

    /* renamed from: c */
    public final Object f14338c;

    /* renamed from: d */
    public final int f14339d;

    /* renamed from: e */
    public final int f14340e;

    /* renamed from: f */
    public final Class<?> f14341f;

    /* renamed from: g */
    public final Class<?> f14342g;

    /* renamed from: h */
    public final InterfaceC6223b f14343h;

    /* renamed from: i */
    public final Map<Class<?>, InterfaceC6229h<?>> f14344i;

    /* renamed from: j */
    public final C6226e f14345j;

    /* renamed from: k */
    public int f14346k;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C4945l) {
            C4945l c4945l = (C4945l) obj;
            if (this.f14338c.equals(c4945l.f14338c) && this.f14343h.equals(c4945l.f14343h) && this.f14340e == c4945l.f14340e && this.f14339d == c4945l.f14339d && this.f14344i.equals(c4945l.f14344i) && this.f14341f.equals(c4945l.f14341f) && this.f14342g.equals(c4945l.f14342g) && this.f14345j.equals(c4945l.f14345j)) {
                return true;
            }
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        if (this.f14346k == 0) {
            int iHashCode = this.f14338c.hashCode();
            this.f14346k = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f14343h.hashCode()) * 31) + this.f14339d) * 31) + this.f14340e;
            this.f14346k = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f14344i.hashCode();
            this.f14346k = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f14341f.hashCode();
            this.f14346k = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f14342g.hashCode();
            this.f14346k = iHashCode5;
            this.f14346k = (iHashCode5 * 31) + this.f14345j.hashCode();
        }
        return this.f14346k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14338c + ", width=" + this.f14339d + ", height=" + this.f14340e + ", resourceClass=" + this.f14341f + ", transcodeClass=" + this.f14342g + ", signature=" + this.f14343h + ", hashCode=" + this.f14346k + ", transformations=" + this.f14344i + ", options=" + this.f14345j + '}';
    }

    public C4945l(Object obj, InterfaceC6223b interfaceC6223b, int i9, int i10, Map<Class<?>, InterfaceC6229h<?>> map, Class<?> cls, Class<?> cls2, C6226e c6226e) {
        this.f14338c = C2669l.m2151d(obj);
        this.f14343h = (InterfaceC6223b) C2669l.m2152e(interfaceC6223b, "Signature must not be null");
        this.f14339d = i9;
        this.f14340e = i10;
        this.f14344i = (Map) C2669l.m2151d(map);
        this.f14341f = (Class) C2669l.m2152e(cls, "Resource class must not be null");
        this.f14342g = (Class) C2669l.m2152e(cls2, "Transcode class must not be null");
        this.f14345j = (C6226e) C2669l.m2151d(c6226e);
    }
}
