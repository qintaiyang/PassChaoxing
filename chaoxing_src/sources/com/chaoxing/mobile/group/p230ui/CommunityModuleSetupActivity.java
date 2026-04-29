package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.CommModuleSetupBean;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.p230ui.CommModuleSetupAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40752o;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommunityModuleSetupActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f50766a;

    /* renamed from: b */
    public View f50767b;

    /* renamed from: c */
    public SwipeRecyclerView f50768c;

    /* renamed from: d */
    public CommModuleSetupAdapter f50769d;

    /* renamed from: e */
    public Group f50770e;

    /* renamed from: f */
    public TopicDetailViewModel f50771f;

    /* renamed from: g */
    public List<CommModuleSetupBean> f50772g = new ArrayList();

    /* renamed from: h */
    public boolean f50773h = false;

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f50774i = new C14653b();

    /* renamed from: j */
    public CommModuleSetupAdapter.InterfaceC14635d f50775j = new C14655d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommunityModuleSetupActivity$a */
    public class C14652a implements Observer<TData<TopicParseList<CommModuleSetupBean>>> {
        public C14652a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicParseList<CommModuleSetupBean>> topicParseListTData) {
            CommunityModuleSetupActivity.this.f50767b.setVisibility(8);
            if (topicParseListTData == null || topicParseListTData.getResult() != 1) {
                if (topicParseListTData == null || TextUtils.isEmpty(topicParseListTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(CommunityModuleSetupActivity.this, topicParseListTData.getErrorMsg()).m23623s();
                return;
            }
            List<CommModuleSetupBean> list = topicParseListTData.getData().getList();
            CommunityModuleSetupActivity.this.f50772g.clear();
            if (list != null && !list.isEmpty()) {
                CommunityModuleSetupActivity.this.f50772g.addAll(list);
            }
            if (CommunityModuleSetupActivity.this.f50769d != null) {
                CommunityModuleSetupActivity.this.f50769d.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommunityModuleSetupActivity$b */
    public class C14653b implements CToolbar.InterfaceC8173c {
        public C14653b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CommunityModuleSetupActivity.this.f50766a.getLeftAction()) {
                CommunityModuleSetupActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommunityModuleSetupActivity$c */
    public class C14654c implements Observer<TData<String>> {
        public C14654c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            CommunityModuleSetupActivity.this.f50767b.setVisibility(8);
            if (stringTData != null && stringTData.getResult() == 1) {
                CommunityModuleSetupActivity.this.m56594e5();
                CommunityModuleSetupActivity.this.f50773h = true;
                return;
            }
            CommunityModuleSetupActivity.this.f50773h = false;
            CommunityModuleSetupActivity.this.m56594e5();
            if (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) {
                return;
            }
            C6518a.m23606k(CommunityModuleSetupActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommunityModuleSetupActivity$d */
    public class C14655d implements CommModuleSetupAdapter.InterfaceC14635d {
        public C14655d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.CommModuleSetupAdapter.InterfaceC14635d
        /* renamed from: a */
        public void mo56499a(CommModuleSetupBean commModuleSetupBean) {
            if (C33147g.m134601b(1000L) || commModuleSetupBean == null) {
                return;
            }
            CommunityModuleSetupActivity.this.m56595g5(commModuleSetupBean);
        }
    }

    /* renamed from: f5 */
    public static void m56593f5(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) CommunityModuleSetupActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    private void initView() {
        this.f50766a = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f50767b = findViewById(C8207R.id.pbWait);
        this.f50766a.setOnActionClickListener(this.f50774i);
        this.f50766a.getTitleView().setText("模块配置");
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.lvTopic);
        this.f50768c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        CommModuleSetupAdapter commModuleSetupAdapter = new CommModuleSetupAdapter(this, this.f50772g);
        this.f50769d = commModuleSetupAdapter;
        commModuleSetupAdapter.m56497r(this.f50775j);
        this.f50768c.setAdapter(this.f50769d);
    }

    /* renamed from: e5 */
    public final void m56594e5() {
        if (this.f50770e == null) {
            return;
        }
        this.f50767b.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f50770e.getBbsid());
        this.f50771f.m61680z(map, this.f50770e.getBbsid()).observe(this, new C14652a());
    }

    /* renamed from: g5 */
    public final void m56595g5(CommModuleSetupBean commModuleSetupBean) {
        if (this.f50770e == null) {
            return;
        }
        this.f50767b.setVisibility(0);
        int type = commModuleSetupBean.getType();
        int i11 = commModuleSetupBean.getOpen() != 1 ? 1 : 0;
        HashMap map = new HashMap();
        map.put("bbsid", this.f50770e.getBbsid());
        map.put("type", type + "");
        map.put("open", Integer.valueOf(i11));
        this.f50771f.m61650U(map, this.f50770e.getBbsid()).observe(this, new C14654c());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f50773h) {
            EventBus.getDefault().post(new C40752o(3));
        }
        super.onDestroy();
    }

    private void initData() {
        m56594e5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_comm_modulesetuplist);
        this.f50771f = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f50770e = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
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
