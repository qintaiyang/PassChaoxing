package com.toofifi.mobile.p456ui.dialog;

import a30.ApplicationC0064a;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.utils.C30685a;
import d30.ViewOnClickListenerC32384c;
import d30.ViewOnClickListenerC32385d;
import java.io.IOException;
import v20.ViewOnClickListenerC40618b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PullPlayMirrorDialogActivity extends BaseActivity {

    /* renamed from: o */
    public Context f117328o;

    /* renamed from: p */
    public ViewOnClickListenerC40618b f117329p;

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws IOException {
        super.mo123575a5(message, i11);
        if (i11 == 4257) {
            C30685a.m124441k("PullPlayMirrorDialog", "case What.MSG_PULLPLAY_WAIT_TIMEOUT:");
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = this.f117329p;
            if (viewOnClickListenerC40618b != null) {
                viewOnClickListenerC40618b.dismiss();
                finish();
            }
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() throws IOException {
        m123573W4();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        C30685a.m124438h("PullPlayMirrorDialog", "onCreate()");
        this.f117328o = this;
        setContentView(new View(this.f117328o));
        String string = ApplicationC0064a.m247b().getText(C30454R.string.if_accept_pull_play).toString();
        if (this.f117329p == null) {
            ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(this);
            this.f117329p = viewOnClickListenerC40618b;
            viewOnClickListenerC40618b.m165263f(string);
            this.f117329p.m165265h(C30454R.string.refuse_pull);
            this.f117329p.m165268k(C30454R.string.accept_pull);
            this.f117329p.m165266i(new ViewOnClickListenerC32384c(this));
            this.f117329p.m165261d(new ViewOnClickListenerC32385d(this));
        }
        if (!this.f117329p.isShowing()) {
            this.f117329p.show();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124441k("PullPlayMirrorDialog", "onPause()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        C30685a.m124441k("PullPlayMirrorDialog", "onStop()");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124441k("PullPlayMirrorDialog", "onUserLeaveHint()");
        ViewOnClickListenerC40618b viewOnClickListenerC40618b = this.f117329p;
        if (viewOnClickListenerC40618b != null) {
            viewOnClickListenerC40618b.dismiss();
            finish();
        }
    }
}
