package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.viewmodel.IcViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import si.C40055a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentScreenFinishActivity extends BaseActivity {

    /* renamed from: c */
    public static final String f57827c = "push_params";

    /* renamed from: a */
    public PushParams f57828a;

    /* renamed from: b */
    public IcViewModel f57829b;

    /* renamed from: X4 */
    private void m62540X4() {
        IcViewModel icViewModel = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        this.f57829b = icViewModel;
        icViewModel.m63111e().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContentScreenFinishActivity.m62538U4((String) obj);
            }
        });
    }

    /* renamed from: a5 */
    private void m62541a5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.ic_show_finish3);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ContentScreenFinishActivity.m62537T4(this.f58164a, dialogInterface, i11);
            }
        });
        customerDialog.m24867L(C8207R.string.mission_end, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ContentScreenFinishActivity.m62539W4(this.f58271a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62537T4(ContentScreenFinishActivity contentScreenFinishActivity, DialogInterface dialogInterface, int i11) {
        contentScreenFinishActivity.getClass();
        dialogInterface.dismiss();
        ContentScreenFloatManager.INSTANCE.showFloatView();
        contentScreenFinishActivity.finish();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m62539W4(ContentScreenFinishActivity contentScreenFinishActivity, DialogInterface dialogInterface, int i11) {
        contentScreenFinishActivity.getClass();
        dialogInterface.dismiss();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
        C16312o1.m63064m().m63070q(contentScreenFinishActivity, contentScreenFinishActivity.f57828a.getCommand(), contentScreenFinishActivity.f57828a.getIp(), contentScreenFinishActivity.f57828a.getPort(), contentScreenFinishActivity.f57828a.getConnectCode());
        contentScreenFinishActivity.f57829b.m63110d("0");
        EventBus.getDefault().post(new C40055a(false));
        contentScreenFinishActivity.finish();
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
        setContentView(C8207R.layout.activity_launch_live);
        C8121c.m31110c(this).m31129n(false);
        this.f57828a = (PushParams) getIntent().getParcelableExtra("push_params");
        m62540X4();
        m62541a5();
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

    /* renamed from: U4 */
    public static /* synthetic */ void m62538U4(String str) {
    }
}
