package com.huawei.hms.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27543o {

    /* renamed from: B */
    private int f103553B;

    /* renamed from: D */
    private String f103555D;

    /* renamed from: b */
    private int f103559b;

    /* renamed from: c */
    private String f103560c;

    /* renamed from: d */
    private String f103561d;

    /* renamed from: l */
    private String f103569l;

    /* renamed from: m */
    private String f103570m;

    /* renamed from: n */
    private String f103571n;

    /* renamed from: o */
    private String f103572o;

    /* renamed from: p */
    private String f103573p;

    /* renamed from: r */
    private String f103575r;

    /* renamed from: s */
    private String f103576s;

    /* renamed from: z */
    private String f103583z;

    /* renamed from: a */
    private String f103558a = "";

    /* renamed from: e */
    private String f103562e = "";

    /* renamed from: f */
    private String f103563f = "";

    /* renamed from: g */
    private String f103564g = "";

    /* renamed from: h */
    private String f103565h = "";

    /* renamed from: i */
    private String f103566i = "";

    /* renamed from: j */
    private String f103567j = "";

    /* renamed from: k */
    private String f103568k = "";

    /* renamed from: q */
    private String f103574q = "";

    /* renamed from: t */
    private int f103577t = EnumC27539k.STYLE_DEFAULT.ordinal();

    /* renamed from: u */
    private String f103578u = "";

    /* renamed from: v */
    private String f103579v = "";

    /* renamed from: w */
    private String f103580w = "";

    /* renamed from: x */
    private int f103581x = 0;

    /* renamed from: y */
    private int f103582y = 0;

    /* renamed from: A */
    private String f103552A = "";

    /* renamed from: C */
    private String f103554C = "";

    /* renamed from: E */
    private String f103556E = "";

    /* renamed from: F */
    private String f103557F = "";

    /* renamed from: a */
    private JSONObject m110771a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject);
        jSONObject2.put("group", this.f103558a);
        jSONObject2.put("tag", this.f103552A);
        jSONObject2.put(RemoteMessageConst.Notification.AUTO_CANCEL, this.f103581x);
        jSONObject2.put("visibility", this.f103582y);
        jSONObject2.put(RemoteMessageConst.Notification.WHEN, this.f103583z);
        return jSONObject2;
    }

    /* renamed from: b */
    private JSONObject m110773b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.f103564g);
        jSONObject2.put("content", this.f103565h);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_ICON, this.f103566i);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, this.f103567j);
        jSONObject2.put("notifySummary", this.f103568k);
        jSONObject2.put(RemoteMessageConst.MessageBody.PARAM, jSONObject);
        return jSONObject2;
    }

    /* renamed from: c */
    private void m110774c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(AdvertisementOption.AD_PACKAGE)) {
            String string = jSONObject.getString(AdvertisementOption.AD_PACKAGE);
            StringBuilder sb2 = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f103561d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i11 = 0; i11 < length; i11++) {
                sb2.append("0");
            }
            sb2.append(string);
            this.f103561d = sb2.toString();
        }
    }

    /* renamed from: d */
    private boolean m110775d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(RemoteMessageConst.Notification.CLICK_ACTION)) {
            this.f103570m = jSONObject.getString(RemoteMessageConst.Notification.CLICK_ACTION);
        }
        if (jSONObject.has(RemoteMessageConst.Notification.INTENT_URI)) {
            this.f103560c = jSONObject.getString(RemoteMessageConst.Notification.INTENT_URI);
        }
        if (jSONObject.has("appPackageName")) {
            this.f103569l = jSONObject.getString("appPackageName");
            return true;
        }
        HMSLog.m112531d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    /* renamed from: e */
    private boolean m110776e(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(RemoteMessageConst.MSGID)) {
            HMSLog.m112536i("PushSelfShowLog", "msgId == null");
            return false;
        }
        Object obj = jSONObject.get(RemoteMessageConst.MSGID);
        if (obj instanceof String) {
            this.f103562e = (String) obj;
            return true;
        }
        if (!(obj instanceof Integer)) {
            return true;
        }
        this.f103562e = String.valueOf(((Integer) obj).intValue());
        return true;
    }

    /* renamed from: f */
    private boolean m110777f(JSONObject jSONObject) {
        HMSLog.m112531d("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
            if (jSONObject2.has("style")) {
                this.f103577t = jSONObject2.getInt("style");
            }
            this.f103578u = jSONObject2.optString("bigTitle");
            this.f103579v = jSONObject2.optString("bigContent");
            this.f103556E = jSONObject2.optString("icon");
            return true;
        } catch (JSONException e11) {
            HMSLog.m112536i("PushSelfShowLog", e11.toString());
            return false;
        }
    }

    /* renamed from: g */
    private void m110778g(JSONObject jSONObject) {
        this.f103558a = jSONObject.optString("group");
        HMSLog.m112531d("PushSelfShowLog", "NOTIFY_GROUP:" + this.f103558a);
        this.f103581x = jSONObject.optInt(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        HMSLog.m112531d("PushSelfShowLog", "autoCancel: " + this.f103581x);
        this.f103582y = jSONObject.optInt("visibility", 0);
        this.f103583z = jSONObject.optString(RemoteMessageConst.Notification.WHEN);
        this.f103552A = jSONObject.optString("tag");
    }

    /* renamed from: h */
    private boolean m110779h(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
            if (jSONObject2.has("autoClear")) {
                this.f103559b = jSONObject2.getInt("autoClear");
            } else {
                this.f103559b = 0;
            }
            if (!"app".equals(this.f103564g) && !"cosa".equals(this.f103564g)) {
                if ("url".equals(this.f103564g)) {
                    m110782k(jSONObject2);
                    return true;
                }
                if (!"rp".equals(this.f103564g)) {
                    return true;
                }
                m110781j(jSONObject2);
                return true;
            }
            m110775d(jSONObject2);
            return true;
        } catch (Exception e11) {
            HMSLog.m112535e("PushSelfShowLog", "ParseParam error ", e11);
            return false;
        }
    }

    /* renamed from: i */
    private boolean m110780i(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(RemoteMessageConst.MessageBody.PS_CONTENT)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
            this.f103564g = jSONObject2.getString("cmd");
            this.f103565h = jSONObject2.optString("content");
            this.f103566i = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f103567j = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f103568k = jSONObject2.optString("notifySummary");
            this.f103555D = jSONObject2.optString(RemoteMessageConst.Notification.TICKER);
            if ((!jSONObject2.has(RemoteMessageConst.MessageBody.NOTIFY_DETAIL) || m110777f(jSONObject2)) && jSONObject2.has(RemoteMessageConst.MessageBody.PARAM)) {
                return m110779h(jSONObject2);
            }
        }
        return false;
    }

    /* renamed from: j */
    private boolean m110781j(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("appPackageName")) {
            this.f103569l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.m112531d("PushSelfShowLog", "rpl or rpt is null");
            return false;
        }
        this.f103572o = jSONObject.getString("rpl");
        this.f103573p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f103574q = jSONObject.getString("rpct");
        return true;
    }

    /* renamed from: k */
    private boolean m110782k(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (!jSONObject.has("url")) {
            HMSLog.m112531d("PushSelfShowLog", "url is null");
            return false;
        }
        this.f103571n = jSONObject.getString("url");
        if (jSONObject.has("appPackageName")) {
            this.f103569l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            return true;
        }
        this.f103572o = jSONObject.getString("rpl");
        this.f103573p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f103574q = jSONObject.getString("rpct");
        return true;
    }

    /* renamed from: q */
    private JSONObject m110783q() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f103577t);
        jSONObject.put("bigTitle", this.f103578u);
        jSONObject.put("bigContent", this.f103579v);
        jSONObject.put("bigPic", this.f103580w);
        return jSONObject;
    }

    /* renamed from: u */
    private JSONObject m110784u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f103559b);
        jSONObject.put("url", this.f103571n);
        jSONObject.put("rpl", this.f103572o);
        jSONObject.put("rpt", this.f103573p);
        jSONObject.put("rpct", this.f103574q);
        jSONObject.put("appPackageName", this.f103569l);
        jSONObject.put(RemoteMessageConst.Notification.CLICK_ACTION, this.f103570m);
        jSONObject.put(RemoteMessageConst.Notification.INTENT_URI, this.f103560c);
        return jSONObject;
    }

    /* renamed from: l */
    public String m110797l() {
        return this.f103556E;
    }

    /* renamed from: m */
    public String m110798m() {
        return this.f103560c;
    }

    /* renamed from: o */
    public String m110800o() {
        HMSLog.m112531d("PushSelfShowLog", "msgId =" + this.f103562e);
        return this.f103562e;
    }

    /* renamed from: p */
    public String m110801p() {
        return this.f103552A;
    }

    /* renamed from: r */
    public int m110802r() {
        return this.f103553B;
    }

    /* renamed from: s */
    public String m110803s() {
        return this.f103568k;
    }

    /* renamed from: t */
    public String m110804t() {
        return this.f103567j;
    }

    /* renamed from: v */
    public int m110805v() {
        return this.f103577t;
    }

    /* renamed from: w */
    public String m110806w() {
        return this.f103555D;
    }

    /* renamed from: x */
    public byte[] m110807x() {
        return this.f103576s.getBytes(C27541m.f103548a);
    }

    /* renamed from: y */
    public boolean m110808y() {
        try {
            if (TextUtils.isEmpty(this.f103575r)) {
                HMSLog.m112531d("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.f103575r);
            m110778g(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
            if (!m110776e(jSONObject2)) {
                return false;
            }
            this.f103563f = jSONObject2.optString("dispPkgName");
            m110774c(jSONObject2);
            this.f103553B = jSONObject2.optInt(RemoteMessageConst.Notification.NOTIFY_ID, -1);
            this.f103554C = jSONObject2.optString("data");
            this.f103557F = jSONObject2.optString(RemoteMessageConst.ANALYTIC_INFO);
            return m110780i(jSONObject2);
        } catch (JSONException unused) {
            HMSLog.m112531d("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e11) {
            HMSLog.m112531d("PushSelfShowLog", e11.toString());
            return false;
        }
    }

    public C27543o(byte[] bArr, byte[] bArr2) {
        Charset charset = C27541m.f103548a;
        this.f103575r = new String(bArr, charset);
        this.f103576s = new String(bArr2, charset);
    }

    /* renamed from: n */
    public byte[] m110799n() {
        try {
            return m110771a(m110772a(m110773b(m110784u()), m110783q())).toString().getBytes(C27541m.f103548a);
        } catch (JSONException e11) {
            HMSLog.m112535e("PushSelfShowLog", "getMsgData failed JSONException:", e11);
            return new byte[0];
        }
    }

    /* renamed from: a */
    private JSONObject m110772a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f103563f);
        jSONObject3.put(RemoteMessageConst.MSGID, this.f103562e);
        jSONObject3.put(AdvertisementOption.AD_PACKAGE, this.f103561d);
        jSONObject3.put(RemoteMessageConst.Notification.NOTIFY_ID, this.f103553B);
        jSONObject3.put(RemoteMessageConst.MessageBody.PS_CONTENT, jSONObject);
        jSONObject3.put(RemoteMessageConst.MessageBody.NOTIFY_DETAIL, jSONObject2);
        jSONObject3.put(RemoteMessageConst.Notification.TICKER, this.f103555D);
        jSONObject3.put("data", this.f103554C);
        return jSONObject3;
    }

    /* renamed from: b */
    public String m110787b() {
        return this.f103557F;
    }

    /* renamed from: d */
    public int m110789d() {
        return this.f103581x;
    }

    /* renamed from: g */
    public String m110792g() {
        return this.f103578u;
    }

    /* renamed from: e */
    public int m110790e() {
        return this.f103559b;
    }

    /* renamed from: f */
    public String m110791f() {
        return this.f103579v;
    }

    /* renamed from: j */
    public String m110795j() {
        return this.f103563f;
    }

    /* renamed from: c */
    public String m110788c() {
        return this.f103569l;
    }

    /* renamed from: k */
    public String m110796k() {
        return this.f103558a;
    }

    /* renamed from: h */
    public String m110793h() {
        return this.f103564g;
    }

    /* renamed from: i */
    public String m110794i() {
        return this.f103565h;
    }

    /* renamed from: a */
    public String m110785a() {
        return this.f103570m;
    }

    /* renamed from: a */
    public void m110786a(int i11) {
        this.f103553B = i11;
    }
}
