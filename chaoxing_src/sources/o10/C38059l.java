package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38059l implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140567a;

    /* renamed from: b */
    public final String f140568b;

    /* renamed from: c */
    public final String f140569c;

    /* renamed from: d */
    public final String f140570d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38059l)) {
            return false;
        }
        C38059l c38059l = (C38059l) obj;
        return C35645f0.m144267g(this.f140567a, c38059l.f140567a) && C35645f0.m144267g(this.f140568b, c38059l.f140568b) && C35645f0.m144267g(this.f140569c, c38059l.f140569c) && C35645f0.m144267g(this.f140570d, c38059l.f140570d);
    }

    public C38059l(String displayName, String ext, String rtpCapabilities, String device) {
        C35645f0.m144276p(displayName, "displayName");
        C35645f0.m144276p(ext, "ext");
        C35645f0.m144276p(rtpCapabilities, "rtpCapabilities");
        C35645f0.m144276p(device, "device");
        this.f140567a = displayName;
        this.f140568b = ext;
        this.f140569c = rtpCapabilities;
        this.f140570d = device;
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "join";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"device\":\"" + this.f140570d + "\",\"ext\":\"" + this.f140568b + "\",\"displayName\":\"" + this.f140567a + "\",\"rtpCapabilities\":" + this.f140569c + C37850f.f139769d);
    }

    public int hashCode() {
        return (((((this.f140567a.hashCode() * 31) + this.f140568b.hashCode()) * 31) + this.f140569c.hashCode()) * 31) + this.f140570d.hashCode();
    }

    public String toString() {
        return "Join(displayName=" + this.f140567a + ", ext=" + this.f140568b + ", rtpCapabilities=" + this.f140569c + ", device=" + this.f140570d + ")";
    }
}
