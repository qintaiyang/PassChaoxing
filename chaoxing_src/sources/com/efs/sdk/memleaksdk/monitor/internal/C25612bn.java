package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25612bn extends AbstractC25621bw {

    /* renamed from: a */
    @NotNull
    final String f97851a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<InterfaceC25592au, Boolean> f97852b;

    /* renamed from: c */
    @NotNull
    private final AbstractC25622bx f97853c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25612bn(@NotNull AbstractC25622bx pattern, @NotNull String description, @NotNull InterfaceC39210l<? super InterfaceC25592au, Boolean> patternApplies) {
        super((byte) 0);
        C35645f0.m144276p(pattern, "pattern");
        C35645f0.m144276p(description, "description");
        C35645f0.m144276p(patternApplies, "patternApplies");
        this.f97853c = pattern;
        this.f97851a = description;
        this.f97852b = patternApplies;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25621bw
    @NotNull
    /* renamed from: a */
    public AbstractC25622bx mo104726a() {
        return this.f97853c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25612bn)) {
            return false;
        }
        C25612bn c25612bn = (C25612bn) obj;
        return C35645f0.m144267g(mo104726a(), c25612bn.mo104726a()) && C35645f0.m144267g(this.f97851a, c25612bn.f97851a) && C35645f0.m144267g(this.f97852b, c25612bn.f97852b);
    }

    @NotNull
    public String toString() {
        return "library leak: " + mo104726a();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        AbstractC25622bx abstractC25622bxMo104726a = mo104726a();
        int iHashCode3 = 0;
        if (abstractC25622bxMo104726a != null) {
            iHashCode = abstractC25622bxMo104726a.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = iHashCode * 31;
        String str = this.f97851a;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i12 = (i11 + iHashCode2) * 31;
        InterfaceC39210l<InterfaceC25592au, Boolean> interfaceC39210l = this.f97852b;
        if (interfaceC39210l != null) {
            iHashCode3 = interfaceC39210l.hashCode();
        }
        return i12 + iHashCode3;
    }
}
