package com.chaoxing.mobile.meeting;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKCloudMeetingRole;
import com.rongkecloud.multiVoice.RKCloudMeetingType;
import com.rongkecloud.multiVoice.RKCloudVMRslType;
import com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack;
import com.rongkecloud.sdkbase.RKCloud;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.meeting.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17145l {

    /* renamed from: q */
    public static C17145l f61235q;

    /* renamed from: r */
    public static RelativeLayout f61236r;

    /* renamed from: s */
    public static String f61237s;

    /* renamed from: t */
    public static String f61238t;

    /* renamed from: u */
    public static String f61239u;

    /* renamed from: v */
    public static boolean f61240v;

    /* renamed from: a */
    public InterfaceC17142i f61241a;

    /* renamed from: b */
    public Context f61242b;

    /* renamed from: c */
    public WindowManager f61243c;

    /* renamed from: d */
    public WindowManager.LayoutParams f61244d;

    /* renamed from: i */
    public int f61249i;

    /* renamed from: j */
    public int f61250j;

    /* renamed from: k */
    public int f61251k;

    /* renamed from: l */
    public int f61252l;

    /* renamed from: m */
    public SurfaceView f61253m;

    /* renamed from: n */
    public RelativeLayout f61254n;

    /* renamed from: e */
    public int f61245e = 0;

    /* renamed from: f */
    public int f61246f = 0;

    /* renamed from: g */
    public int f61247g = 0;

    /* renamed from: h */
    public int f61248h = 0;

    /* renamed from: o */
    public RKCloudMeetingStateCallBack f61255o = new a();

    /* renamed from: p */
    public int f61256p = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.l$a */
    public class a implements RKCloudMeetingStateCallBack {
        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onCallStateCallback(int state, int stateReason) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (state == 3 || state == 4) {
                if (2 == RKCloudMeetingType.MEETING_TYPE_VIDEO.getMeetingType() && state == 3) {
                    C17145l.this.f61253m = RKCloudMeeting.rkCloudMeetingManager.getRemoteRenderer();
                    C17145l.this.m66465b();
                }
                if (C17145l.m66428A()) {
                    C17145l.this.m66463P();
                } else {
                    C17145l.this.m66468w();
                }
                if (state == 4 && stateReason != 9 && !C17145l.m66428A() && C17145l.this.f61241a != null) {
                    C17145l.this.f61241a.mo66395b(state, stateReason);
                }
                if (C17145l.m66428A() && state == 4) {
                    C17145l.this.m66454D();
                }
            }
        }

        public a() {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfControlResultCallBack(int action, int resultcode) {
            if (C17145l.this.f61241a != null) {
                C17145l.this.f61241a.mo66396c(action, resultcode);
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfMemberStateChangeCallBack(String account, int state) {
            if (C17145l.this.f61241a != null) {
                C17145l.this.f61241a.mo66394a(account, state);
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateChangeCallBack(int state) {
            if (C17145l.this.f61241a != null) {
                C17145l.this.f61241a.mo66397d(state);
            }
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateSYNCallBack() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.l$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (C17145l.this.f61244d == null) {
                return false;
            }
            int action = event.getAction();
            if (action == 0) {
                C17145l c17145l = C17145l.this;
                c17145l.f61247g = c17145l.f61245e = (int) event.getRawX();
                C17145l c17145l2 = C17145l.this;
                c17145l2.f61248h = c17145l2.f61246f = (int) event.getRawY();
            } else if (1 == action) {
                int rawX = ((int) event.getRawX()) - C17145l.this.f61247g;
                int rawY = ((int) event.getRawY()) - C17145l.this.f61248h;
                if (Math.abs(rawX) > 5 || Math.abs(rawY) > 5) {
                    return true;
                }
            } else if (2 == action) {
                int rawX2 = ((int) event.getRawX()) - C17145l.this.f61245e;
                int rawY2 = ((int) event.getRawY()) - C17145l.this.f61246f;
                C17145l.this.f61244d.x -= rawX2;
                C17145l.this.f61244d.y += rawY2;
                C17145l.this.f61243c.updateViewLayout(C17145l.f61236r, C17145l.this.f61244d);
                C17145l.this.f61245e = (int) event.getRawX();
                C17145l.this.f61246f = (int) event.getRawY();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.l$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f61259a;

        public c(final Context val$mContext) {
            this.f61259a = val$mContext;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C26117w.m106867s(C17145l.f61237s)) {
                C17145l.this.m66458H();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                C17143j.m66417c(this.f61259a, C17145l.f61237s, C17145l.f61238t, C17145l.f61239u, puid, puid, C17145l.f61240v);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: I */
    public final synchronized void m66459I(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeAllViews();
        }
    }

    /* renamed from: A */
    public static boolean m66428A() {
        return f61236r != null;
    }

    /* renamed from: J */
    public static void m66429J(boolean isManagerUser) {
        f61240v = isManagerUser;
    }

    /* renamed from: M */
    public static void m66430M(String transmitUrl) {
        f61239u = transmitUrl;
    }

    /* renamed from: N */
    public static void m66431N(String mInviteCode) {
        f61238t = mInviteCode;
    }

    /* renamed from: y */
    public static C17145l m66450y(Context context) {
        if (f61235q == null) {
            f61235q = new C17145l(context);
        }
        return f61235q;
    }

    /* renamed from: z */
    public static String m66451z() {
        return f61237s;
    }

    /* renamed from: B */
    public void m66452B(String meetingRoomId, String account, boolean isKick) {
        RKCloudMeeting.rkCloudMeetingManager.kickOut(meetingRoomId, account, isKick);
    }

    /* renamed from: C */
    public void m66453C(String meetingRoomId, String account, boolean mainLectureFlag) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mainLectureFlag) {
            C22775j0.m91371j(this.f61242b, "MEETTING_MAIN_LECTURE_NUM", account);
        } else {
            C22775j0.m91372k(this.f61242b, "MEETTING_MAIN_LECTURE_NUM");
        }
        RKCloudMeeting.rkCloudMeetingManager.lookVideo(meetingRoomId, account, mainLectureFlag);
    }

    /* renamed from: D */
    public void m66454D() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f61254n.removeAllViews();
        this.f61253m = null;
        f61237s = "";
        f61239u = "";
        f61238t = "";
        f61240v = false;
        m66458H();
        C22775j0.m91372k(this.f61242b, "MEETTING_MAIN_LECTURE_NUM");
    }

    /* renamed from: E */
    public void m66455E(String meetingRoomId, boolean isMuteMeetingAudio) {
        RKCloudMeeting.rkCloudMeetingManager.meetingMute(meetingRoomId, isMuteMeetingAudio);
    }

    /* renamed from: F */
    public void m66456F(String meetingRoomId, boolean isMute, RKCloudMeetingMuteType muteType, String account) {
        RKCloudMeeting.rkCloudMeetingManager.mute(meetingRoomId, isMute, muteType, account);
    }

    /* renamed from: G */
    public void m66457G(String meetingRoomId, boolean isMuteMeetingVideo) {
        RKCloudMeeting.rkCloudMeetingManager.lookVideo(meetingRoomId, RKCloud.getUserName(), isMuteMeetingVideo);
    }

    /* renamed from: H */
    public void m66458H() {
        RelativeLayout relativeLayout = f61236r;
        if (relativeLayout != null) {
            relativeLayout.setKeepScreenOn(false);
            this.f61243c.removeView(f61236r);
            f61236r = null;
        }
        this.f61244d = null;
        this.f61245e = 0;
        this.f61246f = 0;
        this.f61247g = 0;
        this.f61248h = 0;
    }

    /* renamed from: K */
    public void m66460K(String meetingRoomId) {
        f61237s = meetingRoomId;
    }

    /* renamed from: L */
    public void m66461L(InterfaceC17142i meetingStateListener) {
        this.f61241a = meetingStateListener;
    }

    /* renamed from: O */
    public void m66462O(RelativeLayout mMeetingLayout) {
        this.f61254n = mMeetingLayout;
    }

    /* renamed from: P */
    public void m66463P() {
        RelativeLayout relativeLayout;
        if (this.f61253m != null && (relativeLayout = f61236r) != null) {
            relativeLayout.removeAllViews();
            this.f61253m.setZOrderMediaOverlay(true);
            this.f61253m.setBackgroundColor(-16777216);
            this.f61253m.setZOrderOnTop(true);
            f61236r.addView(this.f61253m);
        }
        this.f61243c.updateViewLayout(f61236r, this.f61244d);
    }

    /* renamed from: a */
    public void m66464a() {
        try {
            AudioManager audioManager = (AudioManager) this.f61242b.getSystemService("audio");
            if (audioManager == null || !audioManager.isSpeakerphoneOn()) {
                return;
            }
            audioManager.setSpeakerphoneOn(false);
            audioManager.setStreamVolume(0, this.f61256p, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m66465b() {
        try {
            AudioManager audioManager = (AudioManager) this.f61242b.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setMode(2);
                this.f61256p = audioManager.getStreamVolume(0);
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

    /* renamed from: u */
    public boolean m66466u() {
        return this.f61242b.getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    /* renamed from: v */
    public void m66467v(final Context mContext) {
        if (f61236r != null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f61244d = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 53;
        layoutParams.x = this.f61252l;
        layoutParams.y = this.f61251k;
        layoutParams.width = this.f61249i;
        layoutParams.height = this.f61250j;
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(mContext).inflate(C8207R.layout.layout_meeting_float, (ViewGroup) null);
        f61236r = relativeLayout;
        relativeLayout.setOnTouchListener(new b());
        f61236r.setOnClickListener(new c(mContext));
        SurfaceView surfaceView = this.f61253m;
        if (surfaceView != null && f61236r != null) {
            m66459I(surfaceView);
            f61236r.removeAllViews();
            this.f61253m.setZOrderMediaOverlay(true);
            this.f61253m.setBackgroundColor(-16777216);
            this.f61253m.setZOrderOnTop(true);
            f61236r.addView(this.f61253m);
        }
        this.f61243c.addView(f61236r, this.f61244d);
        this.f61243c.updateViewLayout(f61236r, this.f61244d);
    }

    /* renamed from: w */
    public final void m66468w() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f61243c.getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        float f11 = (float) ((i11 * 1.0d) / i12);
        if (f11 > 1.0f) {
            i11 = (int) (i12 * 1.0f);
        } else if (f11 < 1.0f) {
            i12 = (int) (i11 * 1.0f);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i12);
        layoutParams.addRule(10);
        RelativeLayout relativeLayout = this.f61254n;
        if (relativeLayout == null || this.f61253m == null) {
            return;
        }
        relativeLayout.removeAllViews();
        m66459I(this.f61253m);
        this.f61253m.setZOrderMediaOverlay(true);
        this.f61253m.setBackgroundColor(0);
        this.f61253m.setZOrderOnTop(false);
        this.f61254n.addView(this.f61253m, layoutParams);
    }

    /* renamed from: x */
    public void m66469x(final String roomId, boolean isManagerUser) {
        RelativeLayout relativeLayout = f61236r;
        if (relativeLayout != null) {
            relativeLayout.setKeepScreenOn(true);
        }
        RKCloudMeeting.rkCloudMeetingManager.dial(roomId, isManagerUser ? RKCloudMeetingRole.RKMEETING_ROLE_HOST : RKCloudMeetingRole.RKMEETING_ROLE_GUEST, RKCloudMeetingType.MEETING_TYPE_VIDEO, RKCloudVMRslType.VIDEO_MEETING_RSL_720, this.f61255o);
    }

    public C17145l(Context context) {
        this.f61242b = context;
        this.f61243c = (WindowManager) context.getSystemService("window");
        this.f61243c.getDefaultDisplay().getMetrics(new DisplayMetrics());
        int i11 = (int) ((r5.widthPixels * 0.8d) / 3.0d);
        this.f61249i = i11;
        this.f61250j = (i11 * 4) / 3;
        this.f61251k = 30;
        this.f61252l = 10;
    }
}
