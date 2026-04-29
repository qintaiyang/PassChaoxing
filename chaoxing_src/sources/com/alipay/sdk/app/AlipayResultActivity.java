package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p056c2.C3086a;
import p056c2.C3087b;
import p731l2.C37307a;
import p774n2.C37853i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, InterfaceC4489a> f9646a = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    public interface InterfaceC4489a {
        /* renamed from: a */
        void mo11973a(int i11, String str, String str2);
    }

    /* renamed from: a */
    public final void m11972a(String str, Bundle bundle) {
        InterfaceC4489a interfaceC4489aRemove = f9646a.remove(str);
        if (interfaceC4489aRemove == null) {
            return;
        }
        try {
            interfaceC4489aRemove.mo11973a(bundle.getInt("endCode"), bundle.getString(C37853i.f139778b), bundle.getString("result"));
        } finally {
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0136 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:3:0x0012, B:14:0x0052, B:16:0x005b, B:19:0x0062, B:37:0x00c9, B:46:0x0120, B:48:0x012a, B:49:0x0135, B:50:0x0136, B:22:0x006a, B:36:0x00bd, B:51:0x013f, B:5:0x0017, B:7:0x002c, B:13:0x0039, B:43:0x00d8, B:45:0x00f1), top: B:57:0x0012, inners: #1, #3 }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Intent intent;
        String stringExtra;
        Bundle bundleExtra;
        String stringExtra2;
        C37307a c37307aM153499b;
        Throwable th2;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        try {
            intent = getIntent();
            try {
                stringExtra = intent.getStringExtra(C30836f.f118337aC);
                bundleExtra = intent.getBundleExtra("result");
                stringExtra2 = intent.getStringExtra("scene");
                c37307aM153499b = C37307a.a.m153499b(stringExtra);
            } catch (Throwable th3) {
                C3086a.m4971e(null, C3087b.f3582l, "BSPSerError", th3);
                C3086a.m4971e(null, C3087b.f3582l, C3087b.f3607x0, th3);
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
        } catch (Throwable unused) {
            finish();
        }
        if (c37307aM153499b == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        C3086a.m4970d(c37307aM153499b, C3087b.f3582l, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
        if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
            m11972a(stringExtra, bundleExtra);
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                stringExtra = jSONObject.getString(C30836f.f118337aC);
                C3086a.m4970d(c37307aM153499b, C3087b.f3582l, "BSPUriSession", stringExtra);
                Bundle bundle2 = new Bundle();
                try {
                    Iterator itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        bundle2.putString(str, jSONObject2.getString(str));
                    }
                    bundleExtra = bundle2;
                } catch (Throwable th4) {
                    th2 = th4;
                    bundleExtra = bundle2;
                    C3086a.m4971e(c37307aM153499b, C3087b.f3582l, "BSPResEx", th2);
                    C3086a.m4971e(c37307aM153499b, C3087b.f3582l, C3087b.f3609y0, th2);
                    if (TextUtils.isEmpty(stringExtra)) {
                        C3086a.m4974h(this, c37307aM153499b, "", c37307aM153499b.f137784d);
                        finish();
                    }
                    NBSAppInstrumentation.activityCreateEndIns();
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        }
        if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
            C3086a.m4974h(this, c37307aM153499b, "", c37307aM153499b.f137784d);
            finish();
        } else {
            try {
                C3086a.m4970d(c37307aM153499b, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
                C3086a.m4970d(c37307aM153499b, C3087b.f3582l, C3087b.f3570a0, bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString(C37853i.f139778b, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                OpenAuthTask.m11989d(stringExtra, 9000, "OK", bundleExtra);
                C3086a.m4974h(this, c37307aM153499b, "", c37307aM153499b.f137784d);
                finish();
            } catch (Throwable th6) {
                C3086a.m4974h(this, c37307aM153499b, "", c37307aM153499b.f137784d);
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                throw th6;
            }
        }
        NBSAppInstrumentation.activityCreateEndIns();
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
