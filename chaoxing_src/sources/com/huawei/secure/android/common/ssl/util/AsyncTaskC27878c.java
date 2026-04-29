package com.huawei.secure.android.common.ssl.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.secure.android.common.ssl.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AsyncTaskC27878c extends AsyncTask<Context, Integer, Boolean> {

    /* renamed from: a */
    private static final String f105417a = "c";

    /* renamed from: b */
    private static final long f105418b = 432000000;

    /* renamed from: c */
    private static final String f105419c = "lastCheckTime";

    /* renamed from: d */
    private static volatile boolean f105420d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m112785a() {
        if (m112786b()) {
            C27880e.m112806c(f105417a, "checkUpgradeBks, execute check task");
            new AsyncTaskC27878c().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, ContextUtil.getInstance());
        }
    }

    /* renamed from: b */
    private static boolean m112786b() {
        if (f105420d) {
            return false;
        }
        Context contextUtil = ContextUtil.getInstance();
        if (contextUtil == null) {
            C27880e.m112808e(f105417a, "checkUpgradeBks, context is null");
            return false;
        }
        f105420d = true;
        long jM112812a = C27882g.m112812a(f105419c, 0L, contextUtil);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM112812a > f105418b) {
            C27882g.m112818b(f105419c, jCurrentTimeMillis, contextUtil);
            return true;
        }
        C27880e.m112806c(f105417a, "checkUpgradeBks, ignore");
        return false;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        C27880e.m112803a(f105417a, "onPreExecute");
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(Context[] contextArr) throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM112787a = m112787a(contextArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM112787a;
    }

    /* renamed from: a */
    public Boolean m112787a(Context... contextArr) throws IOException {
        InputStream bksFromTss;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bksFromTss = BksUtil.getBksFromTss(contextArr[0]);
        } catch (Exception e11) {
            C27880e.m112805b(f105417a, "doInBackground: exception : " + e11.getMessage());
            bksFromTss = null;
        }
        C27880e.m112803a(f105417a, "doInBackground: get bks from hms tss cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        if (bksFromTss != null) {
            AbstractC27879d.m112796a(bksFromTss);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            C27880e.m112806c(f105417a, "onPostExecute: upate done");
        } else {
            C27880e.m112805b(f105417a, "onPostExecute: upate failed");
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        C27880e.m112806c(f105417a, "onProgressUpdate");
    }
}
