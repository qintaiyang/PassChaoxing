package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CloseRoom {

    /* renamed from: a */
    public final String f113515a;

    /* renamed from: b */
    public final String f113516b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseRoom)) {
            return false;
        }
        CloseRoom closeRoom = (CloseRoom) obj;
        return C35645f0.m144267g(this.f113515a, closeRoom.f113515a) && C35645f0.m144267g(this.f113516b, closeRoom.f113516b);
    }

    public CloseRoom(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        this.f113515a = meetingId;
        this.f113516b = ss2;
    }

    /* renamed from: a */
    public final String m121153a() {
        return this.f113515a;
    }

    /* renamed from: b */
    public final String m121154b() {
        return this.f113516b;
    }

    public final CloseRoom copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "ss") String ss2) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(ss2, "ss");
        return new CloseRoom(meetingId, ss2);
    }

    public int hashCode() {
        return (this.f113515a.hashCode() * 31) + this.f113516b.hashCode();
    }

    public String toString() {
        return "CloseRoom(meetingId=" + this.f113515a + ", ss=" + this.f113516b + ")";
    }
}
