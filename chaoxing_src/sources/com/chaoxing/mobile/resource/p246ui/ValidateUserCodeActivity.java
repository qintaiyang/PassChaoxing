package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.login.ValidInvitationCodeResult;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import p744lj.InterfaceC37467a;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ValidateUserCodeActivity extends BaseActivity {

    /* renamed from: a */
    public LoaderManager f79261a;

    /* renamed from: b */
    public Activity f79262b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ValidateUserCodeActivity$a */
    public class C21560a implements Observer<C32518b<ResponseResult<ValidInvitationCodeResult>>> {
        public C21560a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<ValidInvitationCodeResult>> response) {
            if (response.m132376g() || response.m132373d()) {
                ResponseResult<ValidInvitationCodeResult> responseResult = response.f125855c;
                if (responseResult == null) {
                    responseResult = new ResponseResult<>();
                }
                if (responseResult.getResult() == 6) {
                    ValidInvitationCodeResult data = responseResult.getData();
                    if (data != null && data.getParams() != null && data.getBizType() == 1) {
                        ValidateUserCodeActivity.this.m85050W4(data.getParams().getUid(), data.getParams().getPuid());
                        return;
                    }
                    return;
                }
                String errorMsg = responseResult.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "邀请码验证失败了";
                }
                C6518a.m23606k(ValidateUserCodeActivity.this.f79262b, errorMsg).m23623s();
            }
        }
    }

    /* renamed from: W4 */
    public final void m85050W4(int uid, int puid) {
        String str;
        String str2 = null;
        if (puid != 0) {
            str = puid + "";
        } else {
            str = null;
        }
        if (uid != 0) {
            str2 = uid + "";
        }
        startActivity(C24702w.m101055b(this, str, str2));
    }

    /* renamed from: X4 */
    public final void m85051X4(String inviteCode) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair(C40304w.f146843w, inviteCode));
        arrayList.add(new BasicNameValuePair("version", C26108n.f100229c));
        ((InterfaceC37467a) C32535s.m132431c("https://apps.chaoxing.com/").m160426g(InterfaceC37467a.class)).m153950a(C21883s.m87190o9(arrayList)).observe(this, new C21560a());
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
        setContentView(C25727R.layout.wait_circle_bar_with_text_match_parent_transprent);
        C8121c.m31110c(this).m31129n(false);
        this.f79262b = this;
        this.f79261a = getSupportLoaderManager();
        m85051X4(getIntent().getBundleExtra("args").getString(InviteCodeManager.f81663c));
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
