package com.chaoxing.mobile.conferencesw;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1084xf.C41401t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LesssonOnlineWaitingTeacherActivitySw extends BaseActivity implements InterfaceC2930m, View.OnClickListener {

    /* renamed from: a */
    public View f37812a;

    /* renamed from: b */
    public ImageView f37813b;

    /* renamed from: c */
    public TextView f37814c;

    /* renamed from: d */
    public TextView f37815d;

    /* renamed from: e */
    public RelativeLayout f37816e;

    /* renamed from: f */
    public ViewGroup f37817f;

    /* renamed from: g */
    public TextView f37818g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingTeacherActivitySw$a */
    public class C11177a implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ int f37819a;

        /* renamed from: b */
        public final /* synthetic */ View f37820b;

        /* renamed from: c */
        public final /* synthetic */ int f37821c;

        /* renamed from: d */
        public final /* synthetic */ int f37822d;

        /* renamed from: e */
        public final /* synthetic */ int f37823e;

        public C11177a(final int val$rltopPaddingEnd, final View val$mainView, final int val$mainEnd, final int val$rltopPaddingTop, final int val$mainBottom) {
            this.f37819a = val$rltopPaddingEnd;
            this.f37820b = val$mainView;
            this.f37821c = val$mainEnd;
            this.f37822d = val$rltopPaddingTop;
            this.f37823e = val$mainBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            if (LesssonOnlineWaitingTeacherActivitySw.this.getResources().getConfiguration().orientation != 2) {
                LesssonOnlineWaitingTeacherActivitySw.this.f37816e.setPadding(0, this.f37822d + insets.f2962a.top, 0, 0);
                View view = this.f37820b;
                view.setPadding(view.getPaddingStart(), this.f37820b.getPaddingTop(), this.f37821c, this.f37823e + insets.f2962a.bottom);
            } else {
                LesssonOnlineWaitingTeacherActivitySw.this.f37816e.setPadding(LesssonOnlineWaitingTeacherActivitySw.this.f37816e.getPaddingStart(), LesssonOnlineWaitingTeacherActivitySw.this.f37816e.getPaddingTop(), this.f37819a + insets.f2962a.right, LesssonOnlineWaitingTeacherActivitySw.this.f37816e.getPaddingBottom());
                View view2 = this.f37820b;
                int paddingStart = view2.getPaddingStart();
                int paddingTop = this.f37820b.getPaddingTop();
                int i11 = this.f37821c;
                view2.setPadding(paddingStart, paddingTop, insets.f2962a.right + i11, i11);
            }
        }
    }

    /* renamed from: W4 */
    public static void m42777W4(Activity activity, String uuid, String channel, String classid, String ext) {
        Bundle bundle = new Bundle();
        bundle.putString("uuid", uuid);
        bundle.putString("channel", channel);
        bundle.putString("classid", classid);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        Intent intent = new Intent(activity, (Class<?>) LesssonOnlineWaitingTeacherActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(131072);
        activity.startActivity(intent);
    }

    /* renamed from: X4 */
    public static void m42778X4(Application application, String uuid, String channel, String classid, String ext) {
        Bundle bundle = new Bundle();
        bundle.putString("uuid", uuid);
        bundle.putString("channel", channel);
        bundle.putString("classid", classid);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        Intent intent = new Intent(application, (Class<?>) LesssonOnlineWaitingTeacherActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        application.startActivity(intent);
    }

    private void initView() {
        this.f37813b = (ImageView) findViewById(C8207R.id.iv_back);
        this.f37814c = (TextView) findViewById(C8207R.id.tv_tile);
        this.f37816e = (RelativeLayout) findViewById(C8207R.id.rl_top);
        View viewFindViewById = findViewById(C8207R.id.waitingRoomView);
        this.f37812a = viewFindViewById;
        TextView textView = (TextView) viewFindViewById.findViewById(C8207R.id.tv_tip);
        this.f37818g = textView;
        textView.setText(getString(C8207R.string.course_online_unallowed_join_before_teacher_notice));
        this.f37815d = (TextView) this.f37812a.findViewById(C8207R.id.tv_theme);
        ViewGroup viewGroup = (ViewGroup) this.f37812a.findViewById(C8207R.id.rl_leave_class);
        this.f37817f = viewGroup;
        viewGroup.setOnClickListener(this);
        this.f37813b.setOnClickListener(this);
        if (C26117w.m106867s(LessonOnlineManager.m41732W3(this).m41944P4())) {
            this.f37815d.setVisibility(8);
        } else {
            this.f37815d.setText("课堂主题:" + LessonOnlineManager.m41732W3(this).m41944P4());
            this.f37815d.setVisibility(0);
        }
        try {
            ((ImageView) this.f37812a.findViewById(C8207R.id.iv_chat)).setVisibility(4);
        } catch (Exception unused) {
        }
    }

    /* renamed from: U4 */
    private void m42776U4() {
        LessonOnlineManager.m41732W3(this).m41820A2(LessonOnlineManager.m41732W3(this).m41872G4());
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        int paddingTop = this.f37816e.getPaddingTop();
        int paddingEnd = this.f37816e.getPaddingEnd();
        View viewFindViewById = findViewById(C8207R.id.main);
        int paddingBottom = viewFindViewById.getPaddingBottom();
        mo4115L0().observe(this, new C11177a(paddingEnd, viewFindViewById, viewFindViewById.getPaddingEnd(), paddingTop, paddingBottom));
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        LessonOnlineManager.m41732W3(this).m41889I5();
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f37813b || v11 == this.f37817f) {
            LessonOnlineManager.m41732W3(this).m41889I5();
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_lesson_online_waitingroom_sw);
        getWindow().addFlags(6815872);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        EventBus.getDefault().register(this);
        if (getIntent().getExtras() == null) {
            onBackPressed();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            m42776U4();
            setSystemUI();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWaitRoomChanged(C41401t event) {
        if (!C26119y.m106919e0(this)) {
            if ((LessonOnlineManager.m41732W3(this).m41872G4() == LessonOnlineManager.f37141Y1 || LessonOnlineManager.m41732W3(this).m41872G4() == LessonOnlineManager.f37142Z1) && !C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                LessonOnlineManager.m41732W3(this).m41889I5();
                Bundle extras = getIntent().getExtras();
                if (extras != null) {
                    extras.putBoolean("isTeacherJoined", true);
                    C11442b.m43895b(this, extras);
                }
                finish();
            }
        }
    }
}
