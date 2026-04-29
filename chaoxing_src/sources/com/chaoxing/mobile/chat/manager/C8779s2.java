package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.WindowManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.p217ui.InvigilateCallWindow;
import com.chaoxing.mobile.chat.p217ui.VoiceInvigilateView;
import com.chaoxing.mobile.exam.bean.UserInfo;
import com.chaoxing.mobile.exam.bean.VoiceInvigilateInfo;
import com.chaoxing.study.account.AccountManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EasyUtils;
import ga.C33328b;
import ie.C33960f;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.RtcEngine;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8779s2 {

    /* renamed from: m */
    public static final String f29304m = "InvigilateVoiceManager";

    /* renamed from: n */
    public static volatile C8779s2 f29305n;

    /* renamed from: c */
    public VoiceInvigilateView f29308c;

    /* renamed from: d */
    public InvigilateCallWindow f29309d;

    /* renamed from: f */
    public WindowManager.LayoutParams f29311f;

    /* renamed from: g */
    public Context f29312g;

    /* renamed from: h */
    public RtcEngine f29313h;

    /* renamed from: j */
    public String f29315j;

    /* renamed from: k */
    public String f29316k;

    /* renamed from: a */
    public Handler f29306a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public boolean f29307b = true;

    /* renamed from: e */
    public WindowManager f29310e = null;

    /* renamed from: i */
    public String f29314i = " ";

    /* renamed from: l */
    public final IRtcEngineEventHandler f29317l = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s2$a */
    public class a extends IRtcEngineEventHandler {
        public a() {
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String channel, int uid, int elapsed) {
            super.onJoinChannelSuccess(channel, uid, elapsed);
            C8779s2.this.f29306a.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.r2
                @Override // java.lang.Runnable
                public final void run() {
                    C8779s2.this.m34034t();
                }
            });
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserOffline(int uid, int reason) {
            super.onUserOffline(uid, reason);
            C6335d.m22919d().mo22935D("onUserOffline uid = " + uid + " ;reason = " + reason);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s2$b */
    public class b implements InvigilateCallWindow.InterfaceC9717a {
        public b() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InvigilateCallWindow.InterfaceC9717a
        /* renamed from: a */
        public void mo34037a() {
            C6335d.m22919d().mo22905d(C8779s2.f29304m, "callWindow Click onRefuseCall");
            C8779s2.this.m34031p();
            C8779s2.this.m34027k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.s2$c */
    public class c implements VoiceInvigilateView.InterfaceC9850a {

        /* renamed from: a */
        public final /* synthetic */ VoiceInvigilateInfo f29320a;

        public c(final VoiceInvigilateInfo val$invigilateInfo) {
            this.f29320a = val$invigilateInfo;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInvigilateView.InterfaceC9850a
        /* renamed from: a */
        public void mo34038a() {
            C8779s2.this.m34032q();
            C8779s2.this.m34030o(this.f29320a);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInvigilateView.InterfaceC9850a
        /* renamed from: b */
        public void mo34039b() {
            C8779s2.this.m34032q();
            try {
                C8779s2.m34026r(C8779s2.this.f29316k, C8779s2.this.f29314i);
            } catch (Exception e11) {
                C6335d.m22919d().mo22911w(C8779s2.f29304m, "onRefuseVoice...ex=" + e11);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m34016b(C8779s2 c8779s2, String str, EMMessage eMMessage) {
        if (C33328b.m135101a(c8779s2.f29312g)) {
            c8779s2.m34035u((VoiceInvigilateInfo) C41243d.m166798a().m107935r(str, VoiceInvigilateInfo.class), eMMessage.getFrom());
        } else {
            C6335d.m22919d().mo22911w(f29304m, "handleExamVoiceCall no Permission SYSTEM_ALERT_WINDOW");
        }
    }

    /* renamed from: l */
    public static C8779s2 m34025l() {
        if (f29305n == null) {
            synchronized (C8779s2.class) {
                try {
                    if (f29305n == null) {
                        f29305n = new C8779s2();
                    }
                } finally {
                }
            }
        }
        return f29305n;
    }

    /* renamed from: k */
    public final void m34027k() {
        RtcEngine rtcEngine = this.f29313h;
        if (rtcEngine != null) {
            rtcEngine.leaveChannel();
            this.f29313h.removeHandler(this.f29317l);
        }
    }

    /* renamed from: m */
    public void m34028m(Context context, final EMMessage message) {
        if (this.f29307b) {
            final String stringAttribute = message.getStringAttribute("data", null);
            C6335d.m22919d().mo22905d(f29304m, "handleExamVoiceCall data = " + stringAttribute);
            if (TextUtils.isEmpty(stringAttribute)) {
                return;
            }
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (!EasyUtils.isAppRunningForeground(activityM30980n) || activityM30980n == null || activityM30980n.isFinishing()) {
                C6335d.m22919d().mo22911w(f29304m, "handleExamVoiceCall activity error,return");
                return;
            }
            if (context == null) {
                context = activityM30980n.getApplicationContext();
            }
            this.f29312g = context;
            this.f29306a.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.p2
                @Override // java.lang.Runnable
                public final void run() {
                    C8779s2.m34016b(this.f29094a, stringAttribute, message);
                }
            });
        }
    }

    /* renamed from: n */
    public void m34029n(final Context context, EMMessage message) {
        String stringAttribute = message.getStringAttribute("data", null);
        C6335d.m22919d().mo22905d(f29304m, "handleExamVoiceCallEnd data = " + stringAttribute);
        if (TextUtils.isEmpty(stringAttribute)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringAttribute);
            if ("0".equals(jSONObject.optString(C8560b.f28065B)) && this.f29314i.equals(jSONObject.optString(RemoteMessageConst.Notification.CHANNEL_ID))) {
                this.f29306a.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.q2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8779s2.m34015a(this.f29228a, context);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: o */
    public final void m34030o(VoiceInvigilateInfo invigilateInfo) {
        if (!C33960f.m137136l(this.f29312g)) {
            C6518a.m23605j(this.f29312g, C8207R.string.net_connection_closed_message).m23623s();
            return;
        }
        C6335d.m22919d().mo22909i(f29304m, "joinChannel...");
        try {
            RtcEngine rtcEngineCreate = RtcEngine.create(this.f29312g, invigilateInfo.getAppid(), this.f29317l);
            this.f29313h = rtcEngineCreate;
            rtcEngineCreate.setChannelProfile(0);
            String puid = AccountManager.m97946E().m97969F().getPuid();
            this.f29314i = invigilateInfo.getChannelId();
            this.f29313h.joinChannel(invigilateInfo.getToken(), this.f29314i, (String) null, Integer.parseInt(puid));
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f29304m, "joinChannel init: create rtc engine failed :", e11);
            this.f29313h = null;
            e11.printStackTrace();
        }
    }

    /* renamed from: p */
    public final void m34031p() {
        WindowManager windowManager;
        InvigilateCallWindow invigilateCallWindow = this.f29309d;
        if (invigilateCallWindow == null || (windowManager = this.f29310e) == null) {
            return;
        }
        windowManager.removeView(invigilateCallWindow);
        this.f29309d = null;
    }

    /* renamed from: q */
    public final void m34032q() {
        WindowManager windowManager;
        VoiceInvigilateView voiceInvigilateView = this.f29308c;
        if (voiceInvigilateView == null || (windowManager = this.f29310e) == null) {
            return;
        }
        windowManager.removeView(voiceInvigilateView);
        this.f29308c = null;
    }

    /* renamed from: s */
    public void m34033s(boolean isTestEnableCall) {
        this.f29307b = isTestEnableCall;
    }

    /* renamed from: a */
    public static /* synthetic */ void m34015a(C8779s2 c8779s2, Context context) {
        c8779s2.m34032q();
        c8779s2.m34031p();
        c8779s2.m34027k();
        C6518a.m23606k(context, "对方已挂断").m23623s();
    }

    /* renamed from: r */
    public static void m34026r(String uid, String channelId) {
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(channelId)) {
            C6335d.m22919d().mo22909i(f29304m, "sendCmdMsg 2args...");
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
            EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28079P);
            eMMessageCreateSendMessage.setTo(uid);
            eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
            try {
                eMMessageCreateSendMessage.setAttribute("data", new JSONObject("{\"channelId\":\"" + channelId + "\",\"reason\":\"0\"}"));
                EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                return;
            } catch (Exception e11) {
                C6335d.m22919d().mo22911w(f29304m, "sendCmdMsg 2args ex=" + e11);
                return;
            }
        }
        C6335d.m22919d().mo22911w(f29304m, "sendCmdMsg 2args is empty,return");
    }

    /* renamed from: t */
    public final void m34034t() {
        C6335d.m22919d().mo22905d(f29304m, "mRtcEventHandler onJoinChannelSuccess showInvigilateCallWindow");
        m34032q();
        m34031p();
        if (this.f29309d == null) {
            this.f29309d = new InvigilateCallWindow(this.f29312g);
        }
        this.f29309d.setOnViewClickListener(new b());
        this.f29310e = (WindowManager) this.f29312g.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f29311f = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 85;
        layoutParams.x = (int) C6514d.m23592a(this.f29312g, 16.0f);
        this.f29311f.y = (int) C6514d.m23592a(this.f29312g, 18.0f);
        WindowManager.LayoutParams layoutParams2 = this.f29311f;
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        this.f29310e.addView(this.f29309d, layoutParams2);
    }

    /* renamed from: u */
    public final void m34035u(VoiceInvigilateInfo invigilateInfo, String from) {
        C6335d.m22919d().mo22909i(f29304m, "showVoiceInvigilateView...");
        if (invigilateInfo != null && invigilateInfo.getUserInfo() != null) {
            m34032q();
            if (this.f29308c == null) {
                this.f29308c = new VoiceInvigilateView(this.f29312g);
            }
            UserInfo userInfo = invigilateInfo.getUserInfo();
            this.f29314i = invigilateInfo.getChannelId();
            String username = userInfo.getUsername();
            this.f29315j = username;
            this.f29316k = from;
            this.f29308c.setTvInviTitle(username);
            this.f29308c.setOnViewClickListener(new c(invigilateInfo));
            this.f29310e = (WindowManager) this.f29312g.getSystemService("window");
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f29311f = layoutParams;
            layoutParams.type = 2038;
            if (Build.VERSION.SDK_INT < 26) {
                layoutParams.type = 2002;
            }
            layoutParams.format = 1;
            layoutParams.flags = 40;
            layoutParams.gravity = 8388659;
            layoutParams.x = 0;
            layoutParams.y = 0;
            layoutParams.width = -1;
            layoutParams.height = -2;
            this.f29310e.addView(this.f29308c, layoutParams);
        }
    }
}
