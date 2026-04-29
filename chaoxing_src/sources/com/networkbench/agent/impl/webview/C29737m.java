package com.networkbench.agent.impl.webview;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p414l.C29516b;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.session.screen.NBSScreenRecordTimer;
import com.networkbench.agent.impl.util.C29681af;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.C29686a;
import com.networkbench.agent.impl.webview.p432b.C29721a;
import com.networkbench.agent.impl.webview.p432b.C29723c;
import com.networkbench.agent.impl.webview.p432b.C29724d;
import com.networkbench.agent.impl.webview.p432b.C29725e;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import io.noties.markwon.image.C34306j;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29737m {

    /* renamed from: b */
    private static final long f112567b = 120000;

    /* renamed from: c */
    private static final int f112568c = 10;

    /* renamed from: a */
    private static InterfaceC29242e f112566a = C29243f.m117462a();

    /* renamed from: d */
    private static ConcurrentLinkedQueue<C29725e> f112569d = new ConcurrentLinkedQueue<>();

    /* renamed from: a */
    private static long m120315a(long j11) {
        if (j11 >= -1) {
            return j11;
        }
        return 0L;
    }

    /* renamed from: a */
    public static void m120319a(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length > 0) {
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                    String string = jSONObject.getString("md");
                    String string2 = jSONObject.getString("hf");
                    String string3 = jSONObject.getString("ul");
                    int i12 = jSONObject.getInt("dr");
                    jSONObject.getInt("rt");
                    int i13 = jSONObject.getInt(SpeechInfo.SCORE);
                    int i14 = jSONObject.getInt("ec");
                    int i15 = jSONObject.getInt("rsz");
                    int i16 = jSONObject.getInt("rqz");
                    jSONObject.getLong("st");
                    jSONObject.getLong("ed");
                    String string4 = jSONObject.getString("xData");
                    ActionData actionData = new ActionData();
                    actionData.setUrl(C29682ag.m119617b(string2 + string3));
                    actionData.setStatusCode(i13);
                    actionData.setErrorCode(i14);
                    actionData.setTotalTime(i12);
                    actionData.setCarrier("");
                    actionData.setBytesReceived(i15);
                    actionData.setBytesSent(i16);
                    actionData.setAppData(string4);
                    actionData.setTimestamp(Long.valueOf(System.currentTimeMillis()));
                    actionData.setUrlParams(null);
                    actionData.setRequestMethod(C29734j.m120308f(string));
                    actionData.setHttpLibType(HttpLibType.WebviewAJAX);
                    actionData.setTime_to_connect(0);
                    actionData.setTime_first_package(0);
                    actionData.setTime_ssl_handshake(0);
                    actionData.setTime_to_dns(0);
                    actionData.setIP("");
                    if (C29681af.m119574a(actionData.getUrl())) {
                        return;
                    }
                    actionData.correctDataInfo();
                    if (i12 >= 300000) {
                        return;
                    }
                    Harvest.addHttpTransaction(actionData);
                }
            }
        } catch (Throwable th2) {
            f112566a.mo117460d("parseAjax error " + th2);
        }
    }

    /* renamed from: c */
    public static void m120327c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optLong("navigationStart");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entries");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                String strOptString = jSONObject2.optString("name");
                long jOptLong = jSONObject2.optLong("duration");
                jSONObject2.optLong("fetchStart");
                long jOptLong2 = jSONObject2.optLong("domainLookupStart");
                long jOptLong3 = jSONObject2.optLong("domainLookupEnd");
                long jOptLong4 = jSONObject2.optLong("connectStart");
                long jOptLong5 = jSONObject2.optLong("connectEnd");
                long jOptLong6 = jSONObject2.optLong("secureConnectionStart");
                long jOptLong7 = jSONObject2.optLong("requestStart");
                long jOptLong8 = jSONObject2.optLong("responseStart");
                long jOptLong9 = jSONObject2.optLong("responseEnd");
                long jOptLong10 = jSONObject2.optLong("transferSize");
                long jOptLong11 = jSONObject2.optLong("encodedBodySize");
                long jOptLong12 = jSONObject2.optLong("decodedBodySize");
                String strOptString2 = jSONObject2.optString("initiatorType");
                String strOptString3 = jSONObject2.optString("renderBlockingStatus");
                long jOptLong13 = jSONObject2.optLong("responseStatus");
                JsonArray jsonArray = (JsonArray) new Gson().fromJson(jSONObject2.optString("serverTiming", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI), JsonArray.class);
                String strOptString4 = jSONObject2.optString("entryType");
                if (jOptLong <= 0) {
                    jOptLong = jOptLong9;
                }
                String strM119617b = C29682ag.m119617b(strOptString);
                if (!C29681af.m119574a(strM119617b)) {
                    int iM119578a = C29682ag.m119578a(strM119617b, true);
                    if (jOptLong >= f112567b) {
                        return;
                    }
                    if (jOptLong10 != 0 || jOptLong >= 5) {
                        m120321a(strM119617b, iM119578a, jOptLong, jOptLong4, jOptLong5, jOptLong8, jOptLong7, jOptLong6, jOptLong2, jOptLong3, m120332h(strOptString4) ? HttpLibType.WebViewResource : HttpLibType.Webview, jOptLong10, m120317a(strOptString2, strOptString3, jOptLong11, jOptLong12, jOptLong13, jsonArray));
                    }
                }
            }
        } catch (Throwable th2) {
            f112566a.mo117460d("parseResourceNew error " + th2);
        }
    }

    /* renamed from: d */
    public static void m120328d(String str) {
        ConcurrentLinkedQueue<C29725e> concurrentLinkedQueue;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("cpm");
            if (string == null || (concurrentLinkedQueue = f112569d) == null) {
                return;
            }
            concurrentLinkedQueue.clear();
            String string2 = jSONObject.getString("rm");
            if (string2 != null) {
                C29245h.m117476d("resource_metric :" + string2);
                m120320a(string2, m120329e(string));
            }
            String string3 = jSONObject.getString(C34306j.f129811b);
            C29245h.m117476d("errors_metrics:" + string3);
            ConcurrentLinkedQueue<C29723c> concurrentLinkedQueueM120326b = m120326b(string3);
            C29245h.m117476d("current_pg_metric :" + string);
            m120323a(string, concurrentLinkedQueueM120326b);
        } catch (Throwable th2) {
            C29245h.m117476d("parsePageInfo error: " + th2.getMessage());
        }
    }

    /* renamed from: e */
    public static int m120329e(String str) {
        try {
            return new JSONObject(str).optInt(C30761bd.f117887z);
        } catch (Throwable th2) {
            f112566a.mo117460d("getSlowIndicator error " + th2);
            return 0;
        }
    }

    /* renamed from: g */
    public static void m120331g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("type") == 1) {
                m120324a(jSONObject);
                return;
            }
            if (str != null && C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                C29516b.m118669a().m118672a(str, System.nanoTime());
                C29686a.m119724a().m119728a(new RunnableC29728d());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    private static boolean m120332h(String str) {
        return str == null || !str.equalsIgnoreCase(NotificationCompat.CATEGORY_NAVIGATION);
    }

    /* renamed from: b */
    public static ConcurrentLinkedQueue<C29723c> m120326b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentLinkedQueue<C29723c> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                if (jSONArray2 != null) {
                    String strM119617b = C29682ag.m119617b(jSONArray2.getString(8));
                    String string = jSONArray2.getString(0);
                    int i12 = jSONArray2.getInt(1);
                    int i13 = jSONArray2.getInt(2);
                    String string2 = jSONArray2.getString(3);
                    String strM120330f = m120330f(jSONArray2.getString(5));
                    int i14 = jSONArray2.getInt(4);
                    int i15 = jSONArray2.getInt(7);
                    int i16 = jSONArray2.getInt(9);
                    if (i12 > 0 && i13 > 0) {
                        concurrentLinkedQueue.add(new C29723c.a().m120159a(strM119617b).m120162b(string).m120161b(i12).m120163c(i13).m120164c(string2).m120166d(strM120330f).m120165d(i14).m120167e(i15).m120158a(i16).m120160a());
                    }
                }
            }
            return concurrentLinkedQueue;
        } catch (Exception e11) {
            f112566a.mo117455a("parseJsError failed:", e11);
            return concurrentLinkedQueue;
        }
    }

    /* renamed from: f */
    public static String m120330f(String str) {
        if (C29682ag.m119682r(str)) {
            return "";
        }
        if (m120325a(str.split("\n"))) {
            return m120318a(str.split("\n"), 10);
        }
        return str;
    }

    /* renamed from: a */
    public static void m120322a(String str, String str2, String str3, String str4, int i11, int i12, String str5, String str6, int i13, int i14, String str7, long j11, int i15) {
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        try {
            C29723c.a aVar = new C29723c.a();
            aVar.m120159a(str3).m120162b(str4).m120161b(i11).m120163c(i12).m120164c(str5).m120166d(m120330f(str6)).m120165d(i13).m120167e(i14).m120158a(i15);
            C29721a c29721a = new C29721a(aVar);
            c29721a.m120143c(str7);
            c29721a.m120142b(C29682ag.m119617b(str2));
            c29721a.m120141a(str);
            c29721a.m120140a((int) TimeUnit.SECONDS.convert(j11, TimeUnit.MILLISECONDS));
            Harvest.addJsError(c29721a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m120320a(String str, int i11) {
        JSONArray jSONArray;
        String str2 = "";
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str3 = (String) itKeys.next();
                if (str3.equals(Constants.SEND_TYPE_RES) && (jSONArray = (JSONArray) jSONObject.get(str3)) != null && jSONArray.length() > 0) {
                    int length = jSONArray.length();
                    int i12 = 0;
                    while (i12 < length) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i12);
                        long jOptLong = jSONObject2.optLong(C26024o.f99856g);
                        String strOptString = jSONObject2.optString("rt");
                        if (strOptString.equalsIgnoreCase("IFRAME")) {
                            strOptString = "html";
                        }
                        String strOptString2 = jSONObject2.optString(C16774n.f59671j);
                        long jOptLong2 = jSONObject2.optLong("dr");
                        long jOptLong3 = jSONObject2.optLong(C39598f.f143720f);
                        JSONObject jSONObject3 = jSONObject;
                        JSONArray jSONArray2 = jSONArray;
                        long jOptLong4 = jSONObject2.optLong("ds");
                        int i13 = length;
                        int i14 = i12;
                        long jOptLong5 = jSONObject2.optLong(SocializeProtocolConstants.PROTOCOL_KEY_DE);
                        long j11 = jOptLong2;
                        long jOptLong6 = jSONObject2.optLong("cs");
                        Iterator it = itKeys;
                        String str4 = str2;
                        long jOptLong7 = jSONObject2.optLong("ce");
                        long jOptLong8 = jSONObject2.optLong("sl");
                        long jOptLong9 = jSONObject2.optLong("qs");
                        long jOptLong10 = jSONObject2.optLong("rs");
                        long jOptLong11 = jSONObject2.optLong("re");
                        long jOptLong12 = jSONObject2.optLong("ts");
                        long jOptLong13 = jSONObject2.optLong("es");
                        long jOptLong14 = jSONObject2.optLong("des");
                        if (j11 <= 0) {
                            j11 = jOptLong11;
                        }
                        String strM119617b = C29682ag.m119617b(strOptString2);
                        if (!C29681af.m119574a(strM119617b)) {
                            C29682ag.m119578a(strM119617b, true);
                            if (j11 >= f112567b) {
                                return;
                            }
                            long j12 = strM119617b.startsWith("file") ? 0L : jOptLong13;
                            if ((!C29705p.m119822v().m119844V() && i11 > 0) || JsPageUtil.isppdate) {
                                f112569d.add(new C29725e.a().m120249a((int) jOptLong).m120250a(strOptString).m120253b(strM119617b).m120252b((int) jOptLong3).m120254c((int) jOptLong4).m120256d((int) jOptLong5).m120258e((int) jOptLong6).m120259f((int) jOptLong7).m120260g((int) jOptLong8).m120261h((int) jOptLong9).m120262i((int) jOptLong10).m120263j((int) jOptLong11).m120264k((int) jOptLong12).m120265l((int) j12).m120266m((int) jOptLong14).m120255c(str4).m120257d(str4).m120251a());
                            }
                        }
                        i12 = i14 + 1;
                        jSONArray = jSONArray2;
                        str2 = str4;
                        jSONObject = jSONObject3;
                        length = i13;
                        itKeys = it;
                    }
                }
                str2 = str2;
                jSONObject = jSONObject;
                itKeys = itKeys;
            }
        } catch (Throwable th2) {
            f112566a.mo117460d("parse resource error " + th2);
        }
    }

    /* renamed from: a */
    private static JsonObject m120317a(String str, String str2, long j11, long j12, long j13, JsonArray jsonArray) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("initiatorType", new JsonPrimitive(str));
        jsonObject.add("renderBlockingStatus", new JsonPrimitive(str2));
        jsonObject.add("encodedBodySize", new JsonPrimitive((Number) Long.valueOf(j11)));
        jsonObject.add("decodedBodySize", new JsonPrimitive((Number) Long.valueOf(j12)));
        jsonObject.add("responseStatus", new JsonPrimitive((Number) Long.valueOf(j13)));
        jsonObject.add("serverTiming", jsonArray);
        return jsonObject;
    }

    /* renamed from: a */
    private static void m120321a(String str, int i11, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, HttpLibType httpLibType, long j19, JsonObject jsonObject) {
        int i12 = i11;
        String strM119912d = C29705p.m119822v().m119912d(System.currentTimeMillis());
        ActionData actionData = new ActionData();
        actionData.setSuuid(strM119912d);
        actionData.setDataTag(C29705p.m119822v().m119922f());
        actionData.setUrl(str);
        actionData.setStatusCode(i12);
        if (i12 == 200) {
            i12 = 0;
        }
        actionData.setErrorCode(i12);
        int i13 = (int) j11;
        actionData.setTotalTime(i13);
        actionData.setCarrier("");
        actionData.setBytesReceived(j19);
        actionData.setBytesSent(0L);
        actionData.setAppData(null);
        actionData.setTimestamp(Long.valueOf(System.currentTimeMillis()));
        actionData.setUrlParams(null);
        actionData.setRequestMethod(RequestMethodType.GET);
        actionData.setHttpLibType(httpLibType);
        long j21 = j13 - j12;
        if (j21 == 0) {
            j21 = -1;
        }
        actionData.setTime_to_connect((int) j21);
        actionData.setTime_first_package((int) (j14 - j15));
        actionData.setTime_ssl_handshake(C29682ag.m119577a(str, j13, j16));
        long j22 = j18 - j17;
        actionData.setTime_to_dns((int) (j22 != 0 ? j22 : -1L));
        actionData.setIP("");
        actionData.setAppPhase(C29297f.f110663a.m117913a());
        actionData.setWebviewData(jsonObject);
        actionData.correctDataInfo();
        if (i13 >= C29705p.f112220b) {
            return;
        }
        if (actionData.getHttpLibType() == HttpLibType.Webview && (((actionData.getStatusCode() >= 400 && actionData.getStatusCode() < 900) || actionData.getStatusCode() == -1) && (actionData.getStatusCode() >= 400 || actionData.getStatusCode() == -1))) {
            C29285f c29285f = new C29285f(C29682ag.m119592a(actionData.getUrl()), "", C29682ag.m119680p(actionData.getUrl()), "", actionData.getStatusCode(), "", "", null, "", actionData.getRequestMethod(), actionData.getCdnVendorName(), actionData.getHttpLibType(), actionData.getAppPhase(), C29258h.m117592a(), actionData.requestHeaderParam, actionData.responseHeaderParam, C29705p.m119822v().m119922f());
            c29285f.m117803a(C29705p.m119822v().m119922f());
            c29285f.m117807c(strM119912d);
            Harvest.addHttpError(actionData, c29285f);
            return;
        }
        Harvest.addHttpTransaction(actionData);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0241 A[Catch: all -> 0x0271, TryCatch #0 {all -> 0x0271, blocks: (B:3:0x0003, B:7:0x0147, B:27:0x01af, B:32:0x01bd, B:34:0x01cb, B:36:0x01cf, B:37:0x023b, B:39:0x0241, B:41:0x0249, B:43:0x0253, B:44:0x0257, B:46:0x025d, B:48:0x0265, B:49:0x026d, B:26:0x0190), top: B:54:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0253 A[Catch: all -> 0x0271, TryCatch #0 {all -> 0x0271, blocks: (B:3:0x0003, B:7:0x0147, B:27:0x01af, B:32:0x01bd, B:34:0x01cb, B:36:0x01cf, B:37:0x023b, B:39:0x0241, B:41:0x0249, B:43:0x0253, B:44:0x0257, B:46:0x025d, B:48:0x0265, B:49:0x026d, B:26:0x0190), top: B:54:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m120323a(String str, ConcurrentLinkedQueue<C29723c> concurrentLinkedQueue) {
        String str2;
        long j11;
        String str3;
        int iM119578a;
        Iterator<C29725e> it;
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong(NotificationStyle.NOTIFICATION_STYLE);
            String strM119617b = C29682ag.m119617b(jSONObject.optString("ul"));
            String strOptString = jSONObject.optString("pvid");
            int iM120315a = (int) m120315a(jSONObject.optLong("es"));
            long jM120315a = m120315a(jSONObject.optLong("ee"));
            long jM120315a2 = m120315a(jSONObject.optLong(C39598f.f143720f));
            long jM120315a3 = m120315a(jSONObject.optLong("ds"));
            long jM120315a4 = m120315a(jSONObject.optLong(SocializeProtocolConstants.PROTOCOL_KEY_DE));
            String str4 = "";
            long jM120315a5 = m120315a(jSONObject.optLong("cs"));
            long jM120315a6 = m120315a(jSONObject.optLong("ce"));
            long jM120315a7 = m120315a(jSONObject.optLong("sl"));
            long jM120315a8 = m120315a(jSONObject.optLong("qs"));
            long jM120315a9 = m120315a(jSONObject.optLong("rs"));
            long jM120315a10 = m120315a(jSONObject.optLong("re"));
            long jM120315a11 = m120315a(jSONObject.optLong("doml"));
            long jM120315a12 = m120315a(jSONObject.optLong("oi"));
            long jM120315a13 = m120315a(jSONObject.optLong("os"));
            long jM120315a14 = m120315a(jSONObject.optLong("oe"));
            long jM120315a15 = m120315a(jSONObject.optLong("oc"));
            long jM120315a16 = m120315a(jSONObject.optLong(SpeechInfo.IS_LAST_SENTENCE));
            long jM120315a17 = m120315a(jSONObject.optLong("le"));
            long jM120315a18 = m120315a(jSONObject.optLong("fp"));
            long jM120315a19 = m120315a(jSONObject.optLong("fs"));
            int iOptInt = jSONObject.optInt("je");
            int iOptInt2 = jSONObject.optInt(C30761bd.f117887z);
            m120315a(jSONObject.optLong("dr"));
            long j12 = jM120315a18 > jM120315a15 ? jM120315a15 : jM120315a18;
            if (C29681af.m119574a(strM119617b)) {
                return;
            }
            long j13 = j12;
            try {
                Map<String, String> mapM119632c = C29682ag.m119632c(jSONObject.optString("header"));
                if (mapM119632c != null) {
                    str2 = C29705p.m119822v().m119887al() ? mapM119632c.get(C29705p.f112232u) : str4;
                    try {
                        str3 = mapM119632c.get(HarvestConfiguration.getDefaultHarvestConfiguration().getCdnHeaderName());
                        str4 = str2;
                    } catch (Throwable th2) {
                        th = th2;
                        InterfaceC29242e interfaceC29242e = f112566a;
                        String str5 = str2;
                        StringBuilder sb2 = new StringBuilder();
                        j11 = jM120315a6;
                        sb2.append("parsePageData header warning ");
                        sb2.append(th);
                        interfaceC29242e.mo117461e(sb2.toString());
                        str3 = str4;
                        str4 = str5;
                        iM119578a = C29682ag.m119578a(strM119617b, false);
                        if (iM119578a > 900) {
                            return;
                        }
                        int iM119572a = C29681af.m119572a(strM119617b, iM119578a);
                        if (C29705p.m119822v().m119844V()) {
                        }
                        C29724d c29724dM120316a = m120316a(jOptLong, strM119617b, strOptString, iM120315a, (int) jM120315a, (int) jM120315a2, (int) jM120315a3, (int) jM120315a4, (int) jM120315a5, (int) j11, (int) jM120315a7, (int) jM120315a8, (int) jM120315a9, (int) jM120315a10, (int) jM120315a11, (int) jM120315a12, (int) jM120315a13, (int) jM120315a14, (int) jM120315a15, (int) jM120315a16, (int) jM120315a17, (int) j13, (int) jM120315a19, iOptInt, iOptInt2, str4, str3, iM119572a);
                        it = f112569d.iterator();
                        while (it.hasNext()) {
                        }
                        if (concurrentLinkedQueue != null) {
                        }
                        Harvest.addPagePerfData(c29724dM120316a);
                    }
                } else {
                    str3 = str4;
                }
                j11 = jM120315a6;
            } catch (Throwable th3) {
                th = th3;
                str2 = str4;
            }
            iM119578a = C29682ag.m119578a(strM119617b, false);
            if (iM119578a > 900 && iM119578a != -1) {
                int iM119572a2 = C29681af.m119572a(strM119617b, iM119578a);
                if (C29705p.m119822v().m119844V() || JsPageUtil.isppdate) {
                    C29724d c29724dM120316a2 = m120316a(jOptLong, strM119617b, strOptString, iM120315a, (int) jM120315a, (int) jM120315a2, (int) jM120315a3, (int) jM120315a4, (int) jM120315a5, (int) j11, (int) jM120315a7, (int) jM120315a8, (int) jM120315a9, (int) jM120315a10, (int) jM120315a11, (int) jM120315a12, (int) jM120315a13, (int) jM120315a14, (int) jM120315a15, (int) jM120315a16, (int) jM120315a17, (int) j13, (int) jM120315a19, iOptInt, iOptInt2, str4, str3, iM119572a2);
                    it = f112569d.iterator();
                    while (it.hasNext()) {
                        C29725e next = it.next();
                        if (next != null) {
                            c29724dM120316a2.m120169b().m120145a(next);
                        }
                    }
                    if (concurrentLinkedQueue != null) {
                        Iterator<C29723c> it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            C29723c next2 = it2.next();
                            if (next2 != null) {
                                c29724dM120316a2.m120170c().m120145a(next2);
                            }
                        }
                    }
                    Harvest.addPagePerfData(c29724dM120316a2);
                }
            }
        } catch (Throwable th4) {
            f112566a.mo117460d("parsePageData error " + th4);
        }
    }

    /* renamed from: a */
    public static C29724d m120316a(long j11, String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i31, int i32, int i33, int i34, String str3, String str4, int i35) {
        int i36 = i35;
        C29724d.a aVarM120228w = new C29724d.a().m120201a((int) TimeUnit.SECONDS.convert(j11, TimeUnit.MILLISECONDS)).m120202a(str).m120205b(str2).m120204b(i11).m120206c(i12).m120208d(i13).m120210e(i14).m120211f(i15).m120212g(i16).m120213h(i17).m120214i(i18).m120215j(i19).m120216k(i21).m120217l(i22).m120218m(i23).m120219n(i24).m120220o(i25).m120221p(i26).m120222q(i27).m120223r(i28).m120224s(i29).m120225t(i31).m120226u(i32).m120227v(i33).m120228w(i36);
        if (i36 == 200) {
            i36 = 0;
        }
        return aVarM120228w.m120229x(i36).m120230y(0).m120207c(str3).m120209d(str4).m120231z(i34).m120203a();
    }

    /* renamed from: a */
    private static boolean m120325a(String[] strArr) {
        return strArr != null && strArr.length > 10;
    }

    /* renamed from: a */
    private static String m120318a(String[] strArr, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(strArr[i12]);
            sb2.append('\n');
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m120324a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("params");
        String string = jSONObject2.getString("event_name");
        if (string.equals("userAction")) {
            NBSScreenRecordTimer.storeBitmapDelay(100L);
            return;
        }
        if (string.equals("userEvent")) {
            NBSScreenRecordTimer.storeBitmapDelay(100L);
            return;
        }
        try {
            if (string.equals("newSession")) {
                NBSBitmapBeansControl.getInstance().startNextSession(jSONObject2.getJSONObject("data").getString("id"));
            } else if (string.equals("setUser")) {
                NBSAppAgent.setUserIdentifier(jSONObject2.getJSONObject("data").getString("id"));
            }
        } catch (Throwable unused) {
        }
    }
}
