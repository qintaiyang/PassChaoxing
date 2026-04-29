package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.analytics.pro.C30756az;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.utils.C30964c;
import com.umeng.commonsdk.utils.C30965d;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ba */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30758ba implements C30756az.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.ba$a */
    public static class a {

        /* renamed from: a */
        private static final C30758ba f117836a = new C30758ba();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30758ba m125216a() {
        return a.f117836a;
    }

    @Override // com.umeng.analytics.pro.C30756az.a
    /* renamed from: a */
    public void mo125209a(Object obj, int i11) {
        JSONObject jSONObjectM125242a;
        if (i11 != 101) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[CkHandler]: unknown event type!");
            return;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[CkHandler]:recv CkDispatch.CHECK event!");
        Context appContext = UMGlobalContext.getAppContext();
        if (!UMConfigure.getInitStatus() || appContext == null || UMConfigure.needSendZcfgEnv(appContext) || C30964c.m126499a() || FieldManager.allow(C30965d.f119450aw) || SdkVersion.SDK_TYPE == 1 || !(obj instanceof C30759bb)) {
            return;
        }
        try {
            JSONObject jSONObjectM125241g = ((C30759bb) obj).m125241g();
            if (!jSONObjectM125241g.has("eID") || (jSONObjectM125242a = C30760bc.m125242a(appContext)) == null) {
                return;
            }
            C30760bc.m125243a(jSONObjectM125242a, jSONObjectM125241g);
            C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117777c, jSONObjectM125242a, "appkey"), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }
}
