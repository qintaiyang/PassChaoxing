package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class KickOut {

    /* renamed from: a */
    public final String f113551a;

    /* renamed from: b */
    public final String f113552b;

    /* renamed from: c */
    public final String f113553c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KickOut)) {
            return false;
        }
        KickOut kickOut = (KickOut) obj;
        return C35645f0.m144267g(this.f113551a, kickOut.f113551a) && C35645f0.m144267g(this.f113552b, kickOut.f113552b) && C35645f0.m144267g(this.f113553c, kickOut.f113553c);
    }

    public KickOut(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String dst) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(dst, "dst");
        this.f113551a = meetingId;
        this.f113552b = ss2;
        this.f113553c = dst;
    }

    /* renamed from: a */
    public final String m121187a() {
        return this.f113553c;
    }

    /* renamed from: b */
    public final String m121188b() {
        return this.f113551a;
    }

    /* renamed from: c */
    public final String m121189c() {
        return this.f113552b;
    }

    public final KickOut copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String dst) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(dst, "dst");
        return new KickOut(meetingId, ss2, dst);
    }

    public int hashCode() {
        return (((this.f113551a.hashCode() * 31) + this.f113552b.hashCode()) * 31) + this.f113553c.hashCode();
    }

    public String toString() {
        return "KickOut(meetingId=" + this.f113551a + ", ss=" + this.f113552b + ", dst=" + this.f113553c + ")";
    }
}
