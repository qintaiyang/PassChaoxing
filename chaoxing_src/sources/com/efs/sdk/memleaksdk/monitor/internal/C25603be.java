package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.be */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25603be extends AbstractC25621bw {

    /* renamed from: a */
    @NotNull
    private final AbstractC25622bx f97796a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25603be(@NotNull AbstractC25622bx pattern) {
        super((byte) 0);
        C35645f0.m144276p(pattern, "pattern");
        this.f97796a = pattern;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25621bw
    @NotNull
    /* renamed from: a */
    public AbstractC25622bx mo104726a() {
        return this.f97796a;
    }

    @NotNull
    public String toString() {
        return "ignored ref: " + mo104726a();
    }
}
