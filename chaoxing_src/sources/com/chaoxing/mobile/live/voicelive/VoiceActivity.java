package com.chaoxing.mobile.live.voicelive;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;
import ie.C33960f;
import ng.C37952a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VoiceActivity extends BaseActivity {

    /* renamed from: a */
    public VoiceParams f59529a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.VoiceActivity$a */
    public class C16714a implements C10365p.a {
        public C16714a() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) throws InterruptedException {
            VoiceActivity.this.m64838f5(chooseFolder, rootFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
            C12267f c12267fM47335l = C12267f.m47335l();
            VoiceActivity voiceActivity = VoiceActivity.this;
            c12267fM47335l.m47338A(voiceActivity, voiceActivity.f59529a.getFunConfigs().getIclassuid());
            C12267f.m47335l().m47341D("");
            VoiceActivity.this.finish();
        }
    }

    /* renamed from: c5 */
    public final void m64836c5() {
        C10365p.m39542b(this, 119, new C16714a());
    }

    /* renamed from: e5 */
    public final String m64837e5() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 200);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: h5 */
    public final void m64840h5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.vl_save_suke_to_cloud);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.voicelive.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VoiceActivity.m64831U4(this.f59531a, dialogInterface, i11);
            }
        });
        customerDialog.m24867L(C8207R.string.commen_Save, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.voicelive.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f59532a.m64836c5();
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m64830T4(VoiceActivity voiceActivity, DialogInterface dialogInterface, int i11) throws InterruptedException {
        voiceActivity.getClass();
        dialogInterface.dismiss();
        C16729l.m64894i(voiceActivity).m64905t();
        voiceActivity.m64840h5();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m64831U4(VoiceActivity voiceActivity, DialogInterface dialogInterface, int i11) {
        voiceActivity.getClass();
        C12267f.m47335l().m47338A(voiceActivity, voiceActivity.f59529a.getFunConfigs().getIclassuid());
        C12267f.m47335l().m47341D("");
        dialogInterface.dismiss();
        voiceActivity.finish();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m64833X4(VoiceActivity voiceActivity, DialogInterface dialogInterface, int i11) {
        voiceActivity.getClass();
        dialogInterface.dismiss();
        C16729l.m64894i(voiceActivity).m64902q();
        voiceActivity.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m64838f5(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) throws InterruptedException {
        C12267f.m47335l().m47340C(this, m64837e5());
        VoiceParams voiceParams = this.f59529a;
        if (voiceParams != null && voiceParams.getFunConfigs() != null) {
            C12267f.m47335l().m47348K(this, this.f59529a.getFunConfigs().getIclassuid(), chooseFolder);
        }
        finish();
    }

    /* renamed from: g5 */
    public final void m64839g5() {
        C16729l.m64894i(this).m64897l();
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.vl_finish_voice_stream);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.voicelive.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VoiceActivity.m64833X4(this.f59533a, dialogInterface, i11);
            }
        });
        customerDialog.m24867L(C8207R.string.suke_exit, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.voicelive.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws InterruptedException {
                VoiceActivity.m64830T4(this.f59534a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_launch_live);
        C8121c.m31110c(this).m31129n(false);
        this.f59529a = (VoiceParams) getIntent().getParcelableExtra("voiceParams");
        if (!C37952a.m156319a().m156324f(this) && C33960f.m137137m(C37952a.m156319a().m156321c(this))) {
            C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(C37952a.m156319a().m156321c(this)));
            finish();
        } else {
            C16729l.m64894i(this).m64897l();
            m64839g5();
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
