package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18489a0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p1084xf.C41384c;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CXMEETING")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23099g extends AbstractC22898a {

    /* renamed from: l */
    public static final String f85230l = "ClientMeetingJsExecutor";

    /* renamed from: k */
    public String f85231k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.g$a */
    public class a implements ViewOnClickListenerC18489a0.c {

        /* renamed from: a */
        public final /* synthetic */ String f85232a;

        /* renamed from: b */
        public final /* synthetic */ String f85233b;

        /* renamed from: c */
        public final /* synthetic */ String f85234c;

        /* renamed from: d */
        public final /* synthetic */ String f85235d;

        /* renamed from: e */
        public final /* synthetic */ String f85236e;

        /* renamed from: f */
        public final /* synthetic */ String f85237f;

        /* renamed from: g */
        public final /* synthetic */ int f85238g;

        /* renamed from: h */
        public final /* synthetic */ int f85239h;

        /* renamed from: i */
        public final /* synthetic */ int f85240i;

        /* renamed from: j */
        public final /* synthetic */ int f85241j;

        /* renamed from: k */
        public final /* synthetic */ String f85242k;

        /* renamed from: l */
        public final /* synthetic */ int f85243l;

        /* renamed from: m */
        public final /* synthetic */ String f85244m;

        /* renamed from: n */
        public final /* synthetic */ String f85245n;

        /* renamed from: o */
        public final /* synthetic */ String f85246o;

        /* renamed from: p */
        public final /* synthetic */ int f85247p;

        /* renamed from: q */
        public final /* synthetic */ int f85248q;

        /* renamed from: r */
        public final /* synthetic */ String f85249r;

        /* renamed from: s */
        public final /* synthetic */ String f85250s;

        /* renamed from: t */
        public final /* synthetic */ String f85251t;

        public a(final String val$rtc_appid, final String val$rtc_video_token, final String val$rtc_screen_token, final String val$rtm_video_token, final String val$courseid, final String val$uuid, final int val$audioStatus, final int val$videoStatus, final int val$setAudioAndVideo, final int val$screenStatus, final String val$classId, final int val$hosterLimit, final String val$statPointerURL, final String val$statTalkPointerURL, final String val$sharePointerURL, final int val$compareMemLimit, final int val$compareChosenMemLimit, final String val$finalJobUrl, final String val$ext, final String val$from) {
            this.f85232a = val$rtc_appid;
            this.f85233b = val$rtc_video_token;
            this.f85234c = val$rtc_screen_token;
            this.f85235d = val$rtm_video_token;
            this.f85236e = val$courseid;
            this.f85237f = val$uuid;
            this.f85238g = val$audioStatus;
            this.f85239h = val$videoStatus;
            this.f85240i = val$setAudioAndVideo;
            this.f85241j = val$screenStatus;
            this.f85242k = val$classId;
            this.f85243l = val$hosterLimit;
            this.f85244m = val$statPointerURL;
            this.f85245n = val$statTalkPointerURL;
            this.f85246o = val$sharePointerURL;
            this.f85247p = val$compareMemLimit;
            this.f85248q = val$compareChosenMemLimit;
            this.f85249r = val$finalJobUrl;
            this.f85250s = val$ext;
            this.f85251t = val$from;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18489a0.c
        /* renamed from: a */
        public void mo43904a() {
            C6335d.m22919d().m23008u().mo22905d(C23099g.f85230l, "onEnterNewClass");
            C11442b.m43897d(C23099g.this.f84530a, this.f85232a, C23099g.this.f85231k, this.f85233b, this.f85234c, this.f85235d, this.f85236e, this.f85237f, this.f85238g, this.f85239h, this.f85240i, this.f85241j, this.f85242k, this.f85243l, this.f85244m, this.f85245n, this.f85246o, this.f85247p, this.f85248q, this.f85249r, this.f85250s, this.f85251t);
        }
    }

    /* renamed from: H */
    public final void m92619H(Activity activity, ViewOnClickListenerC18489a0.c onJoinBlockListener) {
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        try {
            ViewOnClickListenerC18489a0 viewOnClickListenerC18489a0 = new ViewOnClickListenerC18489a0(activity);
            viewOnClickListenerC18489a0.m72518g(onJoinBlockListener);
            viewOnClickListenerC18489a0.showAtLocation(activity.getWindow().getDecorView(), 80, 0, 0);
            C6778g.m24682d().m24684b(viewOnClickListenerC18489a0);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f85230l, e11);
            C6518a.m23606k(activity, activity.getString(C8207R.string.course_online_conflict)).m23623s();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws Resources.NotFoundException, UnsupportedEncodingException {
        if (TextUtils.isEmpty(value) || C33147g.m134601b(1000L)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85231k = jSONObject.optString("meetingRoomId");
            String strOptString = jSONObject.optString("chatRoomId");
            int iOptInt = jSONObject.optInt("hosterLimit", 10000);
            int iOptInt2 = jSONObject.optInt("audioStatus");
            int iOptInt3 = jSONObject.optInt("videoStatus");
            int iOptInt4 = jSONObject.optInt("setAudioAndVideo");
            int iOptInt5 = jSONObject.optInt(C8560b.f28101f0);
            int iOptInt6 = jSONObject.optInt("compareMemLimit", 500);
            int iOptInt7 = jSONObject.optInt("compareChosenMemLimit", 500);
            String strOptString2 = jSONObject.optString("meetData");
            String strOptString3 = jSONObject.optString("statPointerURL");
            String strOptString4 = jSONObject.optString("statTalkPointerURL");
            String strOptString5 = jSONObject.optString("sharePointerURL");
            String strOptString6 = jSONObject.optString("joburl");
            String strOptString7 = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
            if (!TextUtils.isEmpty(strOptString6)) {
                try {
                    strOptString6 = URLDecoder.decode(strOptString6, "utf-8");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            }
            String str = strOptString6;
            if (TextUtils.isEmpty(strOptString2)) {
                C11442b.m43898e(this.f84530a, this.f85231k, strOptString);
                return;
            }
            JSONObject jSONObject2 = new JSONObject(strOptString2);
            String strOptString8 = jSONObject2.optString("from");
            String strOptString9 = jSONObject2.optString(CmdMeetRtcBroadcastScreenActivity.f37006z);
            String strOptString10 = jSONObject2.optString(CmdMeetRtcBroadcastScreenActivity.f36991A);
            String strOptString11 = jSONObject2.optString(CmdMeetRtcBroadcastScreenActivity.f36992B);
            String strOptString12 = jSONObject2.optString(CmdMeetRtcBroadcastScreenActivity.f37005y);
            String strOptString13 = jSONObject2.optString("courseid");
            String strOptString14 = jSONObject2.optString("classId");
            String strOptString15 = jSONObject2.optString("uuid");
            if (!LessonOnlineManager.m41732W3(this.f84530a).m42142m5()) {
                C11442b.m43897d(this.f84530a, strOptString12, this.f85231k, strOptString9, strOptString10, strOptString11, strOptString13, strOptString15, iOptInt2, iOptInt3, iOptInt4, iOptInt5, strOptString14, iOptInt, strOptString3, strOptString4, strOptString5, iOptInt6, iOptInt7, str, strOptString7, strOptString8);
                return;
            }
            if (TextUtils.equals(this.f85231k, LessonOnlineManager.m41732W3(this.f84530a).m42149n3())) {
                LessonOnlineManager.m41732W3(this.f84530a).m42197s7();
                C11442b.m43900g(this.f84530a);
            } else if (LessonOnlineManager.m41729V3().m42161o6()) {
                LessonOnlineManager.m41729V3().m42138l9();
            } else {
                m92619H(this.f84530a, new a(strOptString12, strOptString9, strOptString10, strOptString11, strOptString13, strOptString15, iOptInt2, iOptInt3, iOptInt4, iOptInt5, strOptString14, iOptInt, strOptString3, strOptString4, strOptString5, iOptInt6, iOptInt7, str, strOptString7, strOptString8));
            }
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    public C23099g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void dealEvent(C41384c event) {
        if (TextUtils.equals(event.m167644a(), this.f85231k)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", 1);
                m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        EventBus.getDefault().unregister(this);
    }
}
