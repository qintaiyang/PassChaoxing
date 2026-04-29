package com.chaoxing.mobile.conferencesw;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import cg.InterfaceC3188a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24192k;
import com.fanzhou.util.C26103i;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import io.agora.rtc2.ChannelMediaOptions;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineEx;
import io.agora.rtc2.video.VideoCanvas;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1084xf.C41382a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CmdMeetRtcBroadcastScreenActivity extends BaseActivity {

    /* renamed from: A */
    public static final String f36991A = "rtc_screen_token";

    /* renamed from: B */
    public static final String f36992B = "rtm_video_token";

    /* renamed from: C */
    public static final String f36993C = "rongke_token";

    /* renamed from: D */
    public static final String f36994D = "channel";

    /* renamed from: E */
    public static final String f36995E = "shareUid";

    /* renamed from: F */
    public static final String f36996F = "sdk_type";

    /* renamed from: G */
    public static final String f36997G = "1";

    /* renamed from: H */
    public static final String f36998H = "uid";

    /* renamed from: I */
    public static final String f36999I = "from";

    /* renamed from: J */
    public static final int f37000J = 102;

    /* renamed from: K */
    public static boolean f37001K = false;

    /* renamed from: L */
    public static final int f37002L = 300;

    /* renamed from: w */
    public static final String f37003w = "CmdMeetRtcBroadcastScreenActivity";

    /* renamed from: x */
    public static final String f37004x = "lock";

    /* renamed from: y */
    public static final String f37005y = "rtc_appid";

    /* renamed from: z */
    public static final String f37006z = "rtc_video_token";

    /* renamed from: a */
    public ImageView f37007a;

    /* renamed from: b */
    public ImageView f37008b;

    /* renamed from: c */
    public TextView f37009c;

    /* renamed from: d */
    public TextView f37010d;

    /* renamed from: e */
    public TextView f37011e;

    /* renamed from: f */
    public LinearLayout f37012f;

    /* renamed from: g */
    public LinearLayout f37013g;

    /* renamed from: h */
    public View f37014h;

    /* renamed from: i */
    public String f37015i;

    /* renamed from: j */
    public String f37016j;

    /* renamed from: k */
    public String f37017k;

    /* renamed from: l */
    public String f37018l;

    /* renamed from: m */
    public String f37019m;

    /* renamed from: n */
    public int f37020n;

    /* renamed from: p */
    public String f37022p;

    /* renamed from: q */
    public String f37023q;

    /* renamed from: r */
    public String f37024r;

    /* renamed from: s */
    public RtcEngineEx f37025s;

    /* renamed from: u */
    public C10915j f37027u;

    /* renamed from: o */
    public int f37021o = LessonOnlineManager.f37142Z1;

    /* renamed from: t */
    public final Observer<UserStatusData> f37026t = new C10907b();

    /* renamed from: v */
    public final ValueAnimator f37028v = new ValueAnimator();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$a */
    public class C10906a implements Observer<List<UserStatusData>> {
        public C10906a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<UserStatusData> userStatusData) {
            CmdMeetRtcBroadcastScreenActivity.this.m41588A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$b */
    public class C10907b implements Observer<UserStatusData> {
        public C10907b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UserStatusData statusData) {
            if (statusData != null) {
                View view = CmdMeetRtcBroadcastScreenActivity.this.f37014h;
                boolean z11 = view != null && view.getVisibility() == 0;
                boolean zContainStatus = statusData.containStatus(16);
                C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, "DESK_SHARE_PAUSE:" + zContainStatus);
                if (!zContainStatus) {
                    C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, "DESK_SHARE_PAUSE:statusData null");
                    if (z11) {
                        C6784m.m24779o(CmdMeetRtcBroadcastScreenActivity.this.f37014h, false);
                        return;
                    }
                    return;
                }
                if (z11) {
                    return;
                }
                View view2 = CmdMeetRtcBroadcastScreenActivity.this.f37014h;
                if (view2 != null) {
                    TextView textView = (TextView) view2.findViewById(C8207R.id.tv_tip);
                    C6784m.m24777m(textView, statusData.getSharePauseTip());
                    C6784m.m24779o(textView, !LessonOnlineManager.m41729V3().f37285s1);
                }
                C6784m.m24779o(CmdMeetRtcBroadcastScreenActivity.this.f37014h, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$c */
    public class C10908c implements Observer<ContactPersonInfo> {
        public C10908c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ContactPersonInfo personInfo) {
            if (personInfo != null) {
                C6784m.m24777m(CmdMeetRtcBroadcastScreenActivity.this.f37011e, personInfo.getName() + "的屏幕广播");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$d */
    public class RunnableC10909d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ViewGroup val$videoView;

        public RunnableC10909d(final ViewGroup val$videoView) {
            this.val$videoView = val$videoView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$videoView.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.val$videoView.getParent()).removeAllViews();
            }
            CmdMeetRtcBroadcastScreenActivity.this.f37013g.removeAllViews();
            CmdMeetRtcBroadcastScreenActivity.this.f37013g.addView(this.val$videoView);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$e */
    public class DialogInterfaceOnClickListenerC10910e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10910e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$f */
    public class DialogInterfaceOnClickListenerC10911f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10911f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            CmdMeetRtcBroadcastScreenActivity.this.m41596z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$g */
    public class C10912g implements InterfaceC3188a<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f37034a;

        /* renamed from: b */
        public final /* synthetic */ String f37035b;

        /* renamed from: c */
        public final /* synthetic */ String f37036c;

        @Override // cg.InterfaceC3188a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Boolean data) {
            CmdMeetRtcBroadcastScreenActivity cmdMeetRtcBroadcastScreenActivity = CmdMeetRtcBroadcastScreenActivity.this;
            if (cmdMeetRtcBroadcastScreenActivity.m41592j5(this.f37034a, cmdMeetRtcBroadcastScreenActivity.f37027u)) {
                ChannelMediaOptions channelMediaOptions = new ChannelMediaOptions();
                Boolean bool = Boolean.TRUE;
                channelMediaOptions.autoSubscribeAudio = bool;
                channelMediaOptions.autoSubscribeVideo = bool;
                Boolean bool2 = Boolean.FALSE;
                channelMediaOptions.publishCameraTrack = bool2;
                channelMediaOptions.publishMicrophoneTrack = bool2;
                channelMediaOptions.enableAudioRecordingOrPlayout = bool2;
                channelMediaOptions.clientRoleType = 1;
                channelMediaOptions.channelProfile = 1;
                C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, CmdMeetRtcBroadcastScreenActivity.this.f37020n + " = rtc_video_token = " + this.f37035b);
                CmdMeetRtcBroadcastScreenActivity.this.f37025s.joinChannel(this.f37036c, this.f37035b, C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid()), channelMediaOptions);
            }
        }

        public C10912g(final String val$rtc_appid, final String val$channel, final String val$rtc_video_token) {
            this.f37034a = val$rtc_appid;
            this.f37035b = val$channel;
            this.f37036c = val$rtc_video_token;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$h */
    public class C10913h implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f37038a;

        public C10913h(final float val$tY) {
            this.f37038a = val$tY;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            CmdMeetRtcBroadcastScreenActivity.this.f37012f.setTranslationY(-fFloatValue);
            if (fFloatValue == this.f37038a) {
                CmdMeetRtcBroadcastScreenActivity.this.f37012f.setVisibility(8);
                CmdMeetRtcBroadcastScreenActivity.this.m41582s5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$i */
    public class C10914i implements ValueAnimator.AnimatorUpdateListener {
        public C10914i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator animation) {
            float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
            CmdMeetRtcBroadcastScreenActivity.this.f37012f.setTranslationY(-fFloatValue);
            if (fFloatValue == 0.0f) {
                CmdMeetRtcBroadcastScreenActivity.this.m41586x5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$j */
    public class C10915j extends IRtcEngineEventHandler {
        public C10915j() {
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onError(int err) {
            super.onError(err);
            C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, "onError = " + err);
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserEnableLocalVideo(int uid, boolean enabled) {
            C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, uid + "onUserEnableLocalVideo = " + enabled);
            if (C11350s1.m43560d0(uid) && enabled) {
                RelativeLayout relativeLayout = new RelativeLayout(CmdMeetRtcBroadcastScreenActivity.this);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
                relativeLayout.setLayoutParams(layoutParams);
                TextureView textureViewCreateTextureView = RtcEngine.CreateTextureView(CmdMeetRtcBroadcastScreenActivity.this);
                if (textureViewCreateTextureView != null) {
                    CmdMeetRtcBroadcastScreenActivity.this.f37025s.setupRemoteVideo(new VideoCanvas(textureViewCreateTextureView, 2, uid));
                    relativeLayout.removeAllViews();
                    relativeLayout.addView(textureViewCreateTextureView);
                    CmdMeetRtcBroadcastScreenActivity.this.f37025s.muteRemoteVideoStream(uid, !enabled);
                    CmdMeetRtcBroadcastScreenActivity.this.m41589g5(relativeLayout);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity$k */
    public class C10916k implements LessonOnlineManager.InterfaceC10943b5 {

        /* renamed from: a */
        public int f37042a;

        public C10916k(int sdkType) {
            this.f37042a = sdkType;
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: B2 */
        public void mo33182B2() {
            C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, " onStartScreenShareSuccess..");
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: b8 */
        public void mo33197b8() {
            C6335d.m22919d().m23008u().mo22909i(CmdMeetRtcBroadcastScreenActivity.f37003w, " onJoinSuccess.. ");
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: Q2 */
        public void mo33188Q2(int uid) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: V4 */
        public void mo33191V4(int action) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: d3 */
        public void mo33198d3(String time) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        public void onMemberCountUpdated(int count) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: q7 */
        public void mo33204q7(String id2) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: z3 */
        public void mo33211z3(String id2) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: H7 */
        public void mo33183H7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: J6 */
        public void mo33184J6() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: M8 */
        public void mo33185M8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: N4 */
        public void mo33186N4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: O3 */
        public void mo33187O3() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: S4 */
        public void mo33189S4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: S5 */
        public void mo33190S5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: W */
        public void mo33192W() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: W8 */
        public void mo33193W8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: X8 */
        public void mo33194X8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: Z4 */
        public void mo33195Z4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: b7 */
        public void mo33196b7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: d7 */
        public void mo33199d7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: k5 */
        public void mo33200k5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: l6 */
        public void mo33201l6() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: n7 */
        public void mo33202n7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: p5 */
        public void mo33203p5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: r5 */
        public void mo33206r5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: u2 */
        public void mo33207u2() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: u4 */
        public void mo33208u4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: v2 */
        public void mo33209v2() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: z7 */
        public void mo33212z7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        public void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int i11) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: q8 */
        public void mo33205q8(int state, boolean isSelf) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: w7 */
        public void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData) {
        }
    }

    private void initView() {
        this.f37012f = (LinearLayout) findViewById(C8207R.id.appBarLayout);
        this.f37007a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f37009c = (TextView) findViewById(C8207R.id.tv_tile);
        this.f37010d = (TextView) findViewById(C8207R.id.tv_leave);
        this.f37013g = (LinearLayout) findViewById(C8207R.id.rl_video);
        this.f37008b = (ImageView) findViewById(C8207R.id.iv_orientation);
        this.f37011e = (TextView) findViewById(C8207R.id.tv_share_name);
        View viewFindViewById = findViewById(C8207R.id.ll_share_pause);
        this.f37014h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        if (TextUtils.equals(this.f37016j, "1")) {
            this.f37007a.setVisibility(8);
            this.f37010d.setVisibility(8);
        }
        this.f37007a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CmdMeetRtcBroadcastScreenActivity.m41571T4(this.f38267a, view);
            }
        });
        this.f37010d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CmdMeetRtcBroadcastScreenActivity.m41574X4(this.f38269a, view);
            }
        });
        this.f37008b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CmdMeetRtcBroadcastScreenActivity.m41573W4(this.f38273a, view);
            }
        });
        EventBus.getDefault().register(this);
    }

    /* renamed from: n5 */
    private void m41581n5() {
        if (this.f37012f.getVisibility() == 0 || this.f37028v.isRunning()) {
            if (this.f37028v.isRunning()) {
                this.f37028v.cancel();
            }
            float fAbs = Math.abs(this.f37012f.getHeight() + this.f37012f.getTranslationY());
            this.f37028v.removeAllUpdateListeners();
            this.f37028v.setFloatValues(0.0f, fAbs);
            this.f37028v.setDuration((long) ((this.f37012f.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C10913h(fAbs));
            this.f37028v.start();
        }
    }

    /* renamed from: w5 */
    private void m41585w5() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getString(C8207R.string.course_online_sure_to_leave));
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10910e());
        dialogC8106g.m31026K(C8207R.string.course_online_leave, new DialogInterfaceOnClickListenerC10911f()).show();
    }

    /* renamed from: y5 */
    private void m41587y5(boolean fullSceen) {
        if (this.f37028v.isRunning()) {
            return;
        }
        if (fullSceen) {
            m41581n5();
            m41594q5(false);
        } else {
            m41584v5();
            m41594q5(true);
        }
    }

    /* renamed from: g5 */
    public final void m41589g5(ViewGroup videoView) {
        if (videoView != null) {
            C6335d.m22919d().m23008u().mo22909i(f37003w, "addVideoView 屏幕广播 = ");
            runOnUiThread(new RunnableC10909d(videoView));
        }
    }

    /* renamed from: i5 */
    public final void m41591i5(String rtc_appid, String rtc_video_token, String rtm_video_token, String rtc_screen_token, String rongke_token, String channel) {
        this.f37027u = new C10915j();
        if (this.f37021o == LessonOnlineManager.f37142Z1) {
            LessonOnlineManager.m41732W3(this).m42006X1(new C10916k(LessonOnlineManager.f37142Z1));
            LessonOnlineManager.m41732W3(this).m42071e5(rtc_appid, rtc_video_token, rtm_video_token, rtc_screen_token, rongke_token, channel, 0, 0, 0, "", "", 0, "");
            LessonOnlineManager.m41732W3(this).m42201t2(7, LessonOnlineManager.f37142Z1);
        } else {
            try {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                LessonOnlineManager.m41732W3(this).m42071e5(rtc_appid, rtc_video_token, rtm_video_token, rtc_screen_token, null, channel, 0, 0, 0, "", C8560b.f28086W, Integer.parseInt(puid), "");
                LessonOnlineManager.m41732W3(this).m42237x2(LessonOnlineManager.f37141Y1, puid, new C10912g(rtc_appid, channel, rtc_video_token));
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (TextUtils.equals(this.f37016j, "1")) {
            return;
        }
        LessonOnlineManager.m41729V3().m42111i9();
        super.onBackPressed();
    }

    /* renamed from: q5 */
    public final void m41594q5(boolean show) {
        if (this.f37013g.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.f37013g.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).setMargins(0, 0, 0, show ? m41593l5(55.0f) : 0);
            }
        }
    }

    /* renamed from: u5 */
    public final void m41595u5() {
        try {
            RtcEngineEx rtcEngineEx = this.f37025s;
            if (rtcEngineEx != null) {
                rtcEngineEx.removeHandler(this.f37027u);
                this.f37025s.leaveChannel();
                RtcEngine.destroy();
                this.f37025s = null;
                this.f37027u = null;
                C6335d.m22919d().m23008u().mo22907e(f37003w, "leaveChannel mRtcEngine null");
            }
            LessonOnlineManager.m41729V3().m41823A5();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f37003w, e11);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m41571T4(CmdMeetRtcBroadcastScreenActivity cmdMeetRtcBroadcastScreenActivity, View view) {
        cmdMeetRtcBroadcastScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        cmdMeetRtcBroadcastScreenActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m41573W4(CmdMeetRtcBroadcastScreenActivity cmdMeetRtcBroadcastScreenActivity, View view) {
        cmdMeetRtcBroadcastScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        cmdMeetRtcBroadcastScreenActivity.m41579f3();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m41574X4(CmdMeetRtcBroadcastScreenActivity cmdMeetRtcBroadcastScreenActivity, View view) {
        cmdMeetRtcBroadcastScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        cmdMeetRtcBroadcastScreenActivity.m41585w5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m41575a5(CmdMeetRtcBroadcastScreenActivity cmdMeetRtcBroadcastScreenActivity, DialogInterface dialogInterface, int i11) {
        cmdMeetRtcBroadcastScreenActivity.getClass();
        cmdMeetRtcBroadcastScreenActivity.startActivityForResult(C33328b.m135102b(cmdMeetRtcBroadcastScreenActivity), 102);
    }

    /* renamed from: f3 */
    private void m41579f3() {
        if (getRequestedOrientation() == 0) {
            setRequestedOrientation(1);
            m41587y5(false);
        } else {
            setRequestedOrientation(0);
            m41587y5(true);
        }
    }

    private void initData() {
        C24192k.m98527i(this).m98530k(f37003w, String.valueOf(this.f37020n)).observe(this, new C10908c());
        if (getIntent() != null && TypedValues.Custom.S_FLOAT.equals(getIntent().getStringExtra("from"))) {
            return;
        }
        m41591i5(this.f37017k, this.f37018l, this.f37022p, this.f37023q, this.f37024r, this.f37019m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m41582s5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
    }

    /* renamed from: t5 */
    private void m41583t5() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f37016j = intent.getStringExtra("lock");
            this.f37017k = intent.getStringExtra(f37005y);
            this.f37018l = intent.getStringExtra(f37006z);
            this.f37019m = intent.getStringExtra("channel");
            this.f37020n = intent.getIntExtra(f36995E, 0);
            this.f37021o = intent.getIntExtra("sdk_type", LessonOnlineManager.f37142Z1);
            this.f37022p = intent.getStringExtra(f36992B);
            this.f37023q = intent.getStringExtra(f36991A);
            this.f37024r = intent.getStringExtra(f36993C);
            if (TextUtils.equals(this.f37016j, "1")) {
                C8121c.m31110c(this).m31129n(false);
            }
        }
    }

    /* renamed from: v5 */
    private void m41584v5() {
        m41586x5();
        if (this.f37012f.getVisibility() == 0 && !this.f37028v.isRunning()) {
            return;
        }
        if (this.f37028v.isRunning()) {
            this.f37028v.cancel();
        }
        this.f37012f.setVisibility(0);
        float fAbs = Math.abs(this.f37012f.getTranslationY());
        this.f37028v.removeAllUpdateListeners();
        this.f37028v.setFloatValues(fAbs, 0.0f);
        this.f37028v.setDuration((long) ((this.f37012f.getHeight() / 300.0f) * fAbs)).addUpdateListener(new C10914i());
        this.f37028v.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m41586x5() {
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).show(WindowInsetsCompat.Type.statusBars());
    }

    /* renamed from: A5 */
    public final void m41588A5() {
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G != null) {
            C6335d.m22919d().m23008u().mo22909i(f37003w, "screenShareData onChanged->" + userStatusDataM43569G.mUid);
            ViewGroup viewGroup = userStatusDataM43569G.mView;
            if (viewGroup != null) {
                m41589g5(viewGroup);
            }
            if (this.f37021o == LessonOnlineManager.f37142Z1 && LessonOnlineManager.m41729V3().m41840C4() != null) {
                int i11 = userStatusDataM43569G.mUid - C11350s1.f38502r;
                LessonOnlineManager.m41729V3().m41840C4().m43511j(i11 + "", true);
            }
            userStatusDataM43569G.getLiveDataStatus().removeObserver(this.f37026t);
            userStatusDataM43569G.getLiveDataStatus().observe(this, this.f37026t);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m41590h5() {
        if (!C33328b.m135101a(this)) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24883z(C8207R.string.alert_message_float_window_permission_lesson).m24862G(C8207R.string.alert_cancel_float_window_permission_lesson, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    CmdMeetRtcBroadcastScreenActivity.m41572U4(dialogInterface, i11);
                }
            }).m24867L(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    CmdMeetRtcBroadcastScreenActivity.m41575a5(this.f38201a, dialogInterface, i11);
                }
            }).setCancelable(false);
            customerDialog.show();
        }
    }

    /* renamed from: j5 */
    public boolean m41592j5(String rtc_appid, IRtcEngineEventHandler handler) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f37003w, rtc_appid + " = createRtcEngine SdkVersion = " + RtcEngine.getSdkVersion());
            RtcEngineConfig rtcEngineConfig = new RtcEngineConfig();
            rtcEngineConfig.mContext = this;
            rtcEngineConfig.mAppId = rtc_appid;
            rtcEngineConfig.mChannelProfile = 1;
            rtcEngineConfig.mAudioScenario = Constants.AudioScenario.getValue(Constants.AudioScenario.GAME_STREAMING);
            rtcEngineConfig.mEventHandler = handler;
            this.f37025s = (RtcEngineEx) RtcEngine.create(rtcEngineConfig);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: l5 */
    public int m41593l5(float dpValue) {
        return (int) ((dpValue * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 102 && Build.VERSION.SDK_INT >= 23 && !C33328b.m135101a(this)) {
            C6518a.m23606k(this, getString(C8207R.string.alert_window_permission_denied)).m23623s();
        }
    }

    @Subscribe
    public void onCmdUndBroadcastScreenEvent(C41382a event) {
        m41596z5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cmd_meet_rtc_broadcast_screen);
        Window window = getWindow();
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        m41583t5();
        initView();
        initData();
        m41590h5();
        f37001K = true;
        C11350s1.m43545A().m43616w().observe(this, new C10906a());
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f37001K = false;
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        m41588A5();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: z5 */
    public void m41596z5() {
        C6335d.m22919d().m23008u().mo22909i(f37003w, "unBroadcastScreen...");
        m41595u5();
        finish();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m41572U4(DialogInterface dialogInterface, int i11) {
    }
}
