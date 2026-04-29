package com.rkcloud.conferenceengine.http;

import bf.C2964q;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import java.util.List;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetRoomInfoResponse {

    /* renamed from: a */
    public final int f113524a;

    /* renamed from: b */
    public final String f113525b;

    /* renamed from: c */
    public final List f113526c;

    /* renamed from: d */
    public final int f113527d;

    /* renamed from: e */
    public final int f113528e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRoomInfoResponse)) {
            return false;
        }
        GetRoomInfoResponse getRoomInfoResponse = (GetRoomInfoResponse) obj;
        return this.f113524a == getRoomInfoResponse.f113524a && C35645f0.m144267g(this.f113525b, getRoomInfoResponse.f113525b) && C35645f0.m144267g(this.f113526c, getRoomInfoResponse.f113526c) && this.f113527d == getRoomInfoResponse.f113527d && this.f113528e == getRoomInfoResponse.f113528e;
    }

    public GetRoomInfoResponse(@InterfaceC30153g(name = "audioState") int i11, @InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = C2964q.f3067f) List<Member> members, @InterfaceC30153g(name = "shareState") int i12, @InterfaceC30153g(name = "videoState") int i13) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(members, "members");
        this.f113524a = i11;
        this.f113525b = meetingId;
        this.f113526c = members;
        this.f113527d = i12;
        this.f113528e = i13;
    }

    /* renamed from: a */
    public final int m121163a() {
        return this.f113524a;
    }

    /* renamed from: b */
    public final String m121164b() {
        return this.f113525b;
    }

    /* renamed from: c */
    public final List m121165c() {
        return this.f113526c;
    }

    public final GetRoomInfoResponse copy(@InterfaceC30153g(name = "audioState") int i11, @InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = C2964q.f3067f) List<Member> members, @InterfaceC30153g(name = "shareState") int i12, @InterfaceC30153g(name = "videoState") int i13) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(members, "members");
        return new GetRoomInfoResponse(i11, meetingId, members, i12, i13);
    }

    /* renamed from: d */
    public final int m121166d() {
        return this.f113527d;
    }

    /* renamed from: e */
    public final int m121167e() {
        return this.f113528e;
    }

    public int hashCode() {
        return (((((((this.f113524a * 31) + this.f113525b.hashCode()) * 31) + this.f113526c.hashCode()) * 31) + this.f113527d) * 31) + this.f113528e;
    }

    public String toString() {
        return "GetRoomInfoResponse(audioState=" + this.f113524a + ", meetingId=" + this.f113525b + ", members=" + this.f113526c + ", shareState=" + this.f113527d + ", videoState=" + this.f113528e + ")";
    }
}
