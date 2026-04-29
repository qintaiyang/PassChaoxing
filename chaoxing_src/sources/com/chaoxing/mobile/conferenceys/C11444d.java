package com.chaoxing.mobile.conferenceys;

import android.content.Context;
import android.hardware.Camera;
import android.media.AudioManager;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.conferenceys.views.LessonRootView;
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKCloudMeetingRole;
import com.rongkecloud.multiVoice.RKCloudMeetingType;
import com.rongkecloud.multiVoice.RKCloudVMRslType;
import com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack;
import com.rongkecloud.sdkbase.RKCloud;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferenceys.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11444d {

    /* renamed from: A */
    public static String f39008A = null;

    /* renamed from: B */
    public static boolean f39009B = false;

    /* renamed from: v */
    public static final String f39010v = "ChaoXingConference";

    /* renamed from: w */
    public static C11444d f39011w;

    /* renamed from: x */
    public static RelativeLayout f39012x;

    /* renamed from: y */
    public static String f39013y;

    /* renamed from: z */
    public static String f39014z;

    /* renamed from: b */
    public Context f39016b;

    /* renamed from: c */
    public WindowManager f39017c;

    /* renamed from: d */
    public WindowManager.LayoutParams f39018d;

    /* renamed from: i */
    public int f39023i;

    /* renamed from: j */
    public int f39024j;

    /* renamed from: k */
    public int f39025k;

    /* renamed from: l */
    public int f39026l;

    /* renamed from: m */
    public LessonRootView f39027m;

    /* renamed from: a */
    public List<InterfaceC11441a> f39015a = new ArrayList();

    /* renamed from: e */
    public int f39019e = 0;

    /* renamed from: f */
    public int f39020f = 0;

    /* renamed from: g */
    public int f39021g = 0;

    /* renamed from: h */
    public int f39022h = 0;

    /* renamed from: n */
    public boolean f39028n = true;

    /* renamed from: o */
    public boolean f39029o = false;

    /* renamed from: p */
    public boolean f39030p = false;

    /* renamed from: q */
    public boolean f39031q = false;

    /* renamed from: r */
    public int f39032r = -1;

    /* renamed from: s */
    public Handler f39033s = new Handler();

    /* renamed from: t */
    public RKCloudMeetingStateCallBack f39034t = new a();

    /* renamed from: u */
    public int f39035u = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.d$a */
    public class a implements RKCloudMeetingStateCallBack {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferenceys.d$a$a, reason: collision with other inner class name */
        public class RunnableC42082a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$state;
            final /* synthetic */ int val$stateReason;

            public RunnableC42082a(final int val$state, final int val$stateReason) {
                this.val$state = val$state;
                this.val$stateReason = val$stateReason;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11444d.this.m43919l(this.val$state, this.val$stateReason);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onCallStateCallback(int state, int stateReason) {
            C11444d.this.f39033s.post(new RunnableC42082a(state, stateReason));
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfControlResultCallBack(int action, int resultcode) {
            if (C11444d.this.f39015a == null || C11444d.this.f39015a.isEmpty()) {
                return;
            }
            for (InterfaceC11441a interfaceC11441a : C11444d.this.f39015a) {
                if (interfaceC11441a != null) {
                    interfaceC11441a.mo41542c(action, resultcode);
                }
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfMemberStateChangeCallBack(String account, int state) {
            if (C11444d.this.f39015a == null || C11444d.this.f39015a.isEmpty()) {
                return;
            }
            for (InterfaceC11441a interfaceC11441a : C11444d.this.f39015a) {
                if (interfaceC11441a != null) {
                    interfaceC11441a.mo41540a(account, state);
                }
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateChangeCallBack(int state) {
            if (C11444d.this.f39015a == null || C11444d.this.f39015a.isEmpty()) {
                return;
            }
            for (InterfaceC11441a interfaceC11441a : C11444d.this.f39015a) {
                if (interfaceC11441a != null) {
                    interfaceC11441a.mo41543d(state);
                }
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateSYNCallBack() {
            if (C11444d.this.f39015a == null || C11444d.this.f39015a.isEmpty()) {
                return;
            }
            for (InterfaceC11441a interfaceC11441a : C11444d.this.f39015a) {
                if (interfaceC11441a != null) {
                    interfaceC11441a.mo41544e();
                }
            }
        }
    }

    /* renamed from: a */
    public void m43912a() {
        this.f39028n = false;
        try {
            AudioManager audioManager = (AudioManager) this.f39016b.getSystemService("audio");
            if (audioManager == null || !audioManager.isSpeakerphoneOn()) {
                return;
            }
            audioManager.setSpeakerphoneOn(false);
            audioManager.setStreamVolume(0, this.f39035u, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m43913b() {
        this.f39028n = true;
        try {
            AudioManager audioManager = (AudioManager) this.f39016b.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setMode(2);
                this.f39035u = audioManager.getStreamVolume(0);
            }
            if (audioManager == null || audioManager.isSpeakerphoneOn()) {
                return;
            }
            audioManager.setSpeakerphoneOn(true);
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m43919l(int state, int stateReason) {
        if (state == 1) {
            m43920m("", true);
            return;
        }
        if (state == 3 || state == 4) {
            if (2 == RKCloudMeetingType.MEETING_TYPE_VIDEO.getMeetingType() && state == 3) {
                m43913b();
                m43916g();
                List<InterfaceC11441a> list = this.f39015a;
                if (list != null && !list.isEmpty()) {
                    for (InterfaceC11441a interfaceC11441a : this.f39015a) {
                        if (interfaceC11441a != null) {
                            interfaceC11441a.mo41545f(true);
                        }
                    }
                }
            }
            List<InterfaceC11441a> list2 = this.f39015a;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            for (InterfaceC11441a interfaceC11441a2 : this.f39015a) {
                if (interfaceC11441a2 != null) {
                    interfaceC11441a2.mo41541b(state, stateReason);
                }
            }
        }
    }

    /* renamed from: m */
    public final void m43920m(String str, boolean z11) {
        this.f39028n = false;
        this.f39029o = false;
        this.f39031q = false;
        if (z11) {
            if (m43915f()) {
                this.f39032r = m43918i() ? 1 : 0;
            } else {
                this.f39032r = -1;
            }
        }
    }

    /* renamed from: j */
    public static C11444d m43907j(Context context) {
        if (f39011w == null) {
            f39011w = new C11444d(context);
        }
        return f39011w;
    }

    /* renamed from: k */
    public static String m43908k() {
        return f39013y;
    }

    /* renamed from: u */
    public static void m43909u(boolean isManagerUser) {
        f39009B = isManagerUser;
    }

    /* renamed from: w */
    public static void m43910w(String transmitUrl) {
        f39008A = transmitUrl;
    }

    /* renamed from: x */
    public static void m43911x(String mInviteCode) {
        f39014z = mInviteCode;
    }

    /* renamed from: e */
    public void m43914e(InterfaceC11441a meetingStateListener) {
        if (meetingStateListener != null) {
            this.f39015a.add(meetingStateListener);
        }
    }

    /* renamed from: f */
    public boolean m43915f() {
        return this.f39016b.getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    /* renamed from: g */
    public final void m43916g() {
        this.f39027m.removeAllViews();
        this.f39017c.getDefaultDisplay().getMetrics(new DisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (RKCloudMeeting.rkCloudMeetingManager.getRemoteRenderer() != null) {
            this.f39027m.m43930a(RKCloudMeeting.rkCloudMeetingManager.getRemoteRenderer(), layoutParams);
        }
    }

    /* renamed from: h */
    public void m43917h(final String roomId, boolean isManagerUser) {
        RelativeLayout relativeLayout = f39012x;
        if (relativeLayout != null) {
            relativeLayout.setKeepScreenOn(true);
        }
        RKCloudMeeting.rkCloudMeetingManager.dial(roomId, isManagerUser ? RKCloudMeetingRole.RKMEETING_ROLE_HOST : RKCloudMeetingRole.RKMEETING_ROLE_GUEST, RKCloudMeetingType.MEETING_TYPE_VIDEO, RKCloudVMRslType.VIDEO_MEETING_RSL_720, this.f39034t);
    }

    /* renamed from: n */
    public void m43921n(String meetingRoomId, String account, boolean isKick) {
        RKCloudMeeting.rkCloudMeetingManager.kickOut(meetingRoomId, account, isKick);
    }

    /* renamed from: o */
    public void m43922o(String meetingRoomId, String account, boolean mainLectureFlag) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mainLectureFlag) {
            C22775j0.m91371j(this.f39016b, "MEETTING_MAIN_LECTURE_NUM", account);
        } else {
            C22775j0.m91372k(this.f39016b, "MEETTING_MAIN_LECTURE_NUM");
        }
        RKCloudMeeting.rkCloudMeetingManager.lookVideo(meetingRoomId, account, mainLectureFlag);
    }

    /* renamed from: p */
    public void m43923p() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        RKCloudMeeting.rkCloudMeetingManager.hangup();
        this.f39027m.removeAllViews();
        List<InterfaceC11441a> list = this.f39015a;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC11441a interfaceC11441a : this.f39015a) {
                if (interfaceC11441a != null) {
                    interfaceC11441a.mo41545f(false);
                }
            }
        }
        f39013y = "";
        f39008A = "";
        f39014z = "";
        f39009B = false;
        C22775j0.m91372k(this.f39016b, "MEETTING_MAIN_LECTURE_NUM");
    }

    /* renamed from: q */
    public void m43924q(String meetingRoomId, boolean isMuteMeetingAudio) {
        RKCloudMeeting.rkCloudMeetingManager.meetingMute(meetingRoomId, isMuteMeetingAudio);
    }

    /* renamed from: r */
    public void m43925r(String meetingRoomId, boolean isMute, RKCloudMeetingMuteType muteType, String account) {
        RKCloudMeeting.rkCloudMeetingManager.mute(meetingRoomId, isMute, muteType, account);
    }

    /* renamed from: s */
    public void m43926s(String meetingRoomId, boolean isMuteMeetingVideo) {
        RKCloudMeeting.rkCloudMeetingManager.lookVideo(meetingRoomId, RKCloud.getUserName(), isMuteMeetingVideo);
    }

    /* renamed from: t */
    public void m43927t(InterfaceC11441a meetingStateListener) {
        if (meetingStateListener != null) {
            this.f39015a.remove(meetingStateListener);
        }
    }

    /* renamed from: v */
    public void m43928v(String meetingRoomId) {
        f39013y = meetingRoomId;
    }

    /* renamed from: y */
    public void m43929y(LessonRootView mMeetingLayout) {
        this.f39027m = mMeetingLayout;
    }

    public C11444d(Context context) {
        this.f39016b = context;
        this.f39017c = (WindowManager) context.getSystemService("window");
        this.f39017c.getDefaultDisplay().getMetrics(new DisplayMetrics());
        int i11 = (int) ((r5.widthPixels * 0.8d) / 3.0d);
        this.f39023i = i11;
        this.f39024j = (i11 * 4) / 3;
        this.f39025k = 30;
        this.f39026l = 10;
    }

    /* renamed from: i */
    public boolean m43918i() {
        if (!m43915f() || Camera.getNumberOfCameras() <= 1) {
            return false;
        }
        return true;
    }
}
