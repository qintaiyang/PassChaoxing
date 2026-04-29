package com.iflytek.idata.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.chaoxing.mobile.office.utils.C20074a;
import com.iflytek.idata.extension.z235z;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;
import p1003v.C40593a;
import p1003v.C40594b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z895z implements Runnable {

    /* renamed from: b */
    protected Context f106104b;

    /* renamed from: c */
    private boolean f106105c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    private z235z.z895z f106103a = new C42217z895z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.iflytek.idata.extension.z895z$z895z, reason: collision with other inner class name */
    public class C42217z895z implements z235z.z895z {
        @Override // com.iflytek.idata.extension.z235z.z895z
        /* renamed from: a */
        public void mo113343a(z235z z235zVar, byte[] bArr) {
            if (bArr != null) {
                try {
                    z895z.this.m113348a(new JSONObject(new String(bArr, "utf-8")));
                } catch (Exception e11) {
                    mo113344a(e11);
                }
            }
        }

        public C42217z895z() {
        }

        @Override // com.iflytek.idata.extension.z235z.z895z
        /* renamed from: a */
        public void mo113344a(Exception exc) {
            C40594b.m165177b("Collector", "update error:" + exc);
        }
    }

    public z895z(Context context, boolean z11) {
        this.f106104b = context;
        this.f106105c = z11;
    }

    /* renamed from: a */
    private void m113345a() {
        try {
            SystemClock.sleep(10000L);
            if (m113350b() && C40593a.m165173b(this.f106104b)) {
                z235z z235zVar = new z235z();
                z235zVar.m113341b(20000);
                z235zVar.m113337a(1);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appid", IFlyCollectorExt.getInstance(this.f106104b).getAppId());
                jSONObject.put("ver", IFlyCollectorExt.getInstance(this.f106104b).m113325a());
                jSONObject.put("impl", 2);
                jSONObject.put("pkg", this.f106104b.getPackageName());
                z235zVar.m113339a("https://logconf.iflytek.com/hotupdate", null, jSONObject.toString().getBytes("utf-8"));
                z235zVar.m113342b(this.f106103a);
            }
        } catch (Throwable unused) {
            C40594b.m165178c("Collector", "exception occur while update");
        }
    }

    /* renamed from: b */
    private boolean m113350b() {
        SharedPreferences sharedPreferencesM165175d;
        if (this.f106105c || (sharedPreferencesM165175d = C40593a.m165175d(this.f106104b)) == null) {
            return true;
        }
        return System.currentTimeMillis() - sharedPreferencesM165175d.getLong("last_check_time", 0L) > C20074a.f73703d;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        m113345a();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113348a(JSONObject jSONObject) throws IOException {
        if ("yes".equalsIgnoreCase(jSONObject.optString("update"))) {
            String strOptString = jSONObject.optString("msg");
            if (!TextUtils.isEmpty(strOptString)) {
                m113349a(Base64.decode(strOptString, 0));
            }
        } else {
            C40594b.m165176a("Collector", "no need to update");
        }
        SharedPreferences.Editor editorEdit = C40593a.m165175d(this.f106104b).edit();
        editorEdit.putLong("last_check_time", System.currentTimeMillis());
        editorEdit.apply();
    }

    /* renamed from: a */
    private void m113349a(byte[] bArr) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        IFlyCollectorExt iFlyCollectorExt = IFlyCollectorExt.getInstance(this.f106104b);
        iFlyCollectorExt.m113327c();
        File file = new File(iFlyCollectorExt.m113326b(), C40593a.m165172a());
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                try {
                    bufferedOutputStream.write(bArr);
                    m113347a(bufferedOutputStream);
                    m113347a(fileOutputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        th.printStackTrace();
                    } finally {
                        m113347a(bufferedOutputStream);
                        m113347a(fileOutputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }

    /* renamed from: a */
    private static void m113347a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
