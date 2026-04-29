package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25607bi implements Serializable {

    /* renamed from: h */
    @NotNull
    public static final a f97817h = new a(0);
    private static final long serialVersionUID = -3616216391305196341L;

    /* renamed from: a */
    public final long f97818a;

    /* renamed from: b */
    @NotNull
    public final String f97819b;

    /* renamed from: c */
    @NotNull
    public final Set<String> f97820c;

    /* renamed from: d */
    @NotNull
    final b f97821d;

    /* renamed from: e */
    @NotNull
    public String f97822e;

    /* renamed from: f */
    @Nullable
    public final Integer f97823f;

    /* renamed from: g */
    @Nullable
    public final Integer f97824g;

    /* renamed from: i */
    @NotNull
    private final c f97825i;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        /* renamed from: a */
        public final String m104743a(long j11) {
            if (j11 < 1000) {
                return j11 + " B";
            }
            double d11 = j11;
            double d12 = 1000;
            int iLog = (int) (Math.log(d11) / Math.log(d12));
            char cCharAt = "kMGTPE".charAt(iLog - 1);
            C35677v0 c35677v0 = C35677v0.f133720a;
            String str = String.format("%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(d11 / Math.pow(d12, iLog)), Character.valueOf(cCharAt)}, 2));
            C35645f0.m144275o(str, "java.lang.String.format(format, *args)");
            return str;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$b */
    public enum b {
        NOT_LEAKING,
        LEAKING,
        UNKNOWN
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$c */
    public enum c {
        CLASS,
        ARRAY,
        INSTANCE
    }

    /* renamed from: a */
    public final void m104741a(@NotNull String str) {
        C35645f0.m144276p(str, "<set-?>");
        this.f97822e = str;
    }

    @NotNull
    public String toString() {
        return m104738a(this, "", "\u200b  ", true, null, 8);
    }

    public C25607bi(long j11, @NotNull c type, @NotNull String className, @NotNull Set<String> labels, @NotNull b leakingStatus, @NotNull String leakingStatusReason, @Nullable Integer num, @Nullable Integer num2) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(className, "className");
        C35645f0.m144276p(labels, "labels");
        C35645f0.m144276p(leakingStatus, "leakingStatus");
        C35645f0.m144276p(leakingStatusReason, "leakingStatusReason");
        this.f97818a = j11;
        this.f97825i = type;
        this.f97819b = className;
        this.f97820c = labels;
        this.f97821d = leakingStatus;
        this.f97822e = leakingStatusReason;
        this.f97823f = num;
        this.f97824g = num2;
    }

    @NotNull
    /* renamed from: a */
    public final String m104739a() {
        return C25645ct.m104863a(this.f97819b, '.');
    }

    @NotNull
    /* renamed from: b */
    public final String m104742b() {
        String strName = this.f97825i.name();
        Locale locale = Locale.US;
        C35645f0.m144275o(locale, "Locale.US");
        if (strName == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strName.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25607bi)) {
            return false;
        }
        C25607bi c25607bi = (C25607bi) obj;
        return this.f97818a == c25607bi.f97818a && C35645f0.m144267g(this.f97825i, c25607bi.f97825i) && C35645f0.m144267g(this.f97819b, c25607bi.f97819b) && C35645f0.m144267g(this.f97820c, c25607bi.f97820c) && C35645f0.m144267g(this.f97821d, c25607bi.f97821d) && C35645f0.m144267g(this.f97822e, c25607bi.f97822e) && C35645f0.m144267g(this.f97823f, c25607bi.f97823f) && C35645f0.m144267g(this.f97824g, c25607bi.f97824g);
    }

    public int hashCode() {
        int iM1535a = C0990a.m1535a(this.f97818a) * 31;
        c cVar = this.f97825i;
        int iHashCode = (iM1535a + (cVar != null ? cVar.hashCode() : 0)) * 31;
        String str = this.f97819b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Set<String> set = this.f97820c;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        b bVar = this.f97821d;
        int iHashCode4 = (iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str2 = this.f97822e;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f97823f;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f97824g;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    /* renamed from: a */
    public static /* synthetic */ String m104738a(C25607bi c25607bi, String str, String str2, boolean z11, String str3, int i11) {
        if ((i11 & 8) != 0) {
            str3 = c25607bi.m104742b();
        }
        return c25607bi.m104740a(str, str2, z11, str3);
    }

    @NotNull
    /* renamed from: a */
    public final String m104740a(@NotNull String firstLinePrefix, @NotNull String additionalLinesPrefix, boolean z11, @NotNull String typeName) {
        String str;
        C35645f0.m144276p(firstLinePrefix, "firstLinePrefix");
        C35645f0.m144276p(additionalLinesPrefix, "additionalLinesPrefix");
        C35645f0.m144276p(typeName, "typeName");
        int i11 = C25608bj.f97834a[this.f97821d.ordinal()];
        if (i11 == 1) {
            str = "UNKNOWN";
        } else if (i11 == 2) {
            str = "NO (" + this.f97822e + ')';
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "YES (" + this.f97822e + ')';
        }
        String str2 = "" + firstLinePrefix + this.f97819b + C34207e.f129636e + typeName;
        if (z11) {
            str2 = str2 + '\n' + additionalLinesPrefix + "Leaking: " + str;
        }
        if (this.f97823f != null) {
            str2 = str2 + '\n' + additionalLinesPrefix + "Retaining " + f97817h.m104743a(r6.intValue()) + " in " + this.f97824g + " objects";
        }
        Iterator<String> it = this.f97820c.iterator();
        while (it.hasNext()) {
            str2 = str2 + '\n' + additionalLinesPrefix + it.next();
        }
        return str2;
    }
}
