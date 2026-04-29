package com.iflytek.idata.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.iflytek.idata.extension.z235z;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;
import p1003v.C40593a;
import p1003v.C40594b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z986z implements Runnable {

    /* renamed from: a */
    private Context f106107a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private z235z.z895z f106108b = new z895z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements z235z.z895z {
        @Override // com.iflytek.idata.extension.z235z.z895z
        /* renamed from: a */
        public void mo113343a(z235z z235zVar, byte[] bArr) {
            if (bArr != null) {
                try {
                    String str = new String(bArr, "utf-8");
                    if (z235z.m113331a(str)) {
                        return;
                    }
                    C40594b.m165176a("Collector", "upload success");
                    z986z.this.m113352a(str);
                } catch (Throwable th2) {
                    mo113344a(new Exception(th2));
                }
            }
        }

        public z895z() {
        }

        @Override // com.iflytek.idata.extension.z235z.z895z
        /* renamed from: a */
        public void mo113344a(Exception exc) {
            C40594b.m165177b("Collector", "update error:" + exc);
        }
    }

    public z986z(Context context) {
        this.f106107a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113352a(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(HiAnalyticsConstant.Direction.RESPONSE);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("des");
                if (!TextUtils.isEmpty(strOptString)) {
                    SharedPreferences sharedPreferencesM165175d = C40593a.m165175d(this.f106107a);
                    String string = sharedPreferencesM165175d.getString("ifly_dynamic_business_conf", "");
                    SharedPreferences.Editor editorEdit = sharedPreferencesM165175d.edit();
                    if ("no".equals(strOptString)) {
                        if (!TextUtils.isEmpty(string)) {
                            editorEdit.putString("ifly_dynamic_business_conf", "");
                            editorEdit.apply();
                        }
                    } else if (!strOptString.equals(string)) {
                        editorEdit.putString("ifly_dynamic_business_conf", strOptString);
                        editorEdit.apply();
                    }
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("ver");
                if (TextUtils.isEmpty(strOptString2) || strOptString2.equals(IFlyCollectorExt.getInstance(this.f106107a).m113325a())) {
                    return;
                }
                new Thread(new com.iflytek.idata.extension.z895z(this.f106107a, true)).start();
            }
        } catch (Throwable th2) {
            C40594b.m165177b("Collector", "parse result error:" + th2.toString());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        IFlyCollectorExt iFlyCollectorExt;
        byte[] bArrM113328d;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (C40593a.m165173b(this.f106107a) && (bArrM113328d = (iFlyCollectorExt = IFlyCollectorExt.getInstance(this.f106107a)).m113328d()) != null) {
                z235z z235zVar = new z235z();
                z235zVar.m113341b(20000);
                z235zVar.m113337a(1);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("product=freelog&appid=" + iFlyCollectorExt.getAppId());
                String subId = iFlyCollectorExt.getSubId();
                if (!TextUtils.isEmpty(subId)) {
                    sb2.append("&subid=" + subId);
                }
                sb2.append("&size=" + bArrM113328d.length + "&platform=android&source=daas&pv=1.1");
                z235zVar.m113339a("https://log.iflytek.com/log", sb2.toString(), bArrM113328d);
                z235zVar.m113338a(this.f106108b);
                z235zVar.m113336a();
            }
        } catch (Throwable th2) {
            C40594b.m165178c("Collector", "exception occur while upload:" + th2.toString());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
