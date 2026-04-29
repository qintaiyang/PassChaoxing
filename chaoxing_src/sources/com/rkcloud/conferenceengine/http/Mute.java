package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Mute {

    /* renamed from: a */
    public final String f113566a;

    /* renamed from: b */
    public final String f113567b;

    /* renamed from: c */
    public final String f113568c;

    /* renamed from: d */
    public final String f113569d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mute)) {
            return false;
        }
        Mute mute = (Mute) obj;
        return C35645f0.m144267g(this.f113566a, mute.f113566a) && C35645f0.m144267g(this.f113567b, mute.f113567b) && C35645f0.m144267g(this.f113568c, mute.f113568c) && C35645f0.m144267g(this.f113569d, mute.f113569d);
    }

    public Mute(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String dst, @InterfaceC30153g(name = "muted") String muted) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(dst, "dst");
        C35645f0.m144276p(muted, "muted");
        this.f113566a = meetingId;
        this.f113567b = ss2;
        this.f113568c = dst;
        this.f113569d = muted;
    }

    /* renamed from: a */
    public final String m121201a() {
        return this.f113568c;
    }

    /* renamed from: b */
    public final String m121202b() {
        return this.f113566a;
    }

    /* renamed from: c */
    public final String m121203c() {
        return this.f113569d;
    }

    public final Mute copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String dst, @InterfaceC30153g(name = "muted") String muted) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(dst, "dst");
        C35645f0.m144276p(muted, "muted");
        return new Mute(meetingId, ss2, dst, muted);
    }

    /* renamed from: d */
    public final String m121204d() {
        return this.f113567b;
    }

    public int hashCode() {
        return (((((this.f113566a.hashCode() * 31) + this.f113567b.hashCode()) * 31) + this.f113568c.hashCode()) * 31) + this.f113569d.hashCode();
    }

    public String toString() {
        return "Mute(meetingId=" + this.f113566a + ", ss=" + this.f113567b + ", dst=" + this.f113568c + ", muted=" + this.f113569d + ")";
    }
}
