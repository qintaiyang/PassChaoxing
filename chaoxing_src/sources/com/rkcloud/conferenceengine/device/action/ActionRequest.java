package com.rkcloud.conferenceengine.device.action;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ActionRequest {

    /* renamed from: a */
    public final List f113487a;

    /* renamed from: b */
    public final String f113488b;

    /* renamed from: c */
    public final String f113489c;

    /* renamed from: d */
    public final String f113490d;

    /* renamed from: e */
    public final String f113491e;

    public ActionRequest(@InterfaceC30153g(name = "data") List<? extends Object> data, @InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "roomId") String roomId, @InterfaceC30153g(name = "uid") String uid, @InterfaceC30153g(name = "type") String type) {
        C35645f0.m144276p(data, "data");
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(uid, "uid");
        C35645f0.m144276p(type, "type");
        this.f113487a = data;
        this.f113488b = meetingId;
        this.f113489c = roomId;
        this.f113490d = uid;
        this.f113491e = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionRequest)) {
            return false;
        }
        ActionRequest actionRequest = (ActionRequest) obj;
        return C35645f0.m144267g(this.f113487a, actionRequest.f113487a) && C35645f0.m144267g(this.f113488b, actionRequest.f113488b) && C35645f0.m144267g(this.f113489c, actionRequest.f113489c) && C35645f0.m144267g(this.f113490d, actionRequest.f113490d) && C35645f0.m144267g(this.f113491e, actionRequest.f113491e);
    }

    /* renamed from: a */
    public final List m121133a() {
        return this.f113487a;
    }

    /* renamed from: b */
    public final String m121134b() {
        return this.f113488b;
    }

    /* renamed from: c */
    public final String m121135c() {
        return this.f113489c;
    }

    public final ActionRequest copy(@InterfaceC30153g(name = "data") List<? extends Object> data, @InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "roomId") String roomId, @InterfaceC30153g(name = "uid") String uid, @InterfaceC30153g(name = "type") String type) {
        C35645f0.m144276p(data, "data");
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(uid, "uid");
        C35645f0.m144276p(type, "type");
        return new ActionRequest(data, meetingId, roomId, uid, type);
    }

    /* renamed from: d */
    public final String m121136d() {
        return this.f113491e;
    }

    /* renamed from: e */
    public final String m121137e() {
        return this.f113490d;
    }

    public int hashCode() {
        return (((((((this.f113487a.hashCode() * 31) + this.f113488b.hashCode()) * 31) + this.f113489c.hashCode()) * 31) + this.f113490d.hashCode()) * 31) + this.f113491e.hashCode();
    }

    public String toString() {
        return "ActionRequest(data=" + this.f113487a + ", meetingId=" + this.f113488b + ", roomId=" + this.f113489c + ", uid=" + this.f113490d + ", type=" + this.f113491e + ")";
    }

    public /* synthetic */ ActionRequest(List list, String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, str3, (i11 & 16) != 0 ? "action" : str4);
    }
}
