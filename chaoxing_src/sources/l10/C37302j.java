package l10;

import com.rkcloud.rtcengine.tools.C29975a;
import java.text.DecimalFormat;
import java.util.Iterator;
import l00.InterfaceC37290b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u10.AbstractC40412b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l10.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37302j {

    /* renamed from: m */
    public static final String f137708m = "RKCloudRTCEngineRTCStatsConsumer";

    /* renamed from: a */
    public final InterfaceC37290b f137709a;

    /* renamed from: b */
    public String f137710b;

    /* renamed from: c */
    public final C29975a f137711c = new C29975a(5);

    /* renamed from: d */
    public final C29975a f137712d = new C29975a(5);

    /* renamed from: e */
    public final C29975a f137713e = new C29975a(5);

    /* renamed from: i */
    public boolean f137717i = false;

    /* renamed from: j */
    public boolean f137718j = false;

    /* renamed from: k */
    public boolean f137719k = false;

    /* renamed from: l */
    public final DecimalFormat f137720l = new DecimalFormat("#.0");

    /* renamed from: f */
    public final C29975a f137714f = new C29975a(5);

    /* renamed from: g */
    public final C29975a f137715g = new C29975a(5);

    /* renamed from: h */
    public final C29975a f137716h = new C29975a(5);

    /* renamed from: a */
    public double m153398a(String str) throws JSONException {
        double dM164281d;
        if (!this.f137717i) {
            return -1.0d;
        }
        C37294b c37294b = new C37294b();
        c37294b.m153331q(this.f137710b);
        c37294b.m153330p("audio");
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("type") && jSONObject.getString("type").equals("inbound-rtp")) {
                c37294b.m153335u(jSONObject.getLong("bytesReceived"));
                c37294b.m153339y(jSONObject.getLong("packetsReceived"));
                c37294b.m153313A(jSONObject.getLong("timestamp") / 1000);
                c37294b.m153336v(jSONObject.getLong("jitter"));
                c37294b.m153337w(jSONObject.getLong("packetsLost"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer:" + jSONObject);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("codec")) {
                c37294b.m153293E(jSONObject.optInt("channels"));
                c37294b.m153294F(jSONObject.getInt("clockRate"));
                c37294b.m153329o(jSONObject.getString("mimeType"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer:" + jSONObject);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("candidate-pair") && jSONObject.has("nominated") && jSONObject.getBoolean("nominated")) {
                c37294b.m153340z((int) (jSONObject.getDouble("currentRoundTripTime") * 1000.0d));
                c37294b.m153333s(jSONObject.getBoolean("writable"));
                c37294b.m153314B(jSONObject.getString("state"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer:" + jSONObject);
            }
        }
        double dDoubleValue = 0.0d;
        if (!this.f137714f.isEmpty()) {
            C37294b c37294b2 = (C37294b) this.f137714f.getLast();
            long jM153320f = c37294b.m153320f() - c37294b2.m153320f();
            double dM153326l = c37294b.m153326l() - c37294b2.m153326l();
            c37294b.m153334t((long) (0.0d == dM153326l ? 0.0d : (jM153320f / dM153326l) * 8.0d));
            long jM153322h = c37294b.m153322h() - c37294b2.m153322h();
            double dM153324j = c37294b.m153324j() - c37294b2.m153324j();
            c37294b.m153338x((long) (0.0d == dM153324j ? 0.0d : (jM153322h * 100.0d) / dM153324j));
        }
        this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer RKCloudRTCEngineAudioStats:" + c37294b);
        if (!c37294b.m153328n()) {
            this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer isbWritable is false");
            return -1.0d;
        }
        if (c37294b.m153327m().equals("in-progress") || c37294b.m153327m().equals("failed")) {
            this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer state=:" + c37294b.m153327m());
            this.f137709a.mo153258c(f137708m, this.f137710b + " audioConsumer current num: 0");
            dM164281d = 0.0d;
        } else {
            dM164281d = (AbstractC40412b.m164281d(c37294b.m153323i(), 70L) * 0.8d) + (AbstractC40412b.m164281d(c37294b.m153325k(), 500L) * 0.1d) + (AbstractC40412b.m164281d(c37294b.m153321g(), 300L) * 0.1d);
            this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer current num:" + this.f137720l.format(dM164281d));
        }
        this.f137711c.add(Double.valueOf(dM164281d));
        this.f137714f.add(c37294b);
        if (this.f137711c.size() != 5) {
            return -1.0d;
        }
        Iterator<E> it = this.f137711c.iterator();
        int i12 = 1;
        while (it.hasNext()) {
            dDoubleValue += ((Double) it.next()).doubleValue() * ((i12 * 1.0f) / 15);
            i12++;
        }
        this.f137709a.mo153259d(f137708m, this.f137710b + " audioConsumer countNum:" + this.f137720l.format(dDoubleValue));
        return dDoubleValue;
    }

    /* renamed from: b */
    public double m153399b(String str) {
        if (this.f137719k) {
            return m153401d(m153403f(str, this.f137716h, "deskConsumer", "share"), this.f137713e, this.f137716h, "deskConsumer");
        }
        return -1.0d;
    }

    /* renamed from: c */
    public double m153400c(String str) {
        if (this.f137718j) {
            return m153401d(m153403f(str, this.f137715g, "videoConsumer", "video"), this.f137712d, this.f137715g, "videoConsumer");
        }
        return -1.0d;
    }

    /* renamed from: d */
    public final double m153401d(C37306n c37306n, C29975a c29975a, C29975a c29975a2, String str) {
        double d11;
        double dM164285h;
        if (!c37306n.m153328n()) {
            this.f137709a.mo153259d(f137708m, this.f137710b + " " + str + " isbWritable is false");
            return -1.0d;
        }
        double dDoubleValue = 0.0d;
        if (c37306n.m153327m().equals("in-progress") || c37306n.m153327m().equals("failed")) {
            d11 = -1.0d;
            this.f137709a.mo153259d(f137708m, this.f137710b + " " + str + " state=:" + c37306n.m153327m());
            this.f137709a.mo153258c(f137708m, this.f137710b + " " + str + " current num: 0 ");
            dM164285h = 0.0d;
        } else {
            d11 = -1.0d;
            dM164285h = (AbstractC40412b.m164285h(c37306n.m153464D(), 15L) * 0.1d) + (AbstractC40412b.m164281d(c37306n.m153323i(), 25L) * 0.6d) + (AbstractC40412b.m164281d(c37306n.m153325k(), 500L) * 0.1d) + (AbstractC40412b.m164281d(c37306n.m153470J(), 60L) * 0.2d);
            this.f137709a.mo153259d(f137708m, this.f137710b + " " + str + " current num:" + this.f137720l.format(dM164285h));
        }
        c29975a.add(Double.valueOf(dM164285h));
        c29975a2.add(c37306n);
        if (c29975a.size() != 5) {
            return d11;
        }
        Iterator<E> it = c29975a.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            dDoubleValue += ((Double) it.next()).doubleValue() * ((i11 * 1.0f) / 15);
            i11++;
        }
        this.f137709a.mo153259d(f137708m, this.f137710b + " " + str + " countNum:" + this.f137720l.format(dDoubleValue));
        return dDoubleValue;
    }

    /* renamed from: e */
    public String m153402e() {
        return this.f137710b;
    }

    /* renamed from: f */
    public final C37306n m153403f(String str, C29975a c29975a, String str2, String str3) throws JSONException {
        long j11;
        C37306n c37306n = new C37306n();
        c37306n.m153331q(this.f137710b);
        c37306n.m153330p(str3);
        JSONArray jSONArray = new JSONArray(str);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("type") && jSONObject.getString("type").equals("inbound-rtp")) {
                c37306n.m153335u(jSONObject.getLong("bytesReceived"));
                c37306n.m153339y(jSONObject.getLong("packetsReceived"));
                c37306n.m153313A(jSONObject.getLong("timestamp") / 1000);
                c37306n.m153337w(jSONObject.getInt("packetsLost"));
                c37306n.m153481U(jSONObject.optLong("qpSum"));
                c37306n.m153475O(jSONObject.getInt("framesDecoded"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " " + str2 + " : " + jSONObject);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("track")) {
                c37306n.m153482V(jSONObject.optInt("frameWidth"));
                c37306n.m153479S(jSONObject.optInt("frameHeight"));
                c37306n.m153477Q(jSONObject.optInt("framesReceived"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " " + str2 + " : " + jSONObject);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("codec")) {
                c37306n.m153329o(jSONObject.optString("mimeType"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " " + str2 + " : " + jSONObject);
            }
            if (jSONObject.has("type") && jSONObject.getString("type").equals("candidate-pair") && jSONObject.has("nominated") && jSONObject.getBoolean("nominated")) {
                c37306n.m153340z((int) (jSONObject.getDouble("currentRoundTripTime") * 1000.0d));
                c37306n.m153333s(jSONObject.getBoolean("writable"));
                c37306n.m153314B(jSONObject.getString("state"));
                this.f137709a.mo153259d(f137708m, this.f137710b + " " + str2 + " : " + jSONObject);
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
            long jM153465E = c37306n.m153465E() - c37306n2.m153465E();
            c37306n.m153480T((int) (0 == jM153465E ? 0L : jM153471K / jM153465E));
            c37306n.m153474N((int) ((0.0d != dM153326l ? (c37306n.m153465E() - c37306n2.m153465E()) / dM153326l : 0.0d) * 1000.0d));
        }
        c37306n.m153473M((int) (c37306n.m153465E() == j11 ? j11 : c37306n.m153471K() / c37306n.m153465E()));
        this.f137709a.mo153259d(f137708m, this.f137710b + " " + str2 + " RKCloudRTCEngineVideoStats:" + c37306n);
        return c37306n;
    }

    /* renamed from: g */
    public void m153404g() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " removeAudioConsumer");
        this.f137717i = false;
        this.f137711c.clear();
    }

    /* renamed from: h */
    public void m153405h() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " removeDeskConsumer");
        this.f137719k = false;
        this.f137713e.clear();
    }

    /* renamed from: i */
    public void m153406i() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " removeVideoConsumer");
        this.f137718j = false;
        this.f137712d.clear();
    }

    /* renamed from: j */
    public void m153407j() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " setAudioConsumer");
        this.f137717i = true;
    }

    /* renamed from: k */
    public void m153408k() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " setAudioConsumer");
        this.f137719k = true;
    }

    /* renamed from: l */
    public void m153409l(String str) {
        this.f137710b = str;
    }

    /* renamed from: m */
    public void m153410m() {
        this.f137709a.mo153259d(f137708m, this.f137710b + " setVideoConsumer");
        this.f137718j = true;
    }

    public C37302j(InterfaceC37290b interfaceC37290b) {
        this.f137709a = interfaceC37290b;
    }
}
