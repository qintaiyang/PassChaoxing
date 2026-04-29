package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetRoomRequest {

    /* renamed from: a */
    public final String f113533a;

    /* renamed from: b */
    public final String f113534b;

    /* renamed from: c */
    public final String f113535c;

    /* renamed from: d */
    public final String f113536d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRoomRequest)) {
            return false;
        }
        GetRoomRequest getRoomRequest = (GetRoomRequest) obj;
        return C35645f0.m144267g(this.f113533a, getRoomRequest.f113533a) && C35645f0.m144267g(this.f113534b, getRoomRequest.f113534b) && C35645f0.m144267g(this.f113535c, getRoomRequest.f113535c) && C35645f0.m144267g(this.f113536d, getRoomRequest.f113536d);
    }

    public GetRoomRequest(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "rcFlag") String rcFlag, @InterfaceC30153g(name = "room") String room, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(rcFlag, "rcFlag");
        C35645f0.m144276p(room, "room");
        C35645f0.m144276p(ss2, "ss");
        this.f113533a = meetingId;
        this.f113534b = rcFlag;
        this.f113535c = room;
        this.f113536d = ss2;
    }

    /* renamed from: a */
    public final String m121170a() {
        return this.f113533a;
    }

    /* renamed from: b */
    public final String m121171b() {
        return this.f113534b;
    }

    /* renamed from: c */
    public final String m121172c() {
        return this.f113535c;
    }

    public final GetRoomRequest copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "rcFlag") String rcFlag, @InterfaceC30153g(name = "room") String room, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(rcFlag, "rcFlag");
        C35645f0.m144276p(room, "room");
        C35645f0.m144276p(ss2, "ss");
        return new GetRoomRequest(meetingId, rcFlag, room, ss2);
    }

    /* renamed from: d */
    public final String m121173d() {
        return this.f113536d;
    }

    public int hashCode() {
        return (((((this.f113533a.hashCode() * 31) + this.f113534b.hashCode()) * 31) + this.f113535c.hashCode()) * 31) + this.f113536d.hashCode();
    }

    public String toString() {
        return "GetRoomRequest(meetingId=" + this.f113533a + ", rcFlag=" + this.f113534b + ", room=" + this.f113535c + ", ss=" + this.f113536d + ")";
    }
}
