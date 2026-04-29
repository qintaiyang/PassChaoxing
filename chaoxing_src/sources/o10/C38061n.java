package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38061n implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140571a;

    /* renamed from: b */
    public final String f140572b;

    /* renamed from: c */
    public final Object f140573c;

    /* renamed from: d */
    public final Object f140574d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38061n)) {
            return false;
        }
        C38061n c38061n = (C38061n) obj;
        return C35645f0.m144267g(this.f140571a, c38061n.f140571a) && C35645f0.m144267g(this.f140572b, c38061n.f140572b) && C35645f0.m144267g(this.f140573c, c38061n.f140573c) && C35645f0.m144267g(this.f140574d, c38061n.f140574d);
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "produce";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"transportId\":\"" + this.f140571a + "\",\"kind\":\"" + this.f140572b + "\",\"rtpParameters\":" + this.f140573c + ",\"appData\":" + this.f140574d + C37850f.f139769d);
    }

    public int hashCode() {
        return (((((this.f140571a.hashCode() * 31) + this.f140572b.hashCode()) * 31) + this.f140573c.hashCode()) * 31) + this.f140574d.hashCode();
    }

    public String toString() {
        return "Produce(transportId=" + this.f140571a + ", kind=" + this.f140572b + ", rtpParameters=" + this.f140573c + ", appData=" + this.f140574d + ")";
    }

    public C38061n(String transportId, String kind, Object rtpParameters, Object appData) {
        C35645f0.m144276p(transportId, "transportId");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(rtpParameters, "rtpParameters");
        C35645f0.m144276p(appData, "appData");
        this.f140571a = transportId;
        this.f140572b = kind;
        this.f140573c = rtpParameters;
        this.f140574d = appData;
    }
}
