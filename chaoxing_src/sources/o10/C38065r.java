package o10;

import androidx.window.embedding.C2556a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36707z;
import p774n2.C37850f;
import r10.AbstractC39379a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38065r {

    /* renamed from: a */
    public final InterfaceC38067t f140578a;

    /* renamed from: b */
    public final int f140579b;

    /* renamed from: c */
    public final boolean f140580c;

    public C38065r(InterfaceC38067t type, int i11, boolean z11) {
        C35645f0.m144276p(type, "type");
        this.f140578a = type;
        this.f140579b = i11;
        this.f140580c = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38065r)) {
            return false;
        }
        C38065r c38065r = (C38065r) obj;
        return C35645f0.m144267g(this.f140578a, c38065r.f140578a) && this.f140579b == c38065r.f140579b && this.f140580c == c38065r.f140580c;
    }

    /* renamed from: a */
    public final int m156744a() {
        return this.f140579b;
    }

    /* renamed from: b */
    public final InterfaceC38067t m156745b() {
        return this.f140578a;
    }

    /* renamed from: c */
    public final String m156746c() {
        if (this.f140578a.mo156741b().length() == 0) {
            return C36707z.m150560v("{\"method\":\"" + this.f140578a.mo156740a() + "\",\"id\":" + this.f140579b + ",\"request\":" + this.f140580c + C37850f.f139769d);
        }
        return C36707z.m150560v("{\"method\":\"" + this.f140578a.mo156740a() + "\",\"id\":" + this.f140579b + ",\"request\":" + this.f140580c + ",\"data\":" + this.f140578a.mo156741b() + C37850f.f139769d);
    }

    public int hashCode() {
        return (((this.f140578a.hashCode() * 31) + this.f140579b) * 31) + C2556a.m2314a(this.f140580c);
    }

    public String toString() {
        return "RkRequest(type=" + this.f140578a + ", id=" + this.f140579b + ", request=" + this.f140580c + ")";
    }

    public /* synthetic */ C38065r(InterfaceC38067t interfaceC38067t, int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC38067t, (i12 & 2) != 0 ? AbstractC39379a.m160165a() : i11, (i12 & 4) != 0 ? true : z11);
    }
}
