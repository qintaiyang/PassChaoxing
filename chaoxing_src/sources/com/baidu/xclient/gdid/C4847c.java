package com.baidu.xclient.gdid;

import android.content.Context;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.xclient.gdid.p170d.C4849a;
import com.baidu.xclient.gdid.p171g.C4853a;
import com.baidu.xclient.gdid.p173j.C4860d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4847c {

    /* renamed from: a */
    public static volatile C4847c f13727a;

    /* renamed from: b */
    public Context f13728b;

    /* renamed from: a */
    public static C4847c m13703a() {
        if (f13727a == null) {
            synchronized (C4847c.class) {
                try {
                    if (f13727a == null) {
                        f13727a = new C4847c();
                    }
                } finally {
                }
            }
        }
        return f13727a;
    }

    /* renamed from: a */
    public void m13704a(Context context) {
        this.f13728b = context;
        m13705b();
    }

    /* renamed from: c */
    public final void m13706c() {
        String strM13812b;
        try {
            if (C4860d.m13850a(this.f13728b) && C4515a.m12040d(this.f13728b) && (strM13812b = new C4853a(this.f13728b, null).m13812b()) != null) {
                C4851e.m13737e().m13741a(System.currentTimeMillis());
                if ("".equals(strM13812b)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM13812b);
                C4851e.m13737e().m13740a(jSONObject.optInt("1", 1));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("2");
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("j");
                    if (jOptLong >= 0) {
                        C4851e.m13737e().m13764d(jOptLong * C4849a.f13739a);
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("m", -1);
                    if (iOptInt != -1) {
                        if (iOptInt == 1) {
                            C4851e.m13737e().m13747a(true);
                        } else {
                            C4851e.m13737e().m13747a(false);
                        }
                    }
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("e", -1);
                    if (iOptInt2 != -1) {
                        if (iOptInt2 == 1) {
                            C4851e.m13737e().m13755b(true);
                        } else {
                            C4851e.m13737e().m13755b(false);
                        }
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt(C2706d.f2295l, -1);
                    if (iOptInt3 == 1) {
                        C4851e.m13737e().m13760c(true);
                    } else if (iOptInt3 == 0) {
                        C4851e.m13737e().m13760c(false);
                    }
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("i", -1);
                    if (iOptInt4 != -1) {
                        if (iOptInt4 == 1) {
                            C4851e.m13737e().m13780g(true);
                        } else {
                            C4851e.m13737e().m13780g(false);
                        }
                    }
                    int iOptInt5 = jSONObjectOptJSONObject.optInt("w", -1);
                    if (iOptInt5 != -1) {
                        if (iOptInt5 == 1) {
                            C4851e.m13737e().m13787i(true);
                        } else {
                            C4851e.m13737e().m13787i(false);
                        }
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("p", "-1");
                    if (!strOptString.equals("-1")) {
                        C4851e.m13737e().m13774f(strOptString);
                    }
                    C4851e.m13737e().m13754b(Base64.encodeToString(jSONObjectOptJSONObject.toString().getBytes(), 1));
                    int iOptInt6 = jSONObjectOptJSONObject.optInt("o", -1);
                    if (iOptInt6 == 1) {
                        C4851e.m13737e().m13784h(true);
                    } else if (iOptInt6 == 0) {
                        C4851e.m13737e().m13784h(false);
                    }
                    int iOptInt7 = jSONObjectOptJSONObject.optInt("a", -1);
                    if (iOptInt7 == 1) {
                        C4851e.m13737e().m13790j(true);
                    } else if (iOptInt7 == 0) {
                        C4851e.m13737e().m13790j(false);
                    }
                    int iOptInt8 = jSONObjectOptJSONObject.optInt(DispatchConstants.TIMESTAMP, -1);
                    if (iOptInt8 == 1) {
                        C4851e.m13737e().m13792k(true);
                    } else if (iOptInt8 == 0) {
                        C4851e.m13737e().m13792k(false);
                    }
                    int iOptInt9 = jSONObjectOptJSONObject.optInt("n", -1);
                    if (iOptInt9 == 1) {
                        C4851e.m13737e().m13794l(true);
                    } else if (iOptInt9 == 0) {
                        C4851e.m13737e().m13794l(false);
                    }
                    int iOptInt10 = jSONObjectOptJSONObject.optInt("h", -1);
                    if (iOptInt10 == 1) {
                        C4851e.m13737e().m13770e(true);
                    } else if (iOptInt10 == 0) {
                        C4851e.m13737e().m13770e(false);
                    }
                    int iOptInt11 = jSONObjectOptJSONObject.optInt("f", -1);
                    if (iOptInt11 == 1) {
                        C4851e.m13737e().m13775f(true);
                    } else if (iOptInt11 == 0) {
                        C4851e.m13737e().m13775f(false);
                    }
                    int iOptInt12 = jSONObjectOptJSONObject.optInt("aa", -1);
                    if (iOptInt12 == 1) {
                        C4851e.m13737e().m13766d(true);
                    } else if (iOptInt12 == 0) {
                        C4851e.m13737e().m13766d(false);
                    }
                }
                if (jSONObject.optJSONObject(AiChannelData.channel_writing) != null) {
                    C4851e.m13737e().m13753b(r0.optInt("1", 0) * C4849a.f13739a);
                    C4851e.m13737e().m13773f(r0.optInt("2", 0) * C4849a.f13739a);
                    C4851e.m13737e().m13783h(r0.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0) * C4849a.f13739a);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("7");
                if (jSONObjectOptJSONObject2 != null) {
                    C4851e.m13737e().m13767e(jSONObjectOptJSONObject2.optInt("s", -1));
                    C4851e.m13737e().m13752b(jSONObjectOptJSONObject2.optInt(C2706d.f2295l, -1));
                    C4851e.m13737e().m13757c(jSONObjectOptJSONObject2.optInt("j", -1));
                    C4851e.m13737e().m13763d(jSONObjectOptJSONObject2.optInt("c", -1));
                    C4851e.m13737e().m13772f(jSONObjectOptJSONObject2.optInt("o", -1));
                }
                String strOptString2 = jSONObject.optString(GeoFence.BUNDLE_KEY_FENCE);
                if (C4851e.m13737e().m13788j().equals(strOptString2)) {
                    return;
                }
                C4851e.m13737e().m13742a(strOptString2);
                String strOptString3 = jSONObject.optString("3", "");
                String strOptString4 = jSONObject.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE, "");
                String strOptString5 = jSONObject.optString("8", "");
                C4851e.m13737e().m13765d(strOptString3);
                C4851e.m13737e().m13769e(strOptString4);
                C4851e.m13737e().m13779g(strOptString5);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: b */
    public void m13705b() {
        long jM13771f = C4851e.m13737e().m13771f();
        if (System.currentTimeMillis() - jM13771f < C4851e.m13737e().m13776g()) {
            return;
        }
        m13706c();
    }
}
