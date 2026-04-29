package com.chaoxing.mobile.rklive;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import com.chaoxing.library.app.BaseActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkBaseLiveActivity extends BaseActivity {

    /* renamed from: g */
    public static final String f79813g = "rk_params";

    /* renamed from: h */
    public static final String f79814h = "live_params";

    /* renamed from: i */
    public static final String f79815i = "title";

    /* renamed from: a */
    public C21623e f79816a;

    /* renamed from: b */
    public C21621c f79817b;

    /* renamed from: c */
    public C21624f f79818c;

    /* renamed from: d */
    public boolean f79819d = false;

    /* renamed from: e */
    public final C21622d f79820e = new C21622d();

    /* renamed from: f */
    public final C21620b f79821f = new C21620b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkBaseLiveActivity$b */
    public class C21620b {

        /* renamed from: a */
        public boolean f79822a = false;

        /* renamed from: b */
        public boolean f79823b = false;

        /* renamed from: c */
        public boolean f79824c = false;

        /* renamed from: d */
        public boolean f79825d = false;

        /* renamed from: a */
        public void m85563a() {
            this.f79822a = true;
            this.f79824c = false;
            RkBaseLiveActivity.this.f79819d = true;
        }

        /* renamed from: j */
        public void m85564j() {
            this.f79824c = false;
            this.f79825d = false;
            RkBaseLiveActivity.this.f79819d = true;
        }

        /* renamed from: k */
        public void m85565k() {
            this.f79824c = true;
            this.f79822a = false;
            RkBaseLiveActivity.this.f79819d = true;
        }

        public C21620b() {
        }

        /* renamed from: l */
        public boolean m85566l() {
            return this.f79823b;
        }

        /* renamed from: m */
        public boolean m85567m() {
            return this.f79825d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkBaseLiveActivity$c */
    public class C21621c extends BroadcastReceiver {
        public C21621c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                RkBaseLiveActivity.this.mo85462f5(C33960f.m137136l(context), C33960f.m137135k(context));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkBaseLiveActivity$d */
    public class C21622d {

        /* renamed from: a */
        public boolean f79828a;

        /* renamed from: b */
        public boolean f79829b;

        /* renamed from: c */
        public boolean f79830c;

        public C21622d() {
            this.f79828a = false;
            this.f79829b = false;
            this.f79830c = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkBaseLiveActivity$e */
    public class C21623e extends OrientationEventListener {
        public C21623e(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            if (RkBaseLiveActivity.this.f79819d) {
                RkBaseLiveActivity rkBaseLiveActivity = RkBaseLiveActivity.this;
                rkBaseLiveActivity.f79819d = rkBaseLiveActivity.m85551c5();
                if ((orientation >= 0 && orientation < 45) || orientation > 315) {
                    RkBaseLiveActivity.this.f79821f.f79822a = false;
                    RkBaseLiveActivity.this.f79821f.f79823b = false;
                    if (RkBaseLiveActivity.this.f79821f.f79824c) {
                        RkBaseLiveActivity.this.m85552i5();
                        RkBaseLiveActivity.this.f79821f.f79824c = false;
                        RkBaseLiveActivity.this.f79821f.f79825d = true;
                        return;
                    } else {
                        if (RkBaseLiveActivity.this.f79821f.f79825d) {
                            return;
                        }
                        RkBaseLiveActivity.this.m85553j5();
                        return;
                    }
                }
                if (orientation > 225 && orientation < 315) {
                    RkBaseLiveActivity.this.f79821f.f79824c = false;
                    RkBaseLiveActivity.this.f79821f.f79825d = false;
                    if (RkBaseLiveActivity.this.f79821f.f79822a) {
                        RkBaseLiveActivity.this.m85553j5();
                        RkBaseLiveActivity.this.f79821f.f79822a = false;
                        RkBaseLiveActivity.this.f79821f.f79823b = true;
                        return;
                    } else {
                        if (RkBaseLiveActivity.this.f79821f.f79823b) {
                            return;
                        }
                        RkBaseLiveActivity.this.m85552i5();
                        return;
                    }
                }
                if (orientation <= 45 || orientation >= 135) {
                    return;
                }
                RkBaseLiveActivity.this.f79821f.f79824c = false;
                RkBaseLiveActivity.this.f79821f.f79825d = false;
                if (RkBaseLiveActivity.this.f79821f.f79822a) {
                    RkBaseLiveActivity.this.m85553j5();
                    RkBaseLiveActivity.this.f79821f.f79822a = false;
                    RkBaseLiveActivity.this.f79821f.f79823b = true;
                } else {
                    if (RkBaseLiveActivity.this.f79821f.f79823b) {
                        return;
                    }
                    RkBaseLiveActivity.this.m85554l5();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkBaseLiveActivity$f */
    public class C21624f extends ContentObserver {

        /* renamed from: a */
        public ContentResolver f79833a;

        public C21624f(Handler handler) {
            super(handler);
            this.f79833a = RkBaseLiveActivity.this.getContentResolver();
        }

        /* renamed from: a */
        public void m85568a() {
            try {
                this.f79833a.registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, this);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: b */
        public void m85569b() {
            this.f79833a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            RkBaseLiveActivity rkBaseLiveActivity = RkBaseLiveActivity.this;
            rkBaseLiveActivity.f79819d = rkBaseLiveActivity.m85551c5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public boolean m85551c5() {
        try {
            return Settings.System.getInt(getContentResolver(), "accelerometer_rotation") == 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(RkBaseLiveActivity.class, this, savedInstanceState, 99);
    }

    /* renamed from: i5 */
    public final void m85552i5() {
        C21622d c21622d = this.f79820e;
        c21622d.f79828a = false;
        c21622d.f79830c = false;
        if (c21622d.f79829b) {
            return;
        }
        c21622d.f79829b = true;
        setRequestedOrientation(0);
        mo85460e5();
    }

    /* renamed from: j5 */
    public final void m85553j5() {
        C21622d c21622d = this.f79820e;
        c21622d.f79829b = false;
        c21622d.f79830c = false;
        if (c21622d.f79828a) {
            return;
        }
        c21622d.f79828a = true;
        setRequestedOrientation(1);
        mo85463g5();
    }

    /* renamed from: l5 */
    public final void m85554l5() {
        C21622d c21622d = this.f79820e;
        c21622d.f79828a = false;
        c21622d.f79829b = false;
        if (c21622d.f79830c) {
            return;
        }
        c21622d.f79830c = true;
        setRequestedOrientation(8);
        mo85465h5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C21623e c21623e = this.f79816a;
        if (c21623e != null) {
            c21623e.disable();
        }
        C21621c c21621c = this.f79817b;
        if (c21621c != null) {
            unregisterReceiver(c21621c);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f79818c.m85569b();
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
        this.f79818c.m85568a();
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

    /* renamed from: e5 */
    public void mo85460e5() {
    }

    /* renamed from: g5 */
    public void mo85463g5() {
    }

    /* renamed from: h5 */
    public void mo85465h5() {
    }

    /* renamed from: f5 */
    public void mo85462f5(boolean isConnected, boolean isMobileNetwork) {
    }
}
