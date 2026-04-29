package com.chaoxing.mobile.chat.rtc;

import a10.C0054c;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.CallManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.rtc.base.EaseCallEndReason;
import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallState;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.RKCloudConferenceEngine;
import com.rkcloud.conferenceengine.constants.RKConfConstants;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.rkcloud.conferenceengine.entity.RKCloudConferenceEngineRTCStats;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.entity.RKConferenceEngineQualityType;
import com.rkcloud.conferenceengine.entity.RKEngineConfig;
import com.rkcloud.conferenceengine.entity.RoomInfoEntity;
import com.rkcloud.conferenceengine.entity.RtcConnection;
import com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.conferenceengine.translate.DataChannelState;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.StateReason;
import com.rkcloud.data.VideoType;
import java.util.List;
import m00.C37593d;
import p576ff.InterfaceC33052d;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.rtc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8820b {

    /* renamed from: h */
    public static final String f29633h = "VoiceRongkeManager";

    /* renamed from: i */
    public static C8820b f29634i;

    /* renamed from: j */
    public static RKCloudConferenceEngine f29635j;

    /* renamed from: a */
    public String f29636a;

    /* renamed from: b */
    public String f29637b;

    /* renamed from: d */
    public boolean f29639d;

    /* renamed from: e */
    public EaseCallType f29640e = EaseCallType.SINGLE_VOICE_CALL;

    /* renamed from: f */
    public final Handler f29641f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    public InterfaceC33052d f29642g = EaseCallKit.m34361v().m34377p();

    /* renamed from: c */
    public Context f29638c = C8104e.m30969l().m30979m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.rtc.b$a */
    public class a implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ RKCloudConferenceEngine f29643a;

        /* renamed from: b */
        public final /* synthetic */ boolean f29644b;

        /* renamed from: c */
        public final /* synthetic */ String f29645c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.rtc.b$a$a, reason: collision with other inner class name */
        public class C42072a implements RKConfRequestCallBack {
            public C42072a() {
            }

            @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
            public void onFailed(RKConfErrorCode rkConfErrorCode) {
                C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "joinChannel onFailed " + rkConfErrorCode.getDescription());
                C8820b.this.m34412l("建立通话失败");
            }

            @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
            public void onSuccess(Object o11) {
                C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "joinChannel onSuccess");
            }
        }

        public a(final RKCloudConferenceEngine val$conferenceEngine, final boolean val$autoJoin, final String val$channel) {
            this.f29643a = val$conferenceEngine;
            this.f29644b = val$autoJoin;
            this.f29645c = val$channel;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            this.f29643a.enableDualStreamMode(true);
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "initializeEngine onSuccess = " + this.f29644b);
            if (this.f29644b) {
                this.f29643a.joinRoom(this.f29645c, new C42072a());
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            String str = String.format("初始化失败, 错误码为：%d, 原因说明：%s", Integer.valueOf(errorCode.getCode()), errorCode.getDescription());
            C6335d.m22919d().m23008u().mo22905d(C8820b.f29633h, "------createInstance() onFailed------" + str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.rtc.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37593d.m154518d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.rtc.b$c */
    public class c implements RKConfEventCallBack {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.rtc.b$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;

            public a(final List val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8820b.this.m34409h();
                boolean unused = C8820b.this.f29639d;
                if (VoiceCallManager.m32812L(C8820b.this.f29638c).m32552c()) {
                    C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "onJoinChannelSuccess isInComingCall:");
                }
                List<ConfUserEntity> list = this.val$list;
                if (list != null) {
                    for (ConfUserEntity confUserEntity : list) {
                        if (confUserEntity.isEnablePublishAudio()) {
                            C8820b.this.m34410i(confUserEntity.getUserId());
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.rtc.b$c$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$roomId;
            final /* synthetic */ String val$uniqueUser;
            final /* synthetic */ RKConfConstants.UserState val$userState;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.chat.rtc.b$c$b$a */
            public class a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (VoiceCallManager.f28372c0) {
                        C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa callerinfo not null,after 3s,sReceiveEndCallMsg true");
                        C8820b.this.m34411j();
                        b bVar = b.this;
                        C8820b c8820b = C8820b.this;
                        InterfaceC33052d interfaceC33052d = c8820b.f29642g;
                        if (interfaceC33052d != null) {
                            interfaceC33052d.mo32903g(c8820b.f29640e, bVar.val$roomId, EaseCallEndReason.EaseCallEndReasonHangup, 0L);
                        }
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa callerinfo not null,after 3s,sReceiveEndCallMsg false,exception off");
                        C8820b.this.m34411j();
                        b bVar2 = b.this;
                        C8820b c8820b2 = C8820b.this;
                        InterfaceC33052d interfaceC33052d2 = c8820b2.f29642g;
                        if (interfaceC33052d2 != null) {
                            interfaceC33052d2.mo32903g(c8820b2.f29640e, bVar2.val$roomId, EaseCallEndReason.EaseCallEndReasonRemoteExceptionCancel, 0L);
                        }
                    }
                    VoiceCallManager.m32809D0();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public b(final RKConfConstants.UserState val$userState, final String val$roomId, final String val$uniqueUser) {
                this.val$userState = val$userState;
                this.val$roomId = val$roomId;
                this.val$uniqueUser = val$uniqueUser;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                RKConfConstants.UserState userState = this.val$userState;
                if (userState != RKConfConstants.UserState.JOIN) {
                    if (userState == RKConfConstants.UserState.LEAVE) {
                        if (VoiceCallManager.f28370a0 == null && VoiceCallManager.f28371b0 == null) {
                            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa callerinfo null");
                            C8820b.this.m34411j();
                            C8820b c8820b = C8820b.this;
                            InterfaceC33052d interfaceC33052d = c8820b.f29642g;
                            if (interfaceC33052d != null) {
                                interfaceC33052d.mo32903g(c8820b.f29640e, this.val$roomId, EaseCallEndReason.EaseCallEndReasonHangup, 0L);
                            }
                            VoiceCallManager.m32809D0();
                        } else {
                            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("fxa callerinfo:");
                            boolean z12 = false;
                            if (VoiceCallManager.f28370a0 == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            sb2.append(z11);
                            sb2.append(" calleeinfo：");
                            if (VoiceCallManager.f28371b0 == null) {
                                z12 = true;
                            }
                            sb2.append(z12);
                            abstractC6346oM23008u.mo22909i(C8820b.f29633h, sb2.toString());
                            if (VoiceCallManager.f28372c0) {
                                C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa callerinfo not null,sReceiveEndCallMsg true");
                                C8820b.this.m34411j();
                                C8820b c8820b2 = C8820b.this;
                                InterfaceC33052d interfaceC33052d2 = c8820b2.f29642g;
                                if (interfaceC33052d2 != null) {
                                    interfaceC33052d2.mo32903g(c8820b2.f29640e, this.val$roomId, EaseCallEndReason.EaseCallEndReasonHangup, 0L);
                                }
                                VoiceCallManager.m32809D0();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            C8820b.this.f29641f.postDelayed(new a(), 3000L);
                        }
                    } else if (userState == RKConfConstants.UserState.PUBLISH_AUDIO) {
                        VoiceCallManager.m32812L(C8820b.this.f29638c).m32853K0(CallManager.CallingState.IN_CALL);
                        VoiceCallManager.m32812L(C8820b.this.f29638c).m32885q0();
                        C8820b.this.m34409h();
                        C8820b.this.m34410i(this.val$uniqueUser);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onCustomMessage(RtcConnection connection, String sender, String receiver, String message) {
            C6335d.m22919d().mo22905d(C8820b.f29633h, String.format("onCustomMessage roomId=%s, sender=%s, receiver=%s, message=%s", connection != null ? connection.getRoomId() : "", sender, receiver, message));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomError(RtcConnection connection, RKConfErrorCode errorCode, String reason) {
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, String.format("onRoomError localUserId=%s, roomId=%s, errorCode=%s, reason=%s", connection != null ? connection.getLocalUid() : "", connection != null ? connection.getRoomId() : "", errorCode, reason));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomMemberStateChange(RtcConnection connection, String uniqueUser, RKConfConstants.UserState userState) {
            String localUid = connection != null ? connection.getLocalUid() : "";
            String roomId = connection != null ? connection.getRoomId() : "";
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, String.format("onRoomMemberStateChange uid=%s, roomId=%s, uniqueUser=%s, userState=%s", localUid, roomId, uniqueUser, userState.toString()));
            if (TextUtils.isEmpty(uniqueUser)) {
                return;
            }
            C8820b.this.f29641f.post(new b(userState, roomId, uniqueUser));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomStateChange(RtcConnection connection, RKConfConstants.RoomState roomState) {
            String localUid = connection != null ? connection.getLocalUid() : "";
            String roomId = connection != null ? connection.getRoomId() : "";
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, String.format("onRoomStateChange uid=%s, roomId=%s , roomState=%s", localUid, roomId, roomState));
            if (roomState != RKConfConstants.RoomState.STARTED) {
                if (roomState == RKConfConstants.RoomState.INTERRUPTED || roomState == RKConfConstants.RoomState.RESUME || roomState == RKConfConstants.RoomState.CLOSE || roomState == RKConfConstants.RoomState.AUDIO_MUTE) {
                    return;
                }
                RKConfConstants.RoomState roomState2 = RKConfConstants.RoomState.AUDIO_UNMUTE;
                return;
            }
            if (C8820b.f29635j == null) {
                C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa onRoomStateChange mEngine null roomId :" + roomId);
                return;
            }
            RoomInfoEntity roomInfo = C8820b.f29635j.getRoomInfo();
            if (roomInfo == null) {
                C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa onRoomStateChange roomInfoEntity null roomId :" + roomId);
                return;
            }
            List<ConfUserEntity> memberList = roomInfo.getMemberList();
            if (memberList != null) {
                m34419a(localUid, roomId, memberList);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "fxa onRoomStateChange userEntities null roomId:" + roomId);
        }

        /* renamed from: a */
        public void m34419a(String uid, String roomId, List<ConfUserEntity> list) {
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, String.format("onJoinedRoom uid=%s, roomId=%s", uid, roomId));
            C8820b.this.f29641f.post(new a(list));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onAudioRouteChanged(RtcConnection connection, AudioSpeakModel audioSpeakModel) {
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "onAudioRouteChanged..." + audioSpeakModel.ordinal());
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRepeatLogin(RtcConnection connection) {
            C6335d.m22919d().m23008u().mo22909i(C8820b.f29633h, "onRepeatLogin...");
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onDataMessageReceived(RtcConnection connection, String msg) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onReportAudioVolumeIndicationOfSpeakers(RtcConnection connection, List<C0054c> volumeList) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRtcStats(RtcConnection connection, RKCloudConferenceEngineRTCStats rkCloudConferenceEngineRTCStats) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onAudioStateChanged(RtcConnection connection, String userId, RKConferenceEngineAudioState state) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onDataChannelStateChanged(RtcConnection connection, DataChannelState state, String info) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onNetworkQuality(RtcConnection connection, String userId, RKConferenceEngineQualityType downlink, RKConferenceEngineQualityType uplink) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onVideoSizeChanged(RtcConnection connection, String userId, RKConfVideoSourceType rkConfVideoSourceType, int width, int height, int rotation) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onSnapshotTaken(RtcConnection connection, String userId, RKConfVideoSourceType rkConfVideoSourceType, String filePath, int width, int height, int errCode) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onVideoStateChanged(RtcConnection connection, String userId, VideoType type, RKConferenceEngineVideoState state, StateReason stateReason) {
        }
    }

    /* renamed from: n */
    public void m34414n(String channel, String token) {
        m34415o(false, channel, token);
    }

    /* renamed from: q */
    public final void m34417q(String channelName, String accessToken) {
        f29635j = m34413m(channelName, accessToken, true);
        C6335d.m22919d().m23008u().mo22905d(f29633h, "joinChannelEngine = ");
    }

    /* renamed from: r */
    public void m34418r() {
        f29635j = null;
        f29634i = null;
        C6335d.m22919d().m23008u().mo22905d(f29633h, "release rtc");
    }

    /* renamed from: k */
    public static C8820b m34408k() {
        if (f29634i == null) {
            f29634i = new C8820b();
        }
        return f29634i;
    }

    /* renamed from: h */
    public final void m34409h() {
        if (f29635j == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29633h, "enableLocalAudio...");
        RKConfErrorCode rKConfErrorCodeEnablePublishAudioStream = f29635j.enablePublishAudioStream(true);
        C6335d.m22919d().m23008u().mo22909i(f29633h, "enableLocalAudio " + rKConfErrorCodeEnablePublishAudioStream.getDescription());
    }

    /* renamed from: i */
    public final void m34410i(String uid) {
        if (f29635j == null || TextUtils.isEmpty(uid)) {
            return;
        }
        RKConfErrorCode rKConfErrorCodeEnableSubscribeAudioStream = f29635j.enableSubscribeAudioStream(uid, true);
        C6335d.m22919d().m23008u().mo22909i(f29633h, "enableSubscribeAudioStream " + rKConfErrorCodeEnableSubscribeAudioStream.getDescription());
    }

    /* renamed from: l */
    public final void m34412l(String error) {
        VoiceCallManager.m32812L(this.f29638c).m32841D(error);
    }

    /* renamed from: p */
    public final void m34416p() {
        if (TextUtils.isEmpty(this.f29637b)) {
            C6335d.m22919d().m23008u().mo22909i(f29633h, "error:  rongkeToken");
            m34412l("获取token失败");
            return;
        }
        if (TextUtils.isEmpty(this.f29636a)) {
            C6335d.m22919d().m23008u().mo22909i(f29633h, "channel is null");
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f29633h, f29635j + " = mEngine joinChannel: rtcChannelName = " + this.f29636a + " = " + this.f29637b);
        m34417q(this.f29636a, this.f29637b);
    }

    /* renamed from: j */
    public void m34411j() {
        C6335d.m22919d().m23008u().mo22909i(f29633h, "exitChannel");
        RKCloudConferenceEngine rKCloudConferenceEngine = f29635j;
        if (rKCloudConferenceEngine != null) {
            rKCloudConferenceEngine.leaveRoom();
            f29635j.unInit();
            if (!LessonOnlineManager.m41792q5()) {
                this.f29641f.postDelayed(new b(), C23470c.f86893b);
            }
        }
        f29635j = null;
        this.f29636a = null;
        this.f29637b = null;
        this.f29639d = false;
        EaseCallKit.m34361v().m34370I(EaseCallState.CALL_IDLE);
        EaseCallKit.m34361v().m34368G(null);
    }

    /* renamed from: m */
    public final RKCloudConferenceEngine m34413m(String channel, String rongke_token, boolean autoJoin) {
        C6335d.m22919d().m23008u().mo22909i(f29633h, "initializeEngine...");
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String name = AccountManager.m97946E().m97969F().getName();
        RKCloudConferenceEngine rKCloudConferenceEngineM154517c = C37593d.m154517c(channel, new c());
        RKEngineConfig.Builder builder = new RKEngineConfig.Builder();
        builder.setContext(this.f29638c);
        builder.setUserId(puid);
        builder.setUserName(name);
        builder.setPassword(rongke_token);
        builder.setRoomId(channel);
        builder.setLogDebug(true);
        builder.setHost(C41199a.f149532e);
        rKCloudConferenceEngineM154517c.init(builder.build(), new a(rKCloudConferenceEngineM154517c, autoJoin, channel));
        return rKCloudConferenceEngineM154517c;
    }

    /* renamed from: o */
    public void m34415o(boolean autoInvite, String channel, String token) {
        C6335d.m22919d().m23008u().mo22909i(f29633h, "joinChannelAndInvite...mEngine");
        this.f29639d = autoInvite;
        this.f29636a = channel;
        this.f29637b = token;
        m34416p();
    }
}
