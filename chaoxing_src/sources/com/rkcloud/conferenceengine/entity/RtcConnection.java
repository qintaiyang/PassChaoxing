package com.rkcloud.conferenceengine.entity;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RtcConnection {
    private final String localUid;
    private final String roomId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtcConnection)) {
            return false;
        }
        RtcConnection rtcConnection = (RtcConnection) obj;
        return C35645f0.m144267g(this.roomId, rtcConnection.roomId) && C35645f0.m144267g(this.localUid, rtcConnection.localUid);
    }

    public RtcConnection(String roomId, String localUid) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(localUid, "localUid");
        this.roomId = roomId;
        this.localUid = localUid;
    }

    public static /* synthetic */ RtcConnection copy$default(RtcConnection rtcConnection, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rtcConnection.roomId;
        }
        if ((i11 & 2) != 0) {
            str2 = rtcConnection.localUid;
        }
        return rtcConnection.copy(str, str2);
    }

    public final String component1() {
        return this.roomId;
    }

    public final String component2() {
        return this.localUid;
    }

    public final RtcConnection copy(String roomId, String localUid) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(localUid, "localUid");
        return new RtcConnection(roomId, localUid);
    }

    public final String getLocalUid() {
        return this.localUid;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public int hashCode() {
        return (this.roomId.hashCode() * 31) + this.localUid.hashCode();
    }

    public String toString() {
        return "RtcConnection(roomId=" + this.roomId + ", localUid=" + this.localUid + ")";
    }
}
