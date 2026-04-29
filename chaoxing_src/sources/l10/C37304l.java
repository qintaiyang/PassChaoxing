package l10;

import android.text.TextUtils;
import c10.C3084w;
import com.rkcloud.rtcengine.tools.C29975a;
import java.text.DecimalFormat;
import java.util.Iterator;
import l00.InterfaceC37290b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u10.AbstractC40412b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l10.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37304l {

    /* renamed from: n */
    public static final String f137736n = "RKCloudRTCEngineRTCStatsProducer";

    /* renamed from: a */
    public String f137737a;

    /* renamed from: h */
    public final InterfaceC37290b f137744h;

    /* renamed from: i */
    public final C3084w f137745i;

    /* renamed from: b */
    public final C29975a f137738b = new C29975a(5);

    /* renamed from: c */
    public final C29975a f137739c = new C29975a(5);

    /* renamed from: d */
    public final C29975a f137740d = new C29975a(5);

    /* renamed from: e */
    public final C29975a f137741e = new C29975a(5);

    /* renamed from: f */
    public final C29975a f137742f = new C29975a(5);

    /* renamed from: g */
    public final C29975a f137743g = new C29975a(5);

    /* renamed from: j */
    public boolean f137746j = false;

    /* renamed from: k */
    public boolean f137747k = false;

    /* renamed from: l */
    public boolean f137748l = false;

    /* renamed from: m */
    public final DecimalFormat f137749m = new DecimalFormat("#.0");

    /* renamed from: h */
    public void m153448h() {
        this.f137746j = false;
    }

    /* renamed from: i */
    public void m153449i() {
        this.f137748l = false;
    }

    /* renamed from: j */
    public void m153450j() {
        this.f137747k = false;
    }

    /* renamed from: a */
    public double m153441a() {
        C3084w c3084w;
        double dM164281d;
        if (this.f137746j && (c3084w = this.f137745i) != null) {
            String strM4912b0 = c3084w.m4912b0();
            if (!TextUtils.isEmpty(strM4912b0)) {
                C37294b c37294bM153445e = m153445e(strM4912b0);
                this.f137744h.mo153259d(f137736n, "audioProducer RKCloudRTCEngineAudioStats:" + c37294bM153445e);
                if (c37294bM153445e.m153328n()) {
                    double dDoubleValue = 0.0d;
                    if (c37294bM153445e.m153327m().equals("in-progress") || c37294bM153445e.m153327m().equals("failed")) {
                        this.f137744h.mo153259d(f137736n, "audioProducer state=:" + c37294bM153445e.m153327m());
                        this.f137744h.mo153258c(f137736n, "audioProducer current num: 0");
                        dM164281d = 0.0d;
                    } else {
                        dM164281d = (AbstractC40412b.m164281d(c37294bM153445e.m153323i(), 70L) * 0.8d) + (AbstractC40412b.m164281d(c37294bM153445e.m153325k(), 500L) * 0.1d) + (AbstractC40412b.m164281d(c37294bM153445e.m153321g(), 300L) * 0.1d);
                        this.f137744h.mo153259d(f137736n, "audioProducer current num:" + this.f137749m.format(dM164281d));
                    }
                    this.f137738b.add(Double.valueOf(dM164281d));
                    this.f137741e.add(c37294bM153445e);
                    if (this.f137738b.size() == 5) {
                        Iterator<E> it = this.f137738b.iterator();
                        int i11 = 1;
                        while (it.hasNext()) {
                            dDoubleValue += ((Double) it.next()).doubleValue() * ((i11 * 1.0f) / 15);
                            i11++;
                        }
                        this.f137744h.mo153259d(f137736n, "audioProducer code:" + this.f137749m.format(dDoubleValue));
                        return dDoubleValue;
                    }
                } else {
                    this.f137744h.mo153259d(f137736n, "audioProducer isbWritable is false:");
                }
            }
        }
        return -1.0d;
    }

    /* renamed from: b */
    public double m153442b() {
        C3084w c3084w;
        if (this.f137748l && (c3084w = this.f137745i) != null) {
            String strM4948t0 = c3084w.m4948t0();
            if (!TextUtils.isEmpty(strM4948t0)) {
                return m153444d(m153447g(strM4948t0, this.f137743g, "deskProducer", "share"), this.f137740d, this.f137743g, "deskProducer");
            }
        }
        return -1.0d;
    }

    /* renamed from: c */
    public double m153443c() {
        C3084w c3084w;
        if (this.f137747k && (c3084w = this.f137745i) != null) {
            String strM4954w0 = c3084w.m4954w0();
            if (!TextUtils.isEmpty(strM4954w0)) {
                return m153444d(m153447g(strM4954w0, this.f137742f, "videoProducer", "video"), this.f137739c, this.f137742f, "videoProducer");
            }
        }
        return -1.0d;
    }

    /* renamed from: d */
    public final double m153444d(C37306n c37306n, C29975a c29975a, C29975a c29975a2, String str) {
        double dM164285h;
        if (!c37306n.m153328n()) {
            this.f137744h.mo153259d(f137736n, str + " isbWritable is false:");
            return -1.0d;
        }
        double dDoubleValue = 0.0d;
        if (c37306n.m153327m().equals("in-progress") || c37306n.m153327m().equals("failed")) {
            this.f137744h.mo153259d(f137736n, str + " state=:" + c37306n.m153327m());
            this.f137744h.mo153259d(f137736n, str + " current num: 0");
            dM164285h = 0.0d;
        } else {
            dM164285h = (AbstractC40412b.m164285h(c37306n.m153464D(), 15L) * 0.1d) + (AbstractC40412b.m164281d(c37306n.m153323i(), 25L) * 0.6d) + (AbstractC40412b.m164281d(c37306n.m153325k(), 500L) * 0.1d) + (AbstractC40412b.m164281d(c37306n.m153470J(), 60L) * 0.2d);
            this.f137744h.mo153259d(f137736n, str + " current num:" + this.f137749m.format(dM164285h));
        }
        c29975a.add(Double.valueOf(dM164285h));
        c29975a2.add(c37306n);
        if (c29975a.size() != 5) {
            return -1.0d;
        }
        Iterator<E> it = c29975a.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            dDoubleValue += ((Double) it.next()).doubleValue() * ((i11 * 1.0f) / 15);
            i11++;
        }
        this.f137744h.mo153259d(f137736n, str + " countNum: " + this.f137749m.format(dDoubleValue));
        return dDoubleValue;
    }

    /* renamed from: e */
    public final C37294b m153445e(String str) throws JSONException {
        C37294b c37294b = new C37294b();
        c37294b.m153331q(m153446f());
        c37294b.m153330p("audio");
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("type") && jSONObject.getString("type").equals("outbound-rtp")) {
                this.f137744h.mo153259d(f137736n, "audioProducer : " + jSONObject);
                c37294b.m153335u(jSONObject.getLong("bytesSent"));
                c37294b.m153339y(jSONObject.getLong("packetsSent"));
                c37294b.m153313A(jSONObject.getLong("timestamp") / 1000);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("remote-inbound-rtp")) {
                this.f137744h.mo153259d(f137736n, "audioProducer : " + jSONObject);
                c37294b.m153336v(jSONObject.getLong("jitter") * 1000);
                c37294b.m153337w(jSONObject.getLong("packetsLost"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("codec")) {
                this.f137744h.mo153259d(f137736n, "audioProducer : " + jSONObject);
                c37294b.m153293E(jSONObject.optInt("channels"));
                c37294b.m153294F(jSONObject.getInt("clockRate"));
                c37294b.m153329o(jSONObject.getString("mimeType"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("candidate-pair") && jSONObject.has("nominated") && jSONObject.getBoolean("nominated")) {
                this.f137744h.mo153259d(f137736n, "audioProducer : " + jSONObject);
                c37294b.m153340z((long) ((int) (jSONObject.getDouble("currentRoundTripTime") * 1000.0d)));
                c37294b.m153333s(jSONObject.getBoolean("writable"));
                c37294b.m153314B(jSONObject.getString("state"));
            }
        }
        C37294b c37294b2 = !this.f137741e.isEmpty() ? (C37294b) this.f137741e.getLast() : null;
        long jM153320f = c37294b2 == null ? 0L : c37294b.m153320f() - c37294b2.m153320f();
        double dM153326l = c37294b2 == null ? 0.0d : c37294b.m153326l() - c37294b2.m153326l();
        c37294b.m153334t((long) (0.0d == dM153326l ? 0.0d : (jM153320f / dM153326l) * 8.0d));
        long jM153322h = c37294b2 != null ? c37294b.m153322h() - c37294b2.m153322h() : 0L;
        double dM153324j = c37294b2 == null ? 0.0d : c37294b.m153324j() - c37294b2.m153324j();
        c37294b.m153338x((long) (0.0d != dM153324j ? (jM153322h * 100.0d) / dM153324j : 0.0d));
        return c37294b;
    }

    /* renamed from: f */
    public String m153446f() {
        return this.f137737a;
    }

    /* renamed from: g */
    public final C37306n m153447g(String str, C29975a c29975a, String str2, String str3) throws JSONException {
        long j11;
        C37306n c37306n = new C37306n();
        c37306n.m153331q(this.f137737a);
        c37306n.m153330p(str3);
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("type") && jSONObject.getString("type").equals("outbound-rtp")) {
                this.f137744h.mo153259d(f137736n, str2 + " : " + jSONObject);
                c37306n.m153335u(jSONObject.getLong("bytesSent"));
                c37306n.m153339y(jSONObject.getLong("packetsSent"));
                c37306n.m153313A(jSONObject.getLong("timestamp") / 1000);
                c37306n.m153481U((long) jSONObject.optInt("qpSum"));
                c37306n.m153476P(jSONObject.getInt("framesEncoded"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("track")) {
                this.f137744h.mo153259d(f137736n, str2 + " : " + jSONObject);
                c37306n.m153482V(jSONObject.optInt("frameWidth"));
                c37306n.m153479S(jSONObject.optInt("frameHeight"));
                c37306n.m153478R((long) jSONObject.optInt("framesSent"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("remote-inbound-rtp")) {
                this.f137744h.mo153259d(f137736n, str2 + " : " + jSONObject);
                c37306n.m153336v(jSONObject.getLong("jitter") * 1000);
                c37306n.m153337w(jSONObject.getLong("packetsLost"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("codec")) {
                this.f137744h.mo153259d(f137736n, str2 + " : " + jSONObject);
                c37306n.m153329o(jSONObject.optString("mimeType"));
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("candidate-pair") && jSONObject.has("nominated") && jSONObject.getBoolean("nominated")) {
                this.f137744h.mo153259d(f137736n, str2 + " : " + jSONObject);
                c37306n.m153340z((long) ((int) (jSONObject.getDouble("currentRoundTripTime") * 1000.0d)));
                c37306n.m153333s(jSONObject.getBoolean("writable"));
                c37306n.m153314B(jSONObject.getString("state"));
            }
        }
        if (c29975a.isEmpty()) {
            j11 = 0;
        } else {
            C37306n c37306n2 = (C37306n) c29975a.getLast();
            long jM153320f = c37306n.m153320f() - c37306n2.m153320f();
            double dM153326l = c37306n.m153326l() - c37306n2.m153326l();
            c37306n.m153334t((long) (0.0d == dM153326l ? 0.0d : (jM153320f / dM153326l) * 8.0d));
            long jM153322h = c37306n.m153322h() - c37306n2.m153322h();
            j11 = 0;
            double dM153324j = c37306n.m153324j() - c37306n2.m153324j();
            c37306n.m153338x((long) (0.0d == dM153324j ? 0.0d : (jM153322h * 100.0d) / dM153324j));
            long jM153471K = c37306n.m153471K() - c37306n2.m153471K();
            long jM153466F = c37306n.m153466F() - c37306n2.m153466F();
            c37306n.m153480T((int) (0 == jM153466F ? 0L : jM153471K / jM153466F));
            c37306n.m153474N((int) ((0.0d != dM153326l ? (c37306n.m153468H() - c37306n2.m153468H()) / dM153326l : 0.0d) * 1000.0d));
        }
        c37306n.m153473M((int) (c37306n.m153466F() == j11 ? j11 : c37306n.m153471K() / c37306n.m153466F()));
        this.f137744h.mo153259d(f137736n, str2 + " RKCloudRTCEngineVideoStats:" + c37306n);
        return c37306n;
    }

    /* renamed from: k */
    public void m153451k() {
        this.f137738b.clear();
        this.f137746j = true;
    }

    /* renamed from: l */
    public void m153452l() {
        this.f137740d.clear();
        this.f137748l = true;
    }

    /* renamed from: m */
    public void m153453m(String str) {
        this.f137737a = str;
    }

    /* renamed from: n */
    public void m153454n() {
        this.f137739c.clear();
        this.f137747k = true;
    }

    public C37304l(C3084w c3084w, InterfaceC37290b interfaceC37290b) {
        this.f137745i = c3084w;
        this.f137744h = interfaceC37290b;
    }
}
