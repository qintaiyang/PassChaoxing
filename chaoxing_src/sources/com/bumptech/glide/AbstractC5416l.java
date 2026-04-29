package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.AbstractC5416l;
import p005a4.C0069e;
import p005a4.C0072h;
import p005a4.C0073i;
import p005a4.C0074j;
import p005a4.InterfaceC0071g;
import p058c4.C3114l;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5416l<CHILD extends AbstractC5416l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    public InterfaceC0071g<? super TranscodeType> f15788a = C0069e.m264c();

    /* renamed from: c */
    public final InterfaceC0071g<? super TranscodeType> m17602c() {
        return this.f15788a;
    }

    @NonNull
    /* renamed from: e */
    public final CHILD m17604e(int i11) {
        return (CHILD) m17605f(new C0072h(i11));
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC5416l) {
            return C3116n.m5087d(this.f15788a, ((AbstractC5416l) obj).f15788a);
        }
        return false;
    }

    @NonNull
    /* renamed from: g */
    public final CHILD m17606g(@NonNull C0074j.a aVar) {
        return (CHILD) m17605f(new C0073i(aVar));
    }

    public int hashCode() {
        InterfaceC0071g<? super TranscodeType> interfaceC0071g = this.f15788a;
        if (interfaceC0071g != null) {
            return interfaceC0071g.hashCode();
        }
        return 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @NonNull
    /* renamed from: b */
    public final CHILD m17601b() {
        return (CHILD) m17605f(C0069e.m264c());
    }

    @NonNull
    /* renamed from: f */
    public final CHILD m17605f(@NonNull InterfaceC0071g<? super TranscodeType> interfaceC0071g) {
        this.f15788a = (InterfaceC0071g) C3114l.m5082d(interfaceC0071g);
        return (CHILD) m17603d();
    }

    /* renamed from: d */
    public final CHILD m17603d() {
        return this;
    }
}
