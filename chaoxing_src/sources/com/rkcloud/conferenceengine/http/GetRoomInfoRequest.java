package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetRoomInfoRequest {

    /* renamed from: a */
    public final String f113520a;

    /* renamed from: b */
    public final String f113521b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRoomInfoRequest)) {
            return false;
        }
        GetRoomInfoRequest getRoomInfoRequest = (GetRoomInfoRequest) obj;
        return C35645f0.m144267g(this.f113520a, getRoomInfoRequest.f113520a) && C35645f0.m144267g(this.f113521b, getRoomInfoRequest.f113521b);
    }

    public GetRoomInfoRequest(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        this.f113520a = meetingId;
        this.f113521b = ss2;
    }

    /* renamed from: a */
    public final String m121159a() {
        return this.f113520a;
    }

    /* renamed from: b */
    public final String m121160b() {
        return this.f113521b;
    }

    public final GetRoomInfoRequest copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        return new GetRoomInfoRequest(meetingId, ss2);
    }

    public int hashCode() {
        return (this.f113520a.hashCode() * 31) + this.f113521b.hashCode();
    }

    public String toString() {
        return "GetRoomInfoRequest(meetingId=" + this.f113520a + ", ss=" + this.f113521b + ")";
    }
}
