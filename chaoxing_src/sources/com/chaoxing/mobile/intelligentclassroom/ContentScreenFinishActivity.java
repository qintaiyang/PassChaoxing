package com.chaoxing.mobile.intelligentclassroom;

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
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroom.viewmodel.IcViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import p656ii.C33974a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentScreenFinishActivity extends BaseActivity {

    /* renamed from: c */
    public static final String f57567c = "push_params";

    /* renamed from: a */
    public PushParams f57568a;

    /* renamed from: b */
    public IcViewModel f57569b;

    /* renamed from: a5 */
    private void m62287a5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.ic_show_finish3);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ContentScreenFinishActivity.m62286W4(this.f57680a, dialogInterface, i11);
            }
        });
        customerDialog.m24867L(C8207R.string.mission_end, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ContentScreenFinishActivity.m62284T4(this.f57684a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: X4 */
    public final void m62288X4() {
        IcViewModel icViewModel = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        this.f57569b = icViewModel;
        icViewModel.m62502e().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroom.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContentScreenFinishActivity.m62285U4((String) obj);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62284T4(ContentScreenFinishActivity contentScreenFinishActivity, DialogInterface dialogInterface, int i11) {
        contentScreenFinishActivity.getClass();
        dialogInterface.dismiss();
        ContentScreenFloatManager.INSTANCE.releaseFloatView();
        C16177y0.m62517m().m62523q(contentScreenFinishActivity, contentScreenFinishActivity.f57568a.getCommand(), contentScreenFinishActivity.f57568a.getIp(), contentScreenFinishActivity.f57568a.getPort(), contentScreenFinishActivity.f57568a.getConnectCode());
        contentScreenFinishActivity.f57569b.m62501d("0");
        EventBus.getDefault().post(new C33974a(false));
        contentScreenFinishActivity.finish();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m62286W4(ContentScreenFinishActivity contentScreenFinishActivity, DialogInterface dialogInterface, int i11) {
        contentScreenFinishActivity.getClass();
        dialogInterface.dismiss();
        ContentScreenFloatManager.INSTANCE.showFloatView();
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
        this.f57568a = (PushParams) getIntent().getParcelableExtra("push_params");
        m62288X4();
        m62287a5();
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
    public static /* synthetic */ void m62285U4(String str) {
    }
}
