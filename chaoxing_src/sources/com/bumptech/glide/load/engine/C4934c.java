package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4934c implements InterfaceC6223b {

    /* renamed from: c */
    public final InterfaceC6223b f14213c;

    /* renamed from: d */
    public final InterfaceC6223b f14214d;

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        this.f14213c.mo1932b(messageDigest);
        this.f14214d.mo1932b(messageDigest);
    }

    /* renamed from: c */
    public InterfaceC6223b m14511c() {
        return this.f14213c;
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C4934c) {
            C4934c c4934c = (C4934c) obj;
            if (this.f14213c.equals(c4934c.f14213c) && this.f14214d.equals(c4934c.f14214d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return (this.f14213c.hashCode() * 31) + this.f14214d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f14213c + ", signature=" + this.f14214d + '}';
    }

    public C4934c(InterfaceC6223b interfaceC6223b, InterfaceC6223b interfaceC6223b2) {
        this.f14213c = interfaceC6223b;
        this.f14214d = interfaceC6223b2;
    }
}
