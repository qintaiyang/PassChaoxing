package q10;

import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q10.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39169g {

    /* renamed from: l */
    public static final String f142429l = "RKCloudRoomRequest";

    /* renamed from: a */
    public String f142430a;

    /* renamed from: b */
    public boolean f142431b;

    /* renamed from: c */
    public Integer f142432c;

    /* renamed from: d */
    public String f142433d;

    /* renamed from: e */
    public String f142434e;

    /* renamed from: f */
    public String f142435f;

    /* renamed from: g */
    public String f142436g;

    /* renamed from: h */
    public String f142437h;

    /* renamed from: i */
    public JSONObject f142438i;

    /* renamed from: j */
    public JSONObject f142439j;

    /* renamed from: k */
    public JSONObject f142440k;

    /* renamed from: a */
    public JSONObject m159542a() {
        return this.f142439j;
    }

    /* renamed from: b */
    public String m159543b() {
        return this.f142433d;
    }

    /* renamed from: c */
    public String m159544c() {
        return this.f142436g;
    }

    /* renamed from: d */
    public String m159545d() {
        return this.f142430a;
    }

    /* renamed from: e */
    public String m159546e() {
        return this.f142434e;
    }

    /* renamed from: f */
    public String m159547f() {
        return this.f142435f;
    }

    /* renamed from: g */
    public JSONObject m159548g() {
        return this.f142440k;
    }

    /* renamed from: h */
    public Integer m159549h() {
        return this.f142432c;
    }

    /* renamed from: i */
    public JSONObject m159550i() {
        return this.f142438i;
    }

    /* renamed from: j */
    public String m159551j() {
        return this.f142437h;
    }

    /* renamed from: k */
    public boolean m159552k() {
        return this.f142431b;
    }

    /* renamed from: l */
    public void m159553l(JSONObject jSONObject) {
        this.f142439j = jSONObject;
    }

    /* renamed from: m */
    public void m159554m(String str) {
        this.f142433d = str;
    }

    /* renamed from: n */
    public void m159555n(String str) {
        this.f142436g = str;
    }

    /* renamed from: o */
    public void m159556o(String str) {
        this.f142430a = str;
    }

    /* renamed from: p */
    public void m159557p(String str) {
        this.f142434e = str;
    }

    /* renamed from: q */
    public void m159558q(String str) {
        this.f142435f = str;
    }

    /* renamed from: r */
    public void m159559r(boolean z11) {
        this.f142431b = z11;
    }

    /* renamed from: s */
    public void m159560s(JSONObject jSONObject) {
        this.f142440k = jSONObject;
    }

    /* renamed from: t */
    public void m159561t(Integer num) {
        this.f142432c = num;
    }

    public String toString() {
        return "RKCloudRoomRequest{method=" + this.f142430a + ", producerPaused=" + this.f142431b + ", requestId=" + this.f142432c + ", id=" + this.f142433d + ", peerId=" + this.f142434e + ", producerId=" + this.f142435f + ", kind=" + this.f142436g + ", type=" + this.f142437h + ", rtpParameters=" + this.f142438i + ", appData=" + this.f142439j + ", requestData=" + this.f142440k + C37850f.f139769d;
    }

    /* renamed from: u */
    public void m159562u(JSONObject jSONObject) {
        this.f142438i = jSONObject;
    }

    /* renamed from: v */
    public void m159563v(String str) {
        this.f142437h = str;
    }

    public C39169g(String str, Integer num, JSONObject jSONObject) {
        this.f142430a = str;
        this.f142432c = num;
        this.f142439j = jSONObject.optJSONObject("appData");
        this.f142440k = jSONObject.optJSONObject("requestData");
        if (str.equals("newConsumer")) {
            this.f142431b = jSONObject.optBoolean("producerPaused");
            this.f142433d = jSONObject.optString("id");
            this.f142434e = jSONObject.optString("peerId");
            this.f142435f = jSONObject.optString("producerId");
            this.f142436g = jSONObject.optString("kind");
            this.f142437h = jSONObject.optString("type");
            this.f142438i = jSONObject.optJSONObject("rtpParameters");
            this.f142439j = jSONObject.optJSONObject("appData");
        }
    }
}
