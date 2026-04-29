package com.chaoxing.mobile.auth.page;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONObject;
import qa.C39265a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AuthActivity extends AppCompatActivity {

    /* renamed from: a */
    public AuthViewModel f27837a;

    /* renamed from: b */
    public ActivityResultLauncher<Intent> f27838b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.auth.page.AuthActivity$a */
    public class C8507a extends OnBackPressedCallback {
        public C8507a(boolean enabled) {
            super(enabled);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            AuthActivity.this.m32235X4();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.auth.page.AuthActivity$b */
    public class C8508b implements ActivityResultCallback<ActivityResult> {
        public C8508b() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult result) {
            if (!AccountManager.m97946E().m98012c0()) {
                AuthActivity.this.f27838b.launch(AuthActivity.this.m32236a5());
            } else {
                AuthActivity authActivity = AuthActivity.this;
                authActivity.m32237b5(0, authActivity.getString(C8207R.string.string_account_message_auth_failed));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X4 */
    public void m32235X4() {
        setResult(0);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        JniLib.m107279cV(AuthActivity.class, this, savedInstanceState, 6);
    }

    /* renamed from: b5 */
    public final void m32237b5(int status, String message) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", status);
            jSONObject.put("message", message);
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = null;
        }
        Intent intent = new Intent();
        intent.putExtra("result", string);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m32230O4(AuthActivity authActivity, ActivityResult activityResult) {
        String stringExtra;
        authActivity.getClass();
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            int iOptInt = 0;
            String strOptString = null;
            if (data != null && (stringExtra = data.getStringExtra("result")) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(stringExtra);
                    iOptInt = jSONObject.optInt("status");
                    strOptString = jSONObject.optString("message");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            authActivity.m32237b5(iOptInt, strOptString);
            return;
        }
        authActivity.m32235X4();
    }

    /* renamed from: a5 */
    public final Intent m32236a5() {
        return C39265a.m159745a(this).m159747b(this.f27837a.m32239a()).m159746a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
