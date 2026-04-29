package com.chaoxing.mobile.webapp.p260ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21233o;
import com.chaoxing.mobile.resource.persistence.C21246l;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SubjectRedirectActivity extends BaseActivity {

    /* renamed from: a */
    public View f85986a;

    /* renamed from: b */
    public AppInfo f85987b;

    /* renamed from: c */
    public C21246l f85988c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.SubjectRedirectActivity$a */
    public class C23315a implements Observer<C32518b<String>> {
        public C23315a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (!response.m132376g() && !response.m132373d()) {
                return;
            }
            SubjectRedirectActivity.this.m93429U4(response.f125855c);
        }
    }

    /* renamed from: X4 */
    public void m93431X4(String url) {
        int useClientTool = this.f85987b.getUseClientTool();
        String strM83843d = C21233o.m83843d(url);
        if (strM83843d != null) {
            url = strM83843d;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(url);
        webViewerParams.setTitle("");
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = useClientTool == 2 ? new Intent(this, (Class<?>) WebAppCommonViewer.class) : new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        m93432a5();
        startActivity(intent);
        finish();
    }

    /* renamed from: a5 */
    public void m93432a5() {
        int useClientTool = this.f85987b.getUseClientTool();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(this.f85987b.getUrl());
        webViewerParams.setTitle(this.f85987b.getName());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = useClientTool == 2 ? new Intent(this, (Class<?>) WebAppCommonViewer.class) : new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
        finish();
    }

    /* renamed from: U4 */
    public final void m93429U4(String json) {
        if (!C26117w.m106865q(json)) {
            try {
                JSONObject jSONObject = new JSONObject(json);
                if (jSONObject.optInt("result") == 1) {
                    String strOptString = jSONObject.optJSONObject("data").optString("url");
                    if (!C26117w.m106865q(strOptString)) {
                        m93431X4(strOptString);
                        return;
                    } else {
                        m93432a5();
                        return;
                    }
                }
                m93432a5();
                return;
            } catch (JSONException e11) {
                e11.printStackTrace();
                m93432a5();
                return;
            }
        }
        m93432a5();
    }

    /* renamed from: W4 */
    public void m93430W4() {
        this.f85988c.m83910g(AccountManager.m97946E().m97969F().getUid(), this.f85987b.getAid(), this.f85987b.getCataId()).observe(this, new C23315a());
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
        setContentView(C8207R.layout.activity_subject_redirect);
        this.f85988c = new C21246l();
        C8121c.m31110c(this).m31129n(false);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f85986a = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f85987b = (AppInfo) getIntent().getBundleExtra("args").getParcelable("appInfo");
        m93430W4();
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
