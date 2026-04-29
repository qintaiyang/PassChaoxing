package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import p038b2.C2854b;
import p056c2.C3086a;
import p056c2.C3087b;
import p731l2.C37307a;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: b */
    public static final String f9677b = "{\"isLogin\":\"false\"}";

    /* renamed from: c */
    public static final HashMap<String, Object> f9678c = new HashMap<>();

    /* renamed from: d */
    public static final String f9679d = "hk.alipay.wallet";

    /* renamed from: e */
    public static final String f9680e = "phonecashier.pay.hash";

    /* renamed from: f */
    public static final String f9681f = "orderSuffix";

    /* renamed from: g */
    public static final String f9682g = "externalPkgName";

    /* renamed from: h */
    public static final String f9683h = "phonecashier.pay.result";

    /* renamed from: i */
    public static final String f9684i = "phonecashier.pay.resultOrderHash";

    /* renamed from: a */
    public C37307a f9685a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    public static class RunnableC4494a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Activity f9686a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4494a(Activity activity) {
            this.f9686a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f9686a.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.PayResultActivity$b */
    public static final class C4495b {

        /* renamed from: a */
        public static volatile String f9687a;

        /* renamed from: b */
        public static volatile String f9688b;
    }

    /* renamed from: e */
    public static boolean m11999e(HashMap<String, Object> map, String str) {
        Object obj;
        if (map == null || str == null || (obj = map.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }

    /* renamed from: a */
    public static void m11995a(Activity activity, int i11) {
        new Handler().postDelayed(new RunnableC4494a(activity), i11);
    }

    /* renamed from: b */
    public static void m11996b(Activity activity, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        Intent intent = new Intent();
        try {
            intent.setPackage(f9679d);
            intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            C37848d.m155690e(e11);
        }
        if (activity != null) {
            try {
                activity.startActivity(intent);
            } catch (Throwable unused) {
                activity.finish();
            }
        }
    }

    /* renamed from: d */
    public static void m11998d(String str, String str2) {
        C4495b.f9688b = str;
        m11999e(f9678c, str2);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f9681f))) {
                C4495b.f9687a = intent.getStringExtra(f9680e);
                String stringExtra = intent.getStringExtra(f9681f);
                String stringExtra2 = intent.getStringExtra(f9682g);
                C37307a c37307aM153498a = C37307a.a.m153498a(intent);
                this.f9685a = c37307aM153498a;
                if (c37307aM153498a == null) {
                    finish();
                }
                m11996b(this, C4495b.f9687a, stringExtra, stringExtra2);
                m11995a(this, 300);
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            if (this.f9685a == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f9683h);
            int intExtra = intent.getIntExtra(f9684i, 0);
            if (intExtra != 0 && TextUtils.equals(C4495b.f9687a, String.valueOf(intExtra))) {
                if (TextUtils.isEmpty(stringExtra3)) {
                    m11997c(C4495b.f9687a);
                } else {
                    m11998d(stringExtra3, C4495b.f9687a);
                }
                C4495b.f9687a = "";
                m11995a(this, 300);
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            C3086a.m4975i(this.f9685a, C3087b.f3582l, C3087b.f3591p0, "Expected " + C4495b.f9687a + ", got " + intExtra);
            m11997c(C4495b.f9687a);
            m11995a(this, 300);
            NBSAppInstrumentation.activityCreateEndIns();
        } catch (Throwable unused) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    /* renamed from: c */
    public static void m11997c(String str) {
        C4495b.f9688b = C2854b.m3127a();
        m11999e(f9678c, str);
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
