package com.bun.miitmdid.utilsforrequestpermission;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.bun.miitmdid.C5605m0;
import com.bun.miitmdid.C5610p;
import com.bun.miitmdid.C5611p0;
import com.bun.miitmdid.EnumC5584c;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.ArrayList;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PermissionTransparentActivity extends Activity {

    /* renamed from: a */
    public int f16668a = 1111;

    /* renamed from: b */
    public String f16669b = "1";

    @NBSInstrumented
    /* renamed from: com.bun.miitmdid.utilsforrequestpermission.PermissionTransparentActivity$a */
    public class RunnableC5617a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public native void run();

        public RunnableC5617a() {
        }
    }

    @Override // android.app.Activity
    public native void finish();

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        C5605m0.m18444a("PermissionTransparentActivity", "onActivityResult---------,requestCode: " + i11 + ", resultCode: " + i12);
        if (this.f16668a == i11 && -1 == i12 && intent != null) {
            IPermissionCallbackListener iPermissionCallbackListenerM18457b = C5611p0.m18455a().m18457b();
            String stringExtra = intent.getStringExtra("permissionCode");
            String str = C5610p.m18451a().m18454b(this).f16587B;
            C5605m0.m18444a("PermissionTransparentActivity", "providerName: " + str);
            if (str.equals(EnumC5584c.VIVO.f16587B)) {
                C5605m0.m18444a("PermissionTransparentActivity", "providerName is vivo");
                if (this.f16669b.equals(stringExtra)) {
                    C5605m0.m18444a("PermissionTransparentActivity", "onGranted");
                    iPermissionCallbackListenerM18457b.onGranted(new String[]{"VIVO_OAID_STATE_ENABLE"});
                } else {
                    C5605m0.m18444a("PermissionTransparentActivity", "onDenied");
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add("VIVO_OAID_STATE_DISABLE");
                    iPermissionCallbackListenerM18457b.onDenied(arrayList);
                }
            }
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
