package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import bf.C2967t;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p111a.C4464a;
import com.alipay.apmobilesecuritysdk.p116f.C4484b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TMNTokenClient {

    /* renamed from: a */
    public static TMNTokenClient f9633a;

    /* renamed from: b */
    public Context f9634b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface InitResultListener {
        void onResult(String str, int i11);
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f9633a == null) {
            synchronized (TMNTokenClient.class) {
                try {
                    if (f9633a == null) {
                        f9633a = new TMNTokenClient(context);
                    }
                } finally {
                }
            }
        }
        return f9633a;
    }

    public TMNTokenClient(Context context) {
        this.f9634b = null;
        if (context != null) {
            this.f9634b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C39171a.m159571d(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C39171a.m159571d(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap map = new HashMap();
        map.put("utdid", UtdidWrapper.getUtdid(this.f9634b));
        map.put("tid", "");
        map.put("userId", "");
        map.put("appName", str);
        map.put("appKeyClient", str2);
        map.put("appchannel", "openapi");
        map.put(C2967t.f3098i, str3);
        map.put("rpcVersion", "8");
        C4484b.m11965a().m11968a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int iM11876a = new C4464a(TMNTokenClient.this.f9634b).m11876a(map);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (iM11876a == 0) {
                    initResultListener.onResult(C4464a.m11871a(TMNTokenClient.this.f9634b, str), 0);
                } else {
                    initResultListener2.onResult("", iM11876a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
