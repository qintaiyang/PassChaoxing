package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.HashMap;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UsersTopicTabActivity extends BaseActivity {

    /* renamed from: o */
    public static final String f50102o = "UsersTopicTabActivity";

    /* renamed from: a */
    public FragmentManager f50103a;

    /* renamed from: b */
    public CToolbar f50104b;

    /* renamed from: c */
    public View f50105c;

    /* renamed from: d */
    public RadioGroup f50106d;

    /* renamed from: e */
    public RadioButton f50107e;

    /* renamed from: f */
    public RadioButton f50108f;

    /* renamed from: g */
    public RadioButton f50109g;

    /* renamed from: h */
    public RadioButton f50110h;

    /* renamed from: i */
    public boolean f50111i;

    /* renamed from: k */
    public Group f50113k;

    /* renamed from: l */
    public GroupModel f50114l;

    /* renamed from: m */
    public int f50115m;

    /* renamed from: j */
    public UsersTopicTabOverallFragment f50112j = null;

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f50116n = new C14506b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabActivity$a */
    public class C14505a implements RadioGroup.OnCheckedChangeListener {
        public C14505a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            FragmentTransaction fragmentTransactionBeginTransaction = UsersTopicTabActivity.this.f50103a.beginTransaction();
            fragmentTransactionBeginTransaction.replace(C8207R.id.fl_frame_context, UsersTopicTabActivity.this.m55952f5(checkedId));
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabActivity$b */
    public class C14506b implements CToolbar.InterfaceC8173c {
        public C14506b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == UsersTopicTabActivity.this.f50104b.getLeftAction()) {
                UsersTopicTabActivity.this.onBackPressed();
            } else {
                if (actionView != UsersTopicTabActivity.this.f50104b.getRightAction() || C33147g.m134601b(500L) || UsersTopicTabActivity.this.f50112j == null) {
                    return;
                }
                UsersTopicTabActivity.this.f50112j.m56017T9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabActivity$c */
    public class C14507c implements UsersTopicTabOverallFragment.InterfaceC14528t {
        public C14507c() {
        }

        @Override // com.chaoxing.mobile.group.topic.UsersTopicTabOverallFragment.InterfaceC14528t
        /* renamed from: a */
        public void mo55955a(boolean isShow) {
            if (isShow) {
                UsersTopicTabActivity.this.m55949i5(false);
            } else {
                UsersTopicTabActivity.this.m55949i5(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicTabActivity$d */
    public class C14508d implements Observer<C32518b<TData<Group>>> {
        public C14508d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            if (apiResponse.m132376g()) {
                TData<Group> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22905d(UsersTopicTabActivity.f50102o, "getGroupInfo getResult = 1");
                    UsersTopicTabActivity.this.f50113k = apiResponse.f125855c.getData();
                    if (UsersTopicTabActivity.this.f50113k != null) {
                        UsersTopicTabActivity.this.m55954l5();
                    }
                }
                C6335d.m22919d().m23008u().mo22905d(UsersTopicTabActivity.f50102o, "getGroupInfo isSuccessful");
                return;
            }
            if (apiResponse.m132373d()) {
                return;
            }
            apiResponse.m132375f();
        }
    }

    /* renamed from: h5 */
    public static void m55948h5(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) UsersTopicTabActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m55949i5(boolean isEnabled) {
        if (isEnabled) {
            this.f50104b.getRightAction().setEnabled(true);
            this.f50104b.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f50104b.getRightAction().setEnabled(false);
            this.f50104b.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    private void initData() {
        if (this.f50115m != 1) {
            m55954l5();
        } else {
            this.f50105c.setVisibility(8);
            m55951e5();
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f50104b = cToolbar;
        cToolbar.setOnActionClickListener(this.f50116n);
        this.f50104b.getTitleView().setText(getString(C8207R.string.personcenter_myTopic));
        this.f50104b.getRightAction().setText(getString(C8207R.string.edit_resource));
        m55949i5(false);
        this.f50105c = findViewById(C8207R.id.rl_tab_view);
        this.f50103a = getSupportFragmentManager();
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rg_tab);
        this.f50106d = radioGroup;
        radioGroup.setOnCheckedChangeListener(new C14505a());
        this.f50107e = (RadioButton) findViewById(C8207R.id.rb_been_issued);
        this.f50108f = (RadioButton) findViewById(C8207R.id.rb_audit);
        this.f50109g = (RadioButton) findViewById(C8207R.id.rb_notpass);
        this.f50110h = (RadioButton) findViewById(C8207R.id.rb_bedelete);
    }

    /* renamed from: j5 */
    private void m55950j5(int type) {
        this.f50104b.getRightAction().setVisibility(0);
        if (type == 0) {
            this.f50107e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f50108f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50109g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50110h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (type == 1) {
            this.f50107e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50108f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f50109g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50110h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (type == 2) {
            this.f50107e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50108f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50109g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f50110h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (type == 3) {
            this.f50107e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50108f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50109g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f50110h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, C8207R.drawable.icon_recly_topic_tab);
            this.f50104b.getRightAction().setVisibility(8);
        }
        UsersTopicTabOverallFragment usersTopicTabOverallFragment = this.f50112j;
        if (usersTopicTabOverallFragment != null) {
            usersTopicTabOverallFragment.m56023ua(new C14507c());
        }
    }

    /* renamed from: e5 */
    public final void m55951e5() {
        if (this.f50113k == null) {
            return;
        }
        this.f50114l.m61617b(this.f50113k.getBbsid(), "", 256, new HashMap()).observe(this, new C14508d());
    }

    /* renamed from: f5 */
    public Fragment m55952f5(int index) {
        this.f50112j = new UsersTopicTabOverallFragment();
        Bundle bundle = new Bundle(getIntent().getExtras());
        bundle.putParcelable("group", this.f50113k);
        if (index == C8207R.id.rb_been_issued) {
            bundle.putInt("typeValue", 0);
            m55950j5(0);
        } else if (index == C8207R.id.rb_audit) {
            bundle.putInt("typeValue", 1);
            m55950j5(1);
        } else if (index == C8207R.id.rb_notpass) {
            bundle.putInt("typeValue", 2);
            m55950j5(2);
        } else if (index == C8207R.id.rb_bedelete) {
            bundle.putInt("typeValue", 3);
            m55950j5(3);
        }
        this.f50112j.setArguments(bundle);
        return this.f50112j;
    }

    /* renamed from: g5 */
    public boolean m55953g5() {
        Group group = this.f50113k;
        return (group == null || group.getGroupAuth() == null || this.f50113k.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: l5 */
    public final void m55954l5() {
        this.f50107e.setChecked(true);
        Group group = this.f50113k;
        if (group == null || group.getGroupAuth() == null) {
            return;
        }
        if (this.f50113k.getGroupAuth().getModifyName() == 1 || m55953g5()) {
            this.f50105c.setVisibility(8);
        } else {
            this.f50105c.setVisibility(0);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_users_topictab);
        this.f50114l = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        if (getIntent() != null) {
            this.f50111i = getIntent().getBooleanExtra("choiceModel", false);
            this.f50113k = (Group) getIntent().getParcelableExtra("group");
            this.f50115m = getIntent().getIntExtra("client_open_my_topic_list", 0);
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
