package o10;

import androidx.window.embedding.C2556a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36707z;
import n10.AbstractC37844a;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38066s {

    /* renamed from: a */
    public final int f140581a;

    /* renamed from: b */
    public final int f140582b;

    /* renamed from: c */
    public final String f140583c;

    /* renamed from: d */
    public final boolean f140584d;

    /* renamed from: e */
    public final Object f140585e;

    /* renamed from: f */
    public final boolean f140586f;

    public C38066s(int i11, int i12, String str, boolean z11, Object obj, boolean z12) {
        this.f140581a = i11;
        this.f140582b = i12;
        this.f140583c = str;
        this.f140584d = z11;
        this.f140585e = obj;
        this.f140586f = z12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38066s)) {
            return false;
        }
        C38066s c38066s = (C38066s) obj;
        return this.f140581a == c38066s.f140581a && this.f140582b == c38066s.f140582b && C35645f0.m144267g(this.f140583c, c38066s.f140583c) && this.f140584d == c38066s.f140584d && C35645f0.m144267g(this.f140585e, c38066s.f140585e) && this.f140586f == c38066s.f140586f;
    }

    /* renamed from: a */
    public final String m156747a() {
        int i11 = this.f140582b;
        if (i11 != AbstractC37844a.f139739a) {
            return C36707z.m150560v("{\"id\":" + this.f140581a + ",\"response\":" + this.f140586f + ",\"errorCode\":" + i11 + ",\"errorReason\":\"" + this.f140583c + "\"}");
        }
        return C36707z.m150560v("{\"id\":" + this.f140581a + ",\"response\":" + this.f140586f + ",\"ok\":" + this.f140584d + ",\"data\":" + this.f140585e + C37850f.f139769d);
    }

    public int hashCode() {
        int i11 = ((this.f140581a * 31) + this.f140582b) * 31;
        String str = this.f140583c;
        int iHashCode = (((i11 + (str == null ? 0 : str.hashCode())) * 31) + C2556a.m2314a(this.f140584d)) * 31;
        Object obj = this.f140585e;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + C2556a.m2314a(this.f140586f);
    }

    public String toString() {
        return "RkResponse(id=" + this.f140581a + ", errorCode=" + this.f140582b + ", errorReason=" + this.f140583c + ", ok=" + this.f140584d + ", data=" + this.f140585e + ", response=" + this.f140586f + ")";
    }

    public /* synthetic */ C38066s(int i11, int i12, String str, boolean z11, Object obj, boolean z12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, (i13 & 4) != 0 ? null : str, (i13 & 8) != 0 ? true : z11, (i13 & 16) != 0 ? C38057j.f140565a : obj, (i13 & 32) != 0 ? true : z12);
    }
}
