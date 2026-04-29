package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25609bk implements Serializable {

    /* renamed from: c */
    @NotNull
    public static final a f97835c = new a(0);
    private static final long serialVersionUID = 1;

    /* renamed from: a */
    @NotNull
    public final C25607bi f97836a;

    /* renamed from: b */
    @NotNull
    final b f97837b;

    /* renamed from: d */
    @NotNull
    private final String f97838d;

    /* renamed from: e */
    @NotNull
    private final String f97839e;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk$b */
    public enum b {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL,
        ARRAY_ENTRY
    }

    public C25609bk(@NotNull C25607bi originObject, @NotNull b referenceType, @NotNull String owningClassName, @NotNull String referenceName) {
        C35645f0.m144276p(originObject, "originObject");
        C35645f0.m144276p(referenceType, "referenceType");
        C35645f0.m144276p(owningClassName, "owningClassName");
        C35645f0.m144276p(referenceName, "referenceName");
        this.f97836a = originObject;
        this.f97837b = referenceType;
        this.f97838d = owningClassName;
        this.f97839e = referenceName;
    }

    @NotNull
    /* renamed from: a */
    public final String m104744a() {
        return C25645ct.m104863a(this.f97838d, '.');
    }

    @NotNull
    /* renamed from: b */
    public final String m104745b() {
        int i11 = C25610bl.f97845a[this.f97837b.ordinal()];
        if (i11 == 1) {
            return '[' + this.f97839e + ']';
        }
        if (i11 == 2 || i11 == 3) {
            return this.f97839e;
        }
        if (i11 == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: c */
    public final String m104746c() {
        int i11 = C25610bl.f97846b[this.f97837b.ordinal()];
        if (i11 == 1) {
            return "[x]";
        }
        if (i11 == 2 || i11 == 3) {
            return this.f97839e;
        }
        if (i11 == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25609bk)) {
            return false;
        }
        C25609bk c25609bk = (C25609bk) obj;
        return C35645f0.m144267g(this.f97836a, c25609bk.f97836a) && C35645f0.m144267g(this.f97837b, c25609bk.f97837b) && C35645f0.m144267g(this.f97838d, c25609bk.f97838d) && C35645f0.m144267g(this.f97839e, c25609bk.f97839e);
    }

    public int hashCode() {
        C25607bi c25607bi = this.f97836a;
        int iHashCode = (c25607bi != null ? c25607bi.hashCode() : 0) * 31;
        b bVar = this.f97837b;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f97838d;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f97839e;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeakTraceReference(originObject=" + this.f97836a + ", referenceType=" + this.f97837b + ", owningClassName=" + this.f97838d + ", referenceName=" + this.f97839e + ")";
    }
}
