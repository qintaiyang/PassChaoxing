package org.android.agoo.control;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38286a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ byte[] f141230a;

    /* renamed from: b */
    final /* synthetic */ String f141231b;

    /* renamed from: c */
    final /* synthetic */ AgooFactory f141232c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38286a(AgooFactory agooFactory, byte[] bArr, String str) {
        this.f141232c = agooFactory;
        this.f141230a = bArr;
        this.f141231b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            String str = new String(this.f141230a, "utf-8");
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length == 1) {
                String string = null;
                String string2 = null;
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    if (jSONObject != null) {
                        string = jSONObject.getString("i");
                        string2 = jSONObject.getString("p");
                    }
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m122468i("AgooFactory", "saveMsg msgId:" + string + ",message=" + str + ",currentPack=" + string2 + ",reportTimes=" + Config.m158031f(AgooFactory.mContext), new Object[0]);
                }
                if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, AgooFactory.mContext.getPackageName())) {
                    if (TextUtils.isEmpty(this.f141231b)) {
                        this.f141232c.messageService.m158051a(string, str, "0");
                    } else {
                        this.f141232c.messageService.m158051a(string, str, this.f141231b);
                    }
                }
            }
        } catch (Throwable th2) {
            ALog.m122467e("AgooFactory", "saveMsg fail:" + th2.toString(), new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
