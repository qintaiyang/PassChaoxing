package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.activity.result.ActivityResultCaller;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.CourseGroupInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListActivity extends BaseActivity {

    /* renamed from: m */
    public static final int f47780m = 64172;

    /* renamed from: n */
    public static final int f47781n = 39152;

    /* renamed from: o */
    public static final String f47782o = "TopicSubListFragment";

    /* renamed from: p */
    public static final String f47783p = "ResourceTopicListFragment";

    /* renamed from: a */
    public Group f47784a;

    /* renamed from: b */
    public String f47785b;

    /* renamed from: c */
    public String f47786c;

    /* renamed from: d */
    public String f47787d;

    /* renamed from: e */
    public View f47788e;

    /* renamed from: f */
    public View f47789f;

    /* renamed from: h */
    public TopicSubListFragment f47791h;

    /* renamed from: i */
    public ResourceTopicListFragment f47792i;

    /* renamed from: j */
    public String f47793j;

    /* renamed from: k */
    public CourseGroupInfo f47794k;

    /* renamed from: g */
    public HandlerC13950f f47790g = new HandlerC13950f(this, null);

    /* renamed from: l */
    public DataLoader.OnCompleteListener f47795l = new C13946b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$a */
    public class ViewOnClickListenerC13945a implements View.OnClickListener {
        public ViewOnClickListenerC13945a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TopicListActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$b */
    public class C13946b implements DataLoader.OnCompleteListener {
        public C13946b() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId != 39152) {
                return;
            }
            DataParser.parseObject(context, result, Group.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$c */
    public class RunnableC13947c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$isManager;

        public RunnableC13947c(final boolean val$isManager) {
            this.val$isManager = val$isManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicListActivity.this.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (TopicListActivity.this.f47784a.getHasRecs() == 0 && !this.val$isManager) {
                TopicListActivity.this.getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment, TopicListActivity.this.f47791h).commit();
            } else {
                TopicListActivity.this.getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment, TopicListActivity.this.f47792i).commit();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$d */
    public class ViewOnClickListenerC13948d implements View.OnClickListener {
        public ViewOnClickListenerC13948d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicListActivity.this.m53696f5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$e */
    public final class C13949e implements LoaderManager.LoaderCallbacks<Result> {
        public C13949e() {
        }

        public /* synthetic */ C13949e(TopicListActivity topicListActivity, ViewOnClickListenerC13945a viewOnClickListenerC13945a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicListActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 39152) {
                TopicListActivity.this.m53695e5(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 39152) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(TopicListActivity.this, args);
            dataLoader.setOnCompleteListener(TopicListActivity.this.f47795l);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicListActivity$f */
    public static class HandlerC13950f extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        WeakReference<TopicListActivity> weakReference;

        public /* synthetic */ HandlerC13950f(TopicListActivity topicListActivity, ViewOnClickListenerC13945a viewOnClickListenerC13945a) {
            this(topicListActivity);
        }

        private HandlerC13950f(TopicListActivity activity) {
            this.weakReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m53696f5() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86630C4(this.f47785b, this.f47786c, AccountManager.m97946E().m97969F().getPuid(), 256));
        getSupportLoaderManager().destroyLoader(f47781n);
        this.f47788e.setVisibility(0);
        this.f47789f.setVisibility(8);
        this.f47789f.setOnClickListener(null);
        getSupportLoaderManager().initLoader(f47781n, bundle, new C13949e(this, null));
    }

    /* renamed from: c5 */
    public final boolean m53697c5(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        TopicSubListFragment topicSubListFragment = this.f47791h;
        if (topicSubListFragment != null && topicSubListFragment.isAdded() && C0264s.m968a(this.f47791h)) {
            TopicSubListFragment topicSubListFragment2 = this.f47791h;
            if (topicSubListFragment2.hasPrevious() && topicSubListFragment2.onBackPressed()) {
                return;
            }
        }
        ResourceTopicListFragment resourceTopicListFragment = this.f47792i;
        if (resourceTopicListFragment != null && resourceTopicListFragment.isAdded()) {
            ActivityResultCaller activityResultCaller = this.f47792i;
            if (activityResultCaller instanceof InterfaceC32467c) {
                InterfaceC32467c interfaceC32467c = (InterfaceC32467c) activityResultCaller;
                if (interfaceC32467c.hasPrevious() && interfaceC32467c.onBackPressed()) {
                    return;
                }
            }
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m53695e5(Result result) {
        if (result.getStatus() == 1) {
            this.f47784a = (Group) result.getData();
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                extras.putParcelable("group", this.f47784a);
                extras.putString("validateMsgId", this.f47793j);
            }
            boolean zM53697c5 = m53697c5(this.f47784a);
            if (this.f47784a.getHasRecs() <= 0 && !zM53697c5) {
                this.f47791h = TopicSubListFragment.m60680cd(extras);
            } else {
                this.f47792i = ResourceTopicListFragment.m53443Vb(extras);
            }
            this.f47790g.post(new RunnableC13947c(zM53697c5));
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
        this.f47789f.setVisibility(0);
        this.f47789f.setOnClickListener(new ViewOnClickListenerC13948d());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Resources.NotFoundException {
        Group group;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 64172 && resultCode == -1 && data != null && (group = (Group) data.getParcelableExtra("group")) != null) {
            Group group2 = this.f47784a;
            if (group2 != null) {
                group2.setHasRecs(group.getHasRecs());
                this.f47784a.setTopicIndex(group.getTopicIndex());
            }
            if (this.f47792i == null) {
                this.f47792i = ResourceTopicListFragment.m53443Vb(getIntent().getExtras());
                getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment, this.f47792i, "ResourceTopicListFragment").commit();
            } else {
                if (this.f47791h != null) {
                    getSupportFragmentManager().beginTransaction().hide(this.f47791h).commit();
                }
                getSupportFragmentManager().beginTransaction().show(this.f47792i).commit();
                this.f47792i.m53498Hc();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String name;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topic_list2);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f47784a = (Group) extras.getParcelable("group");
            this.f47785b = extras.getString("groupId");
            this.f47786c = extras.getString("bbsId");
            this.f47787d = extras.getString("name");
            this.f47793j = extras.getString("validateMsgId");
            Object objM47321d = C12265d.m47318b().m47321d("courseGroupInfo");
            if (objM47321d != null) {
                this.f47794k = (CourseGroupInfo) objM47321d;
            }
        }
        Group group = this.f47784a;
        if (group != null) {
            this.f47785b = group.getId();
            this.f47786c = this.f47784a.getBbsid();
            this.f47787d = this.f47784a.getName();
        }
        if (this.f47794k != null) {
            super.setStatusBarColor();
        } else {
            setStatusBarColor();
        }
        findViewById(C8207R.id.btnLeft).setOnClickListener(new ViewOnClickListenerC13945a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        Group group2 = this.f47784a;
        if (group2 != null) {
            name = group2.getName();
        } else {
            name = this.f47787d;
        }
        textView.setText(name);
        this.f47788e = findViewById(C8207R.id.pbWait);
        View viewFindViewById = findViewById(C8207R.id.reload);
        this.f47789f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f47792i = ResourceTopicListFragment.m53443Vb(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fragment, this.f47792i).commit();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C14536h.m56046t().m56053k();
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

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
