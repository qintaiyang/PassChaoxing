package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.protocol.EnumC4500a;
import com.fanzhou.document.SpeechInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p038b2.C2853a;
import p038b2.C2854b;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p502d2.C32378c;
import p533e2.C32695a;
import p563f2.C32947a;
import p671j2.C35032f;
import p704k2.C35243a;
import p731l2.C37307a;
import p731l2.C37308b;
import p757m2.C37609c;
import p774n2.C37845a;
import p774n2.C37848d;
import p774n2.C37849e;
import p774n2.C37850f;
import p774n2.C37853i;
import p774n2.C37855k;
import p848p2.C38871a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PayTask {

    /* renamed from: h */
    public static final Object f9689h = C37849e.class;

    /* renamed from: i */
    public static long f9690i = 0;

    /* renamed from: j */
    public static final long f9691j = 3000;

    /* renamed from: k */
    public static long f9692k = -1;

    /* renamed from: a */
    public Activity f9693a;

    /* renamed from: b */
    public C38871a f9694b;

    /* renamed from: c */
    public final String f9695c = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: d */
    public final String f9696d = "mclient.alipay.com/service/rest.htm";

    /* renamed from: e */
    public final String f9697e = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: f */
    public final String f9698f = "mclient.alipay.com/cashier/mobilepay.htm";

    /* renamed from: g */
    public Map<String, C4498c> f9699g = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    public class RunnableC4496a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f9700a;

        /* renamed from: b */
        public final /* synthetic */ boolean f9701b;

        /* renamed from: c */
        public final /* synthetic */ H5PayCallback f9702c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4496a(String str, boolean z11, H5PayCallback h5PayCallback) {
            this.f9700a = str;
            this.f9701b = z11;
            this.f9702c = h5PayCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37845a c37845aH5Pay = PayTask.this.h5Pay(new C37307a(PayTask.this.f9693a, this.f9700a, "payInterceptorWithUrl"), this.f9700a, this.f9701b);
            C37848d.m155694i(C32376a.f125344x, "inc finished: " + c37845aH5Pay.m155673a());
            this.f9702c.onPayResult(c37845aH5Pay);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.PayTask$b */
    public class C4497b implements C37849e.e {
        public C4497b() {
        }

        @Override // p774n2.C37849e.e
        /* renamed from: a */
        public void mo11981a() {
            PayTask.this.dismissLoading();
        }

        @Override // p774n2.C37849e.e
        /* renamed from: b */
        public void mo11982b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.PayTask$c */
    public class C4498c {

        /* renamed from: a */
        public String f9705a;

        /* renamed from: b */
        public String f9706b;

        /* renamed from: c */
        public String f9707c;

        /* renamed from: d */
        public String f9708d;

        public C4498c() {
            this.f9705a = "";
            this.f9706b = "";
            this.f9707c = "";
            this.f9708d = "";
        }

        /* renamed from: a */
        public String m12014a() {
            return this.f9707c;
        }

        /* renamed from: b */
        public void m12015b(String str) {
            this.f9707c = str;
        }

        /* renamed from: c */
        public String m12016c() {
            return this.f9705a;
        }

        /* renamed from: d */
        public void m12017d(String str) {
            this.f9705a = str;
        }

        /* renamed from: e */
        public String m12018e() {
            return this.f9706b;
        }

        /* renamed from: f */
        public void m12019f(String str) {
            this.f9706b = str;
        }

        /* renamed from: g */
        public String m12020g() {
            return this.f9708d;
        }

        /* renamed from: h */
        public void m12021h(String str) {
            this.f9708d = str;
        }

        public /* synthetic */ C4498c(PayTask payTask, RunnableC4496a runnableC4496a) {
            this();
        }
    }

    /* renamed from: b */
    public static boolean m12003b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f9692k < 3000) {
            return true;
        }
        f9692k = jElapsedRealtime;
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    public final synchronized String m12008f(C37307a c37307a, String str, boolean z11) {
        if (m12003b()) {
            C3086a.m4975i(c37307a, C3087b.f3582l, "RepPay", "");
            return C2854b.m3131e();
        }
        if (z11) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String strSubstring = str.substring(str.indexOf("payment_inst=") + 13);
            int iIndexOf = strSubstring.indexOf(38);
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            C2853a.m3125b(strSubstring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C2853a.m3125b("");
        }
        if (str.contains(C32376a.f125340t)) {
            C32376a.f125341u = true;
        }
        if (C32376a.f125341u) {
            if (str.startsWith(C32376a.f125342v)) {
                str = str.substring(str.indexOf(C32376a.f125342v) + 53);
            } else if (str.startsWith(C32376a.f125343w)) {
                str = str.substring(str.indexOf(C32376a.f125343w) + 52);
            }
        }
        String strM3127a = "";
        try {
            C37848d.m155694i(C32376a.f125344x, "pay prepared: " + str);
            strM3127a = m12006d(str, c37307a);
            C37848d.m155694i(C32376a.f125344x, "pay raw result: " + strM3127a);
            C37850f.m155714c(c37307a, this.f9693a.getApplicationContext(), strM3127a);
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3570a0, C37853i.m155723a(strM3127a, C37853i.f139777a) + "|" + C37853i.m155723a(strM3127a, C37853i.f139778b));
        } catch (Throwable th2) {
            try {
                strM3127a = C2854b.m3127a();
                C37848d.m155690e(th2);
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3570a0, C37853i.m155723a(strM3127a, C37853i.f139777a) + "|" + C37853i.m155723a(strM3127a, C37853i.f139778b));
                if (!C32695a.m132948H().m132956C()) {
                }
            } catch (Throwable th3) {
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3570a0, C37853i.m155723a(strM3127a, C37853i.f139777a) + "|" + C37853i.m155723a(strM3127a, C37853i.f139778b));
                if (!C32695a.m132948H().m132956C()) {
                    C32695a.m132948H().m132963f(c37307a, this.f9693a.getApplicationContext(), false);
                }
                dismissLoading();
                C3086a.m4974h(this.f9693a.getApplicationContext(), c37307a, str, c37307a.f137784d);
                throw th3;
            }
        }
        if (!C32695a.m132948H().m132956C()) {
            C32695a.m132948H().m132963f(c37307a, this.f9693a.getApplicationContext(), false);
        }
        dismissLoading();
        C3086a.m4974h(this.f9693a.getApplicationContext(), c37307a, str, c37307a.f137784d);
        C37848d.m155694i(C32376a.f125344x, "pay returning: " + strM3127a);
        return strM3127a;
    }

    public synchronized String fetchTradeToken() {
        return C37850f.m155713b(new C37307a(this.f9693a, "", "fetchTradeToken"), this.f9693a.getApplicationContext());
    }

    public synchronized C37845a h5Pay(C37307a c37307a, String str, boolean z11) {
        C37845a c37845a;
        c37845a = new C37845a();
        try {
            String[] strArrSplit = m12008f(c37307a, str, z11).split(";");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                int iIndexOf = str2.indexOf("={");
                if (iIndexOf >= 0) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    map.put(strSubstring, m12004b(str2, strSubstring));
                }
            }
            if (map.containsKey(C37853i.f139777a)) {
                c37845a.m155675c(map.get(C37853i.f139777a));
            }
            c37845a.m155676d(m12005c(str, map));
            if (TextUtils.isEmpty(c37845a.m155674b())) {
                C3086a.m4975i(c37307a, C3087b.f3582l, C3087b.f3597s0, "");
            }
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3599t0, th2);
            C37848d.m155690e(th2);
        }
        return c37845a;
    }

    /* renamed from: k */
    public final boolean m12013k(boolean z11, boolean z12, String str, StringBuilder sb2, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i11];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i11++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z12;
        }
        if (!z11) {
            sb2.append(str);
            sb2.append("=\"");
            sb2.append(str2);
            sb2.append("\"");
            return true;
        }
        sb2.append("&");
        sb2.append(str);
        sb2.append("=\"");
        sb2.append(str2);
        sb2.append("\"");
        return true;
    }

    public synchronized String pay(String str, boolean z11) {
        return m12008f(new C37307a(this.f9693a, str, "pay"), str, z11);
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z11, H5PayCallback h5PayCallback) {
        String strFetchOrderInfoFromH5PayUrl;
        try {
            strFetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
            if (!TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl)) {
                C37848d.m155694i(C32376a.f125344x, "intercepted: " + strFetchOrderInfoFromH5PayUrl);
                new Thread(new RunnableC4496a(strFetchOrderInfoFromH5PayUrl, z11, h5PayCallback)).start();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return !TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z11) {
        C37307a c37307a;
        c37307a = new C37307a(this.f9693a, str, "payV2");
        return C37853i.m155726d(c37307a, m12008f(c37307a, str, z11));
    }

    /* renamed from: a */
    public static final String m12002a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        try {
            C37308b.m153502e().m153505b(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - f9690i < C32695a.m132948H().m132969m()) {
                return false;
            }
            f9690i = jElapsedRealtime;
            C32695a.m132948H().m132963f(C37307a.m153485o(), context.getApplicationContext(), false);
            return true;
        } catch (Exception e11) {
            C37848d.m155690e(e11);
            return false;
        }
    }

    /* renamed from: c */
    public final String m12005c(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean zEquals = "9000".equals(map.get(C37853i.f139777a));
        String str2 = map.get("result");
        C4498c c4498cRemove = this.f9699g.remove(str);
        m12002a(c4498cRemove != null ? c4498cRemove.m12014a() : "", c4498cRemove != null ? c4498cRemove.m12020g() : "");
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String strM12002a = m12002a(C37855k.m155761g("&callBackUrl=\"", "\"", str2), C37855k.m155761g("&call_back_url=\"", "\"", str2), C37855k.m155761g(C32376a.f125338r, "\"", str2), URLDecoder.decode(C37855k.m155761g(C32376a.f125339s, "&", str2), "utf-8"), URLDecoder.decode(C37855k.m155761g("&callBackUrl=", "&", str2), "utf-8"), C37855k.m155761g("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(strM12002a)) {
                return strM12002a;
            }
        }
        if (c4498cRemove != null) {
            String strM12016c = zEquals ? c4498cRemove.m12016c() : c4498cRemove.m12018e();
            if (!TextUtils.isEmpty(strM12016c)) {
                return strM12016c;
            }
        }
        return c4498cRemove != null ? C32695a.m132948H().m132955B() : "";
    }

    public void dismissLoading() {
        C38871a c38871a = this.f9694b;
        if (c38871a != null) {
            c38871a.m158705c();
            this.f9694b = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        PayTask payTask = this;
        synchronized (this) {
            try {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String strTrim = str.trim();
                        if (strTrim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || strTrim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                            String strTrim2 = strTrim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                            if (!TextUtils.isEmpty(strTrim2)) {
                                return "_input_charset=\"utf-8\"&ordertoken=\"" + C37855k.m155761g("<request_token>", "</request_token>", C37855k.m155768n(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new C37307a(payTask.f9693a, "", "").m153488c(SpeechInfo.SCORE, "h5tonative") + "\"";
                            }
                        }
                        if (strTrim.startsWith("https://mclient.alipay.com/service/rest.htm") || strTrim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                            String strTrim3 = strTrim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                            if (!TextUtils.isEmpty(strTrim3)) {
                                return "_input_charset=\"utf-8\"&ordertoken=\"" + C37855k.m155761g("<request_token>", "</request_token>", C37855k.m155768n(strTrim3).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new C37307a(payTask.f9693a, "", "").m153488c(SpeechInfo.SCORE, "h5tonative") + "\"";
                            }
                        }
                        if ((strTrim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || strTrim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((strTrim.contains("alipay.wap.create.direct.pay.by.user") || strTrim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(strTrim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                            C37307a c37307a = new C37307a(payTask.f9693a, "", "");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", str);
                            jSONObject.put("bizcontext", c37307a.m153488c(SpeechInfo.SCORE, "h5tonative"));
                            return "new_external_info==" + jSONObject.toString();
                        }
                        RunnableC4496a runnableC4496a = null;
                        if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                            String strM155761g = C37855k.m155761g("?", "", str);
                            if (!TextUtils.isEmpty(strM155761g)) {
                                Map<String, String> mapM155768n = C37855k.m155768n(strM155761g);
                                StringBuilder sb2 = new StringBuilder();
                                if (payTask.m12013k(false, true, C3087b.f3550I0, sb2, mapM155768n, C3087b.f3550I0, "alipay_trade_no")) {
                                    try {
                                        m12013k(true, false, "pay_phase_id", sb2, mapM155768n, "payPhaseId", "pay_phase_id", "out_relation_id");
                                        sb2.append("&biz_sub_type=\"TRADE\"");
                                        sb2.append("&biz_type=\"trade\"");
                                        String str2 = mapM155768n.get("app_name");
                                        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(mapM155768n.get("cid"))) {
                                            str2 = "ali1688";
                                        } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(mapM155768n.get("sid")) || !TextUtils.isEmpty(mapM155768n.get("s_id")))) {
                                            str2 = "tb";
                                        }
                                        sb2.append("&app_name=\"" + str2 + "\"");
                                        if (!m12013k(true, true, "extern_token", sb2, mapM155768n, "extern_token", "cid", "sid", "s_id")) {
                                            return "";
                                        }
                                        m12013k(true, false, "appenv", sb2, mapM155768n, "appenv");
                                        sb2.append("&pay_channel_id=\"alipay_sdk\"");
                                        C4498c c4498c = new C4498c(this, runnableC4496a);
                                        c4498c.m12017d(mapM155768n.get("return_url"));
                                        c4498c.m12019f(mapM155768n.get("show_url"));
                                        c4498c.m12015b(mapM155768n.get("pay_order_id"));
                                        String str3 = sb2.toString() + "&bizcontext=\"" + new C37307a(this.f9693a, "", "").m153488c(SpeechInfo.SCORE, "h5tonative") + "\"";
                                        this.f9699g.put(str3, c4498c);
                                        return str3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C37848d.m155690e(th);
                                        return "";
                                    }
                                }
                                payTask = this;
                            }
                        }
                        if (!strTrim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !strTrim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.m11984b() || !strTrim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                            if (C32695a.m132948H().m132975s() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(strTrim).find()) {
                                Uri uri = Uri.parse(strTrim);
                                String queryParameter = uri.getQueryParameter("return_url");
                                String queryParameter2 = uri.getQueryParameter("show_url");
                                String queryParameter3 = uri.getQueryParameter("pay_order_id");
                                String strM12002a = m12002a(uri.getQueryParameter("trade_nos"), uri.getQueryParameter("alipay_trade_no"));
                                String strM12002a2 = m12002a(uri.getQueryParameter("payPhaseId"), uri.getQueryParameter("pay_phase_id"), uri.getQueryParameter("out_relation_id"));
                                String strM12002a3 = m12002a(uri.getQueryParameter("app_name"), !TextUtils.isEmpty(uri.getQueryParameter("cid")) ? "ali1688" : "", !TextUtils.isEmpty(uri.getQueryParameter("sid")) ? "tb" : "", !TextUtils.isEmpty(uri.getQueryParameter("s_id")) ? "tb" : "");
                                String strM12002a4 = m12002a(uri.getQueryParameter("extern_token"), uri.getQueryParameter("cid"), uri.getQueryParameter("sid"), uri.getQueryParameter("s_id"));
                                String strM12002a5 = m12002a(uri.getQueryParameter("appenv"));
                                if (!TextUtils.isEmpty(strM12002a) && !TextUtils.isEmpty(strM12002a3) && !TextUtils.isEmpty(strM12002a4)) {
                                    String str4 = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", strM12002a, strM12002a2, strM12002a3, strM12002a4, strM12002a5, new C37307a(payTask.f9693a, "", "").m153488c(SpeechInfo.SCORE, "h5tonative"));
                                    C4498c c4498c2 = new C4498c(payTask, runnableC4496a);
                                    c4498c2.m12017d(queryParameter);
                                    c4498c2.m12019f(queryParameter2);
                                    c4498c2.m12015b(queryParameter3);
                                    c4498c2.m12021h(strM12002a);
                                    payTask.f9699g.put(str4, c4498c2);
                                    return str4;
                                }
                            }
                        }
                        String strM153488c = new C37307a(payTask.f9693a, "", "").m153488c(SpeechInfo.SCORE, "h5tonative");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", strTrim);
                        jSONObject2.put("bizcontext", strM153488c);
                        return String.format("new_external_info==%s", jSONObject2.toString());
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                return "";
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public String getVersion() {
        return "15.8.02";
    }

    /* renamed from: i */
    public final C37849e.e m12011i() {
        return new C4497b();
    }

    /* renamed from: j */
    public final void m12012j(C37307a c37307a, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("tid");
            String strOptString2 = jSONObject.optString(C37609c.f138620j);
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            C37609c.m154580a(C37308b.m153502e().m153506c()).m154583c(strOptString, strOptString2);
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3563T, th2);
        }
    }

    public void showLoading() {
        C38871a c38871a = this.f9694b;
        if (c38871a != null) {
            c38871a.m158710j();
        }
    }

    public PayTask(Activity activity) {
        this.f9693a = activity;
        C37308b.m153502e().m153505b(this.f9693a);
        this.f9694b = new C38871a(activity, C38871a.f141737j);
    }

    /* renamed from: d */
    public final String m12006d(String str, C37307a c37307a) {
        String strM153487b = c37307a.m153487b(str);
        if (strM153487b.contains("paymethod=\"expressGateway\"")) {
            return m12007e(c37307a, strM153487b);
        }
        List<C32695a.b> listM132979w = C32695a.m132948H().m132979w();
        if (!C32695a.m132948H().f126264g || listM132979w == null) {
            listM132979w = C2853a.f2835d;
        }
        if (C37855k.m155734E(c37307a, this.f9693a, listM132979w)) {
            C37849e c37849e = new C37849e(this.f9693a, c37307a, m12011i());
            C37848d.m155694i(C32376a.f125344x, "pay inner started: " + strM153487b);
            String strM155705c = c37849e.m155705c(strM153487b);
            C37848d.m155694i(C32376a.f125344x, "pay inner raw result: " + strM155705c);
            c37849e.m155709i();
            if (!TextUtils.equals(strM155705c, "failed") && !TextUtils.equals(strM155705c, C37849e.f139750k)) {
                if (TextUtils.isEmpty(strM155705c)) {
                    return C2854b.m3127a();
                }
                if (strM155705c.contains(PayResultActivity.f9677b)) {
                    C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3589o0);
                    return m12001a(c37307a, strM153487b, listM132979w, strM155705c, this.f9693a);
                }
                return strM155705c;
            }
            C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3585m0);
            return m12007e(c37307a, strM153487b);
        }
        C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3587n0);
        return m12007e(c37307a, strM153487b);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m12007e(C37307a c37307a, String str) {
        showLoading();
        EnumC4499c enumC4499cM12022b = null;
        try {
            try {
                JSONObject jSONObjectM136815c = new C35032f().mo136831b(c37307a, this.f9693a.getApplicationContext(), str).m136815c();
                String strOptString = jSONObjectM136815c.optString("end_code", null);
                List<C35243a> listM140247b = C35243a.m140247b(jSONObjectM136815c.optJSONObject(C32378c.f125360c).optJSONObject(C32378c.f125361d));
                for (int i11 = 0; i11 < listM140247b.size(); i11++) {
                    if (listM140247b.get(i11).m140251a() == EnumC4500a.Update) {
                        C35243a.m140248c(listM140247b.get(i11));
                    }
                }
                m12012j(c37307a, jSONObjectM136815c);
                dismissLoading();
                C3086a.m4968b(this.f9693a, c37307a, str, c37307a.f137784d);
                for (int i12 = 0; i12 < listM140247b.size(); i12++) {
                    C35243a c35243a = listM140247b.get(i12);
                    if (c35243a.m140251a() == EnumC4500a.WapPay) {
                        return m12009g(c37307a, c35243a);
                    }
                    if (c35243a.m140251a() == EnumC4500a.OpenWeb) {
                        return m12010h(c37307a, c35243a, strOptString);
                    }
                }
            } finally {
                dismissLoading();
                C3086a.m4968b(this.f9693a, c37307a, str, c37307a.f137784d);
            }
        } catch (IOException e11) {
            EnumC4499c enumC4499cM12022b2 = EnumC4499c.m12022b(EnumC4499c.NETWORK_ERROR.m12026b());
            C3086a.m4973g(c37307a, C3087b.f3580k, e11);
            dismissLoading();
            C3086a.m4968b(this.f9693a, c37307a, str, c37307a.f137784d);
            enumC4499cM12022b = enumC4499cM12022b2;
            if (enumC4499cM12022b == null) {
            }
            return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3543F, th2);
            dismissLoading();
            C3086a.m4968b(this.f9693a, c37307a, str, c37307a.f137784d);
            if (enumC4499cM12022b == null) {
            }
            return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
        }
        if (enumC4499cM12022b == null) {
            enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.FAILED.m12026b());
        }
        return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
    }

    /* renamed from: g */
    public final String m12009g(C37307a c37307a, C35243a c35243a) {
        String[] strArrM140253g = c35243a.m140253g();
        Intent intent = new Intent(this.f9693a, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrM140253g[0]);
        if (strArrM140253g.length == 2) {
            bundle.putString("cookie", strArrM140253g[1]);
        }
        intent.putExtras(bundle);
        C37307a.a.m153500c(c37307a, intent);
        this.f9693a.startActivity(intent);
        Object obj = f9689h;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e11) {
                C37848d.m155690e(e11);
                return C2854b.m3127a();
            }
        }
        String strM3133g = C2854b.m3133g();
        if (TextUtils.isEmpty(strM3133g)) {
            return C2854b.m3127a();
        }
        return strM3133g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        r0 = r6.m140253g();
        r11 = p038b2.C2854b.m3128b(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], p774n2.C37855k.m155746Q(r10, r0[2]));
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m12010h(C37307a c37307a, C35243a c35243a, String str) {
        boolean zM3132f;
        String strM3133g;
        String[] strArrM140253g = c35243a.m140253g();
        Intent intent = new Intent(this.f9693a, (Class<?>) H5PayActivity.class);
        try {
            JSONObject jSONObjectM155749T = C37855k.m155749T(new String(C32947a.m133983d(strArrM140253g[2])));
            intent.putExtra("url", strArrM140253g[0]);
            intent.putExtra("title", strArrM140253g[1]);
            intent.putExtra("version", "v2");
            intent.putExtra("method", jSONObjectM155749T.optString("method", "POST"));
            C2854b.m3130d(false);
            C2854b.m3129c(null);
            C37307a.a.m153500c(c37307a, intent);
            this.f9693a.startActivity(intent);
            Object obj = f9689h;
            synchronized (obj) {
                try {
                    obj.wait();
                    zM3132f = C2854b.m3132f();
                    strM3133g = C2854b.m3133g();
                    C2854b.m3130d(false);
                    C2854b.m3129c(null);
                } catch (InterruptedException e11) {
                    C37848d.m155690e(e11);
                    return C2854b.m3127a();
                }
            }
            String strM3128b = "";
            if (zM3132f) {
                try {
                    List<C35243a> listM140247b = C35243a.m140247b(C37855k.m155749T(new String(C32947a.m133983d(strM3133g))));
                    int i11 = 0;
                    while (true) {
                        if (i11 >= listM140247b.size()) {
                            break;
                        }
                        C35243a c35243a2 = listM140247b.get(i11);
                        if (c35243a2.m140251a() == EnumC4500a.SetResult) {
                            break;
                        }
                        i11++;
                    }
                } catch (Throwable th2) {
                    C37848d.m155690e(th2);
                    C3086a.m4972f(c37307a, C3087b.f3582l, C3087b.f3543F, th2, strM3133g);
                }
            }
            if (TextUtils.isEmpty(strM3128b)) {
                try {
                    return C2854b.m3128b(Integer.valueOf(str).intValue(), "", "");
                } catch (Throwable th3) {
                    C3086a.m4972f(c37307a, C3087b.f3582l, C3087b.f3543F, th3, "endCode: " + str);
                    return C2854b.m3128b(8000, "", "");
                }
            }
            return strM3128b;
        } catch (Throwable th4) {
            C37848d.m155690e(th4);
            C3086a.m4972f(c37307a, C3087b.f3582l, C3087b.f3543F, th4, Arrays.toString(strArrM140253g));
            return C2854b.m3127a();
        }
    }

    /* renamed from: a */
    public static String m12001a(C37307a c37307a, String str, List<C32695a.b> list, String str2, Activity activity) {
        C37855k.c cVarM155771q = C37855k.m155771q(c37307a, activity, list);
        if (cVarM155771q == null || cVarM155771q.m155782b(c37307a) || cVarM155771q.m155781a() || !TextUtils.equals(cVarM155771q.f139790a.packageName, PayResultActivity.f9679d)) {
            return str2;
        }
        C37848d.m155692g(C32376a.f125344x, "PayTask not_login");
        String strValueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> map = PayResultActivity.f9678c;
        map.put(strValueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra(PayResultActivity.f9681f, str);
        intent.putExtra(PayResultActivity.f9682g, activity.getPackageName());
        intent.putExtra(PayResultActivity.f9680e, strValueOf);
        C37307a.a.m153500c(c37307a, intent);
        activity.startActivity(intent);
        synchronized (map.get(strValueOf)) {
            try {
                C37848d.m155692g(C32376a.f125344x, "PayTask wait");
                map.get(strValueOf).wait();
            } catch (InterruptedException unused) {
                C37848d.m155692g(C32376a.f125344x, "PayTask interrupted");
                return C2854b.m3127a();
            }
        }
        String str3 = PayResultActivity.C4495b.f9688b;
        C37848d.m155692g(C32376a.f125344x, "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: b */
    public final String m12004b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C37850f.f139769d));
    }
}
