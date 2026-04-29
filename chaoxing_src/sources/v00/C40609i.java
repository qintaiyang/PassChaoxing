package v00;

import com.rkcloud.common.C29932a;
import com.rkcloud.conferenceengine.http.CloseRoom;
import com.rkcloud.conferenceengine.http.GetRoomRequest;
import com.rkcloud.conferenceengine.http.KickOut;
import com.rkcloud.conferenceengine.http.Mute;
import com.rkcloud.conferenceengine.http.ProFileRequest;
import com.rkcloud.conferenceengine.http.RkResponse;
import com.rkcloud.conferenceengine.http.SendMessage;
import com.rkcloud.conferenceengine.http.TransHostRequest;
import com.rkcloud.conferenceengine.http.TransHostResponse;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.C30170x;
import kotlin.jvm.internal.C35645f0;
import l00.InterfaceC37290b;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v00.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40609i {

    /* renamed from: a */
    public static final C40609i f148123a = new C40609i();

    /* renamed from: b */
    public static final C30166t f148124b;

    static {
        C30166t c30166tM122137i = new C30166t.c().m122137i();
        C35645f0.m144275o(c30166tM122137i, "build(...)");
        f148124b = c30166tM122137i;
    }

    /* renamed from: c */
    public static final void m165233c(String host, CloseRoom bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(CloseRoom.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/close", strM122046l, callback);
    }

    /* renamed from: d */
    public static final void m165234d(String host, GetRoomRequest bean, AbstractC40604d callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(GetRoomRequest.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/get", strM122046l, callback);
    }

    /* renamed from: e */
    public static final void m165235e(String host, KickOut bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(KickOut.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/member/kickOut", strM122046l, callback);
    }

    /* renamed from: f */
    public static final void m165236f(String host, Mute bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(Mute.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/member/audio/mute", strM122046l, callback);
    }

    /* renamed from: g */
    public static final void m165237g(String host, ProFileRequest bean, AbstractC40604d callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(ProFileRequest.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/profile/get", strM122046l, callback);
    }

    /* renamed from: h */
    public static final void m165238h(String host, SendMessage bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(SendMessage.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/message/send", strM122046l, callback);
    }

    /* renamed from: i */
    public static final void m165239i(String host, Mute bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(Mute.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/mute", strM122046l, callback);
    }

    /* renamed from: j */
    public static final void m165240j(String host, Mute bean, AbstractC40607g callback) {
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(callback, "callback");
        String strM122046l = f148124b.m122120c(Mute.class).m122046l(bean);
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(host + "room/member/video/mute", strM122046l, callback);
    }

    /* renamed from: a */
    public final C30166t m165241a() {
        return f148124b;
    }

    /* renamed from: b */
    public final String m165242b(String host, TransHostRequest bean, InterfaceC37290b sdkLog) {
        TransHostResponse transHostResponse;
        String strM121252a;
        C35645f0.m144276p(host, "host");
        C35645f0.m144276p(bean, "bean");
        C35645f0.m144276p(sdkLog, "sdkLog");
        C30166t c30166t = f148124b;
        String strM122046l = c30166t.m122120c(TransHostRequest.class).m122046l(bean);
        String str = host + "room/trans/lps/get";
        try {
            C29932a c29932a = C29932a.f113466a;
            C35645f0.m144273m(strM122046l);
            Response responseM121108a = c29932a.m121108a(str, strM122046l);
            ResponseBody responseBodyBody = responseM121108a.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString != null) {
                if (responseM121108a.isSuccessful()) {
                    RkResponse rkResponse = (RkResponse) c30166t.m122121d(C30170x.m122176m(RkResponse.class, TransHostResponse.class)).m122037c(strString);
                    return (rkResponse == null || (transHostResponse = (TransHostResponse) rkResponse.m121221a()) == null || (strM121252a = transHostResponse.m121252a()) == null) ? "" : strM121252a;
                }
                sdkLog.mo153258c("RkApi", "onResponse: response " + responseM121108a);
            }
        } catch (Exception e11) {
            sdkLog.mo153258c("RkApi", "getTranslateHost Exception " + e11);
        }
        return "";
    }
}
