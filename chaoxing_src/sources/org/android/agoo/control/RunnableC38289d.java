package org.android.agoo.control;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.message.MessageService;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38289d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ byte[] f141238a;

    /* renamed from: b */
    final /* synthetic */ boolean f141239b;

    /* renamed from: c */
    final /* synthetic */ AgooFactory f141240c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38289d(AgooFactory agooFactory, byte[] bArr, boolean z11) {
        this.f141240c = agooFactory;
        this.f141238a = bArr;
        this.f141239b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            str = new String(this.f141238a, "utf-8");
        } catch (Throwable th2) {
            ALog.m122467e("AgooFactory", "updateMsg get data error,e=" + th2, new Object[0]);
            C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "json exception", 0.0d);
        }
        if (TextUtils.isEmpty(str)) {
            C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "msg==null", 0.0d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        ALog.m122468i("AgooFactory", "message = " + str, new Object[0]);
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("api");
        String string2 = jSONObject.getString("id");
        String string3 = TextUtils.equals(string, "agooReport") ? jSONObject.getString("status") : null;
        if (TextUtils.equals(string, AgooConstants.AGOO_SERVICE_AGOOACK)) {
            C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_SUCCESS_ACK, "handlerACKMessage", 0.0d);
        }
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m122468i("AgooFactory", "updateMsg data begin,api=" + string + ",id=" + string2 + ",status=" + string3 + ",reportTimes=" + Config.m158031f(AgooFactory.mContext), new Object[0]);
            }
            if (TextUtils.equals(string, "agooReport")) {
                if (TextUtils.equals(string3, "4") && this.f141239b) {
                    this.f141240c.messageService.m158050a(string2, "1");
                } else if ((TextUtils.equals(string3, "8") || TextUtils.equals(string3, "9")) && this.f141239b) {
                    this.f141240c.messageService.m158050a(string2, MessageService.MSG_DB_COMPLETE);
                }
                C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_SUCCESS_ACK, string3, 0.0d);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "json key null", 0.0d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
