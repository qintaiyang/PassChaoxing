package com.chaoxing.mobile.login.p231ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CompleteUserNameActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: g */
    public static final int f59834g = 1;

    /* renamed from: a */
    public EditText f59835a;

    /* renamed from: b */
    public Button f59836b;

    /* renamed from: c */
    public Button f59837c;

    /* renamed from: d */
    public CircleProgressBar f59838d;

    /* renamed from: e */
    public String f59839e;

    /* renamed from: f */
    public boolean f59840f = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.CompleteUserNameActivity$a */
    public class C16824a implements InterfaceC24070g0 {
        public C16824a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account account) {
            account.setName(CompleteUserNameActivity.this.f59839e);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.CompleteUserNameActivity$b */
    public class C16825b implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C16825b() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            CompleteUserNameActivity.this.getSupportLoaderManager().destroyLoader(1);
            CompleteUserNameActivity.this.f59838d.setVisibility(8);
            if (data.getResult() != 1) {
                C6518a.m23606k(CompleteUserNameActivity.this, data.getErrorMsg()).m23623s();
            } else {
                CompleteUserNameActivity.this.m65157c5();
                CompleteUserNameActivity.this.finish();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(CompleteUserNameActivity.this, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: X4 */
    public final void m65158X4(String userName) {
        this.f59838d.setVisibility(0);
        getSupportLoaderManager().destroyLoader(1);
        Bundle bundle = new Bundle();
        bundle.putString("url", C8510b0.m32245e(m65159a5(), userName));
        getSupportLoaderManager().initLoader(1, bundle, new C16825b());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f59840f) {
            return;
        }
        super.onBackPressed();
    }

    /* renamed from: b5 */
    private void m65156b5() {
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra != null) {
            this.f59840f = bundleExtra.getBoolean("isForceInput", false);
        }
        if (this.f59840f) {
            this.f59837c.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m65157c5() {
        AccountManager.m97946E().m98006X0(new C16824a());
    }

    /* renamed from: a5 */
    public final String m65159a5() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnOk) {
            String string = this.f59835a.getText().toString();
            this.f59839e = string;
            if (C26117w.m106867s(string)) {
                C6518a.m23606k(this, "请输入姓名").m23623s();
            } else {
                m65158X4(this.f59839e);
            }
        } else if (v11.getId() == C8207R.id.btnCancel) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        setFinishOnTouchOutside(false);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.complete_username);
        C8121c.m31110c(this).m31129n(false);
        this.f59838d = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f59835a = (EditText) findViewById(C8207R.id.etName);
        Button button = (Button) findViewById(C8207R.id.btnOk);
        this.f59836b = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnCancel);
        this.f59837c = button2;
        button2.setOnClickListener(this);
        m65156b5();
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
        setIntent(intent);
        m65156b5();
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
