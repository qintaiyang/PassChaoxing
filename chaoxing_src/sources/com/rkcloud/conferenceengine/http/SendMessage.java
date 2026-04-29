package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SendMessage {

    /* renamed from: a */
    public final String f113620a;

    /* renamed from: b */
    public final String f113621b;

    /* renamed from: c */
    public final String f113622c;

    /* renamed from: d */
    public final String f113623d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendMessage)) {
            return false;
        }
        SendMessage sendMessage = (SendMessage) obj;
        return C35645f0.m144267g(this.f113620a, sendMessage.f113620a) && C35645f0.m144267g(this.f113621b, sendMessage.f113621b) && C35645f0.m144267g(this.f113622c, sendMessage.f113622c) && C35645f0.m144267g(this.f113623d, sendMessage.f113623d);
    }

    public SendMessage(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "msg") String msg, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String str) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(msg, "msg");
        C35645f0.m144276p(ss2, "ss");
        this.f113620a = meetingId;
        this.f113621b = msg;
        this.f113622c = ss2;
        this.f113623d = str;
    }

    /* renamed from: a */
    public final String m121243a() {
        return this.f113623d;
    }

    /* renamed from: b */
    public final String m121244b() {
        return this.f113620a;
    }

    /* renamed from: c */
    public final String m121245c() {
        return this.f113621b;
    }

    public final SendMessage copy(@InterfaceC30153g(name = "meetingId") String meetingId, @InterfaceC30153g(name = "msg") String msg, @InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "dst") String str) {
        C35645f0.m144276p(meetingId, "meetingId");
        C35645f0.m144276p(msg, "msg");
        C35645f0.m144276p(ss2, "ss");
        return new SendMessage(meetingId, msg, ss2, str);
    }

    /* renamed from: d */
    public final String m121246d() {
        return this.f113622c;
    }

    public int hashCode() {
        int iHashCode = ((((this.f113620a.hashCode() * 31) + this.f113621b.hashCode()) * 31) + this.f113622c.hashCode()) * 31;
        String str = this.f113623d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SendMessage(meetingId=" + this.f113620a + ", msg=" + this.f113621b + ", ss=" + this.f113622c + ", dst=" + this.f113623d + ")";
    }
}
