package anet.channel.strategy;

import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import org.json.JSONArray;
import org.json.JSONObject;
import p180d2.C5693b;
import p180d2.C5694c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2506l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$a */
    public static class a {

        /* renamed from: a */
        public final int f1646a;

        /* renamed from: b */
        public final String f1647b;

        /* renamed from: c */
        public final int f1648c;

        /* renamed from: d */
        public final int f1649d;

        /* renamed from: e */
        public final int f1650e;

        /* renamed from: f */
        public final int f1651f;

        /* renamed from: g */
        public final String f1652g;

        /* renamed from: h */
        public final String f1653h;

        public a(JSONObject jSONObject) {
            this.f1646a = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT);
            this.f1647b = jSONObject.optString("protocol");
            this.f1648c = jSONObject.optInt("cto");
            this.f1649d = jSONObject.optInt("rto");
            this.f1650e = jSONObject.optInt("retry");
            this.f1651f = jSONObject.optInt("heartbeat");
            this.f1652g = jSONObject.optString("rtt", "");
            this.f1653h = jSONObject.optString("publickey");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$b */
    public static class b {

        /* renamed from: a */
        public final String f1654a;

        /* renamed from: b */
        public final int f1655b;

        /* renamed from: c */
        public final String f1656c;

        /* renamed from: d */
        public final String f1657d;

        /* renamed from: e */
        public final String f1658e;

        /* renamed from: f */
        public final String[] f1659f;

        /* renamed from: g */
        public final String[] f1660g;

        /* renamed from: h */
        public final a[] f1661h;

        /* renamed from: i */
        public final e[] f1662i;

        /* renamed from: j */
        public final boolean f1663j;

        /* renamed from: k */
        public final boolean f1664k;

        /* renamed from: l */
        public final int f1665l;

        public b(JSONObject jSONObject) {
            this.f1654a = jSONObject.optString(C5694c.f17705f);
            this.f1655b = jSONObject.optInt("ttl");
            this.f1656c = jSONObject.optString("safeAisles");
            this.f1657d = jSONObject.optString("cname", null);
            this.f1658e = jSONObject.optString("unit", null);
            this.f1663j = jSONObject.optInt("clear") == 1;
            this.f1664k = jSONObject.optBoolean("effectNow");
            this.f1665l = jSONObject.optInt("version");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f1659f = new String[length];
                for (int i9 = 0; i9 < length; i9++) {
                    this.f1659f[i9] = jSONArrayOptJSONArray.optString(i9);
                }
            } else {
                this.f1659f = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f1660g = new String[length2];
                for (int i10 = 0; i10 < length2; i10++) {
                    this.f1660g[i10] = jSONArrayOptJSONArray2.optString(i10);
                }
            } else {
                this.f1660g = null;
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.f1661h = new a[length3];
                for (int i11 = 0; i11 < length3; i11++) {
                    this.f1661h[i11] = new a(jSONArrayOptJSONArray3.optJSONObject(i11));
                }
            } else {
                this.f1661h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                int length4 = jSONArrayOptJSONArray4.length();
                this.f1662i = new e[length4];
                for (int i12 = 0; i12 < length4; i12++) {
                    this.f1662i[i12] = new e(jSONArrayOptJSONArray4.optJSONObject(i12));
                }
                return;
            }
            this.f1662i = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$c */
    public static class c {

        /* renamed from: a */
        public final String f1666a;

        /* renamed from: b */
        public final e[] f1667b;

        public c(JSONObject jSONObject) {
            this.f1666a = jSONObject.optString(C5694c.f17705f);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f1667b = new e[length];
                for (int i9 = 0; i9 < length; i9++) {
                    this.f1667b[i9] = new e(jSONArrayOptJSONArray.optJSONObject(i9));
                }
                return;
            }
            this.f1667b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$d */
    public static class d {

        /* renamed from: a */
        public final String f1668a;

        /* renamed from: b */
        public final b[] f1669b;

        /* renamed from: c */
        public final c[] f1670c;

        /* renamed from: d */
        public final String f1671d;

        /* renamed from: e */
        public final String f1672e;

        /* renamed from: f */
        public final int f1673f;

        /* renamed from: g */
        public final int f1674g;

        /* renamed from: h */
        public final int f1675h;

        public d(JSONObject jSONObject) {
            this.f1668a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            this.f1671d = jSONObject.optString("uid", null);
            this.f1672e = jSONObject.optString(C5693b.f17695g, null);
            this.f1673f = jSONObject.optInt(DispatchConstants.CONFIG_VERSION);
            this.f1674g = jSONObject.optInt("fcl");
            this.f1675h = jSONObject.optInt("fct");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dns");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f1669b = new b[length];
                for (int i9 = 0; i9 < length; i9++) {
                    this.f1669b[i9] = new b(jSONArrayOptJSONArray.optJSONObject(i9));
                }
            } else {
                this.f1669b = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f1670c = new c[length2];
                for (int i10 = 0; i10 < length2; i10++) {
                    this.f1670c[i10] = new c(jSONArrayOptJSONArray2.optJSONObject(i10));
                }
                return;
            }
            this.f1670c = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$e */
    public static class e {

        /* renamed from: a */
        public final String f1676a;

        /* renamed from: b */
        public final a f1677b;

        /* renamed from: c */
        public final String f1678c;

        public e(JSONObject jSONObject) {
            this.f1676a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            this.f1678c = jSONObject.optString("path");
            this.f1677b = new a(jSONObject);
        }
    }

    /* renamed from: a */
    public static d m1692a(JSONObject jSONObject) {
        try {
            return new d(jSONObject);
        } catch (Exception e10) {
            ALog.m1717e("StrategyResultParser", "Parse HttpDns response failed.", null, e10, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
