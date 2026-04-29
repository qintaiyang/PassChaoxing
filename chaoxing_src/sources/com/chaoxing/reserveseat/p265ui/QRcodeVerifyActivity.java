package com.chaoxing.reserveseat.p265ui;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Loader;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.reserveseat.C23985R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p825or.C38282b;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class QRcodeVerifyActivity extends DefaultActivity {

    /* renamed from: f */
    public static final int f90492f = 39169;

    /* renamed from: a */
    public TextView f90493a;

    /* renamed from: b */
    public View f90494b;

    /* renamed from: c */
    public Activity f90495c;

    /* renamed from: d */
    public LoaderManager f90496d;

    /* renamed from: e */
    public Handler f90497e = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.QRcodeVerifyActivity$b */
    public class C24009b implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reserveseat.ui.QRcodeVerifyActivity$b$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int i11, Result result) {
                DataParser.parseResultStatus(QRcodeVerifyActivity.this.f90495c, result);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.QRcodeVerifyActivity$b$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$status;

            public b(int i11) {
                this.val$status = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!QRcodeVerifyActivity.this.f90495c.isFinishing()) {
                    QRcodeVerifyActivity.this.m97896b5(this.val$status);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.QRcodeVerifyActivity$b$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f90500a;

            public c(int i11) {
                this.f90500a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                QRcodeVerifyActivity.this.m97896b5(this.f90500a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C24009b() {
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader loader, Result result) {
            QRcodeVerifyActivity.this.f90496d.destroyLoader(39169);
            String message = result.getMessage();
            int status = result.getStatus();
            if (status == 1) {
                message = "签到成功";
            } else if (C26117w.m106865q(message)) {
                message = "签到失败";
            }
            QRcodeVerifyActivity.this.f90493a.setText(message);
            QRcodeVerifyActivity.this.f90497e.postDelayed(new b(status), 3500L);
            QRcodeVerifyActivity.this.f90494b.setOnClickListener(new c(status));
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int i11, Bundle bundle) {
            DataLoader dataLoader = new DataLoader(QRcodeVerifyActivity.this.f90495c, bundle);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: b5 */
    public final void m97896b5(int i11) {
        if (i11 == 1) {
            setResult(-1);
        } else {
            setResult(0);
        }
        this.f90495c.finish();
    }

    /* renamed from: c5 */
    public final void m97897c5(String str) {
        this.f90496d.destroyLoader(39169);
        this.f90493a.setText("正在签到");
        String strM158017l = C38282b.m158017l(str);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM158017l);
        this.f90496d.initLoader(39169, bundle, new C24009b());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23985R.layout.activity_qrcode_verify);
        this.f90495c = this;
        this.f90496d = getLoaderManager();
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        String string = bundleExtra.getString(C40304w.f146844x);
        this.f90493a = (TextView) findViewById(C23985R.id.tvVerifyResult);
        this.f90494b = findViewById(C23985R.id.parentView);
        m97897c5(string);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
