package com.chaoxing.mobile.main.p235ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScanQrCodeMiddleActivity extends BaseActivity {

    /* renamed from: c */
    public static final int f61000c = 34896;

    /* renamed from: a */
    public LoaderManager f61001a;

    /* renamed from: b */
    public String f61002b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.ScanQrCodeMiddleActivity$b */
    public class C17096b implements LoaderManager.LoaderCallbacks<Result> {
        public C17096b() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            ScanQrCodeMiddleActivity.this.f61001a.destroyLoader(loader.getId());
            if (loader.getId() != 34896) {
                return;
            }
            ScanQrCodeMiddleActivity.this.m66245X4(data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            return new DataLoader(ScanQrCodeMiddleActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    /* renamed from: W4 */
    private void m66243W4(String codeUrl) throws UnsupportedEncodingException {
        this.f61001a.destroyLoader(f61000c);
        String strM87025d9 = C21883s.m87025d9(codeUrl);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87025d9);
        this.f61001a.initLoader(f61000c, bundle, new C17096b());
    }

    /* renamed from: a5 */
    private void m66244a5(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setToolbarType(2);
        webViewerParams.setUrl(url);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: X4 */
    public final void m66245X4(Result data) {
        try {
            try {
                String rawData = data.getRawData();
                if (!C26117w.m106865q(rawData)) {
                    JSONObject jSONObject = new JSONObject(rawData);
                    if (jSONObject.optInt("result") == 1) {
                        m66244a5(jSONObject.optString("msg"));
                    } else {
                        m66246b5(jSONObject.optString("errorMsg"));
                    }
                } else {
                    m66246b5(data.getMessage());
                }
                finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                finish();
            }
        } catch (Throwable th2) {
            finish();
            throw th2;
        }
    }

    /* renamed from: b5 */
    public final void m66246b5(String errorMsg) {
        if (C26117w.m106865q(errorMsg)) {
            errorMsg = "访问失败了";
        }
        C6518a.m23606k(this, errorMsg).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws UnsupportedEncodingException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_qrcode_loading);
        C8121c.m31110c(this).m31129n(false);
        this.f61001a = getSupportLoaderManager();
        String string = getIntent().getExtras().getString("codeUrl");
        this.f61002b = string;
        if (C26117w.m106865q(string)) {
            finish();
        } else {
            m66243W4(this.f61002b);
        }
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
