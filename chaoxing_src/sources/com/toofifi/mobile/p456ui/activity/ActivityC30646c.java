package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.smallball.FeituBoxMasterControlService;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import u20.C40427g;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActivityC30646c extends Activity {

    /* renamed from: b */
    public static final String f117260b = "c";

    /* renamed from: a */
    public int f117261a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ActivityC30646c.this.f117261a = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + ActivityC30646c.this.f117261a, new Object[0]);
            if (ActivityC30646c.this.f117261a == 0) {
                if (C40428h.m164320e() == 0 && ApplicationC0064a.m247b().f217b == null) {
                    C40427g.f147543g = 1;
                    ActivityC30646c.this.startService(new Intent(ActivityC30646c.this, (Class<?>) FeituBoxMasterControlService.class));
                }
            } else {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4110;
                messageObtain.obj = 1;
                C30496d.m123640d().m123653n(messageObtain);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        long j11;
        super.onActivityResult(i11, i12, intent);
        C30685a.m124434d("mRequestCode=" + i11 + ", resultCode=" + i12 + ", data=" + intent);
        if (1001 == i11) {
            this.f117261a = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f117261a, new Object[0]);
            Handler handler = new Handler();
            a aVar = new a();
            if (this.f117261a != 0) {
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
        C30685a.m124438h(f117260b, "onCreate()");
        if (C40428h.m164328m()) {
            C40428h.f147567N = false;
            C30496d.m123640d().m123652m(4099, 0);
            finish();
            return;
        }
        int iM164320e = C40428h.m164320e();
        this.f117261a = iM164320e;
        if (iM164320e == 0) {
            finish();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
        Toast.makeText(this, C30454R.string.haveno_float_permission2, 0).show();
    }

    @Override // android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30685a.m124438h(f117260b, "onDestroy()");
    }

    @Override // android.app.Activity
    public void onPause() throws IOException {
        super.onPause();
        C30685a.m124438h(f117260b, "onPause()");
    }

    @Override // android.app.Activity
    public void onRestart() throws IOException {
        super.onRestart();
        C30685a.m124438h(f117260b, "onRestart()");
    }

    @Override // android.app.Activity
    public void onResume() throws IOException {
        super.onResume();
        C30685a.m124438h(f117260b, "onResume()");
    }

    @Override // android.app.Activity
    public void onStart() throws IOException {
        super.onStart();
        C30685a.m124438h(f117260b, "onStart()");
    }

    @Override // android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        C30685a.m124438h(f117260b, "onStop()");
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() throws IOException {
        super.onUserLeaveHint();
        C30685a.m124438h(f117260b, "onUserLeaveHint()");
    }
}
