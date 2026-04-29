package com.chaoxing.mobile.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.p447mm.opensdk.modelbase.BaseReq;
import com.tencent.p447mm.opensdk.modelbase.BaseResp;
import com.tencent.p447mm.opensdk.openapi.IWXAPI;
import com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler;
import org.greenrobot.eventbus.EventBus;
import p1053wk.C41212a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {

    /* renamed from: b */
    public static final String f86692b = "WXPayEntryActivity";

    /* renamed from: a */
    public IWXAPI f86693a;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(WXPayEntryActivity.class, this, savedInstanceState, 113);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f86693a.handleIntent(intent, this);
    }

    @Override // com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp resp) {
        C6335d.m22919d().mo22905d("WXPayEntryActivity", "onPayFinish, errCode = " + resp.errCode + ";resp.getType()=" + resp.getType());
        if (resp.getType() == 5) {
            if (resp.errCode == 0) {
                EventBus.getDefault().post(new C41212a(true));
            } else {
                EventBus.getDefault().post(new C41212a(false));
            }
        }
        finish();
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

    @Override // com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq req) {
    }
}
