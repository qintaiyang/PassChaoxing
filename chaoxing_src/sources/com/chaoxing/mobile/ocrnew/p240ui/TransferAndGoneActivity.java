package com.chaoxing.mobile.ocrnew.p240ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.ocrnew.C19761d;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TransferAndGoneActivity extends BaseActivity {

    /* renamed from: d */
    public static final String f72705d = "TransferAndGoneActivity";

    /* renamed from: e */
    public static final int f72706e = 62241;

    /* renamed from: f */
    public static final int f72707f = 62805;

    /* renamed from: a */
    public Activity f72708a;

    /* renamed from: b */
    public int f72709b;

    /* renamed from: c */
    public String f72710c;

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TransferAndGoneActivity.class, this, savedInstanceState, 87);
    }

    /* renamed from: U4 */
    public static void m77883U4(Context context, int fromType, String cameraMode) {
        Bundle bundle = new Bundle();
        bundle.putInt("fromType", fromType);
        bundle.putString("cameraMode", cameraMode);
        Intent intent = new Intent(context, (Class<?>) TransferAndGoneActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* renamed from: T4 */
    private void m77882T4() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f72709b = extras.getInt("fromType");
            this.f72710c = extras.getString("cameraMode");
            C19761d.m77809y(this.f72708a).m77825P(this.f72710c);
        }
    }

    /* renamed from: W4 */
    public final void m77884W4(Activity activity) {
        C6335d.m22919d().m23008u().mo22909i(f72705d, "openCamera mCameraMode " + this.f72710c);
        C8162a.m31301a(activity.getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        c13697b.m52636k(0);
        c13697b.m52641p(257);
        c13697b.m52629d(2);
        if (TextUtils.equals(this.f72710c, "scan")) {
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal());
        } else if (TextUtils.equals(this.f72710c, "erasure")) {
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal());
        }
        C40307a.m163709c().mo63233t(activity, null, c13697b.m52626a(), 62241);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 62241) {
            if (resultCode == -1 && data != null) {
                JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                int intExtra = data.getIntExtra("type", 0);
                if (jCameraResult != null && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    C6335d.m22919d().m23008u().mo22909i(f72705d, "onActivityResult type " + intExtra + " mFromType " + this.f72709b);
                    if (intExtra == 1) {
                        Iterator<Uri> it = imageUris.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Uri.parse(C19761d.m77809y(this.f72708a).m77810A(this.f72708a, it.next().toString())));
                        }
                    }
                    if (this.f72709b == 0) {
                        C19761d c19761dM77809y = C19761d.m77809y(this.f72708a);
                        if (intExtra != 0) {
                            imageUris = arrayList;
                        }
                        c19761dM77809y.m77828S(imageUris);
                        C19761d.m77809y(this.f72708a).m77820K(this.f72708a);
                    } else {
                        C19761d c19761dM77809y2 = C19761d.m77809y(this.f72708a);
                        if (intExtra != 0) {
                            imageUris = arrayList;
                        }
                        c19761dM77809y2.m77833X(imageUris);
                    }
                } else {
                    return;
                }
            }
            finish();
        }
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
