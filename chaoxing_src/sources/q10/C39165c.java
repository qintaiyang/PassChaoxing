package q10;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q10.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39165c {

    /* renamed from: g */
    public static final String f142413g = "RKCloudMessageResponse";

    /* renamed from: a */
    public String f142414a;

    /* renamed from: b */
    public boolean f142415b;

    /* renamed from: c */
    public final String f142416c;

    /* renamed from: d */
    public JSONObject f142417d;

    /* renamed from: e */
    public int f142418e;

    /* renamed from: f */
    public String f142419f;

    /* renamed from: a */
    public final void m159522a(JSONObject jSONObject) {
        this.f142414a = jSONObject.optString("id");
        this.f142417d = jSONObject.optJSONObject("data");
        this.f142415b = jSONObject.optBoolean("ok");
        this.f142418e = jSONObject.optInt(Constants.KEY_ERROR_CODE);
        this.f142419f = jSONObject.optString(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
    }

    /* renamed from: b */
    public JSONObject m159523b() {
        return this.f142417d;
    }

    /* renamed from: c */
    public int m159524c() {
        return this.f142418e;
    }

    /* renamed from: d */
    public String m159525d() {
        return this.f142419f;
    }

    /* renamed from: e */
    public String m159526e() {
        return this.f142416c;
    }

    /* renamed from: f */
    public String m159527f() {
        return this.f142414a;
    }

    /* renamed from: g */
    public boolean m159528g() {
        return this.f142415b;
    }

    public String toString() {
        return "RKCloudMessageResponse{m_responseId=" + this.f142414a + ", m_bIsSuccess=" + this.f142415b + ", m_method=" + this.f142416c + ", m_data=" + this.f142417d + ", m_errorCode=" + this.f142418e + ", m_errorReason=" + this.f142419f + C37850f.f139769d;
    }

    public C39165c(String str, JSONObject jSONObject) {
        this.f142416c = str;
        m159522a(jSONObject);
    }
}
