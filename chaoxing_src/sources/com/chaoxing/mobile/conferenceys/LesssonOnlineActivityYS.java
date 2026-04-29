package com.chaoxing.mobile.conferenceys;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import bf.C2964q;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencehx.LessonMemberActivity;
import com.chaoxing.mobile.conferencehx.MemberViewGroup;
import com.chaoxing.mobile.conferenceys.views.LessonRootView;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.interfaces.InitCallBack;
import java.lang.reflect.InvocationTargetException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import p1136yw.C41784a;
import p20.C38875b;
import p20.C38876c;
import p693js.C35189c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LesssonOnlineActivityYS extends BaseActivity2 {

    /* renamed from: A */
    public View f38952A;

    /* renamed from: B */
    public View f38953B;

    /* renamed from: C */
    public C38876c f38954C;

    /* renamed from: M */
    public C11444d f38964M;

    /* renamed from: N */
    public boolean f38965N;

    /* renamed from: f */
    public LesssonOnlineActivityYS f38973f;

    /* renamed from: g */
    public AudioManager f38974g;

    /* renamed from: l */
    public ImageButton f38979l;

    /* renamed from: m */
    public HandlerC11440g f38980m;

    /* renamed from: n */
    public ImageView f38981n;

    /* renamed from: o */
    public TextView f38982o;

    /* renamed from: p */
    public TextView f38983p;

    /* renamed from: q */
    public TextView f38984q;

    /* renamed from: r */
    public TextView f38985r;

    /* renamed from: s */
    public TextView f38986s;

    /* renamed from: t */
    public TextView f38987t;

    /* renamed from: u */
    public TextView f38988u;

    /* renamed from: v */
    public TextView f38989v;

    /* renamed from: w */
    public TextView f38990w;

    /* renamed from: x */
    public ImageView f38991x;

    /* renamed from: y */
    public TextView f38992y;

    /* renamed from: z */
    public LessonRootView f38993z;

    /* renamed from: c */
    public final String f38970c = getClass().getSimpleName();

    /* renamed from: d */
    public final int f38971d = 1001;

    /* renamed from: e */
    public final int f38972e = 1002;

    /* renamed from: h */
    public boolean f38975h = false;

    /* renamed from: i */
    public String f38976i = "";

    /* renamed from: j */
    public String f38977j = "";

    /* renamed from: k */
    public String f38978k = null;

    /* renamed from: D */
    public boolean f38955D = false;

    /* renamed from: E */
    public boolean f38956E = false;

    /* renamed from: F */
    public boolean f38957F = false;

    /* renamed from: G */
    public boolean f38958G = true;

    /* renamed from: H */
    public String f38959H = "";

    /* renamed from: I */
    public String f38960I = "";

    /* renamed from: J */
    public String f38961J = "";

    /* renamed from: K */
    public String f38962K = "";

    /* renamed from: L */
    public String f38963L = "";

    /* renamed from: O */
    public ArrayList<RKCloudMeetingUserBean> f38966O = new ArrayList<>();

    /* renamed from: P */
    public InterfaceC11441a f38967P = new C11435b();

    /* renamed from: Q */
    public View.OnClickListener f38968Q = new ViewOnClickListenerC11436c();

    /* renamed from: R */
    public MemberViewGroup.InterfaceC10903a f38969R = new C11437d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$a */
    public class C11434a implements InitCallBack {
        public C11434a() {
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onFail(int arg0) {
            LesssonOnlineActivityYS.this.finish();
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onSuccess() {
            RKCloudLog.m121570w(LesssonOnlineActivityYS.this.f38970c, "初始化成功。");
            RKCloudMeeting.init();
            LesssonOnlineActivityYS.this.f38980m.startTime();
            LesssonOnlineActivityYS.this.m43889w5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$b */
    public class C11435b implements InterfaceC11441a {
        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: d */
        public void mo41543d(int state) {
            if (state == 2) {
                C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "当前会议状态有变更：" + state + "会议状态：会议结束");
                LesssonOnlineActivityYS.this.m43890x5();
                return;
            }
            if (state == 3) {
                C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "当前会议状态有变更：" + state + "会议状态：会场静音");
                LesssonOnlineActivityYS.this.m43887I5(false);
                C6518a.m23606k(LesssonOnlineActivityYS.this, "管理员已关闭所有人的麦克风").m23623s();
                return;
            }
            if (state == 4) {
                C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "当前会议状态有变更：" + state + "会议状态：取消会场静音");
                LesssonOnlineActivityYS.this.m43887I5(true);
                C6518a.m23606k(LesssonOnlineActivityYS.this, "管理员已开启所有人的麦克风").m23623s();
                return;
            }
            if (state == 5) {
                C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "当前会议状态有变更：" + state + "会场关闭视频");
                C6518a.m23606k(LesssonOnlineActivityYS.this, "管理员已关闭所有人的摄像头").m23623s();
                return;
            }
            if (state != 6) {
                return;
            }
            C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "当前会议状态有变更：" + state + "会场取消关闭视频");
            C6518a.m23606k(LesssonOnlineActivityYS.this, "管理员已开启所有人的摄像头").m23623s();
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: f */
        public void mo41545f(boolean visible) {
            if (visible) {
                LesssonOnlineActivityYS.this.f38993z.setVisibility(0);
                LesssonOnlineActivityYS.this.f38952A.setVisibility(8);
                LesssonOnlineActivityYS.this.f38992y.setVisibility(8);
            } else {
                LesssonOnlineActivityYS.this.f38993z.setVisibility(8);
                LesssonOnlineActivityYS.this.f38952A.setVisibility(8);
                LesssonOnlineActivityYS.this.f38992y.setVisibility(0);
            }
        }

        public C11435b() {
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: e */
        public void mo41544e() {
            LesssonOnlineActivityYS.this.m43890x5();
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: a */
        public void mo41540a(String account, int state) {
            C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "会议成员状态变更： " + account + " : " + state);
            switch (state) {
                case 1:
                    String.format("用户= %s 状态 = 进入会议", account);
                    LesssonOnlineActivityYS.this.m43890x5();
                    break;
                case 2:
                    String.format("用户= %s 状态 = 离开会议", account);
                    LesssonOnlineActivityYS.this.m43890x5();
                    break;
                case 3:
                    String.format("用户= %s 状态 = 取消静音", account);
                    if (TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43887I5(true);
                        break;
                    }
                    break;
                case 4:
                    String.format("用户= %s 状态 = 静音", account);
                    if (TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43887I5(false);
                        break;
                    }
                    break;
                case 5:
                    String.format("用户= %s 状态 = 被静音", account);
                    if (TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43887I5(false);
                        break;
                    }
                    break;
                case 6:
                    String.format("用户= %s 状态 = 开启视频", account);
                    break;
                case 7:
                    String.format("用户= %s 状态 = 关闭视频", account);
                    break;
                case 8:
                    String.format("用户= %s 状态 = 被关闭视频", account);
                    break;
                case 9:
                    if (!TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43890x5();
                    }
                    String.format("用户= %s 状态 = 被踢出", account);
                    break;
                case 13:
                    String.format("用户= %s 状态 = 成为主持人", account);
                    break;
                case 14:
                    String.format("用户= %s 状态 = 成为非主持人", account);
                    break;
                case 15:
                    String.format("用户= %s 状态 = 开启屏幕共享", account);
                    if (TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43864G5(true);
                        break;
                    }
                    break;
                case 16:
                    String.format("用户= %s 状态 = 关闭屏幕共享", account);
                    if (TextUtils.equals(RKCloud.getUserName(), account)) {
                        LesssonOnlineActivityYS.this.m43864G5(false);
                        break;
                    }
                    break;
            }
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: b */
        public void mo41541b(int state, int stateReason) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "会议呼叫状态：  " + state + "   状态码码：   " + stateReason);
            if (state == 4) {
                if (stateReason == 4001) {
                    C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "会议不存在");
                    C6518a.m23606k(LesssonOnlineActivityYS.this, "会议不存在").m23623s();
                } else if (stateReason == 4003) {
                    C6335d.m22919d().mo22909i(LesssonOnlineActivityYS.this.f38970c, "进入多人音视频超时");
                    C6518a.m23606k(LesssonOnlineActivityYS.this, "进入会议失败，请重新再试").m23623s();
                } else if (stateReason == 4006) {
                    C6518a.m23606k(LesssonOnlineActivityYS.this, "已被管理员踢出会议，暂时无法进入会议，请稍后再试。").m23623s();
                }
                LesssonOnlineActivityYS.this.m43884C5();
            }
        }

        @Override // com.chaoxing.mobile.conferenceys.InterfaceC11441a
        /* renamed from: c */
        public void mo41542c(int part, int errorCode) {
            switch (part) {
                case 5000:
                    if (errorCode == 0) {
                        RKCloudLog.m121565d(LesssonOnlineActivityYS.this.f38970c, "errorCode==" + errorCode);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$c */
    public class ViewOnClickListenerC11436c implements View.OnClickListener {
        public ViewOnClickListenerC11436c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btn_invite) {
                LesssonOnlineActivityYS.this.m43886F5();
            } else if (id2 == C8207R.id.tv_voice) {
                if (LesssonOnlineActivityYS.this.f38985r.isActivated()) {
                    LesssonOnlineActivityYS.this.m43865H5(true);
                } else {
                    LesssonOnlineActivityYS.this.m43865H5(false);
                }
            } else if (id2 != C8207R.id.btn_mic_switch) {
                if (id2 == C8207R.id.tv_speeker) {
                    if (LesssonOnlineActivityYS.this.f38987t.isActivated()) {
                        LesssonOnlineActivityYS.this.m43888v5();
                    } else {
                        LesssonOnlineActivityYS.this.m43885E5();
                    }
                } else if (id2 != C8207R.id.btn_camera_switch && id2 != C8207R.id.tv_screen_share && id2 != C8207R.id.btn_change_camera_switch) {
                    if (id2 == C8207R.id.tv_right) {
                        LesssonOnlineActivityYS.this.m43884C5();
                    } else if (id2 != C8207R.id.btn_scale_mode && id2 != C8207R.id.iv_fullscreen && id2 != C8207R.id.btn_close && id2 != C8207R.id.btn_zoomin) {
                        if (id2 == C8207R.id.iv_back) {
                            LesssonOnlineActivityYS.this.onBackPressed();
                        } else if (id2 != C8207R.id.rl_screen_share_stop && id2 == C8207R.id.tv_members) {
                            Intent intent = new Intent(LesssonOnlineActivityYS.this, (Class<?>) LessonMemberActivity.class);
                            intent.putExtras(LesssonOnlineActivityYS.this.getIntent().getExtras());
                            LesssonOnlineActivityYS.this.startActivity(intent);
                        }
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$d */
    public class C11437d implements MemberViewGroup.InterfaceC10903a {
        public C11437d() {
        }

        @Override // com.chaoxing.mobile.conferencehx.MemberViewGroup.InterfaceC10903a
        /* renamed from: a */
        public void mo41559a(View v11, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$e */
    public class DialogInterfaceOnClickListenerC11438e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11438e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$f */
    public class DialogInterfaceOnClickListenerC11439f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11439f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            dialog.dismiss();
            LesssonOnlineActivityYS.this.m43884C5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferenceys.LesssonOnlineActivityYS$g */
    public class HandlerC11440g extends Handler {
        private DateFormat dateFormat;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final int MSG_TIMER = 0;
        private int timePassed = 0;

        public void startTime() {
            sendEmptyMessageDelayed(0, 1000L);
        }

        public void stopTime() {
            removeMessages(0);
        }

        public HandlerC11440g() {
            this.dateFormat = null;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                int i11 = this.timePassed + 1;
                this.timePassed = i11;
                LesssonOnlineActivityYS.this.m43869d3(this.dateFormat.format(Integer.valueOf(i11 * 1000)));
                sendEmptyMessageDelayed(0, 1000L);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: I5 */
    public final void m43887I5(boolean open) {
        if (open) {
            this.f38985r.setActivated(true);
            this.f38985r.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_voice, 0, 0);
            this.f38985r.setTextColor(getResources().getColor(C8207R.color.white));
        } else {
            this.f38985r.setActivated(false);
            this.f38985r.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_voice_limit, 0, 0);
            this.f38985r.setTextColor(-46528);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m43864G5(boolean isActive) {
        this.f38986s.setActivated(isActive);
        if (!isActive) {
            this.f38952A.setVisibility(8);
            this.f38992y.setVisibility(0);
            this.f38986s.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_share, 0, 0);
            this.f38986s.setText("共享屏幕");
            this.f38986s.setTextColor(getResources().getColor(C8207R.color.white));
            return;
        }
        this.f38952A.setVisibility(0);
        this.f38992y.setVisibility(8);
        this.f38986s.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_screen_unshare, 0, 0);
        this.f38986s.setText("停止共享");
        this.f38990w.setVisibility(8);
        this.f38986s.setTextColor(-46528);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m43865H5(boolean open) {
        if (open) {
            RKCloudMeeting.rkCloudMeetingManager.mute(this.f38959H, true, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO, RKCloud.getUserName());
        } else {
            RKCloudMeeting.rkCloudMeetingManager.mute(this.f38959H, false, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO, RKCloud.getUserName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d3 */
    public void m43869d3(String time) {
        this.f38983p.setText(time);
    }

    private void init() {
        this.f38973f = this;
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.btn_invite);
        this.f38979l = imageButton;
        imageButton.setOnClickListener(this.f38968Q);
        LessonRootView lessonRootView = (LessonRootView) findViewById(C8207R.id.rl_surface);
        this.f38993z = lessonRootView;
        lessonRootView.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.ll_screen_share);
        this.f38952A = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.rl_screen_share_stop);
        this.f38953B = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f38968Q);
        this.f38981n = (ImageView) findViewById(C8207R.id.iv_back);
        this.f38982o = (TextView) findViewById(C8207R.id.tv_tile);
        this.f38983p = (TextView) findViewById(C8207R.id.tv_time);
        this.f38984q = (TextView) findViewById(C8207R.id.tv_right);
        this.f38985r = (TextView) findViewById(C8207R.id.tv_voice);
        this.f38986s = (TextView) findViewById(C8207R.id.tv_screen_share);
        this.f38987t = (TextView) findViewById(C8207R.id.tv_speeker);
        this.f38988u = (TextView) findViewById(C8207R.id.tv_members);
        TextView textView = (TextView) findViewById(C8207R.id.tv_speeker_list);
        this.f38989v = textView;
        textView.setVisibility(8);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_screenshare_person);
        this.f38990w = textView2;
        textView2.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_fullscreen);
        this.f38991x = imageView;
        imageView.setVisibility(8);
        this.f38992y = (TextView) findViewById(C8207R.id.tv_no_screen);
        this.f38981n.setOnClickListener(this.f38968Q);
        this.f38984q.setOnClickListener(this.f38968Q);
        this.f38985r.setOnClickListener(this.f38968Q);
        this.f38986s.setOnClickListener(this.f38968Q);
        this.f38987t.setOnClickListener(this.f38968Q);
        this.f38988u.setOnClickListener(this.f38968Q);
        this.f38991x.setOnClickListener(this.f38968Q);
        this.f38985r.setOnClickListener(this.f38968Q);
        this.f38974g = (AudioManager) getSystemService("audio");
        this.f38985r.setActivated(true);
        this.f38985r.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_voice, 0, 0);
        this.f38985r.setTextColor(getResources().getColor(C8207R.color.white));
        m43885E5();
        this.f38978k = getIntent().getStringExtra("group_id");
        this.f38975h = getIntent().getBooleanExtra(C10256w.f34835n, false);
        this.f38980m = new HandlerC11440g();
    }

    /* renamed from: y5 */
    private void m43882y5() {
        this.f38954C = new C38876c(this);
        final ArrayList arrayList = new ArrayList(3);
        this.f38954C.m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.conferenceys.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                LesssonOnlineActivityYS.m43866a5(this.f39006a, arrayList, (C38875b) obj);
            }
        });
    }

    /* renamed from: C5 */
    public final void m43884C5() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f38980m.stopTime();
        this.f38956E = false;
        this.f38955D = false;
        this.f38964M.m43923p();
        finish();
    }

    /* renamed from: E5 */
    public void m43885E5() {
        if (!this.f38974g.isSpeakerphoneOn()) {
            this.f38974g.setSpeakerphoneOn(true);
        }
        this.f38974g.setMode(3);
        this.f38987t.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_speeker, 0, 0);
        this.f38987t.setText("扬声器");
        this.f38987t.setActivated(true);
    }

    /* renamed from: F5 */
    public final void m43886F5() {
        Intent intent = new Intent(this, (Class<?>) AllContactNewFragment2.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putBoolean("fromConference", true);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putBoolean("onlyChoicePerson", true);
        intent.putExtras(bundle);
        startFragmentForResult(intent, 1001);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("真的要退出在线课堂吗（>_<）");
        customerDialog.setCancelable(false);
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC11438e());
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC11439f()).show();
    }

    /* renamed from: v5 */
    public void m43888v5() {
        if (this.f38974g.isSpeakerphoneOn()) {
            this.f38974g.setSpeakerphoneOn(false);
        }
        this.f38974g.setMode(3);
        this.f38987t.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.ic_conference_speeker_ear, 0, 0);
        this.f38987t.setText("听筒");
        this.f38987t.setActivated(false);
    }

    /* renamed from: w5 */
    public final void m43889w5() {
        if (!TextUtils.isEmpty(this.f38959H)) {
            C11444d.m43907j(this).m43917h(this.f38959H, this.f38965N);
        } else {
            C6518a.m23606k(this, "RoomID不能为空").m23623s();
            finish();
        }
    }

    /* renamed from: x5 */
    public void m43890x5() {
        Map<String, RKCloudMeetingUserBean> attendeeInfos = RKCloudMeeting.rkCloudMeetingManager.getAttendeeInfos();
        if (attendeeInfos == null) {
            return;
        }
        this.f38966O.clear();
        Iterator<Map.Entry<String, RKCloudMeetingUserBean>> it = attendeeInfos.entrySet().iterator();
        while (it.hasNext()) {
            this.f38966O.add(it.next().getValue());
        }
        this.f38988u.setText("成员(" + this.f38966O.size() + ")");
    }

    /* renamed from: z5 */
    public final void m43891z5(String userName, String pwd) {
        if (TextUtils.isEmpty(this.f38960I) && TextUtils.isEmpty(this.f38962K)) {
            C6518a.m23606k(this, "用户名或密码不能为空").m23623s();
            finish();
        }
        RKCloud.setDebugMode(true);
        RKCloud.setRootHost("meeting-cx.rongkecloud.com", 443);
        RKCloud.init(getApplicationContext(), userName, pwd, new C11434a());
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m43866a5(LesssonOnlineActivityYS lesssonOnlineActivityYS, List list, C38875b c38875b) {
        lesssonOnlineActivityYS.getClass();
        list.add(c38875b);
        if (list.size() == 2) {
            if (((C38875b) list.get(0)).f141759b && ((C38875b) list.get(1)).f141759b) {
                lesssonOnlineActivityYS.m43891z5(lesssonOnlineActivityYS.f38960I, lesssonOnlineActivityYS.f38962K);
                return;
            }
            if ("android.permission.CAMERA".equals(((C38875b) list.get(0)).f141758a) & (!((C38875b) list.get(0)).f141759b)) {
                C6518a.m23605j(lesssonOnlineActivityYS, C8207R.string.public_permission_camera).m23623s();
            }
            if ("android.permission.RECORD_AUDIO".equals(((C38875b) list.get(1)).f141758a) & (!((C38875b) list.get(1)).f141759b)) {
                C6518a.m23605j(lesssonOnlineActivityYS, C8207R.string.public_permission_record_audio).m23623s();
            }
            lesssonOnlineActivityYS.finish();
        }
    }

    /* renamed from: A5 */
    public ContactPersonInfo m43883A5(String uid) {
        try {
            return C35189c.m139842N(this).m139874Q(uid);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        EMLog.m113212i(this.f38970c, "onActivityResult: " + requestCode + ", result code: " + resultCode);
        if (requestCode == 1002 && Build.VERSION.SDK_INT >= 23) {
            if (!Settings.canDrawOverlays(this.f38973f)) {
                C6518a.m23606k(this.f38973f, getString(C8207R.string.alert_window_permission_denied)).m23623s();
            }
        } else if (resultCode == -1 && requestCode == 1001) {
            data.getStringArrayListExtra(C2964q.f3067f);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_lesson_online);
        getWindow().addFlags(6816896);
        this.f38959H = getIntent().getStringExtra("meetingRoomId");
        this.f38960I = getIntent().getStringExtra("meetingUid");
        this.f38962K = getIntent().getStringExtra("meetingPwd");
        this.f38961J = getIntent().getStringExtra("mInviteCode");
        this.f38963L = getIntent().getStringExtra("transmitUrl");
        this.f38965N = getIntent().getBooleanExtra("isManagerUser", false);
        init();
        C11444d c11444dM43907j = C11444d.m43907j(getApplicationContext());
        this.f38964M = c11444dM43907j;
        c11444dM43907j.m43929y(this.f38993z);
        this.f38964M.m43928v(this.f38959H);
        C11444d.m43910w(this.f38963L);
        C11444d.m43911x(this.f38961J);
        C11444d.m43909u(this.f38965N);
        this.f38964M.m43914e(this.f38967P);
        m43882y5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C11444d c11444d = this.f38964M;
        if (c11444d != null) {
            c11444d.m43927t(this.f38967P);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("mUid");
        this.f38960I = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f38962K = this.f38960I;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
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
        EMLog.m113212i(this.f38970c, "onResume: ");
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
}
