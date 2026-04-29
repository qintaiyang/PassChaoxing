package com.chaoxing.mobile.study.util;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33967m;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22673b {

    /* renamed from: a */
    public static final String f83782a = "device_root_warning";

    /* renamed from: b */
    public static final Handler f83783b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.util.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ AppCompatActivity val$activity;
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.util.b$a$a, reason: collision with other inner class name */
        public class RunnableC42150a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42150a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C22673b.m90868g(a.this.val$activity);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final AppCompatActivity val$activity, final Context val$appContext) {
            this.val$activity = val$activity;
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C22673b.m90867f()) {
                C22673b.f83783b.post(new RunnableC42150a());
            } else {
                C33967m.m137191E(this.val$appContext, C22673b.f83782a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public static boolean m90866e() throws IOException {
        Process processExec;
        InputStream inputStream = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", C10018h0.f33502a});
            try {
                inputStream = processExec.getInputStream();
                if (new BufferedReader(new InputStreamReader(inputStream)).readLine() != null) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    processExec.destroy();
                    return true;
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                processExec.destroy();
                return false;
            } catch (Throwable unused) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    /* renamed from: f */
    public static boolean m90867f() {
        try {
            if (m90864c() || m90865d()) {
                return true;
            }
            return m90866e();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m90864c() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: d */
    public static boolean m90865d() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i11 = 0; i11 < 10; i11++) {
            if (new File(strArr[i11]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static void m90868g(AppCompatActivity activity) {
        if (activity == null || activity.isFinishing() || C33967m.m137200g(activity, f83782a, false)) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("你的手机已经获得ROOT权限，存在安全风险！");
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.f26861ok, new b());
        customerDialog.show();
        C33967m.m137212s(activity, f83782a, true);
    }

    /* renamed from: h */
    public static void m90869h(AppCompatActivity activity) {
        new Thread(new a(activity, activity.getApplicationContext())).start();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.util.b$b */
    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }
}
