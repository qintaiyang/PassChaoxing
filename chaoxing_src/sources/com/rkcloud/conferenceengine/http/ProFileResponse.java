package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProFileResponse {

    /* renamed from: a */
    public final String f113580a;

    /* renamed from: b */
    public final String f113581b;

    /* renamed from: c */
    public final String f113582c;

    /* renamed from: d */
    public final List f113583d;

    /* renamed from: e */
    public final List f113584e;

    public ProFileResponse(@InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = "logHost") String logHost, @InterfaceC30153g(name = "logs") List<String> logs, @InterfaceC30153g(name = "sdkConfig") List<SdkConfig> list) {
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(logHost, "logHost");
        C35645f0.m144276p(logs, "logs");
        this.f113580a = ss2;
        this.f113581b = userId;
        this.f113582c = logHost;
        this.f113583d = logs;
        this.f113584e = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProFileResponse)) {
            return false;
        }
        ProFileResponse proFileResponse = (ProFileResponse) obj;
        return C35645f0.m144267g(this.f113580a, proFileResponse.f113580a) && C35645f0.m144267g(this.f113581b, proFileResponse.f113581b) && C35645f0.m144267g(this.f113582c, proFileResponse.f113582c) && C35645f0.m144267g(this.f113583d, proFileResponse.f113583d) && C35645f0.m144267g(this.f113584e, proFileResponse.f113584e);
    }

    /* renamed from: a */
    public final String m121214a() {
        return this.f113582c;
    }

    /* renamed from: b */
    public final List m121215b() {
        return this.f113583d;
    }

    /* renamed from: c */
    public final List m121216c() {
        return this.f113584e;
    }

    /* renamed from: d */
    public final String m121217d() {
        return this.f113580a;
    }

    /* renamed from: e */
    public final String m121218e() {
        return this.f113581b;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f113580a.hashCode() * 31) + this.f113581b.hashCode()) * 31) + this.f113582c.hashCode()) * 31) + this.f113583d.hashCode()) * 31;
        List list = this.f113584e;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ProFileResponse(ss=" + this.f113580a + ", userId=" + this.f113581b + ", logHost=" + this.f113582c + ", logs=" + this.f113583d + ", sdkConfig=" + this.f113584e + ")";
    }

    public final ProFileResponse copy(@InterfaceC30153g(name = "ss") String ss2, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = "logHost") String logHost, @InterfaceC30153g(name = "logs") List<String> logs, @InterfaceC30153g(name = "sdkConfig") List<SdkConfig> list) {
        C35645f0.m144276p(ss2, "ss");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(logHost, "logHost");
        C35645f0.m144276p(logs, "logs");
        return new ProFileResponse(ss2, userId, logHost, logs, list);
    }

    public /* synthetic */ ProFileResponse(String str, String str2, String str3, List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i11 & 16) != 0 ? null : list2);
    }
}
