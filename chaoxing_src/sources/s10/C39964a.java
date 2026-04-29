package s10;

import android.text.TextUtils;
import c10.C3084w;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.VideoType;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import l00.InterfaceC37290b;
import l10.C37293a;
import l10.C37301i;
import l10.C37302j;
import l10.C37303k;
import l10.C37304l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39964a {

    /* renamed from: b */
    public final InterfaceC37290b f145754b;

    /* renamed from: a */
    public final String f145753a = "RKCloudRTCEngineQuality";

    /* renamed from: c */
    public final int f145755c = 4;

    /* renamed from: d */
    public InterfaceC39965b f145756d = null;

    /* renamed from: e */
    public InterfaceC39966c f145757e = null;

    /* renamed from: f */
    public C37303k f145758f = new C37303k();

    /* renamed from: g */
    public final ConcurrentHashMap f145759g = new ConcurrentHashMap();

    /* renamed from: h */
    public C37304l f145760h = null;

    /* renamed from: i */
    public C3084w f145761i = null;

    /* renamed from: b */
    public void m162485b(C3084w c3084w) {
        this.f145761i = c3084w;
        this.f145760h = new C37304l(c3084w, this.f145754b);
    }

    /* renamed from: c */
    public void m162486c(String str) {
        this.f145760h.m153453m(str);
    }

    /* renamed from: d */
    public void m162487d(String str, String str2) {
        C37302j c37302j;
        c37302j = (C37302j) this.f145759g.get(str);
        if (c37302j == null) {
            c37302j = new C37302j(this.f145754b);
            c37302j.m153409l(str);
            this.f145759g.put(str, c37302j);
        }
        str2.getClass();
        switch (str2) {
            case "audio":
                c37302j.m153407j();
                break;
            case "share":
                c37302j.m153408k();
                break;
            case "video":
                c37302j.m153410m();
                break;
        }
    }

    /* renamed from: e */
    public void m162488e(InterfaceC39965b interfaceC39965b) {
        this.f145756d = interfaceC39965b;
    }

    /* renamed from: f */
    public void m162489f(InterfaceC39966c interfaceC39966c) {
        this.f145757e = interfaceC39966c;
    }

    /* renamed from: g */
    public final void m162490g() {
        double dM153441a = this.f145760h.m153441a();
        if (dM153441a <= 4.0d && dM153441a >= 0.0d) {
            this.f145756d.mo162501e(this.f145760h.m153446f(), RKConferenceEngineAudioState.FORZEN);
        }
        double dM153443c = this.f145760h.m153443c();
        if (dM153443c <= 4.0d && dM153443c >= 0.0d) {
            this.f145756d.mo162502i(this.f145760h.m153446f(), VideoType.VIDEO, RKConferenceEngineVideoState.FORZEN);
        }
        double dM153442b = this.f145760h.m153442b();
        if ((dM153442b <= 4.0d) && (dM153442b >= 0.0d)) {
            this.f145756d.mo162502i(this.f145760h.m153446f(), VideoType.SHARE, RKConferenceEngineVideoState.FORZEN);
        }
    }

    /* renamed from: h */
    public void m162491h(String str, String str2) {
        C37302j c37302j = (C37302j) this.f145759g.get(str);
        if (c37302j != null) {
            str2.getClass();
            switch (str2) {
                case "audio":
                    c37302j.m153404g();
                    break;
                case "share":
                    c37302j.m153405h();
                    break;
                case "video":
                    c37302j.m153406i();
                    break;
            }
        }
    }

    /* renamed from: i */
    public void m162492i() {
        this.f145760h.m153448h();
    }

    /* renamed from: j */
    public void m162493j() {
        this.f145760h.m153449i();
    }

    /* renamed from: k */
    public void m162494k() {
        this.f145760h.m153450j();
    }

    /* renamed from: l */
    public void m162495l() {
        this.f145760h.m153451k();
    }

    /* renamed from: m */
    public void m162496m() {
        this.f145760h.m153452l();
    }

    /* renamed from: n */
    public void m162497n() {
        this.f145760h.m153454n();
    }

    /* renamed from: o */
    public final void m162498o() throws JSONException {
        String str;
        long j11;
        int i11;
        long j12;
        if (this.f145761i == null) {
            return;
        }
        long jM153424j = this.f145758f.m153424j();
        long jM153429o = this.f145758f.m153429o();
        long jM153417c = this.f145758f.m153417c();
        long jM153422h = this.f145758f.m153422h();
        long jM153425k = this.f145758f.m153425k();
        long jM153427m = this.f145758f.m153427m();
        long jM153418d = this.f145758f.m153418d();
        long jM153420f = this.f145758f.m153420f();
        String strM4942q0 = this.f145761i.m4942q0();
        if (TextUtils.isEmpty(strM4942q0)) {
            str = strM4942q0;
            j11 = jM153425k;
        } else {
            JSONArray jSONArray = new JSONArray(strM4942q0);
            str = strM4942q0;
            j11 = jM153425k;
            int i12 = 0;
            while (i12 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i12);
                if (jSONObject.has("type") && jSONObject.getString("type").equals("candidate-pair") && jSONObject.has("nominated") && jSONObject.getBoolean("nominated")) {
                    i11 = i12;
                    j12 = jM153427m;
                    this.f145758f.m153439y(jSONObject.getLong("bytesSent"));
                    this.f145758f.m153413C((int) (jSONObject.getDouble("currentRoundTripTime") * 1000.0d));
                    this.f145758f.m153414D(jSONObject.getLong("timestamp"));
                } else {
                    i11 = i12;
                    j12 = jM153427m;
                }
                if (jSONObject.has("type") && jSONObject.getString("type").equals("outbound-rtp")) {
                    this.f145758f.m153412B(jSONObject.getLong("packetsSent"));
                }
                if (jSONObject.has("type") && jSONObject.getString("type").equals("remote-inbound-rtp")) {
                    this.f145758f.m153440z(jSONObject.getLong("packetsLost"));
                }
                i12 = i11 + 1;
                jM153427m = j12;
            }
        }
        long j13 = jM153427m;
        String strM4935m0 = this.f145761i.m4935m0();
        if (!TextUtils.isEmpty(str)) {
            JSONArray jSONArray2 = new JSONArray(strM4935m0);
            for (int i13 = 0; i13 < jSONArray2.length(); i13++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i13);
                if (jSONObject2.has("type") && jSONObject2.getString("type").equals("candidate-pair") && jSONObject2.has("nominated") && jSONObject2.getBoolean("nominated")) {
                    this.f145758f.m153432r(jSONObject2.getLong("bytesReceived"));
                    this.f145758f.m153436v((int) (jSONObject2.getDouble("currentRoundTripTime") * 1000.0d));
                    this.f145758f.m153437w(jSONObject2.getLong("timestamp"));
                }
                if (jSONObject2.has("type") && jSONObject2.getString("type").equals("inbound-rtp")) {
                    this.f145758f.m153435u(jSONObject2.getLong("packetsReceived"));
                    this.f145758f.m153433s(jSONObject2.getLong("packetsLost"));
                }
            }
        }
        this.f145758f.m153438x((int) (jM153424j == 0 ? 0.0d : ((r1.m153424j() - jM153424j) / (this.f145758f.m153429o() - jM153429o)) * 8.0d));
        this.f145758f.m153431q((int) (jM153417c != 0 ? ((r1.m153417c() - jM153417c) / (this.f145758f.m153422h() - jM153422h)) * 8.0d : 0.0d));
        if (this.f145758f.m153427m() - j13 == 0) {
            this.f145758f.m153411A(0);
        } else {
            this.f145758f.m153411A((int) (((r1.m153425k() - j11) / (this.f145758f.m153427m() - j13)) * 100.0d));
        }
        if (this.f145758f.m153420f() - jM153420f == 0) {
            this.f145758f.m153434t(0);
        } else {
            this.f145758f.m153434t((int) (((r1.m153418d() - jM153418d) / (this.f145758f.m153420f() - jM153420f)) * 100.0d));
        }
        long j14 = (((long) this.f145758f.m153428n()) == 0 || ((long) this.f145758f.m153421g()) == 0) ? 2L : 4L;
        this.f145758f.m153430p((int) ((r3.m153428n() + this.f145758f.m153421g()) / j14));
        if (this.f145758f.m153415a() == 0) {
            return;
        }
        C37301i c37301i = new C37301i();
        c37301i.setnNetDelay(this.f145758f.m153415a());
        c37301i.setnRxBitrate(this.f145758f.m153416b());
        c37301i.setnTxBitrate(this.f145758f.m153423i());
        c37301i.setnRxPacketLossRate(this.f145758f.m153419e());
        c37301i.setnTxPacketLossRate(this.f145758f.m153426l());
        InterfaceC39966c interfaceC39966c = this.f145757e;
        if (interfaceC39966c != null) {
            interfaceC39966c.mo162503j(c37301i);
            this.f145754b.mo153259d("RKCloudRTCEngineQuality", "onRtcStats:" + c37301i);
        }
    }

    /* renamed from: p */
    public void m162499p() {
        this.f145754b.mo153259d("RKCloudRTCEngineQuality", "stop");
        this.f145758f = new C37303k();
        this.f145759g.clear();
    }

    /* renamed from: q */
    public final void m162500q() throws JSONException {
        List<C37293a> listM4925h0;
        C3084w c3084w = this.f145761i;
        if (c3084w == null || (listM4925h0 = c3084w.m4925h0()) == null || listM4925h0.isEmpty()) {
            return;
        }
        for (C37293a c37293a : listM4925h0) {
            C37302j c37302j = (C37302j) this.f145759g.get(c37293a.m153288a());
            if (c37302j != null) {
                String strM153290c = c37293a.m153290c();
                strM153290c.getClass();
                switch (strM153290c) {
                    case "audio":
                        double dM153398a = c37302j.m153398a(c37293a.m153289b());
                        if (dM153398a > 4.0d || dM153398a < 0.0d) {
                            break;
                        } else {
                            this.f145756d.mo162501e(c37293a.m153288a(), RKConferenceEngineAudioState.FORZEN);
                            break;
                        }
                    case "share":
                        double dM153399b = c37302j.m153399b(c37293a.m153289b());
                        if (dM153399b > 4.0d || dM153399b < 0.0d) {
                            break;
                        } else {
                            this.f145756d.mo162502i(c37293a.m153288a(), VideoType.SHARE, RKConferenceEngineVideoState.FORZEN);
                            break;
                        }
                    case "video":
                        double dM153400c = c37302j.m153400c(c37293a.m153289b());
                        if (dM153400c > 4.0d || dM153400c < 0.0d) {
                            break;
                        } else {
                            this.f145756d.mo162502i(c37293a.m153288a(), VideoType.VIDEO, RKConferenceEngineVideoState.FORZEN);
                            break;
                        }
                        break;
                }
            } else {
                return;
            }
        }
    }

    public C39964a(InterfaceC37290b interfaceC37290b) {
        this.f145754b = interfaceC37290b;
    }

    /* renamed from: a */
    public void m162484a() {
        try {
            m162498o();
            m162490g();
            m162500q();
        } catch (Exception e11) {
            this.f145754b.mo153255a("RKCloudRTCEngineQuality", "calculate ", e11);
        }
    }
}
