package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RoomServer {

    /* renamed from: a */
    public final String f113604a;

    /* renamed from: b */
    public final String f113605b;

    /* renamed from: c */
    public final String f113606c;

    /* renamed from: d */
    public final String f113607d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomServer)) {
            return false;
        }
        RoomServer roomServer = (RoomServer) obj;
        return C35645f0.m144267g(this.f113604a, roomServer.f113604a) && C35645f0.m144267g(this.f113605b, roomServer.f113605b) && C35645f0.m144267g(this.f113606c, roomServer.f113606c) && C35645f0.m144267g(this.f113607d, roomServer.f113607d);
    }

    public RoomServer(@InterfaceC30153g(name = "host") String host, @InterfaceC30153g(name = "lps") String lps, @InterfaceC30153g(name = "wsPort") String wsPort, @InterfaceC30153g(name = "wssPort") String wssPort) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(lps, "lps");
        C35645f0.m144276p(wsPort, "wsPort");
        C35645f0.m144276p(wssPort, "wssPort");
        this.f113604a = host;
        this.f113605b = lps;
        this.f113606c = wsPort;
        this.f113607d = wssPort;
    }

    /* renamed from: a */
    public final String m121231a() {
        return this.f113604a;
    }

    /* renamed from: b */
    public final String m121232b() {
        return this.f113605b;
    }

    /* renamed from: c */
    public final String m121233c() {
        return this.f113606c;
    }

    public final RoomServer copy(@InterfaceC30153g(name = "host") String host, @InterfaceC30153g(name = "lps") String lps, @InterfaceC30153g(name = "wsPort") String wsPort, @InterfaceC30153g(name = "wssPort") String wssPort) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(lps, "lps");
        C35645f0.m144276p(wsPort, "wsPort");
        C35645f0.m144276p(wssPort, "wssPort");
        return new RoomServer(host, lps, wsPort, wssPort);
    }

    /* renamed from: d */
    public final String m121234d() {
        return this.f113607d;
    }

    public int hashCode() {
        return (((((this.f113604a.hashCode() * 31) + this.f113605b.hashCode()) * 31) + this.f113606c.hashCode()) * 31) + this.f113607d.hashCode();
    }

    public String toString() {
        return "RoomServer(host=" + this.f113604a + ", lps=" + this.f113605b + ", wsPort=" + this.f113606c + ", wssPort=" + this.f113607d + ")";
    }
}
