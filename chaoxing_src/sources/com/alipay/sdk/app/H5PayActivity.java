package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.alipay.sdk.widget.AbstractC4503c;
import com.alipay.sdk.widget.C4504d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.ref.WeakReference;
import p038b2.C2854b;
import p038b2.C2855c;
import p056c2.C3086a;
import p056c2.C3087b;
import p533e2.C32695a;
import p731l2.C37307a;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    public AbstractC4503c f9653a;

    /* renamed from: b */
    public String f9654b;

    /* renamed from: c */
    public String f9655c;

    /* renamed from: d */
    public String f9656d;

    /* renamed from: e */
    public String f9657e;

    /* renamed from: f */
    public boolean f9658f;

    /* renamed from: g */
    public String f9659g;

    /* renamed from: h */
    public WeakReference<C37307a> f9660h;

    /* renamed from: b */
    public final void m11987b() {
        try {
            super.requestWindowFeature(1);
            getWindow().addFlags(8192);
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
        }
    }

    /* renamed from: a */
    public void mo11986a() {
        Object obj = PayTask.f9689h;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC4503c abstractC4503c = this.f9653a;
        if (abstractC4503c == null) {
            finish();
            return;
        }
        if (abstractC4503c.m12034m()) {
            abstractC4503c.mo12035n();
            return;
        }
        if (!abstractC4503c.mo12035n()) {
            super.onBackPressed();
        }
        C2854b.m3129c(C2854b.m3127a());
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        mo11986a();
        super.finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1010) {
            C2855c.m3135a((C37307a) C37855k.m155756b(this.f9660h), i11, i12, intent);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        m11987b();
        super.onCreate(bundle);
        try {
            C37307a c37307aM153498a = C37307a.a.m153498a(getIntent());
            if (c37307aM153498a == null) {
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            this.f9660h = new WeakReference<>(c37307aM153498a);
            if (!C32695a.m132948H().m132958E()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                String string = extras.getString("url", null);
                this.f9654b = string;
                if (!C37855k.m155741L(string)) {
                    finish();
                    NBSAppInstrumentation.activityCreateEndIns();
                    return;
                }
                this.f9656d = extras.getString("cookie", null);
                this.f9655c = extras.getString("method", null);
                this.f9657e = extras.getString("title", null);
                this.f9659g = extras.getString("version", AbstractC4503c.f9748c);
                this.f9658f = extras.getBoolean("backisexit", false);
                try {
                    C4504d c4504d = new C4504d(this, c37307aM153498a, this.f9659g);
                    setContentView(c4504d);
                    c4504d.m12053r(this.f9657e, this.f9655c, this.f9658f);
                    c4504d.m12033l(this.f9654b, this.f9656d);
                    c4504d.mo12032k(this.f9654b);
                    this.f9653a = c4504d;
                    NBSAppInstrumentation.activityCreateEndIns();
                } catch (Throwable th2) {
                    C3086a.m4971e(c37307aM153498a, C3087b.f3582l, "GetInstalledAppEx", th2);
                    finish();
                    NBSAppInstrumentation.activityCreateEndIns();
                }
            } catch (Exception unused) {
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
            }
        } catch (Exception unused2) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC4503c abstractC4503c = this.f9653a;
        if (abstractC4503c != null) {
            abstractC4503c.mo12036o();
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

    @Override // android.app.Activity
    public void setRequestedOrientation(int i11) {
        try {
            super.setRequestedOrientation(i11);
        } catch (Throwable th2) {
            try {
                C3086a.m4971e((C37307a) C37855k.m155756b(this.f9660h), C3087b.f3582l, C3087b.f3543F, th2);
            } catch (Throwable unused) {
            }
        }
    }
}
