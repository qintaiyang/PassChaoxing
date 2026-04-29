package o10;

import androidx.window.embedding.C2556a;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38056i implements InterfaceC38067t {

    /* renamed from: a */
    public final boolean f140559a;

    /* renamed from: b */
    public final boolean f140560b;

    /* renamed from: c */
    public final boolean f140561c;

    /* renamed from: d */
    public final boolean f140562d;

    /* renamed from: e */
    public final boolean f140563e;

    /* renamed from: f */
    public final boolean f140564f;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38056i)) {
            return false;
        }
        C38056i c38056i = (C38056i) obj;
        return this.f140559a == c38056i.f140559a && this.f140560b == c38056i.f140560b;
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "createWebRtcTransport";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        if (this.f140560b) {
            return C36707z.m150560v("{\"producing\":" + this.f140561c + ",\"consuming\":" + this.f140562d + ",\"produce\":" + this.f140563e + ",\"forceTcp\":" + this.f140559a + C37850f.f139769d);
        }
        return C36707z.m150560v("{\"producing\":" + this.f140561c + ",\"consuming\":" + this.f140562d + ",\"consume\":" + this.f140564f + ",\"forceTcp\":" + this.f140559a + C37850f.f139769d);
    }

    public int hashCode() {
        return (C2556a.m2314a(this.f140559a) * 31) + C2556a.m2314a(this.f140560b);
    }

    public String toString() {
        return "CreateWebRtcTransport(forceTcp=" + this.f140559a + ", isProducing=" + this.f140560b + ")";
    }

    public C38056i(boolean z11, boolean z12) {
        this.f140559a = z11;
        this.f140560b = z12;
        this.f140561c = z12;
        boolean z13 = !z12;
        this.f140562d = z13;
        this.f140563e = z12;
        this.f140564f = z13;
    }
}
