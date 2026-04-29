package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38050c implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140546a;

    /* renamed from: b */
    public final Object f140547b;

    /* renamed from: c */
    public final String f140548c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38050c)) {
            return false;
        }
        C38050c c38050c = (C38050c) obj;
        return C35645f0.m144267g(this.f140546a, c38050c.f140546a) && C35645f0.m144267g(this.f140547b, c38050c.f140547b) && C35645f0.m144267g(this.f140548c, c38050c.f140548c);
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "connectWebRtcTransport";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"transportId\":\"" + this.f140546a + "\",\"dtlsParameters\":" + this.f140547b + ",\"type\":\"" + this.f140548c + "\"}");
    }

    public int hashCode() {
        return (((this.f140546a.hashCode() * 31) + this.f140547b.hashCode()) * 31) + this.f140548c.hashCode();
    }

    public String toString() {
        return "ConnectWebRtcTransport(transportId=" + this.f140546a + ", dtlsParameters=" + this.f140547b + ", type=" + this.f140548c + ")";
    }

    public C38050c(String transportId, Object dtlsParameters, String type) {
        C35645f0.m144276p(transportId, "transportId");
        C35645f0.m144276p(dtlsParameters, "dtlsParameters");
        C35645f0.m144276p(type, "type");
        this.f140546a = transportId;
        this.f140547b = dtlsParameters;
        this.f140548c = type;
    }
}
