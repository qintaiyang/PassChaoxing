package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25627cb;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25594aw {

    /* renamed from: a */
    @NotNull
    public final AbstractC25627cb f97653a;

    /* renamed from: b */
    @NotNull
    private final InterfaceC25592au f97654b;

    public C25594aw(@NotNull InterfaceC25592au graph, @NotNull AbstractC25627cb holder) {
        C35645f0.m144276p(graph, "graph");
        C35645f0.m144276p(holder, "holder");
        this.f97654b = graph;
        this.f97653a = holder;
    }

    @Nullable
    /* renamed from: a */
    public final Boolean m104631a() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (abstractC25627cb instanceof AbstractC25627cb.a) {
            return Boolean.valueOf(((AbstractC25627cb.a) abstractC25627cb).f97917b);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public final Integer m104632b() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (abstractC25627cb instanceof AbstractC25627cb.g) {
            return Integer.valueOf(((AbstractC25627cb.g) abstractC25627cb).f97922b);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public final Long m104633c() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (abstractC25627cb instanceof AbstractC25627cb.h) {
            return Long.valueOf(((AbstractC25627cb.h) abstractC25627cb).f97923b);
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public final Long m104634d() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (!(abstractC25627cb instanceof AbstractC25627cb.i) || ((AbstractC25627cb.i) abstractC25627cb).m104760a()) {
            return null;
        }
        return Long.valueOf(((AbstractC25627cb.i) this.f97653a).f97924b);
    }

    /* renamed from: e */
    public final boolean m104635e() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        return (abstractC25627cb instanceof AbstractC25627cb.i) && !((AbstractC25627cb.i) abstractC25627cb).m104760a();
    }

    @Nullable
    /* renamed from: f */
    public final AbstractC25593av m104636f() {
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (!(abstractC25627cb instanceof AbstractC25627cb.i) || ((AbstractC25627cb.i) abstractC25627cb).m104760a()) {
            return null;
        }
        return this.f97654b.mo104578a(((AbstractC25627cb.i) this.f97653a).f97924b);
    }

    @Nullable
    /* renamed from: g */
    public final String m104637g() {
        AbstractC25593av abstractC25593avMo104580b;
        AbstractC25593av.c cVarM104589e;
        AbstractC25627cb abstractC25627cb = this.f97653a;
        if (!(abstractC25627cb instanceof AbstractC25627cb.i) || ((AbstractC25627cb.i) abstractC25627cb).m104760a() || (abstractC25593avMo104580b = this.f97654b.mo104580b(((AbstractC25627cb.i) this.f97653a).f97924b)) == null || (cVarM104589e = abstractC25593avMo104580b.m104589e()) == null) {
            return null;
        }
        return cVarM104589e.m104621m();
    }
}
