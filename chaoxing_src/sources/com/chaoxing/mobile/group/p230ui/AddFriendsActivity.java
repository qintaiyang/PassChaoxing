package com.chaoxing.mobile.group.p230ui;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddFriendsActivity extends DefaultFragmentActivity {

    /* renamed from: l */
    public static final int f50246l = 65509;

    /* renamed from: m */
    public static final int f50247m = 65510;

    /* renamed from: n */
    public static final int f50248n = 65511;

    /* renamed from: a */
    public String f50249a;

    /* renamed from: b */
    public String f50250b;

    /* renamed from: c */
    public View f50251c;

    /* renamed from: d */
    public Button f50252d;

    /* renamed from: e */
    public TextView f50253e;

    /* renamed from: f */
    public Button f50254f;

    /* renamed from: g */
    public EditText f50255g;

    /* renamed from: h */
    public View f50256h;

    /* renamed from: i */
    public View f50257i;

    /* renamed from: j */
    public Handler f50258j = new Handler();

    /* renamed from: k */
    public LoaderManager f50259k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AddFriendsActivity$a */
    public class RunnableC14538a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$status;

        public RunnableC14538a(final int val$status) {
            this.val$status = val$status;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AddFriendsActivity.this.m56091e5();
            if (this.val$status == 1) {
                AddFriendsActivity.this.setResult(-1);
            }
            AddFriendsActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AddFriendsActivity$b */
    public class ViewOnClickListenerC14539b implements View.OnClickListener {
        public ViewOnClickListenerC14539b() {
        }

        public /* synthetic */ ViewOnClickListenerC14539b(AddFriendsActivity addFriendsActivity, RunnableC14538a runnableC14538a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                AddFriendsActivity.this.m56090c5(0);
            } else if (id2 == C8207R.id.btnRight) {
                AddFriendsActivity.this.m56094h5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddFriendsActivity$c */
    public class C14540c implements LoaderManager.LoaderCallbacks<Result> {
        public C14540c() {
        }

        public /* synthetic */ C14540c(AddFriendsActivity addFriendsActivity, RunnableC14538a runnableC14538a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            AddFriendsActivity.this.f50259k.destroyLoader(65509);
            try {
                if (C26117w.m106865q(data.getRawData())) {
                    C6518a.m23606k(AddFriendsActivity.this, data.getMessage()).m23623s();
                    AddFriendsActivity.this.m56090c5(-1);
                    return;
                }
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(AddFriendsActivity.this, jSONObject.optString("errorMsg")).m23623s();
                    AddFriendsActivity.this.m56090c5(-1);
                } else if (jSONObject.optBoolean("msg")) {
                    AddFriendsActivity.this.m56090c5(1);
                } else {
                    AddFriendsActivity.this.m56093g5();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                AddFriendsActivity addFriendsActivity = AddFriendsActivity.this;
                C6518a.m23606k(addFriendsActivity, C26119y.m106895L(addFriendsActivity, e11)).m23623s();
                AddFriendsActivity.this.m56090c5(-1);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65509) {
                return new DataLoader(AddFriendsActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddFriendsActivity$d */
    public class C14541d implements LoaderManager.LoaderCallbacks<Result> {
        public C14541d() {
        }

        public /* synthetic */ C14541d(AddFriendsActivity addFriendsActivity, RunnableC14538a runnableC14538a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            AddFriendsActivity.this.f50259k.destroyLoader(65510);
            try {
                if (C26117w.m106865q(data.getRawData())) {
                    C6518a.m23606k(AddFriendsActivity.this, data.getMessage()).m23623s();
                    AddFriendsActivity.this.m56090c5(-1);
                    return;
                }
                JSONObject jSONObject = new JSONObject(data.getRawData());
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt == 1) {
                    C6518a.m23606k(AddFriendsActivity.this, jSONObject.optString("msg")).m23623s();
                    AddFriendsActivity.this.m56090c5(1);
                } else {
                    if (iOptInt == 2) {
                        AddFriendsActivity.this.m56095i5();
                        return;
                    }
                    C6518a.m23606k(AddFriendsActivity.this, jSONObject.optString("errorMsg")).m23623s();
                    AddFriendsActivity.this.m56090c5(-1);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                AddFriendsActivity addFriendsActivity = AddFriendsActivity.this;
                C6518a.m23606k(addFriendsActivity, C26119y.m106895L(addFriendsActivity, e11)).m23623s();
                AddFriendsActivity.this.m56090c5(-1);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65510) {
                return new DataLoader(AddFriendsActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddFriendsActivity$e */
    public class C14542e implements LoaderManager.LoaderCallbacks<Result> {
        public C14542e() {
        }

        public /* synthetic */ C14542e(AddFriendsActivity addFriendsActivity, RunnableC14538a runnableC14538a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            AddFriendsActivity.this.f50254f.setEnabled(true);
            AddFriendsActivity.this.f50257i.setVisibility(8);
            AddFriendsActivity.this.f50259k.destroyLoader(65511);
            try {
                if (C26117w.m106865q(data.getRawData())) {
                    C6518a.m23606k(AddFriendsActivity.this, data.getMessage()).m23623s();
                    return;
                }
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") == 1) {
                    AddFriendsActivity.this.m56090c5(1);
                } else {
                    C6518a.m23606k(AddFriendsActivity.this, jSONObject.optString("errorMsg")).m23623s();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                AddFriendsActivity addFriendsActivity = AddFriendsActivity.this;
                C6518a.m23606k(addFriendsActivity, C26119y.m106895L(addFriendsActivity, e11)).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65511) {
                return new DataLoader(AddFriendsActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        View viewFindViewById = findViewById(C8207R.id.rlContainer);
        this.f50251c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f50252d = button;
        RunnableC14538a runnableC14538a = null;
        button.setOnClickListener(new ViewOnClickListenerC14539b(this, runnableC14538a));
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50253e = textView;
        textView.setText(getString(C24133R.string.pcenter_message_addfirend_AddContacts));
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f50254f = button2;
        button2.setText("提交");
        this.f50254f.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f50254f.setVisibility(0);
        this.f50254f.setOnClickListener(new ViewOnClickListenerC14539b(this, runnableC14538a));
        EditText editText = (EditText) findViewById(C8207R.id.etMsg);
        this.f50255g = editText;
        editText.setText("我是" + AccountManager.m97946E().m97969F().getName());
        EditText editText2 = this.f50255g;
        editText2.setSelection(editText2.length());
        this.f50256h = findViewById(C8207R.id.viewLoading);
        this.f50257i = findViewById(C8207R.id.viewLoading2);
    }

    /* renamed from: c5 */
    public final void m56090c5(final int status) {
        this.f50258j.post(new RunnableC14538a(status));
    }

    /* renamed from: f5 */
    public final void m56092f5() {
        this.f50259k.destroyLoader(65509);
        this.f50256h.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86882T9(this.f50249a, this.f50250b));
        this.f50259k.initLoader(65509, bundle, new C14540c(this, null));
    }

    /* renamed from: g5 */
    public final void m56093g5() {
        this.f50259k.destroyLoader(65510);
        this.f50256h.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87296va(AccountManager.m97946E().m97969F().getUid(), this.f50249a, this.f50250b));
        this.f50259k.initLoader(65510, bundle, new C14541d(this, null));
    }

    /* renamed from: h5 */
    public final void m56094h5() {
        String strTrim = this.f50255g.getText().toString().trim();
        this.f50259k.destroyLoader(65511);
        this.f50257i.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86828Pb(AccountManager.m97946E().m97969F().getUid(), this.f50249a, this.f50250b, strTrim));
        this.f50259k.initLoader(65511, bundle, new C14542e(this, null));
        this.f50254f.setEnabled(false);
    }

    /* renamed from: i5 */
    public final void m56095i5() {
        this.f50256h.setVisibility(8);
        this.f50251c.setVisibility(0);
        m56096j5();
    }

    /* renamed from: j5 */
    public void m56096j5() {
        this.f50255g.requestFocus();
        ((InputMethodManager) getApplicationContext().getSystemService("input_method")).showSoftInput(this.f50255g, 2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public void m56091e5() {
        ((InputMethodManager) getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f50255g.getWindowToken(), 0);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_add_friends);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f50249a = bundleExtra.getString("friendUid");
        this.f50250b = bundleExtra.getString("friendPuid");
        this.f50259k = getSupportLoaderManager();
        initView();
        m56092f5();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
