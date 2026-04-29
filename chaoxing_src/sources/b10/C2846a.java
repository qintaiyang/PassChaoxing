package b10;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2846a {

    /* renamed from: a */
    public final String f2816a;

    /* renamed from: b */
    public final Boolean f2817b;

    /* renamed from: c */
    public final String f2818c;

    /* renamed from: d */
    public final List<String> f2819d;

    public C2846a(String name, Boolean bool, String str, List<String> list) {
        C35645f0.m144276p(name, "name");
        this.f2816a = name;
        this.f2817b = bool;
        this.f2818c = str;
        this.f2819d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2846a)) {
            return false;
        }
        C2846a c2846a = (C2846a) obj;
        return C35645f0.m144267g(this.f2816a, c2846a.f2816a) && C35645f0.m144267g(this.f2817b, c2846a.f2817b) && C35645f0.m144267g(this.f2818c, c2846a.f2818c) && C35645f0.m144267g(this.f2819d, c2846a.f2819d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ C2846a m3095f(C2846a c2846a, String str, Boolean bool, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c2846a.f2816a;
        }
        if ((i11 & 2) != 0) {
            bool = c2846a.f2817b;
        }
        if ((i11 & 4) != 0) {
            str2 = c2846a.f2818c;
        }
        if ((i11 & 8) != 0) {
            list = c2846a.f2819d;
        }
        return c2846a.m3100e(str, bool, str2, list);
    }

    /* renamed from: a */
    public final String m3096a() {
        return this.f2816a;
    }

    /* renamed from: b */
    public final Boolean m3097b() {
        return this.f2817b;
    }

    /* renamed from: c */
    public final String m3098c() {
        return this.f2818c;
    }

    /* renamed from: d */
    public final List<String> m3099d() {
        return this.f2819d;
    }

    /* renamed from: e */
    public final C2846a m3100e(String name, Boolean bool, String str, List<String> list) {
        C35645f0.m144276p(name, "name");
        return new C2846a(name, bool, str, list);
    }

    /* renamed from: g */
    public final Boolean m3101g() {
        return this.f2817b;
    }

    /* renamed from: h */
    public final List<String> m3102h() {
        return this.f2819d;
    }

    public int hashCode() {
        int iHashCode = this.f2816a.hashCode() * 31;
        Boolean bool = this.f2817b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f2818c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.f2819d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i */
    public final String m3103i() {
        return this.f2818c;
    }

    /* renamed from: j */
    public final String m3104j() {
        return this.f2816a;
    }

    public String toString() {
        return "Config(name=" + this.f2816a + ", enable=" + this.f2817b + ", mode=" + this.f2818c + ", list=" + this.f2819d + ")";
    }

    public /* synthetic */ C2846a(String str, Boolean bool, String str2, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : list);
    }
}
