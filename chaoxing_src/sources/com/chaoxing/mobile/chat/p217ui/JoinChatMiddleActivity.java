package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JoinChatMiddleActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: p */
    public static final int f32426p = 65333;

    /* renamed from: a */
    public TextView f32427a;

    /* renamed from: b */
    public Button f32428b;

    /* renamed from: c */
    public GroupAvatar f32429c;

    /* renamed from: d */
    public TextView f32430d;

    /* renamed from: e */
    public TextView f32431e;

    /* renamed from: f */
    public Button f32432f;

    /* renamed from: g */
    public View f32433g;

    /* renamed from: h */
    public View f32434h;

    /* renamed from: i */
    public Activity f32435i;

    /* renamed from: j */
    public LoaderManager f32436j;

    /* renamed from: k */
    public C8717g0 f32437k;

    /* renamed from: l */
    public String f32438l;

    /* renamed from: m */
    public String f32439m;

    /* renamed from: n */
    public ArrayList<String> f32440n;

    /* renamed from: o */
    public String f32441o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.JoinChatMiddleActivity$a */
    public class C9718a extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.JoinChatMiddleActivity$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isJoinGroup;

            public a(final boolean val$isJoinGroup) {
                this.val$isJoinGroup = val$isJoinGroup;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (JoinChatMiddleActivity.this.f32435i != null && !JoinChatMiddleActivity.this.f32435i.isFinishing()) {
                    if (this.val$isJoinGroup) {
                        JoinChatMiddleActivity.this.m37377h5();
                    } else {
                        JoinChatMiddleActivity.this.m37381n5();
                        JoinChatMiddleActivity.this.m37378i5();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9718a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            JoinChatMiddleActivity.this.runOnUiThread(new a(JoinChatMiddleActivity.this.f32437k.m33358b1(JoinChatMiddleActivity.this.f32438l)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.JoinChatMiddleActivity$b */
    public class RunnableC9719b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9719b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (JoinChatMiddleActivity.this.f32435i != null && !JoinChatMiddleActivity.this.f32435i.isFinishing()) {
                JoinChatMiddleActivity.this.f32435i.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.JoinChatMiddleActivity$c */
    public class C9720c extends C26058b {
        public C9720c() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (JoinChatMiddleActivity.this.f32435i == null || JoinChatMiddleActivity.this.f32435i.isFinishing()) {
                return;
            }
            JoinChatMiddleActivity.this.f32433g.setVisibility(8);
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                C6518a.m23606k(JoinChatMiddleActivity.this.f32435i, tData.getErrorMsg()).m23623s();
            } else {
                JoinChatMiddleActivity.this.m37377h5();
                if (TextUtils.isEmpty(JoinChatMiddleActivity.this.f32441o)) {
                    return;
                }
                EventBus.getDefault().post(new C14131c0(JoinChatMiddleActivity.this.f32441o, 1));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.JoinChatMiddleActivity$d */
    public class C9721d implements LoaderManager.LoaderCallbacks<Result> {
        public C9721d() {
        }

        public /* synthetic */ C9721d(JoinChatMiddleActivity joinChatMiddleActivity, C9718a c9718a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            JoinChatMiddleActivity.this.f32436j.destroyLoader(loader.getId());
            if (loader.getId() != 65333) {
                return;
            }
            JoinChatMiddleActivity.this.m37382q5(data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(JoinChatMiddleActivity.this.f32435i, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f32427a = textView;
        textView.setText(C8207R.string.addChat_title_middle);
        this.f32428b = (Button) findViewById(C8207R.id.btnLeft);
        this.f32429c = (GroupAvatar) findViewById(C8207R.id.ivLogo);
        if (C22002o.m87784a().m87790f(this)) {
            this.f32429c.m57356f(1, 2);
        } else {
            this.f32429c.mo38551e(1);
        }
        this.f32430d = (TextView) findViewById(C8207R.id.tvName);
        this.f32431e = (TextView) findViewById(C8207R.id.tvCount);
        this.f32432f = (Button) findViewById(C8207R.id.btnAdd);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f32433g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.llContent);
        this.f32434h = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f32432f.setOnClickListener(this);
        this.f32428b.setOnClickListener(this);
    }

    /* renamed from: h5 */
    public final void m37377h5() {
        Intent intent = new Intent(this.f32435i, (Class<?>) ChattingActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("imGroupName", this.f32438l);
        this.f32435i.startActivity(intent);
        new Handler().postDelayed(new RunnableC9719b(), 100L);
    }

    /* renamed from: i5 */
    public final void m37378i5() {
        this.f32429c.setImage(this.f32440n);
        this.f32430d.setText(this.f32439m);
        this.f32434h.setVisibility(0);
    }

    /* renamed from: j5 */
    public final void m37379j5() {
        new C9718a().start();
    }

    /* renamed from: l5 */
    public final void m37380l5() {
        this.f32433g.setVisibility(0);
        new C8709e2(this.f32435i, new SelPersonInfo(), new C9720c()).m33064B(this.f32438l);
    }

    /* renamed from: n5 */
    public final void m37381n5() {
        this.f32436j.destroyLoader(65333);
        String strM87303w2 = C21883s.m87303w2(this.f32438l);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87303w2);
        this.f32436j.initLoader(65333, bundle, new C9721d(this, null));
    }

    /* renamed from: q5 */
    public final void m37382q5(Result result) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(result.getRawData()).optJSONObject("data").optJSONArray("data");
            if (jSONArrayOptJSONArray.length() > 0) {
                int iOptInt = jSONArrayOptJSONArray.getJSONObject(0).optInt("affiliations_count");
                this.f32431e.setText(iOptInt + "人");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f32428b) {
            this.f32435i.finish();
        } else if (v11 == this.f32432f) {
            m37380l5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_middle_joinchat);
        this.f32435i = this;
        this.f32436j = getSupportLoaderManager();
        this.f32437k = C8717g0.m33312u0(this.f32435i);
        Bundle extras = getIntent().getExtras();
        this.f32438l = extras.getString("chatGroupId");
        this.f32439m = extras.getString("chatGroupName");
        this.f32440n = extras.getStringArrayList("picList");
        this.f32441o = extras.getString("validateMsgId");
        if (C26117w.m106865q(this.f32438l)) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            m37379j5();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32435i = null;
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
