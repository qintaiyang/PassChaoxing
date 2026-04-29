package com.unicom.xiaowo.account.shield.p479e;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.unicom.xiaowo.account.shield.p478d.C31580b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31587f {

    /* renamed from: a */
    private ExecutorService f121180a;

    /* renamed from: a */
    public void m127559a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C37737b.f139172f, C31589h.m127563a());
            jSONObject.put("deviceId", C31589h.m127580i());
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put(Constants.KEY_MODEL, Build.MODEL);
            jSONObject.put("os", "" + Build.VERSION.SDK_INT);
            jSONObject.put(ConfigurationName.Error_Code, str);
            jSONObject.put("message", str2);
            jSONObject.put("sdkVersion", "5.2.0AR002B1125");
            jSONObject.put("apn", C31589h.m127571d());
            jSONObject.put("appName", C31589h.m127579h());
            jSONObject.put("pip", C31589h.m127573e());
            jSONObject.put(DispatchConstants.NET_TYPE, "" + C31589h.m127577g());
            jSONObject.put("userTimeout", "" + C31589h.m127575f());
            jSONObject.put("operateTime", "0");
            final String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (this.f121180a == null) {
                this.f121180a = Executors.newFixedThreadPool(1);
            }
            this.f121180a.submit(new Runnable() { // from class: com.unicom.xiaowo.account.shield.e.f.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        new C31580b().m127537a("https://opencloud.wostore.cn/client/sdk/receive", string);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void finalize() {
        ExecutorService executorService = this.f121180a;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f121180a = null;
        }
    }

    public C31587f() {
        this.f121180a = null;
        this.f121180a = Executors.newFixedThreadPool(1);
    }
}
