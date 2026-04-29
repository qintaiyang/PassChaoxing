package com.heytap.openid.sdk;

import android.app.OplusNotificationManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.id.impl.IdProviderImpl;
import com.heytap.openid.framework.m_a;
import com.heytap.openid.sdk.m_c;
import com.heytap.openid.sdk.m_i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.HashMap;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_b extends com.heytap.openid.base.m_b {

    @NBSInstrumented
    public class m_a implements Runnable {
        public final /* synthetic */ Context m_a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public native void run();

        public m_a(Context context) {
            this.m_a = context;
        }
    }

    /* renamed from: com.heytap.openid.sdk.m_b$m_b, reason: collision with other inner class name */
    public static class C42208m_b {
        public static final m_b m_a = new m_b();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    @Override // com.heytap.openid.base.m_b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, String> m_a(Context context, List<String> list) {
        String openid;
        HashMap<String, String> map = new HashMap<>();
        if (this.m_b.equals("OP_APP")) {
            if (list.contains("OUID_STATUS") && !m_c.m_b.m_a.m_k) {
                map.put("OUID_STATUS", Settings.Secure.getInt(context.getContentResolver(), com.heytap.openid.sdk.m_a.m_b.equals("phone") ? "openid_toggle" : "stdid_toggle", 1) != 1 ? "FALSE" : "TRUE");
                list.remove("OUID_STATUS");
                m_h.m_a("2041");
            }
            if (list.contains("OUID")) {
                if (!com.heytap.openid.sdk.m_a.m_b.equals("phone")) {
                    m_a(context, list, map);
                    m_h.m_a("2052");
                    return map;
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    com.heytap.openid.framework.m_a m_aVar = m_a.C42204m_a.m_a;
                    IdProviderImpl idProviderImpl = m_aVar.m_a;
                    if (idProviderImpl != null) {
                        try {
                            openid = idProviderImpl.getOpenid(context, "OUID");
                        } catch (Error | Exception e11) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("1086: ");
                            sb2.append(e11.getMessage() != null ? e11.getMessage() : e11.getLocalizedMessage());
                            Log.e("IDHelper", sb2.toString());
                        }
                        m_h.m_a("2042");
                        if (TextUtils.isEmpty(openid)) {
                            Log.e("IDHelper", "1088");
                        } else {
                            map.put("OUID", openid);
                            list.remove("OUID");
                        }
                    } else {
                        OplusNotificationManager oplusNotificationManager = m_aVar.m_b;
                        if (oplusNotificationManager != null) {
                            try {
                                openid = oplusNotificationManager.getStdid(context.getPackageName(), Binder.getCallingUid(), "OUID");
                            } catch (Error | Exception e12) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("1087: ");
                                sb3.append(e12.getMessage() != null ? e12.getMessage() : e12.getLocalizedMessage());
                                Log.e("IDHelper", sb3.toString());
                            }
                            m_h.m_a("2042");
                            if (TextUtils.isEmpty(openid)) {
                            }
                        } else {
                            openid = "";
                            m_h.m_a("2042");
                            if (TextUtils.isEmpty(openid)) {
                            }
                        }
                    }
                } else if (m_c.m_b.m_a.m_j) {
                    m_h.m_a("2046");
                    m_a(context, list, map);
                    return map;
                }
            }
        } else if (this.m_b.equals("MCS_APP")) {
            if (list.contains("OUID_STATUS")) {
                map.put("OUID_STATUS", "TRUE");
                list.remove("OUID_STATUS");
                m_h.m_a("2043");
            }
            if (list.contains("OUID")) {
                m_h.m_a("2044");
                if (m_i.m_b.m_a.m_j) {
                    m_a(context, list, map);
                }
            }
        }
        return map;
    }

    public final void m_a(Context context, List<String> list, HashMap<String, String> map) {
        String string = Settings.Secure.getString(context.getContentResolver(), "oplus_omes_stdid_ouid");
        if (TextUtils.isEmpty(string)) {
            m_h.m_a("2045");
            return;
        }
        map.put("OUID", string);
        list.remove("OUID");
        com.heytap.openid.sdk.m_a.m_a.execute(new m_a(context));
    }

    @Override // com.heytap.openid.base.m_b
    public void m_a(Context context, List<String> list, boolean z11) {
        (this.m_b.equals("OP_APP") ? m_c.m_b.m_a : m_i.m_b.m_a).m_a(context, list, z11);
    }
}
