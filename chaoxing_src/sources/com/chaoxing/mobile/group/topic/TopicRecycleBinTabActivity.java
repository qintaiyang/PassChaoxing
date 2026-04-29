package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleBinTabActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public FragmentManager f49955a;

    /* renamed from: b */
    public RadioGroup f49956b;

    /* renamed from: c */
    public RadioButton f49957c;

    /* renamed from: d */
    public RadioButton f49958d;

    /* renamed from: e */
    public Button f49959e;

    /* renamed from: f */
    public ImageView f49960f;

    /* renamed from: g */
    public Button f49961g;

    /* renamed from: h */
    public boolean f49962h;

    /* renamed from: i */
    public TopicRecycleBinOverallFragment f49963i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinTabActivity$a */
    public class C14472a implements RadioGroup.OnCheckedChangeListener {
        public C14472a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            FragmentTransaction fragmentTransactionBeginTransaction = TopicRecycleBinTabActivity.this.f49955a.beginTransaction();
            fragmentTransactionBeginTransaction.replace(C8207R.id.fl_frame_context, TopicRecycleBinTabActivity.this.m55848U4(checkedId));
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinTabActivity$b */
    public class C14473b implements TopicRecycleBinOverallFragment.InterfaceC14458m0 {
        public C14473b() {
        }

        @Override // com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment.InterfaceC14458m0
        /* renamed from: a */
        public void mo55839a(boolean isShow) {
            if (isShow) {
                TopicRecycleBinTabActivity.this.f49960f.setVisibility(8);
            } else {
                TopicRecycleBinTabActivity.this.f49960f.setVisibility(0);
            }
        }
    }

    /* renamed from: X4 */
    private void m55847X4(int type) {
        if (type == 1) {
            this.f49957c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f49958d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f49957c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f49958d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
        }
        TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = this.f49963i;
        if (topicRecycleBinOverallFragment != null) {
            topicRecycleBinOverallFragment.m55832sb(new C14473b());
        }
    }

    /* renamed from: W4 */
    public static void m55846W4(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) TopicRecycleBinTabActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    private void initData() {
        this.f49957c = (RadioButton) findViewById(C8207R.id.rb_myradio);
        this.f49958d = (RadioButton) findViewById(C8207R.id.rb_myradiome);
        this.f49957c.setChecked(true);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f49959e = button;
        button.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivAddMenu);
        this.f49960f = imageView;
        imageView.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f49961g = button2;
        button2.setTextColor(Color.parseColor("#0099ff"));
        if (this.f49962h) {
            this.f49961g.setVisibility(0);
        } else {
            this.f49961g.setVisibility(8);
        }
        this.f49955a = getSupportFragmentManager();
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rg_tab);
        this.f49956b = radioGroup;
        radioGroup.setOnCheckedChangeListener(new C14472a());
    }

    /* renamed from: U4 */
    public Fragment m55848U4(int index) {
        if (index == C8207R.id.rb_myradio) {
            this.f49963i = new TopicRecycleBinOverallFragment();
            Bundle bundle = new Bundle(getIntent().getExtras());
            bundle.putInt("typeValue", 0);
            this.f49963i.setArguments(bundle);
            m55847X4(1);
        } else if (index == C8207R.id.rb_myradiome) {
            this.f49963i = new TopicRecycleBinOverallFragment();
            Bundle bundle2 = new Bundle(getIntent().getExtras());
            bundle2.putInt("typeValue", 1);
            this.f49963i.setArguments(bundle2);
            m55847X4(2);
        }
        return this.f49963i;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.btnLeft) {
            finish();
        } else if (view.getId() == C8207R.id.ivAddMenu) {
            this.f49963i.m55828eb(this.f49960f);
        } else if (view.getId() == C8207R.id.btnLeft2) {
            this.f49963i.m55831pb();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topicrecyclebintab);
        if (getIntent() != null) {
            this.f49962h = getIntent().getBooleanExtra("choiceModel", false);
        }
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
