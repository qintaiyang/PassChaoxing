package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5460c implements InterfaceC37612b {

    /* renamed from: c */
    public final InterfaceC37612b f15940c;

    /* renamed from: d */
    public final InterfaceC37612b f15941d;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        this.f15940c.mo3184b(messageDigest);
        this.f15941d.mo3184b(messageDigest);
    }

    /* renamed from: c */
    public InterfaceC37612b m17781c() {
        return this.f15940c;
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5460c) {
            C5460c c5460c = (C5460c) obj;
            if (this.f15940c.equals(c5460c.f15940c) && this.f15941d.equals(c5460c.f15941d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return (this.f15940c.hashCode() * 31) + this.f15941d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f15940c + ", signature=" + this.f15941d + '}';
    }

    public C5460c(InterfaceC37612b interfaceC37612b, InterfaceC37612b interfaceC37612b2) {
        this.f15940c = interfaceC37612b;
        this.f15941d = interfaceC37612b2;
    }
}
