package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8122d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudChooseFolderActivity extends BaseActivity {

    /* renamed from: d */
    public static final int f35478d = 119;

    /* renamed from: a */
    public CloudFolderHubFragment f35479a;

    /* renamed from: b */
    public int f35480b;

    /* renamed from: c */
    public InterfaceC8122d f35481c = new C10484a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudChooseFolderActivity$a */
    public class C10484a implements InterfaceC8122d {
        public C10484a() {
        }

        @Override // com.chaoxing.library.app.swipeback.InterfaceC8122d
        /* renamed from: S1 */
        public boolean mo31115S1() {
            return CloudChooseFolderActivity.this.f35479a.hasPrevious();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudChooseFolderActivity$b */
    public class DialogInterfaceOnClickListenerC10485b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10485b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudChooseFolderActivity$c */
    public class DialogInterfaceOnClickListenerC10486c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10486c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C10365p.m39543c();
            CloudChooseFolderActivity.this.finish();
        }
    }

    /* renamed from: U4 */
    public final void m40018U4() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("是否放弃保存?");
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10485b());
        customerDialog.m24867L(C8207R.string.common_abadon, new DialogInterfaceOnClickListenerC10486c());
        customerDialog.show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f35480b == 119) {
            m40018U4();
        } else {
            if (this.f35479a.onBackPressed()) {
                return;
            }
            super.onBackPressed();
        }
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
        setContentView(C25727R.layout.activity_common_fragment);
        C8121c.m31110c(this).m31127l(this.f35481c);
        Bundle extras = getIntent().getExtras();
        this.f35480b = extras.getInt("from");
        this.f35479a = CloudFolderHubFragment.m40394n9(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f35479a).commit();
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
