package com.baidu.xclient.gdid;

import android.content.Context;
import android.util.Base64;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.xclient.gdid.p203d.C5375a;
import com.baidu.xclient.gdid.p204g.C5379a;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import org.json.JSONObject;
import p929rq.C39598f;

/* renamed from: com.baidu.xclient.gdid.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5373c {

    /* renamed from: a */
    public static volatile C5373c f15454a;

    /* renamed from: b */
    public Context f15455b;

    /* renamed from: a */
    public static C5373c m16984a() {
        if (f15454a == null) {
            synchronized (C5373c.class) {
                try {
                    if (f15454a == null) {
                        f15454a = new C5373c();
                    }
                } finally {
                }
            }
        }
        return f15454a;
    }

    /* renamed from: a */
    public void m16985a(Context context) {
        this.f15455b = context;
        m16986b();
    }

    /* renamed from: c */
    public final void m16987c() {
        String strM17093b;
        try {
            if (C5386d.m17131a(this.f15455b) && C5041a.m15321d(this.f15455b) && (strM17093b = new C5379a(this.f15455b, null).m17093b()) != null) {
                C5377e.m17018e().m17022a(System.currentTimeMillis());
                if ("".equals(strM17093b)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM17093b);
                C5377e.m17018e().m17021a(jSONObject.optInt("1", 1));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("2");
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("j");
                    if (jOptLong >= 0) {
                        C5377e.m17018e().m17045d(jOptLong * C5375a.f15466a);
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt(NBSSpanMetricUnit.Minute, -1);
                    if (iOptInt != -1) {
                        if (iOptInt == 1) {
                            C5377e.m17018e().m17028a(true);
                        } else {
                            C5377e.m17018e().m17028a(false);
                        }
                    }
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("e", -1);
                    if (iOptInt2 != -1) {
                        if (iOptInt2 == 1) {
                            C5377e.m17018e().m17036b(true);
                        } else {
                            C5377e.m17018e().m17036b(false);
                        }
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("d", -1);
                    if (iOptInt3 == 1) {
                        C5377e.m17018e().m17041c(true);
                    } else if (iOptInt3 == 0) {
                        C5377e.m17018e().m17041c(false);
                    }
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("i", -1);
                    if (iOptInt4 != -1) {
                        if (iOptInt4 == 1) {
                            C5377e.m17018e().m17061g(true);
                        } else {
                            C5377e.m17018e().m17061g(false);
                        }
                    }
                    int iOptInt5 = jSONObjectOptJSONObject.optInt(SpeechInfo.WORD, -1);
                    if (iOptInt5 != -1) {
                        if (iOptInt5 == 1) {
                            C5377e.m17018e().m17068i(true);
                        } else {
                            C5377e.m17018e().m17068i(false);
                        }
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("p", "-1");
                    if (!strOptString.equals("-1")) {
                        C5377e.m17018e().m17055f(strOptString);
                    }
                    C5377e.m17018e().m17035b(Base64.encodeToString(jSONObjectOptJSONObject.toString().getBytes(), 1));
                    int iOptInt6 = jSONObjectOptJSONObject.optInt(C26024o.f99856g, -1);
                    if (iOptInt6 == 1) {
                        C5377e.m17018e().m17065h(true);
                    } else if (iOptInt6 == 0) {
                        C5377e.m17018e().m17065h(false);
                    }
                    int iOptInt7 = jSONObjectOptJSONObject.optInt("a", -1);
                    if (iOptInt7 == 1) {
                        C5377e.m17018e().m17071j(true);
                    } else if (iOptInt7 == 0) {
                        C5377e.m17018e().m17071j(false);
                    }
                    int iOptInt8 = jSONObjectOptJSONObject.optInt("t", -1);
                    if (iOptInt8 == 1) {
                        C5377e.m17018e().m17073k(true);
                    } else if (iOptInt8 == 0) {
                        C5377e.m17018e().m17073k(false);
                    }
                    int iOptInt9 = jSONObjectOptJSONObject.optInt(C16774n.f59671j, -1);
                    if (iOptInt9 == 1) {
                        C5377e.m17018e().m17075l(true);
                    } else if (iOptInt9 == 0) {
                        C5377e.m17018e().m17075l(false);
                    }
                    int iOptInt10 = jSONObjectOptJSONObject.optInt("h", -1);
                    if (iOptInt10 == 1) {
                        C5377e.m17018e().m17051e(true);
                    } else if (iOptInt10 == 0) {
                        C5377e.m17018e().m17051e(false);
                    }
                    int iOptInt11 = jSONObjectOptJSONObject.optInt(C39598f.f143720f, -1);
                    if (iOptInt11 == 1) {
                        C5377e.m17018e().m17056f(true);
                    } else if (iOptInt11 == 0) {
                        C5377e.m17018e().m17056f(false);
                    }
                    int iOptInt12 = jSONObjectOptJSONObject.optInt("aa", -1);
                    if (iOptInt12 == 1) {
                        C5377e.m17018e().m17047d(true);
                    } else if (iOptInt12 == 0) {
                        C5377e.m17018e().m17047d(false);
                    }
                }
                if (jSONObject.optJSONObject("6") != null) {
                    C5377e.m17018e().m17034b(r0.optInt("1", 0) * C5375a.f15466a);
                    C5377e.m17018e().m17054f(r0.optInt("2", 0) * C5375a.f15466a);
                    C5377e.m17018e().m17064h(r0.optInt("4", 0) * C5375a.f15466a);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("7");
                if (jSONObjectOptJSONObject2 != null) {
                    C5377e.m17018e().m17048e(jSONObjectOptJSONObject2.optInt("s", -1));
                    C5377e.m17018e().m17033b(jSONObjectOptJSONObject2.optInt("d", -1));
                    C5377e.m17018e().m17038c(jSONObjectOptJSONObject2.optInt("j", -1));
                    C5377e.m17018e().m17044d(jSONObjectOptJSONObject2.optInt("c", -1));
                    C5377e.m17018e().m17053f(jSONObjectOptJSONObject2.optInt(C26024o.f99856g, -1));
                }
                String strOptString2 = jSONObject.optString("5");
                if (C5377e.m17018e().m17069j().equals(strOptString2)) {
                    return;
                }
                C5377e.m17018e().m17023a(strOptString2);
                String strOptString3 = jSONObject.optString("3", "");
                String strOptString4 = jSONObject.optString("4", "");
                String strOptString5 = jSONObject.optString("8", "");
                C5377e.m17018e().m17046d(strOptString3);
                C5377e.m17018e().m17050e(strOptString4);
                C5377e.m17018e().m17060g(strOptString5);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: b */
    public void m16986b() {
        long jM17052f = C5377e.m17018e().m17052f();
        if (System.currentTimeMillis() - jM17052f < C5377e.m17018e().m17057g()) {
            return;
        }
        m16987c();
    }
}
