package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.concurrent.ConcurrentHashMap;
import p038b2.C2854b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class APayEntranceActivity extends Activity {

    /* renamed from: c */
    public static final String f9639c = "ap_order_info";

    /* renamed from: d */
    public static final String f9640d = "ap_target_packagename";

    /* renamed from: e */
    public static final String f9641e = "ap_session";

    /* renamed from: f */
    public static final String f9642f = "ap_local_info";

    /* renamed from: g */
    public static final ConcurrentHashMap<String, InterfaceC4488a> f9643g = new ConcurrentHashMap<>();

    /* renamed from: a */
    public String f9644a;

    /* renamed from: b */
    public String f9645b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.APayEntranceActivity$a */
    public interface InterfaceC4488a {
        /* renamed from: a */
        void mo11971a(String str);
    }

    @Override // android.app.Activity
    public void finish() {
        InterfaceC4488a interfaceC4488aRemove;
        String str = this.f9645b;
        if (TextUtils.isEmpty(this.f9644a)) {
            this.f9644a = C2854b.m3127a();
        }
        if (str != null && (interfaceC4488aRemove = f9643g.remove(str)) != null) {
            interfaceC4488aRemove.mo11971a(this.f9644a);
        }
        try {
            super.finish();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1000) {
            try {
                if (intent != null) {
                    this.f9644a = intent.getStringExtra("result");
                } else {
                    this.f9644a = C2854b.m3127a();
                }
            } catch (Throwable unused) {
                this.f9644a = C2854b.m3127a();
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            String string = extras.getString(f9639c);
            String string2 = extras.getString(f9640d);
            this.f9645b = extras.getString(f9641e);
            String string3 = extras.getString(f9642f, "{}");
            Intent intent = new Intent();
            intent.putExtra("order_info", string);
            intent.putExtra("localInfo", string3);
            intent.setClassName(string2, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity");
            try {
                startActivityForResult(intent, 1000);
            } catch (Throwable unused) {
                finish();
            }
            NBSAppInstrumentation.activityCreateEndIns();
        } catch (Throwable unused2) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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
