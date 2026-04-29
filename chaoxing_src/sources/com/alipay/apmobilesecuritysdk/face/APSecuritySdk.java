package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p111a.C4464a;
import com.alipay.apmobilesecuritysdk.p112b.C4465a;
import com.alipay.apmobilesecuritysdk.p115e.C4474a;
import com.alipay.apmobilesecuritysdk.p115e.C4477d;
import com.alipay.apmobilesecuritysdk.p115e.C4480g;
import com.alipay.apmobilesecuritysdk.p115e.C4481h;
import com.alipay.apmobilesecuritysdk.p115e.C4482i;
import com.alipay.apmobilesecuritysdk.p116f.C4484b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class APSecuritySdk {

    /* renamed from: a */
    public static APSecuritySdk f9626a;

    /* renamed from: c */
    public static Object f9627c = new Object();

    /* renamed from: b */
    public Context f9628b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = C4464a.m11871a(this.f9628b, "");
            tokenResult.clientKey = C4481h.m11939f(this.f9628b);
            tokenResult.apdid = C4464a.m11870a(this.f9628b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f9628b);
            if (C39171a.m159571d(tokenResult.apdid) || C39171a.m159571d(tokenResult.apdidToken) || C39171a.m159571d(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f9626a == null) {
            synchronized (f9627c) {
                try {
                    if (f9626a == null) {
                        f9626a = new APSecuritySdk(context);
                    }
                } finally {
                }
            }
        }
        return f9626a;
    }

    public String getApdidToken() {
        String strM11871a = C4464a.m11871a(this.f9628b, "");
        if (C39171a.m159571d(strM11871a)) {
            initToken(0, new HashMap(), null);
        }
        return strM11871a;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAYSDK";
    }

    public String getSdkVersion() {
        return "3.4.0.201910161639";
    }

    public APSecuritySdk(Context context) {
        this.f9628b = context;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public void initToken(int i11, Map<String, String> map, final InitResultListener initResultListener) {
        C4465a.m11877a().m11878a(i11);
        String strM11931b = C4481h.m11931b(this.f9628b);
        String strM11880c = C4465a.m11877a().m11880c();
        if (C39171a.m159574g(strM11931b) && !C39171a.m159572e(strM11931b, strM11880c)) {
            C4474a.m11899a(this.f9628b);
            C4477d.m11906a(this.f9628b);
            C4480g.m11924a(this.f9628b);
            C4482i.m11960h();
        }
        if (!C39171a.m159572e(strM11931b, strM11880c)) {
            C4481h.m11933c(this.f9628b, strM11880c);
        }
        String strM159570c = C39171a.m159570c(map, "utdid", "");
        String strM159570c2 = C39171a.m159570c(map, "tid", "");
        String strM159570c3 = C39171a.m159570c(map, "userId", "");
        if (C39171a.m159571d(strM159570c)) {
            strM159570c = UtdidWrapper.getUtdid(this.f9628b);
        }
        final HashMap map2 = new HashMap();
        map2.put("utdid", strM159570c);
        map2.put("tid", strM159570c2);
        map2.put("userId", strM159570c3);
        map2.put("appName", "");
        map2.put("appKeyClient", "");
        map2.put("appchannel", "");
        map2.put("rpcVersion", "8");
        C4484b.m11965a().m11968a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                new C4464a(APSecuritySdk.this.f9628b).m11876a(map2);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
