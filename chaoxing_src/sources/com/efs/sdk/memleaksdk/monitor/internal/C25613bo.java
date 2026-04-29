package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bo */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25613bo {

    /* renamed from: a */
    @NotNull
    final LinkedHashSet<String> f97854a;

    /* renamed from: b */
    @NotNull
    final Set<String> f97855b;

    /* renamed from: c */
    @NotNull
    final Set<String> f97856c;

    /* renamed from: d */
    @NotNull
    final AbstractC25593av f97857d;

    public C25613bo(@NotNull AbstractC25593av heapObject) {
        C35645f0.m144276p(heapObject, "heapObject");
        this.f97857d = heapObject;
        this.f97854a = new LinkedHashSet<>();
        this.f97855b = new LinkedHashSet();
        this.f97856c = new LinkedHashSet();
    }
}
