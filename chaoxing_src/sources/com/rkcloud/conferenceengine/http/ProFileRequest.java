package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;
import p921rh.C39569b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProFileRequest {

    /* renamed from: a */
    public final String f113572a;

    /* renamed from: b */
    public final Info f113573b;

    /* renamed from: c */
    public final String f113574c;

    /* renamed from: d */
    public final String f113575d;

    /* renamed from: e */
    public final String f113576e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProFileRequest)) {
            return false;
        }
        ProFileRequest proFileRequest = (ProFileRequest) obj;
        return C35645f0.m144267g(this.f113572a, proFileRequest.f113572a) && C35645f0.m144267g(this.f113573b, proFileRequest.f113573b) && C35645f0.m144267g(this.f113574c, proFileRequest.f113574c) && C35645f0.m144267g(this.f113575d, proFileRequest.f113575d) && C35645f0.m144267g(this.f113576e, proFileRequest.f113576e);
    }

    public ProFileRequest(@InterfaceC30153g(name = "clientKey") String clientKey, @InterfaceC30153g(name = C39569b.a.f143600m) Info info, @InterfaceC30153g(name = "passWord") String passWord, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = C41199a.f149530c) String userName) {
        C35645f0.m144276p(clientKey, "clientKey");
        C35645f0.m144276p(info, "info");
        C35645f0.m144276p(passWord, "passWord");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        this.f113572a = clientKey;
        this.f113573b = info;
        this.f113574c = passWord;
        this.f113575d = userId;
        this.f113576e = userName;
    }

    /* renamed from: a */
    public final String m121207a() {
        return this.f113572a;
    }

    /* renamed from: b */
    public final Info m121208b() {
        return this.f113573b;
    }

    /* renamed from: c */
    public final String m121209c() {
        return this.f113574c;
    }

    public final ProFileRequest copy(@InterfaceC30153g(name = "clientKey") String clientKey, @InterfaceC30153g(name = C39569b.a.f143600m) Info info, @InterfaceC30153g(name = "passWord") String passWord, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = C41199a.f149530c) String userName) {
        C35645f0.m144276p(clientKey, "clientKey");
        C35645f0.m144276p(info, "info");
        C35645f0.m144276p(passWord, "passWord");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        return new ProFileRequest(clientKey, info, passWord, userId, userName);
    }

    /* renamed from: d */
    public final String m121210d() {
        return this.f113575d;
    }

    /* renamed from: e */
    public final String m121211e() {
        return this.f113576e;
    }

    public int hashCode() {
        return (((((((this.f113572a.hashCode() * 31) + this.f113573b.hashCode()) * 31) + this.f113574c.hashCode()) * 31) + this.f113575d.hashCode()) * 31) + this.f113576e.hashCode();
    }

    public String toString() {
        return "ProFileRequest(clientKey=" + this.f113572a + ", info=" + this.f113573b + ", passWord=" + this.f113574c + ", userId=" + this.f113575d + ", userName=" + this.f113576e + ")";
    }
}
