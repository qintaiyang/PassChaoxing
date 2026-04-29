package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25611bm extends AbstractC25604bf {

    /* renamed from: a */
    @NotNull
    public static final a f97847a = new a(0);
    private static final long serialVersionUID = 3943636164568681903L;

    /* renamed from: c */
    @NotNull
    private final List<C25605bg> f97848c;

    /* renamed from: d */
    @NotNull
    private final AbstractC25622bx f97849d;

    /* renamed from: e */
    @NotNull
    private final String f97850e;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bm$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25611bm(@NotNull List<C25605bg> leakTraces, @NotNull AbstractC25622bx pattern, @NotNull String description) {
        super((byte) 0);
        C35645f0.m144276p(leakTraces, "leakTraces");
        C35645f0.m144276p(pattern, "pattern");
        C35645f0.m144276p(description, "description");
        this.f97848c = leakTraces;
        this.f97849d = pattern;
        this.f97850e = description;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    /* renamed from: a */
    public String mo104549a() {
        return C25645ct.m104862a(this.f97849d.toString());
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    /* renamed from: c */
    public List<C25605bg> mo104551c() {
        return this.f97848c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25611bm)) {
            return false;
        }
        C25611bm c25611bm = (C25611bm) obj;
        return C35645f0.m144267g(mo104551c(), c25611bm.mo104551c()) && C35645f0.m144267g(this.f97849d, c25611bm.f97849d) && C35645f0.m144267g(this.f97850e, c25611bm.f97850e);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    public String toString() {
        return "Leak pattern: " + this.f97849d + "\nDescription: " + this.f97850e + '\n' + super.toString() + '\n';
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        List<C25605bg> listMo104551c = mo104551c();
        int iHashCode3 = 0;
        if (listMo104551c != null) {
            iHashCode = listMo104551c.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = iHashCode * 31;
        AbstractC25622bx abstractC25622bx = this.f97849d;
        if (abstractC25622bx != null) {
            iHashCode2 = abstractC25622bx.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i12 = (i11 + iHashCode2) * 31;
        String str = this.f97850e;
        if (str != null) {
            iHashCode3 = str.hashCode();
        }
        return i12 + iHashCode3;
    }
}
