package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;
import p058c4.C3114l;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5471l implements InterfaceC37612b {

    /* renamed from: c */
    public final Object f16065c;

    /* renamed from: d */
    public final int f16066d;

    /* renamed from: e */
    public final int f16067e;

    /* renamed from: f */
    public final Class<?> f16068f;

    /* renamed from: g */
    public final Class<?> f16069g;

    /* renamed from: h */
    public final InterfaceC37612b f16070h;

    /* renamed from: i */
    public final Map<Class<?>, InterfaceC37618h<?>> f16071i;

    /* renamed from: j */
    public final C37615e f16072j;

    /* renamed from: k */
    public int f16073k;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5471l) {
            C5471l c5471l = (C5471l) obj;
            if (this.f16065c.equals(c5471l.f16065c) && this.f16070h.equals(c5471l.f16070h) && this.f16067e == c5471l.f16067e && this.f16066d == c5471l.f16066d && this.f16071i.equals(c5471l.f16071i) && this.f16068f.equals(c5471l.f16068f) && this.f16069g.equals(c5471l.f16069g) && this.f16072j.equals(c5471l.f16072j)) {
                return true;
            }
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        if (this.f16073k == 0) {
            int iHashCode = this.f16065c.hashCode();
            this.f16073k = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f16070h.hashCode()) * 31) + this.f16066d) * 31) + this.f16067e;
            this.f16073k = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f16071i.hashCode();
            this.f16073k = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f16068f.hashCode();
            this.f16073k = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f16069g.hashCode();
            this.f16073k = iHashCode5;
            this.f16073k = (iHashCode5 * 31) + this.f16072j.hashCode();
        }
        return this.f16073k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f16065c + ", width=" + this.f16066d + ", height=" + this.f16067e + ", resourceClass=" + this.f16068f + ", transcodeClass=" + this.f16069g + ", signature=" + this.f16070h + ", hashCode=" + this.f16073k + ", transformations=" + this.f16071i + ", options=" + this.f16072j + '}';
    }

    public C5471l(Object obj, InterfaceC37612b interfaceC37612b, int i11, int i12, Map<Class<?>, InterfaceC37618h<?>> map, Class<?> cls, Class<?> cls2, C37615e c37615e) {
        this.f16065c = C3114l.m5082d(obj);
        this.f16070h = (InterfaceC37612b) C3114l.m5083e(interfaceC37612b, "Signature must not be null");
        this.f16066d = i11;
        this.f16067e = i12;
        this.f16071i = (Map) C3114l.m5082d(map);
        this.f16068f = (Class) C3114l.m5083e(cls, "Resource class must not be null");
        this.f16069g = (Class) C3114l.m5083e(cls2, "Transcode class must not be null");
        this.f16072j = (C37615e) C3114l.m5082d(c37615e);
    }
}
