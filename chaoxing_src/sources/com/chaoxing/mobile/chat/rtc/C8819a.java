package com.chaoxing.mobile.chat.rtc;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.CallManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.chat.rtc.base.EaseCallEndReason;
import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallState;
import com.chaoxing.mobile.conferencesw.C11285e;
import com.chaoxing.mobile.conferencesw.bean.C11275a;
import com.chaoxing.study.account.AccountManager;
import io.agora.rtc2.ClientRoleOptions;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineEx;
import io.agora.rtc2.UserInfo;
import java.io.File;
import java.io.IOException;
import p510da.C32512d;
import p576ff.InterfaceC33052d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.rtc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8819a {

    /* renamed from: m */
    public static final String f29618m = "RtcManager";

    /* renamed from: n */
    public static C8819a f29619n;

    /* renamed from: a */
    public String f29620a;

    /* renamed from: b */
    public String f29621b;

    /* renamed from: c */
    public String f29622c;

    /* renamed from: d */
    public String f29623d;

    /* renamed from: f */
    public RtcEngineEx f29625f;

    /* renamed from: g */
    public boolean f29626g;

    /* renamed from: j */
    public C11275a f29629j;

    /* renamed from: h */
    public volatile boolean f29627h = false;

    /* renamed from: i */
    public EaseCallType f29628i = EaseCallType.SINGLE_VOICE_CALL;

    /* renamed from: k */
    public InterfaceC33052d f29630k = EaseCallKit.m34361v().m34377p();

    /* renamed from: l */
    public final IRtcEngineEventHandler f29631l = new a();

    /* renamed from: e */
    public Context f29624e = C8104e.m30969l().m30979m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.rtc.a$a */
    public class a extends IRtcEngineEventHandler {
        public a() {
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onClientRoleChanged(int oldRole, int newRole, ClientRoleOptions newRoleOptions) {
            super.onClientRoleChanged(oldRole, newRole, newRoleOptions);
            C6335d.m22919d().mo22935D("-----onClientRoleChanged----------");
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onConnectionStateChanged(int state, int reason) {
            C6335d.m22919d().mo22952m("-----onConnectionStateChanged----------state = " + state + "; reason = " + reason);
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onError(int err) {
            super.onError(err);
            C6335d.m22919d().m23008u().mo22905d(C8819a.f29618m, "IRtcEngineEventHandler onError:" + err);
            InterfaceC33052d interfaceC33052d = C8819a.this.f29630k;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32901e(EaseCallKit.EaseCallError.RTC_ERROR, err, "rtc error");
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String channel, int uid, int elapsed) {
            C6335d.m22919d().m23008u().mo22905d(C8819a.f29618m, "onJoinChannelSuccess channel:" + channel + " ; uid = " + uid);
            boolean unused = C8819a.this.f29626g;
            if (VoiceCallManager.m32812L(C8819a.this.f29624e).m32552c()) {
                C6335d.m22919d().m23008u().mo22905d(C8819a.f29618m, "onJoinChannelSuccess isInComingCall:");
                VoiceCallManager.m32812L(C8819a.this.f29624e).m32853K0(CallManager.CallingState.IN_CALL);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onLeaveChannel(IRtcEngineEventHandler.RtcStats stats) {
            super.onLeaveChannel(stats);
            C6335d.m22919d().mo22935D("-----onLeaveChannel----------");
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onLocalUserRegistered(int uid, String userAccount) {
            super.onLocalUserRegistered(uid, userAccount);
            C6335d.m22919d().mo22935D("-----onLocalUserRegistered----------");
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onRejoinChannelSuccess(String channel, int uid, int elapsed) {
            super.onRejoinChannelSuccess(channel, uid, elapsed);
            C6335d.m22919d().mo22935D("-----onRejoinChannelSuccess----------");
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onUserInfoUpdated(int uid, UserInfo userInfo) {
            super.onUserInfoUpdated(uid, userInfo);
            C6335d.m22919d().mo22935D("-----onUserInfoUpdated----------");
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserJoined(int uid, int elapsed) {
            super.onUserJoined(uid, elapsed);
            C6335d.m22919d().m23008u().mo22905d(C8819a.f29618m, "onUserJoined uid = " + uid);
            VoiceCallManager.m32812L(C8819a.this.f29624e).m32885q0();
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserOffline(int uid, int reason) {
            super.onUserOffline(uid, reason);
            C6335d.m22919d().m23008u().mo22905d(C8819a.f29618m, "onUserOffline uid = " + uid + " ;reason = " + reason);
            C8819a.this.m34390c();
            C8819a c8819a = C8819a.this;
            InterfaceC33052d interfaceC33052d = c8819a.f29630k;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32903g(c8819a.f29628i, c8819a.f29620a, EaseCallEndReason.EaseCallEndReasonHangup, 0L);
            }
        }
    }

    /* renamed from: h */
    public void m34394h(String channel, String agoraAppId, String agoraAccessToken) {
        m34395i(false, channel, agoraAppId, agoraAccessToken);
    }

    /* renamed from: m */
    public void m34399m() {
        this.f29625f = null;
        f29619n = null;
        C6335d.m22919d().m23008u().mo22905d(f29618m, "release rtc");
    }

    /* renamed from: e */
    public static C8819a m34389e() {
        if (f29619n == null) {
            f29619n = new C8819a();
        }
        return f29619n;
    }

    /* renamed from: d */
    public C11275a m34391d() {
        if (this.f29629j == null) {
            this.f29629j = new C11275a();
        }
        return this.f29629j;
    }

    /* renamed from: f */
    public final void m34392f() {
        VoiceCallManager.m32812L(this.f29624e).m32841D("获取token失败");
    }

    /* renamed from: i */
    public void m34395i(boolean autoInvite, String channel, String agoraAppId, String agoraAccessToken) {
        this.f29626g = autoInvite;
        this.f29620a = channel;
        this.f29622c = agoraAppId;
        this.f29623d = agoraAccessToken;
        m34396j(agoraAppId, agoraAccessToken);
    }

    /* renamed from: l */
    public void m34398l() {
        if (this.f29625f != null) {
            C6335d.m22919d().m23008u().mo22905d(f29618m, "leaveChannel");
            this.f29625f.leaveChannel();
        }
    }

    /* renamed from: n */
    public final void m34400n() throws IOException {
        if (this.f29625f == null) {
            return;
        }
        File fileM132353c = ((C11285e) C32512d.m132358b(C11285e.class)).m132348b().m132353c(C11285e.f38195f, "log");
        File file = new File(fileM132353c, AccountManager.m97946E().m97969F().getPuid() + "_rtc.log");
        try {
            if (!fileM132353c.exists()) {
                fileM132353c.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.f29625f.setLogFile(file.getPath());
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m34390c() {
        C6335d.m22919d().m23008u().mo22905d(f29618m, "exitChannel");
        RtcEngineEx rtcEngineEx = this.f29625f;
        if (rtcEngineEx != null) {
            rtcEngineEx.leaveChannel();
            this.f29625f.removeHandler(this.f29631l);
        }
        EaseCallKit.m34361v().m34370I(EaseCallState.CALL_IDLE);
        EaseCallKit.m34361v().m34368G(null);
    }

    /* renamed from: g */
    public final void m34393g(String agoraAppId) {
        C6335d.m22919d().m23008u().mo22905d(f29618m, "initializeEngine...");
        try {
            RtcEngineConfig rtcEngineConfig = new RtcEngineConfig();
            rtcEngineConfig.mContext = this.f29624e.getApplicationContext();
            rtcEngineConfig.mAppId = agoraAppId;
            rtcEngineConfig.mChannelProfile = 1;
            rtcEngineConfig.mEventHandler = this.f29631l;
            rtcEngineConfig.mAudioScenario = Constants.AudioScenario.getValue(Constants.AudioScenario.GAME_STREAMING);
            rtcEngineConfig.mAreaCode = m34391d().m43060a();
            RtcEngineEx rtcEngineEx = (RtcEngineEx) RtcEngine.create(rtcEngineConfig);
            this.f29625f = rtcEngineEx;
            rtcEngineEx.setClientRole(1);
            m34400n();
        } catch (Exception e11) {
            m34392f();
            C6335d.m22919d().m23008u().mo22906d(f29618m, (String) null, e11);
        }
    }

    /* renamed from: j */
    public final void m34396j(String agoraAppId, String accessToken) {
        if (!TextUtils.isEmpty(agoraAppId) && !TextUtils.isEmpty(accessToken)) {
            if (TextUtils.isEmpty(this.f29620a)) {
                C6335d.m22919d().m23008u().mo22954v("channel is null");
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(f29618m, "joinChannel: rtcChannelName = " + this.f29620a);
            m34397k(agoraAppId, accessToken, this.f29620a);
            return;
        }
        C6335d.m22919d().m23008u().mo22954v("error: not support RTC");
        m34392f();
    }

    /* renamed from: k */
    public final void m34397k(String agoraAppId, String accessToken, String channelName) {
        m34393g(agoraAppId);
        RtcEngineEx rtcEngineEx = this.f29625f;
        if (rtcEngineEx == null) {
            C6335d.m22919d().m23008u().mo22954v("joinChannel error,  rtc sdk init fatal ");
            return;
        }
        rtcEngineEx.setChannelProfile(0);
        this.f29625f.joinChannel(accessToken, channelName, "rtc_call", C6782k.m24715G(AccountManager.m97946E().m97969F().getPuid()));
    }
}
