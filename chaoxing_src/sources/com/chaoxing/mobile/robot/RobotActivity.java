package com.chaoxing.mobile.robot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.airbnb.lottie.LottieAnimationView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.recognition.C20753a;
import com.chaoxing.mobile.recognition.RecognitionActivity;
import com.chaoxing.mobile.robot.RobotActivity;
import com.chaoxing.mobile.robot.bean.ButtonEntity;
import com.chaoxing.mobile.robot.bean.ReplyEntity;
import com.chaoxing.mobile.robot.bean.ResultEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import com.chaoxing.mobile.robot.p247ui.C21813e;
import com.chaoxing.mobile.robot.p247ui.C21814f;
import com.chaoxing.mobile.robot.p247ui.C21816h;
import com.chaoxing.mobile.robot.p247ui.C21817i;
import com.chaoxing.mobile.robot.p247ui.DialogC21815g;
import com.chaoxing.mobile.robot.p247ui.RobotBottomLayout;
import com.chaoxing.mobile.robot.p247ui.RobotHeaderView;
import com.chaoxing.mobile.robot.viewmodel.RobotViewModel;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SynthesizerListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import p1054wl.C41213a;
import p1054wl.C41214b;
import p1054wl.C41215c;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import p719kl.C35319a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotActivity extends BaseActivity {

    /* renamed from: o */
    public static final String f80311o = "robot_preference";

    /* renamed from: p */
    public static final String f80312p = "robot_speech_synthesizer_status";

    /* renamed from: q */
    public static final int f80313q = 35;

    /* renamed from: a */
    public C21814f f80314a;

    /* renamed from: b */
    public RobotBottomLayout f80315b;

    /* renamed from: c */
    public DialogC21815g f80316c;

    /* renamed from: d */
    public RobotHeaderView f80317d;

    /* renamed from: e */
    public C21816h f80318e;

    /* renamed from: f */
    public RobotViewModel f80319f;

    /* renamed from: g */
    public boolean f80320g = true;

    /* renamed from: h */
    public SynthesizerListener f80321h = new C21779j();

    /* renamed from: i */
    public final StringBuilder f80322i = new StringBuilder();

    /* renamed from: j */
    public final StringBuilder f80323j = new StringBuilder();

    /* renamed from: k */
    public RecognizerListener f80324k = new C21780k();

    /* renamed from: l */
    public final C21782m f80325l = new C21782m(this, null);

    /* renamed from: m */
    public String f80326m = "";

    /* renamed from: n */
    public C21783n f80327n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$a */
    public class C21770a implements Observer<ReplyEntity> {
        public C21770a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ReplyEntity replyEntity) {
            if (replyEntity == null) {
                RobotActivity.this.onError();
                return;
            }
            RobotActivity robotActivity = RobotActivity.this;
            robotActivity.m86142T5(robotActivity.getResources().getString(C8207R.string.robot_no_play), false);
            RobotActivity.this.m86138J5(replyEntity.getMsg());
            RobotActivity.this.f80318e.m86259g(replyEntity.getMsg());
            RobotActivity.this.f80325l.m86156e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$b */
    public class ViewOnClickListenerC21771b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ButtonEntity f80329a;

        public ViewOnClickListenerC21771b(final ButtonEntity val$be) {
            this.f80329a = val$be;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotActivity.this.m86140O5(this.f80329a.getButtonType());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$c */
    public class ViewOnClickListenerC21772c implements View.OnClickListener {
        public ViewOnClickListenerC21772c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotActivity.this.f80325l.m86156e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$d */
    public class ViewOnClickListenerC21773d implements View.OnClickListener {
        public ViewOnClickListenerC21773d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$e */
    public class ViewOnClickListenerC21774e implements View.OnClickListener {
        public ViewOnClickListenerC21774e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotActivity.this.startActivity(new Intent(RobotActivity.this, (Class<?>) RobotHelpActivity.class));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$f */
    public class C21775f implements CompoundButton.OnCheckedChangeListener {
        public C21775f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            RobotActivity.this.f80320g = isChecked;
            RobotActivity.this.m86141R5(isChecked);
            if (isChecked) {
                C41215c.m166634c(RobotActivity.this.f80323j.toString(), RobotActivity.this.f80321h);
            } else {
                C41215c.m166635d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$g */
    public class C21776g extends C21813e {
        public C21776g() {
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: d */
        public void mo86147d() {
            super.mo86147d();
            RobotActivity.this.f80325l.m86154c();
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: e */
        public void mo86148e() {
            super.mo86148e();
            RobotActivity.this.m86143U5();
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: f */
        public void mo86149f() {
            super.mo86149f();
            RobotActivity.this.f80325l.m86157f();
            RobotActivity.this.m86144V5();
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
        /* renamed from: g */
        public void mo86150g() {
            super.mo86150g();
            RobotActivity.this.f80325l.m86156e();
            C41213a.m166629d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$h */
    public class C21777h implements C20753a.b {
        public C21777h() {
        }

        @Override // com.chaoxing.mobile.recognition.C20753a.b
        public void onResult(String result) {
            if (!TextUtils.isEmpty(result)) {
                Intent intent = new Intent(RobotActivity.this, (Class<?>) RecognitionActivity.class);
                intent.putExtra(RecognitionActivity.f76214n, result);
                RobotActivity.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$i */
    public class C21778i implements InitListener {
        public C21778i() {
        }

        @Override // com.iflytek.cloud.InitListener
        public void onInit(int code) {
            if (code != 0) {
                C6335d.m22919d().mo22954v("语音合成初始化失败");
            } else {
                RobotActivity robotActivity = RobotActivity.this;
                robotActivity.m86138J5(robotActivity.getResources().getString(C8207R.string.robot_cover_tip));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$j */
    public class C21779j implements SynthesizerListener {
        public C21779j() {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onCompleted(SpeechError speechError) {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onSpeakBegin() {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onSpeakPaused() {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onSpeakResumed() {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onSpeakProgress(int i11, int i12, int i22) {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onBufferProgress(int i11, int i12, int i22, String s11) {
        }

        @Override // com.iflytek.cloud.SynthesizerListener
        public void onEvent(int i11, int i12, int i22, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$k */
    public class C21780k implements RecognizerListener {
        public C21780k() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            RobotActivity.this.f80322i.setLength(0);
            C41213a.m166629d();
            C41213a.m166626a();
            RobotActivity.this.f80314a.m86241c(1);
            RobotActivity.this.m86132A5();
            RobotActivity robotActivity = RobotActivity.this;
            robotActivity.m86138J5(C41214b.m166630a(robotActivity, C8207R.string.robot_no_voice));
            RobotActivity.this.f80318e.m86258f(C8207R.string.robot_no_voice);
            RobotActivity.this.f80325l.m86156e();
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean isLast) {
            if (recognizerResult == null) {
                return;
            }
            RobotActivity.this.f80322i.append(recognizerResult.getResultString());
            if (isLast) {
                RobotActivity robotActivity = RobotActivity.this;
                robotActivity.m86107K5(robotActivity.f80322i.toString());
                RobotActivity.this.f80322i.setLength(0);
                C41213a.m166629d();
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int volume, byte[] bytes) {
            RobotActivity.this.f80315b.m86208l().m86211a(volume);
            RobotActivity.this.f80315b.m86208l().m86213c(volume);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i22, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$l */
    public class C21781l implements Observer<RobotEntity> {
        public C21781l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RobotEntity robotEntity) {
            RobotActivity.this.f80325l.m86156e();
            RobotActivity robotActivity = RobotActivity.this;
            robotActivity.m86142T5(robotActivity.f80326m, false);
            C41213a.m166629d();
            C41213a.m166626a();
            if (robotEntity == null || robotEntity.getResult() == null) {
                RobotActivity.this.onError();
            } else {
                RobotActivity.this.m86138J5(C41214b.m166631b(robotEntity));
                RobotActivity.this.m86135G5(robotEntity);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$m */
    public class C21782m {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.robot.RobotActivity$m$a */
        public class a extends C21813e {
            public a() {
            }

            @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21805a
            /* renamed from: b */
            public void mo86158b() {
                super.mo86158b();
                RobotActivity robotActivity = RobotActivity.this;
                robotActivity.m86107K5(robotActivity.f80316c.m86248f().toString());
                RobotActivity.this.f80316c.m86245c();
                RobotActivity.this.f80325l.m86156e();
            }

            @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21806b
            /* renamed from: c */
            public void mo86159c() {
                super.mo86159c();
                RobotActivity.this.m86144V5();
                RobotActivity.this.f80325l.m86157f();
            }

            @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21805a
            public void onCancel() {
                super.onCancel();
                RobotActivity.this.f80316c.m86245c();
                RobotActivity.this.f80325l.m86156e();
            }
        }

        public C21782m() {
        }

        public /* synthetic */ C21782m(RobotActivity robotActivity, ViewOnClickListenerC21773d viewOnClickListenerC21773d) {
            this();
        }

        /* renamed from: a */
        public final void m86152a() {
            if (RobotActivity.this.f80316c != null) {
                RobotActivity.this.f80316c.dismiss();
            }
        }

        /* renamed from: b */
        public final void m86153b() {
            if (RobotActivity.this.f80316c == null) {
                RobotActivity.this.f80316c = new DialogC21815g(RobotActivity.this, C25727R.style.myNoteDialogEp);
                RobotActivity.this.f80316c.m86251i(new a());
            }
            RobotActivity.this.f80316c.show();
        }

        /* renamed from: c */
        public void m86154c() {
            RobotActivity.this.f80315b.m86202f();
            m86153b();
        }

        /* renamed from: d */
        public void m86155d() {
            RobotActivity.this.f80315b.m86205i();
            m86152a();
        }

        /* renamed from: e */
        public void m86156e() {
            RobotActivity.this.f80315b.m86206j();
            m86152a();
        }

        /* renamed from: f */
        public void m86157f() {
            RobotActivity.this.f80315b.m86207k();
            m86152a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotActivity$n */
    public class C21783n extends BroadcastReceiver {
        public C21783n() {
        }

        public /* synthetic */ C21783n(RobotActivity robotActivity, ViewOnClickListenerC21773d viewOnClickListenerC21773d) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                if (!C33960f.m137136l(context)) {
                    RobotActivity.this.f80314a.m86241c(1);
                    RobotActivity.this.m86132A5();
                    C41215c.m166635d();
                    RobotActivity.this.f80318e.m86258f(C8207R.string.robot_no_network);
                    RobotActivity.this.f80325l.m86156e();
                    return;
                }
                RobotActivity.this.f80314a.m86241c(0);
                RobotActivity.this.m86132A5();
                RobotActivity robotActivity = RobotActivity.this;
                robotActivity.m86138J5(robotActivity.getResources().getString(C8207R.string.robot_cover_tip));
                RobotActivity.this.f80318e.m86255c();
                RobotActivity.this.f80325l.m86156e();
            }
        }
    }

    /* renamed from: F5 */
    private void m86106F5() {
        RobotViewModel robotViewModel = (RobotViewModel) new ViewModelProvider(this).get(RobotViewModel.class);
        this.f80319f = robotViewModel;
        robotViewModel.m86297d().observe(this, new C21781l());
        this.f80319f.m86299f().observe(this, new C21770a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m86107K5(String query) {
        this.f80326m = query;
        m86142T5(query, true);
        this.f80318e.m86260h();
        this.f80319f.m86296c(query);
    }

    /* renamed from: P5 */
    private void m86108P5() {
        ViewOnClickListenerC21773d viewOnClickListenerC21773d = null;
        if (this.f80327n == null) {
            this.f80327n = new C21783n(this, viewOnClickListenerC21773d);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.f80327n, intentFilter, C41380a.m167629a(this), null);
    }

    private void initView() {
        ((TextView) findViewById(C8207R.id.back)).setOnClickListener(new ViewOnClickListenerC21773d());
        ((ImageView) findViewById(C8207R.id.help)).setOnClickListener(new ViewOnClickListenerC21774e());
        C21814f c21814f = new C21814f((LottieAnimationView) findViewById(C8207R.id.emoji));
        this.f80314a = c21814f;
        c21814f.m86241c(0);
        m86133C5();
        this.f80317d = (RobotHeaderView) findViewById(C8207R.id.header_view);
        m86132A5();
        C21816h c21816h = new C21816h(this, (RelativeLayout) findViewById(C8207R.id.content));
        this.f80318e = c21816h;
        c21816h.m86255c();
        CheckBox checkBox = (CheckBox) findViewById(C8207R.id.robot_reading_voice);
        checkBox.setChecked(this.f80320g);
        checkBox.setOnCheckedChangeListener(new C21775f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError() {
        this.f80314a.m86241c(1);
        m86132A5();
        m86138J5(C41214b.m166630a(this, C8207R.string.robot_i_dont_know));
        this.f80318e.m86258f(C8207R.string.robot_i_dont_know);
        this.f80325l.m86156e();
    }

    /* renamed from: y5 */
    private void m86131y5() {
        new C38876c(this).m158744r("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: ul.a
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                RobotActivity.m86109T4(this.f147918a, (C38875b) obj);
            }
        });
    }

    /* renamed from: A5 */
    public final void m86132A5() {
        this.f80317d.setVisibility(8);
    }

    /* renamed from: C5 */
    public final void m86133C5() {
        RobotBottomLayout robotBottomLayout = (RobotBottomLayout) findViewById(C8207R.id.bottom_layout);
        this.f80315b = robotBottomLayout;
        robotBottomLayout.setOnRobotListener(new C21776g());
        this.f80315b.m86208l().m86212b(0, 30);
        this.f80315b.m86208l().m86214d(0, 30);
        this.f80325l.m86156e();
    }

    /* renamed from: E5 */
    public final void m86134E5() {
        C41215c.m166633b(this, new C21778i());
    }

    /* renamed from: H5 */
    public final void m86136H5(RobotEntity response) {
        this.f80315b.m86201e().m86210b();
        ResultEntity result = response.getResult();
        this.f80314a.m86241c(result.getExpressionType());
        List<ButtonEntity> buttonList = result.getButtonList();
        if (buttonList == null || buttonList.size() <= 0) {
            this.f80325l.m86156e();
            return;
        }
        for (ButtonEntity buttonEntity : buttonList) {
            RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this).inflate(C8207R.layout.item_robot_feed_back, (ViewGroup) null);
            TextView textView = (TextView) relativeLayout.findViewById(C8207R.id.feed_back);
            textView.setText(buttonEntity.getButtonName());
            if (C21817i.a.f80406a.equals(buttonEntity.getButtonType())) {
                textView.setTag(buttonEntity.getButtonUrl());
                textView.setOnClickListener(new ViewOnClickListenerC21771b(buttonEntity));
            } else if (C21817i.a.f80407b.equals(buttonEntity.getButtonType())) {
                textView.setOnClickListener(new ViewOnClickListenerC21772c());
            }
            this.f80315b.m86201e().m86209a(relativeLayout);
        }
        this.f80325l.m86155d();
    }

    /* renamed from: I5 */
    public final void m86137I5(RobotEntity entity) {
        this.f80318e.m86257e(entity);
    }

    /* renamed from: L5 */
    public final void m86139L5(String s11) {
        this.f80323j.setLength(0);
        this.f80323j.append(s11);
    }

    /* renamed from: O5 */
    public final void m86140O5(String mode) {
        this.f80319f.m86298e(AccountManager.m97946E().m97969F().getPuid(), mode);
    }

    /* renamed from: R5 */
    public final void m86141R5(boolean isSpeechSynthesizerStarted) {
        getSharedPreferences(f80311o, 0).edit().putBoolean(f80312p, isSpeechSynthesizerStarted).apply();
    }

    /* renamed from: U5 */
    public final void m86143U5() {
        Intent intent = new Intent(this, (Class<?>) CameraActivity.class);
        intent.putExtra(CameraActivity.f86730y, C35319a.m140660a(this).getAbsolutePath());
        intent.putExtra(CameraActivity.f86731z, CameraActivity.f86722A);
        startActivityForResult(intent, 35);
    }

    /* renamed from: V5 */
    public final void m86144V5() {
        C41213a.m166628c(this, this.f80324k);
    }

    /* renamed from: z5 */
    public final boolean m86145z5() {
        return getSharedPreferences(f80311o, 0).getBoolean(f80312p, true);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m86109T4(RobotActivity robotActivity, C38875b c38875b) {
        robotActivity.getClass();
        if (!c38875b.f141759b) {
            C6518a.m23605j(robotActivity, C8207R.string.public_permission_record_audio).m23623s();
        }
    }

    /* renamed from: G5 */
    public final void m86135G5(RobotEntity response) {
        m86136H5(response);
        m86137I5(response);
    }

    /* renamed from: J5 */
    public final void m86138J5(String s11) {
        m86139L5(s11);
        if (this.f80320g) {
            C41215c.m166635d();
            C41215c.m166634c(s11, this.f80321h);
        }
    }

    /* renamed from: T5 */
    public final void m86142T5(String query, boolean isLoadingVisible) {
        int i11;
        int i12;
        boolean zIsEmpty = TextUtils.isEmpty(query);
        RobotHeaderView robotHeaderViewM86220d = this.f80317d.m86220d(query);
        int i13 = 0;
        if (zIsEmpty) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        RobotHeaderView robotHeaderViewM86221e = robotHeaderViewM86220d.m86221e(i11);
        if (isLoadingVisible) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        RobotHeaderView robotHeaderViewM86218b = robotHeaderViewM86221e.m86218b(i12);
        if (zIsEmpty && !isLoadingVisible) {
            i13 = 8;
        }
        robotHeaderViewM86218b.setVisibility(i13);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.transparent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 35 && resultCode == -1) {
            C6518a.m23605j(this, C8207R.string.robot_ocring).m23623s();
            C20753a.m82110a(this, this, C35319a.m140660a(this).getAbsolutePath(), new C21777h());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        setContentView(C8207R.layout.activity_robot);
        this.f80320g = m86145z5();
        initView();
        m86106F5();
        m86131y5();
        m86108P5();
        m86134E5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C21783n c21783n = this.f80327n;
        if (c21783n != null) {
            unregisterReceiver(c21783n);
        }
        this.f80314a.m86242d();
        C41213a.m166627b();
        C41215c.m166632a();
        m86140O5(C21817i.a.f80406a);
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
}
