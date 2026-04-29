package com.bumptech.glide;

import a4.j;
import androidx.annotation.NonNull;
import com.bumptech.glide.AbstractC4890l;
import p028c4.C2669l;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4890l<CHILD extends AbstractC4890l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    public a4.g<? super TranscodeType> f14061a = a4.e.c();

    /* renamed from: c */
    public final a4.g<? super TranscodeType> m14332c() {
        return this.f14061a;
    }

    @NonNull
    /* renamed from: e */
    public final CHILD m14334e(int i9) {
        return (CHILD) m14335f(new a4.h(i9));
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC4890l) {
            return C2671n.m2156d(this.f14061a, ((AbstractC4890l) obj).f14061a);
        }
        return false;
    }

    @NonNull
    /* renamed from: g */
    public final CHILD m14336g(@NonNull j.a aVar) {
        return (CHILD) m14335f(new a4.i(aVar));
    }

    public int hashCode() {
        a4.g<? super TranscodeType> gVar = this.f14061a;
        if (gVar != null) {
            return gVar.hashCode();
        }
        return 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m14331b() {
        return (CHILD) m14335f(a4.e.c());
    }

    @NonNull
    /* renamed from: f */
    public final CHILD m14335f(@NonNull a4.g<? super TranscodeType> gVar) {
        this.f14061a = (a4.g) C2669l.m2151d(gVar);
        return (CHILD) m14333d();
    }

    /* renamed from: d */
    public final CHILD m14333d() {
        return this;
    }
}
