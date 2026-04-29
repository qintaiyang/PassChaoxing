package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Info {

    /* renamed from: a */
    public final String f113544a;

    /* renamed from: b */
    public final String f113545b;

    /* renamed from: c */
    public final String f113546c;

    /* renamed from: d */
    public final String f113547d;

    /* renamed from: e */
    public final String f113548e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Info)) {
            return false;
        }
        Info info = (Info) obj;
        return C35645f0.m144267g(this.f113544a, info.f113544a) && C35645f0.m144267g(this.f113545b, info.f113545b) && C35645f0.m144267g(this.f113546c, info.f113546c) && C35645f0.m144267g(this.f113547d, info.f113547d) && C35645f0.m144267g(this.f113548e, info.f113548e);
    }

    public Info(@InterfaceC30153g(name = "deviceid") String deviceid, @InterfaceC30153g(name = SocializeProtocolConstants.PROTOCOL_KEY_DT) String dt2, @InterfaceC30153g(name = "os") String os2, @InterfaceC30153g(name = "osv") String osv, @InterfaceC30153g(name = SocializeProtocolConstants.PROTOCOL_KEY_VERSION) String sdkv) {
        C35645f0.m144276p(deviceid, "deviceid");
        C35645f0.m144276p(dt2, "dt");
        C35645f0.m144276p(os2, "os");
        C35645f0.m144276p(osv, "osv");
        C35645f0.m144276p(sdkv, "sdkv");
        this.f113544a = deviceid;
        this.f113545b = dt2;
        this.f113546c = os2;
        this.f113547d = osv;
        this.f113548e = sdkv;
    }

    /* renamed from: a */
    public final String m121180a() {
        return this.f113544a;
    }

    /* renamed from: b */
    public final String m121181b() {
        return this.f113545b;
    }

    /* renamed from: c */
    public final String m121182c() {
        return this.f113546c;
    }

    public final Info copy(@InterfaceC30153g(name = "deviceid") String deviceid, @InterfaceC30153g(name = SocializeProtocolConstants.PROTOCOL_KEY_DT) String dt2, @InterfaceC30153g(name = "os") String os2, @InterfaceC30153g(name = "osv") String osv, @InterfaceC30153g(name = SocializeProtocolConstants.PROTOCOL_KEY_VERSION) String sdkv) {
        C35645f0.m144276p(deviceid, "deviceid");
        C35645f0.m144276p(dt2, "dt");
        C35645f0.m144276p(os2, "os");
        C35645f0.m144276p(osv, "osv");
        C35645f0.m144276p(sdkv, "sdkv");
        return new Info(deviceid, dt2, os2, osv, sdkv);
    }

    /* renamed from: d */
    public final String m121183d() {
        return this.f113547d;
    }

    /* renamed from: e */
    public final String m121184e() {
        return this.f113548e;
    }

    public int hashCode() {
        return (((((((this.f113544a.hashCode() * 31) + this.f113545b.hashCode()) * 31) + this.f113546c.hashCode()) * 31) + this.f113547d.hashCode()) * 31) + this.f113548e.hashCode();
    }

    public String toString() {
        return "Info(deviceid=" + this.f113544a + ", dt=" + this.f113545b + ", os=" + this.f113546c + ", osv=" + this.f113547d + ", sdkv=" + this.f113548e + ")";
    }
}
