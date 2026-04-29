package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetRoomResponse {

    /* renamed from: a */
    public final String f113539a;

    /* renamed from: b */
    public final RoomServer f113540b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRoomResponse)) {
            return false;
        }
        GetRoomResponse getRoomResponse = (GetRoomResponse) obj;
        return C35645f0.m144267g(this.f113539a, getRoomResponse.f113539a) && C35645f0.m144267g(this.f113540b, getRoomResponse.f113540b);
    }

    public GetRoomResponse(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "roomServer") RoomServer roomServer) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(roomServer, "roomServer");
        this.f113539a = meetingId;
        this.f113540b = roomServer;
    }

    /* renamed from: a */
    public final String m121176a() {
        return this.f113539a;
    }

    /* renamed from: b */
    public final RoomServer m121177b() {
        return this.f113540b;
    }

    public final GetRoomResponse copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "roomServer") RoomServer roomServer) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(roomServer, "roomServer");
        return new GetRoomResponse(meetingId, roomServer);
    }

    public int hashCode() {
        return (this.f113539a.hashCode() * 31) + this.f113540b.hashCode();
    }

    public String toString() {
        return "GetRoomResponse(meetingId=" + this.f113539a + ", roomServer=" + this.f113540b + ")";
    }
}
