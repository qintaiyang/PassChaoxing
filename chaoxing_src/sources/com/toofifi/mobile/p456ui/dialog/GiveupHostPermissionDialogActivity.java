package com.toofifi.mobile.p456ui.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.utils.C30685a;
import d30.DialogInterfaceOnDismissListenerC32383b;
import d30.ViewOnClickListenerC32382a;
import java.io.IOException;
import u20.C40428h;
import v20.ViewOnClickListenerC40618b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GiveupHostPermissionDialogActivity extends BaseActivity {

    /* renamed from: o */
    public Context f117326o;

    /* renamed from: p */
    public ViewOnClickListenerC40618b f117327p;

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) {
        super.mo123575a5(message, i11);
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() throws IOException {
        m123573W4();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        GiveupHostPermissionDialogActivity giveupHostPermissionDialogActivity;
        super.onCreate(bundle);
        C30685a.m124438h("GiveupHostDialog", "onCreate()");
        this.f117326o = this;
        setContentView(new View(this.f117326o));
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("dlg_title");
            int intExtra = intent.getIntExtra("dev_ip_3", 0);
            int intExtra2 = intent.getIntExtra("dev_ip_4", 0);
            int intExtra3 = intent.getIntExtra("dev_zk_lock", 0);
            int intExtra4 = intent.getIntExtra("dev_zk_host", 0);
            Log.e("GiveupHostDialog", "GiveupHostPermissionDialogactivity onCreate() intent info: dlg_title=" + stringExtra + ",dev_ip_3=" + intExtra + ",dev_ip_4=" + intExtra2 + ",dev_zk_lock=" + intExtra3 + ",dev_zk_host=" + intExtra4);
            if (this.f117327p == null) {
                ViewOnClickListenerC40618b viewOnClickListenerC40618b = new ViewOnClickListenerC40618b(this);
                this.f117327p = viewOnClickListenerC40618b;
                viewOnClickListenerC40618b.m165263f(stringExtra);
                this.f117327p.m165265h(C30454R.string.cancel);
                this.f117327p.m165268k(C30454R.string.confirm);
                giveupHostPermissionDialogActivity = this;
                this.f117327p.m165266i(new ViewOnClickListenerC32382a(giveupHostPermissionDialogActivity, intExtra, intExtra2, intExtra3, intExtra4));
                giveupHostPermissionDialogActivity.f117327p.setOnDismissListener(new DialogInterfaceOnDismissListenerC32383b(this));
            } else {
                giveupHostPermissionDialogActivity = this;
            }
            if (!giveupHostPermissionDialogActivity.f117327p.isShowing()) {
                giveupHostPermissionDialogActivity.f117327p.show();
                return;
            }
            return;
        }
        finish();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30685a.m124438h("GiveupHostDialog", "onDestroy()");
        C40428h.f147614z = false;
        ViewOnClickListenerC40618b viewOnClickListenerC40618b = this.f117327p;
        if (viewOnClickListenerC40618b != null) {
            viewOnClickListenerC40618b.dismiss();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124438h("GiveupHostDialog", "onPause()");
    }

    @Override // android.app.Activity
    public void onRestart() throws IOException {
        super.onRestart();
        C30685a.m124438h("GiveupHostDialog", "onRestart()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IOException {
        super.onResume();
        C30685a.m124438h("GiveupHostDialog", "onResume()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IOException {
        super.onStart();
        C30685a.m124438h("GiveupHostDialog", "onStart()");
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        C30685a.m124438h("GiveupHostDialog", "onStop()");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124438h("GiveupHostDialog", "onUserLeaveHint()");
        ViewOnClickListenerC40618b viewOnClickListenerC40618b = this.f117327p;
        if (viewOnClickListenerC40618b != null) {
            viewOnClickListenerC40618b.dismiss();
            finish();
        }
    }
}
