package com.umeng.message.proguard;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31124i3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119969a;

    /* renamed from: b */
    public final /* synthetic */ C31119h9 f119970b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31124i3(String str, C31119h9 c31119h9) {
        this.f119969a = str;
        this.f119970b = c31119h9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = this.f119969a;
        C31119h9 c31119h9 = this.f119970b;
        JSONArray jSONArrayOptJSONArray = c31119h9.f119945b.optJSONArray(str);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i12 = 0; i12 < length; i12++) {
                String strOptString = jSONArrayOptJSONArray.optString(i12);
                if (strOptString != null && strOptString.length() > 0) {
                    if (!TextUtils.equals(str, "deeplink_fail") && !TextUtils.equals(str, "deeplink_suc")) {
                        i11 = 8;
                    } else {
                        i11 = 11;
                    }
                    AbstractC31216q7.m126800a(i11, c31119h9, strOptString);
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
