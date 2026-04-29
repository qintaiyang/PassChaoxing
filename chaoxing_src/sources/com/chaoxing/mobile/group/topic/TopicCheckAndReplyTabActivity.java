package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicCheckAndReplyTabActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final String f49523m = "isTabMode";

    /* renamed from: a */
    public FragmentManager f49524a;

    /* renamed from: b */
    public Button f49525b;

    /* renamed from: c */
    public View f49526c;

    /* renamed from: d */
    public RadioGroup f49527d;

    /* renamed from: e */
    public RadioButton f49528e;

    /* renamed from: f */
    public RadioButton f49529f;

    /* renamed from: g */
    public View f49530g;

    /* renamed from: h */
    public boolean f49531h;

    /* renamed from: i */
    public TopicCheckListFragment f49532i = null;

    /* renamed from: j */
    public TopicReplyCheckListFragment f49533j = null;

    /* renamed from: k */
    public Group f49534k;

    /* renamed from: l */
    public int f49535l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckAndReplyTabActivity$a */
    public class C14337a implements RadioGroup.OnCheckedChangeListener {
        public C14337a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            FragmentTransaction fragmentTransactionBeginTransaction = TopicCheckAndReplyTabActivity.this.f49524a.beginTransaction();
            fragmentTransactionBeginTransaction.replace(C8207R.id.fl_frame_context, TopicCheckAndReplyTabActivity.this.f49535l == 2 ? TopicCheckAndReplyTabActivity.this.m55435W4(checkedId) : TopicCheckAndReplyTabActivity.this.m55436X4());
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* renamed from: c5 */
    public final void m55438c5(int type) {
        if (type == 0) {
            this.f49528e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f49529f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (type == 1) {
            this.f49528e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f49529f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
        }
    }

    /* renamed from: b5 */
    public static void m55434b5(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) TopicCheckAndReplyTabActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    private void initData() {
        if (this.f49535l == 2) {
            this.f49528e.setChecked(true);
            return;
        }
        this.f49529f.setChecked(true);
        this.f49526c.setVisibility(8);
        this.f49530g.setVisibility(8);
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f49525b = button;
        button.setOnClickListener(this);
        this.f49526c = findViewById(C8207R.id.rl_tab_view);
        this.f49530g = findViewById(C8207R.id.view_line);
        this.f49524a = getSupportFragmentManager();
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rg_tab);
        this.f49527d = radioGroup;
        radioGroup.setOnCheckedChangeListener(new C14337a());
        this.f49528e = (RadioButton) findViewById(C8207R.id.rb_been_issued);
        this.f49529f = (RadioButton) findViewById(C8207R.id.rb_audit);
        if (Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN)) {
            this.f49528e.setTextSize(13.0f);
            this.f49529f.setTextSize(13.0f);
        }
    }

    /* renamed from: W4 */
    public Fragment m55435W4(int index) {
        Bundle bundle;
        Fragment fragment;
        if (index == C8207R.id.rb_been_issued) {
            this.f49532i = new TopicCheckListFragment();
            bundle = new Bundle(getIntent().getExtras());
            m55438c5(0);
            fragment = this.f49532i;
        } else if (index == C8207R.id.rb_audit) {
            this.f49533j = new TopicReplyCheckListFragment();
            bundle = new Bundle(getIntent().getExtras());
            m55438c5(1);
            fragment = this.f49533j;
        } else {
            bundle = null;
            fragment = null;
        }
        bundle.putBoolean(f49523m, true);
        bundle.putParcelable("group", this.f49534k);
        fragment.setArguments(bundle);
        return fragment;
    }

    /* renamed from: X4 */
    public Fragment m55436X4() {
        this.f49533j = new TopicReplyCheckListFragment();
        Bundle bundle = new Bundle(getIntent().getExtras());
        m55438c5(1);
        bundle.putBoolean(f49523m, false);
        bundle.putParcelable("group", this.f49534k);
        this.f49533j.setArguments(bundle);
        return this.f49533j;
    }

    /* renamed from: a5 */
    public boolean m55437a5() {
        Group group = this.f49534k;
        return (group == null || group.getGroupAuth() == null || this.f49534k.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topiccheckandreply_tab);
        if (getIntent() != null) {
            this.f49531h = getIntent().getBooleanExtra("choiceModel", false);
            this.f49534k = (Group) getIntent().getParcelableExtra("group");
            this.f49535l = getIntent().getIntExtra("routingType", 0);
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
