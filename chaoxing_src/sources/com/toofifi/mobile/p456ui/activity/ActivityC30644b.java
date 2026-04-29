package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import p501d1.InterfaceC32369r;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActivityC30644b extends Activity {

    /* renamed from: c */
    public static final String f117255c = "b";

    /* renamed from: a */
    public MediaProjectionManager f117256a;

    /* renamed from: b */
    public int f117257b = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ActivityC30644b.this.f117257b = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + ActivityC30644b.this.f117257b, new Object[0]);
            ActivityC30644b activityC30644b = ActivityC30644b.this;
            if (activityC30644b.f117257b == 0) {
                activityC30644b.f117256a = (MediaProjectionManager) activityC30644b.getSystemService("media_projection");
                ActivityC30644b.this.startActivityForResult(ActivityC30644b.this.f117256a.createScreenCaptureIntent(), InterfaceC32369r.f125233q0);
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        long j11;
        super.onActivityResult(i11, i12, intent);
        C30685a.m124434d("mRequestCode=" + i11 + ", resultCode=" + i12 + ", data=" + intent);
        if (i11 == 129) {
            if (i12 == -1) {
                ApplicationC0064a.m247b().f216a.m123825z(intent);
                if (C40428h.f147602n != null) {
                    ApplicationC0064a.m247b().f216a.m123824y0(C40428h.f147602n);
                }
            }
        } else if (1001 == i11) {
            this.f117257b = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f117257b, new Object[0]);
            Handler handler = new Handler();
            a aVar = new a();
            if (this.f117257b != 0) {
                j11 = 500;
            } else {
                j11 = 0;
            }
            handler.postDelayed(aVar, j11);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_mirror);
        C30685a.m124438h(f117255c, "onCreate()");
        if (C40428h.m164328m()) {
            C40428h.f147567N = false;
            C30496d.m123640d().m123652m(4099, 0);
            finish();
            return;
        }
        int iM164320e = C40428h.m164320e();
        this.f117257b = iM164320e;
        if (iM164320e == 0) {
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
            this.f117256a = mediaProjectionManager;
            startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), InterfaceC32369r.f125233q0);
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
        Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
    }

    @Override // android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30685a.m124438h(f117255c, "onDestroy()");
    }

    @Override // android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124438h(f117255c, "onPause()");
    }

    @Override // android.app.Activity
    public void onRestart() throws IOException {
        super.onRestart();
        C30685a.m124438h(f117255c, "onRestart()");
    }

    @Override // android.app.Activity
    public void onResume() throws IOException {
        super.onResume();
        C30685a.m124438h(f117255c, "onResume()");
    }

    @Override // android.app.Activity
    public void onStart() throws IOException {
        super.onStart();
        C30685a.m124438h(f117255c, "onStart()");
    }

    @Override // android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        C30685a.m124438h(f117255c, "onStop()");
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124438h(f117255c, "onUserLeaveHint()");
    }
}
