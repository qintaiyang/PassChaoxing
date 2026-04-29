package com.chaoxing.mobile.meeting;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKMeetingCameraDevice;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.interfaces.InitCallBack;
import ga.C33328b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p20.C38875b;
import p20.C38876c;
import p899qv.C39327a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MeetingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: H */
    public static final String f61131H = "ChaoXingMeeting";

    /* renamed from: D */
    public C17145l f61135D;

    /* renamed from: E */
    public boolean f61136E;

    /* renamed from: F */
    public C38876c f61137F;

    /* renamed from: a */
    public RelativeLayout f61139a;

    /* renamed from: b */
    public TextView f61140b;

    /* renamed from: c */
    public TextView f61141c;

    /* renamed from: d */
    public TextView f61142d;

    /* renamed from: e */
    public TextView f61143e;

    /* renamed from: f */
    public ImageView f61144f;

    /* renamed from: g */
    public ImageView f61145g;

    /* renamed from: h */
    public ImageView f61146h;

    /* renamed from: i */
    public ImageView f61147i;

    /* renamed from: j */
    public ImageView f61148j;

    /* renamed from: k */
    public ImageView f61149k;

    /* renamed from: l */
    public View f61150l;

    /* renamed from: m */
    public View f61151m;

    /* renamed from: n */
    public View f61152n;

    /* renamed from: o */
    public View f61153o;

    /* renamed from: p */
    public View f61154p;

    /* renamed from: q */
    public View f61155q;

    /* renamed from: r */
    public View f61156r;

    /* renamed from: s */
    public View f61157s;

    /* renamed from: t */
    public boolean f61158t = false;

    /* renamed from: u */
    public boolean f61159u = false;

    /* renamed from: v */
    public boolean f61160v = false;

    /* renamed from: w */
    public boolean f61161w = true;

    /* renamed from: x */
    public String f61162x = "";

    /* renamed from: y */
    public String f61163y = "";

    /* renamed from: z */
    public String f61164z = "";

    /* renamed from: A */
    public String f61132A = "";

    /* renamed from: B */
    public String f61133B = "";

    /* renamed from: C */
    public boolean f61134C = true;

    /* renamed from: G */
    public InterfaceC17142i f61138G = new C17128d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingActivity$a */
    public class C17125a implements InitCallBack {
        public C17125a() {
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onFail(int arg0) {
            MeetingActivity.this.finish();
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onSuccess() {
            RKCloudMeeting.init();
            MeetingActivity.this.m66383h5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingActivity$b */
    public class DialogInterfaceOnClickListenerC17126b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17126b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingActivity$c */
    public class DialogInterfaceOnClickListenerC17127c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17127c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            dialog.dismiss();
            MeetingActivity.this.m66385s5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.MeetingActivity$d */
    public class C17128d implements InterfaceC17142i {
        @Override // com.chaoxing.mobile.meeting.InterfaceC17142i
        /* renamed from: d */
        public void mo66397d(int state) {
            if (state == 3) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "当前会议状态有变更：" + state + "会场静音");
                MeetingActivity.this.f61159u = true;
                MeetingActivity.this.f61144f.setImageResource(C8207R.drawable.meeting_audio_down);
                MeetingActivity.this.f61141c.setText("取消静音");
                C6518a.m23606k(MeetingActivity.this, "管理员已关闭所有人的麦克风").m23623s();
                return;
            }
            if (state == 4) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "当前会议状态有变更：" + state + "会场静音取消");
                MeetingActivity.this.f61159u = false;
                MeetingActivity.this.f61144f.setImageResource(C8207R.drawable.meeting_audio_up);
                MeetingActivity.this.f61141c.setText("静音");
                C6518a.m23606k(MeetingActivity.this, "管理员已开启所有人的麦克风").m23623s();
                return;
            }
            if (state == 5) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "当前会议状态有变更：" + state + "会场关闭视频");
                MeetingActivity.this.f61158t = true;
                MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_down);
                MeetingActivity.this.f61143e.setText("开启摄像头");
                C6518a.m23606k(MeetingActivity.this, "管理员已关闭所有人的摄像头").m23623s();
                return;
            }
            if (state == 6) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "当前会议状态有变更：" + state + "会场取消关闭视频");
                MeetingActivity.this.f61158t = false;
                MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_up);
                MeetingActivity.this.f61143e.setText("关闭摄像头");
                C6518a.m23606k(MeetingActivity.this, "管理员已开启所有人的摄像头").m23623s();
            }
        }

        public C17128d() {
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17142i
        /* renamed from: c */
        public void mo66396c(int actionCode, int resultCode) {
            if (actionCode == 5000) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "管控接口结束会议" + actionCode + "回调，调用结果 " + resultCode);
                return;
            }
            if (actionCode == 5001) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "管控接口会场静音或取消静音接口" + actionCode + "回调，调用结果 " + resultCode);
                return;
            }
            if (actionCode == 5002) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "管控接口单人音视频 mute 接口" + actionCode + "回调，调用结果 " + resultCode);
                if (resultCode == 4005) {
                    Looper.prepare();
                    C6518a.m23606k(MeetingActivity.this, "取消静音失败").m23623s();
                    Looper.loop();
                    return;
                } else {
                    if (resultCode == 4007) {
                        Looper.prepare();
                        C6518a.m23606k(MeetingActivity.this, "开启视频失败失败").m23623s();
                        Looper.prepare();
                        return;
                    }
                    return;
                }
            }
            if (actionCode == 5003) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "管控接口指定查看单人视频接口" + actionCode + "回调，调用结果 " + resultCode);
                return;
            }
            if (actionCode == 5004) {
                C6335d.m22919d().mo22909i("ChaoXingMeeting", "管控接口踢出或被踢出接口" + actionCode + "回调，调用结果 " + resultCode);
            }
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17142i
        /* renamed from: a */
        public void mo66394a(String account, int state) {
            C6335d.m22919d().mo22909i("ChaoXingMeeting", "会议成员状态变更： " + account + " : " + state);
            if (C26117w.m106852d(RKCloud.getUserName(), account)) {
                if (state == 3) {
                    MeetingActivity.this.f61159u = false;
                    MeetingActivity.this.f61144f.setImageResource(C8207R.drawable.meeting_audio_up);
                    MeetingActivity.this.f61141c.setText("静音");
                    return;
                }
                if (state == 4) {
                    MeetingActivity.this.f61159u = true;
                    MeetingActivity.this.f61144f.setImageResource(C8207R.drawable.meeting_audio_down);
                    MeetingActivity.this.f61141c.setText("取消静音");
                    return;
                }
                if (state == 5) {
                    MeetingActivity.this.f61159u = true;
                    MeetingActivity.this.f61144f.setImageResource(C8207R.drawable.meeting_audio_down);
                    MeetingActivity.this.f61141c.setText("取消静音");
                    C6518a.m23606k(MeetingActivity.this, "管理员已关闭您的麦克风").m23623s();
                    return;
                }
                if (state == 6) {
                    MeetingActivity.this.f61158t = false;
                    MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_up);
                    MeetingActivity.this.f61143e.setText("关闭摄像头");
                    return;
                }
                if (state == 7) {
                    MeetingActivity.this.f61158t = true;
                    MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_down);
                    MeetingActivity.this.f61143e.setText("开启摄像头");
                } else {
                    if (state == 8) {
                        MeetingActivity.this.f61158t = true;
                        C6518a.m23606k(MeetingActivity.this, "管理员已关闭您的摄像头").m23623s();
                        MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_down);
                        MeetingActivity.this.f61143e.setText("开启摄像头");
                        return;
                    }
                    if (state == 9) {
                        C6518a.m23606k(MeetingActivity.this, "您已被管理员移出会议").m23623s();
                        MeetingActivity.this.f61158t = true;
                        MeetingActivity.this.f61146h.setImageResource(C8207R.drawable.meeting_camera_down);
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17142i
        /* renamed from: b */
        public void mo66395b(int state, int stateReason) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C6335d.m22919d().mo22909i("ChaoXingMeeting", "会议呼叫状态：  " + state + "   状态码码：   " + stateReason);
            if (state == 4) {
                if (stateReason == 4001) {
                    C6518a.m23606k(MeetingActivity.this, "会议不存在").m23623s();
                } else if (stateReason == 4003) {
                    C6518a.m23606k(MeetingActivity.this, "进入会议超时，请重新再试").m23623s();
                } else if (stateReason == 4006) {
                    C6518a.m23606k(MeetingActivity.this, "已被管理员踢出会议，暂时无法进入会议，请稍后再试。").m23623s();
                }
                MeetingActivity.this.m66385s5();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m66385s5() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f61159u = false;
        this.f61158t = false;
        RKCloudMeeting.rkCloudMeetingManager.hangup();
        this.f61135D.m66454D();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m66383h5() {
        if (!this.f61135D.m66466u()) {
            C6518a.m23606k(this, "摄像头设备错误").m23623s();
            finish();
        }
        if (!TextUtils.isEmpty(this.f61162x)) {
            this.f61135D.m66469x(this.f61162x, this.f61136E);
        } else {
            C6518a.m23606k(this, "RoomID不能为空").m23623s();
            finish();
        }
    }

    /* renamed from: j5 */
    private void m66384j5(String userName, String pwd) {
        if (TextUtils.isEmpty(this.f61163y) && TextUtils.isEmpty(this.f61132A)) {
            C6518a.m23606k(getApplicationContext(), "用户名或密码不能为空").m23617m(1).m23623s();
            finish();
        }
        RKCloud.setRootHost("apicx.rongkecloud.com", 443);
        RKCloud.init(getApplicationContext(), userName, pwd, new C17125a());
    }

    /* renamed from: i5 */
    public void m66386i5() {
        boolean z11 = this.f61134C;
        this.f61134C = !z11;
        this.f61148j.setVisibility(!z11 ? 0 : 8);
        this.f61140b.setVisibility(this.f61134C ? 0 : 8);
    }

    /* renamed from: l5 */
    public void m66387l5() {
        this.f61139a = (RelativeLayout) findViewById(C8207R.id.remote_video_layout);
        this.f61144f = (ImageView) findViewById(C8207R.id.iv_meeting_audio_state);
        this.f61145g = (ImageView) findViewById(C8207R.id.iv_meeting_hands_fraa_state);
        this.f61146h = (ImageView) findViewById(C8207R.id.iv_meeting_camera_state);
        this.f61147i = (ImageView) findViewById(C8207R.id.iv_meeting_camera_change);
        this.f61148j = (ImageView) findViewById(C8207R.id.iv_meeeting_min_size);
        this.f61150l = findViewById(C8207R.id.switch_audio_state);
        this.f61151m = findViewById(C8207R.id.switch_hands_free_state);
        this.f61152n = findViewById(C8207R.id.switch_camera_state);
        this.f61153o = findViewById(C8207R.id.switch_camera_change);
        this.f61154p = findViewById(C8207R.id.switch_meeting_drop);
        this.f61155q = findViewById(C8207R.id.meeting_write_note);
        this.f61156r = findViewById(C8207R.id.meeting_share);
        this.f61140b = (TextView) findViewById(C8207R.id.tv_meeting_invite_code);
        this.f61157s = findViewById(C8207R.id.meeting_user_manage);
        this.f61149k = (ImageView) findViewById(C8207R.id.iv_meeeting_share_icon1);
        this.f61141c = (TextView) findViewById(C8207R.id.meeting_voice_mute);
        this.f61142d = (TextView) findViewById(C8207R.id.meeting_hands_free_mute);
        this.f61143e = (TextView) findViewById(C8207R.id.meeting_video_mute);
        this.f61150l.setOnClickListener(this);
        this.f61151m.setOnClickListener(this);
        this.f61152n.setOnClickListener(this);
        this.f61153o.setOnClickListener(this);
        this.f61154p.setOnClickListener(this);
        this.f61156r.setOnClickListener(this);
        this.f61155q.setOnClickListener(this);
        this.f61148j.setOnClickListener(this);
        this.f61139a.setOnClickListener(this);
        this.f61157s.setOnClickListener(this);
        this.f61149k.setOnClickListener(this);
        this.f61145g.setImageResource(this.f61161w ? C8207R.drawable.meeting_hands_free_down : C8207R.drawable.meeting_hands_free_up);
        this.f61140b.setText(C26117w.m106865q(this.f61164z) ? "" : this.f61164z);
        if (this.f61136E) {
            this.f61156r.setVisibility(8);
            this.f61149k.setVisibility(0);
            this.f61157s.setVisibility(0);
        } else {
            this.f61156r.setVisibility(0);
            this.f61149k.setVisibility(8);
            this.f61157s.setVisibility(8);
        }
        if (C39327a.f143003I) {
            this.f61155q.setVisibility(0);
        } else {
            this.f61155q.setVisibility(8);
        }
    }

    /* renamed from: n5 */
    public final void m66388n5() {
        boolean z11 = this.f61160v;
        this.f61160v = !z11;
        RKCloudMeeting.rkCloudMeetingManager.setCamera(!z11 ? RKMeetingCameraDevice.CAMERA_REAR : RKMeetingCameraDevice.CAMERA_FRONT);
        this.f61147i.setImageResource(this.f61160v ? C8207R.drawable.meeting_change_camera_down : C8207R.drawable.meeting_change_camera_up);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("真的要退出会议吗（>_<）");
        customerDialog.setCancelable(false);
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC17126b());
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC17127c()).show();
    }

    /* renamed from: q5 */
    public final void m66389q5() {
        boolean z11 = this.f61161w;
        this.f61161w = !z11;
        this.f61145g.setImageResource(!z11 ? C8207R.drawable.meeting_hands_free_down : C8207R.drawable.meeting_hands_free_up);
        this.f61142d.setText(this.f61161w ? "取消免提" : "免提");
        if (this.f61161w) {
            this.f61135D.m66465b();
        } else {
            this.f61135D.m66464a();
        }
    }

    /* renamed from: t5 */
    public final void m66390t5() {
        RKCloudMeeting.rkCloudMeetingManager.mute(this.f61162x, !this.f61158t, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_VIDEO, TextUtils.isEmpty(RKCloud.getUserName()) ? this.f61163y : RKCloud.getUserName());
        this.f61146h.setImageResource(this.f61158t ? C8207R.drawable.meeting_camera_down : C8207R.drawable.meeting_camera_up);
        this.f61143e.setText(this.f61158t ? "开启摄像头" : "关闭摄像头");
    }

    /* renamed from: u5 */
    public final void m66391u5() {
        RKCloudMeeting.rkCloudMeetingManager.mute(this.f61162x, !this.f61159u, RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO, TextUtils.isEmpty(RKCloud.getUserName()) ? this.f61163y : RKCloud.getUserName());
        this.f61144f.setImageResource(this.f61159u ? C8207R.drawable.meeting_audio_down : C8207R.drawable.meeting_audio_up);
        this.f61141c.setText(this.f61159u ? "取消静音" : "静音");
    }

    /* renamed from: w5 */
    public final void m66393w5() {
        if (TextUtils.isEmpty(this.f61162x)) {
            C6518a.m23606k(this, "RoomID不能为空").m23623s();
        } else {
            startActivity(new Intent(this, (Class<?>) MeetingManageActivity.class));
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m66373T4(MeetingActivity meetingActivity, List list, C38875b c38875b) {
        meetingActivity.getClass();
        list.add(c38875b);
        if (list.size() == 2) {
            if (((C38875b) list.get(0)).f141759b && ((C38875b) list.get(1)).f141759b) {
                meetingActivity.m66384j5(meetingActivity.f61163y, meetingActivity.f61132A);
                return;
            }
            if ("android.permission.CAMERA".equals(((C38875b) list.get(0)).f141758a) & (!((C38875b) list.get(0)).f141759b)) {
                C6518a.m23605j(meetingActivity, C8207R.string.public_permission_camera).m23623s();
            }
            if ("android.permission.RECORD_AUDIO".equals(((C38875b) list.get(1)).f141758a) & (!((C38875b) list.get(1)).f141759b)) {
                C6518a.m23605j(meetingActivity, C8207R.string.public_permission_record_audio).m23623s();
            }
            meetingActivity.finish();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m66374U4(MeetingActivity meetingActivity, DialogInterface dialogInterface, int i11) {
        meetingActivity.getClass();
        meetingActivity.startActivity(C33328b.m135102b(meetingActivity));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.switch_audio_state) {
            m66391u5();
        } else if (id2 == C8207R.id.switch_hands_free_state) {
            m66389q5();
        } else if (id2 == C8207R.id.switch_camera_state) {
            m66390t5();
        } else if (id2 == C8207R.id.switch_camera_change) {
            m66388n5();
        } else if (id2 == C8207R.id.switch_meeting_drop) {
            m66385s5();
        } else if (id2 == C8207R.id.iv_meeeting_min_size) {
            m66392v5();
        } else if (id2 == C8207R.id.meeting_write_note) {
            if (!TextUtils.isEmpty(this.f61133B)) {
                C17143j.m66419e(this, this.f61162x, this.f61133B);
            } else {
                C6518a.m23606k(this, "链接不合法").m23623s();
            }
        } else if (id2 == C8207R.id.meeting_share) {
            if (!TextUtils.isEmpty(this.f61133B)) {
                C17143j.m66420f(this, this.f61133B);
            } else {
                C6518a.m23606k(this, "链接不合法").m23623s();
            }
        } else if (id2 == C8207R.id.remote_video_layout) {
            m66386i5();
        } else if (id2 == C8207R.id.meeting_user_manage) {
            m66393w5();
        } else if (id2 == C8207R.id.iv_meeeting_share_icon1) {
            if (!TextUtils.isEmpty(this.f61133B)) {
                C17143j.m66420f(this, this.f61133B);
            } else {
                C6518a.m23606k(this, "链接不合法").m23623s();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_meeting);
        C8121c.m31110c(this).m31129n(false);
        this.f61137F = new C38876c(this);
        this.f61162x = getIntent().getStringExtra("meetingRoomId");
        this.f61163y = getIntent().getStringExtra("meetingUid");
        this.f61132A = getIntent().getStringExtra("meetingPwd");
        this.f61164z = getIntent().getStringExtra("mInviteCode");
        this.f61133B = getIntent().getStringExtra("transmitUrl");
        this.f61136E = getIntent().getBooleanExtra("isManagerUser", false);
        m66387l5();
        getWindow().addFlags(128);
        C17145l c17145lM66450y = C17145l.m66450y(getApplicationContext());
        this.f61135D = c17145lM66450y;
        c17145lM66450y.m66462O(this.f61139a);
        this.f61135D.m66460K(this.f61162x);
        C17145l.m66430M(this.f61133B);
        C17145l.m66431N(this.f61164z);
        C17145l.m66429J(this.f61136E);
        this.f61135D.m66461L(this.f61138G);
        final ArrayList arrayList = new ArrayList(3);
        this.f61137F.m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.meeting.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                MeetingActivity.m66373T4(this.f61208a, arrayList, (C38875b) obj);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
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
        this.f61163y = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f61132A = this.f61163y;
        }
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

    /* renamed from: v5 */
    public void m66392v5() {
        if (C33328b.m135101a(this)) {
            this.f61135D.m66467v(this);
            finish();
        } else {
            new AlertDialog.Builder(this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.meeting.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    MeetingActivity.m66374U4(this.f61207a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        }
    }
}
