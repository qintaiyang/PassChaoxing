package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38053f {

    /* renamed from: a */
    public final String f140551a;

    /* renamed from: b */
    public final String f140552b;

    /* renamed from: c */
    public final int f140553c;

    /* renamed from: d */
    public final int f140554d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38053f)) {
            return false;
        }
        C38053f c38053f = (C38053f) obj;
        return C35645f0.m144267g(this.f140551a, c38053f.f140551a) && C35645f0.m144267g(this.f140552b, c38053f.f140552b) && this.f140553c == c38053f.f140553c && this.f140554d == c38053f.f140554d;
    }

    public C38053f(String peerId, String type, int i11, int i12) {
        C35645f0.m144276p(peerId, "peerId");
        C35645f0.m144276p(type, "type");
        this.f140551a = peerId;
        this.f140552b = type;
        this.f140553c = i11;
        this.f140554d = i12;
    }

    /* renamed from: a */
    public final String m156743a() {
        if (!C35645f0.m144267g(this.f140552b, "video")) {
            return C36707z.m150560v("{\"peerId\":\"" + this.f140551a + "\",\"type\":\"" + this.f140552b + "\"}");
        }
        return C36707z.m150560v("{\"peerId\":\"" + this.f140551a + "\",\"type\":\"" + this.f140552b + "\",\"spatialLayer\":" + this.f140553c + ",\"temporalLayer\":" + this.f140554d + C37850f.f139769d);
    }

    public int hashCode() {
        return (((((this.f140551a.hashCode() * 31) + this.f140552b.hashCode()) * 31) + this.f140553c) * 31) + this.f140554d;
    }

    public String toString() {
        return "ConsumerBean(peerId=" + this.f140551a + ", type=" + this.f140552b + ", spatialLayer=" + this.f140553c + ", temporalLayer=" + this.f140554d + ")";
    }
}
