package anet.channel.strategy;

import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import com.chaoxing.mobile.resource.ResSubjectFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.utl.BaseMonitor;
import io.socket.engineio.client.Socket;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2701l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$a */
    public static class a {

        /* renamed from: a */
        public final int f2376a;

        /* renamed from: b */
        public final String f2377b;

        /* renamed from: c */
        public final int f2378c;

        /* renamed from: d */
        public final int f2379d;

        /* renamed from: e */
        public final int f2380e;

        /* renamed from: f */
        public final int f2381f;

        /* renamed from: g */
        public final String f2382g;

        /* renamed from: h */
        public final String f2383h;

        public a(JSONObject jSONObject) {
            this.f2376a = jSONObject.optInt("port");
            this.f2377b = jSONObject.optString(ResSubjectFragment.f76710J);
            this.f2378c = jSONObject.optInt("cto");
            this.f2379d = jSONObject.optInt("rto");
            this.f2380e = jSONObject.optInt("retry");
            this.f2381f = jSONObject.optInt(Socket.EVENT_HEARTBEAT);
            this.f2382g = jSONObject.optString("rtt", "");
            this.f2383h = jSONObject.optString("publickey");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$b */
    public static class b {

        /* renamed from: a */
        public final String f2384a;

        /* renamed from: b */
        public final int f2385b;

        /* renamed from: c */
        public final String f2386c;

        /* renamed from: d */
        public final String f2387d;

        /* renamed from: e */
        public final String f2388e;

        /* renamed from: f */
        public final String[] f2389f;

        /* renamed from: g */
        public final String[] f2390g;

        /* renamed from: h */
        public final a[] f2391h;

        /* renamed from: i */
        public final e[] f2392i;

        /* renamed from: j */
        public final boolean f2393j;

        /* renamed from: k */
        public final boolean f2394k;

        /* renamed from: l */
        public final int f2395l;

        public b(JSONObject jSONObject) {
            this.f2384a = jSONObject.optString("host");
            this.f2385b = jSONObject.optInt(RemoteMessageConst.TTL);
            this.f2386c = jSONObject.optString("safeAisles");
            this.f2387d = jSONObject.optString("cname", null);
            this.f2388e = jSONObject.optString("unit", null);
            this.f2393j = jSONObject.optInt("clear") == 1;
            this.f2394k = jSONObject.optBoolean("effectNow");
            this.f2395l = jSONObject.optInt("version");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f2389f = new String[length];
                for (int i11 = 0; i11 < length; i11++) {
                    this.f2389f[i11] = jSONArrayOptJSONArray.optString(i11);
                }
            } else {
                this.f2389f = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f2390g = new String[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    this.f2390g[i12] = jSONArrayOptJSONArray2.optString(i12);
                }
            } else {
                this.f2390g = null;
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.f2391h = new a[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    this.f2391h[i13] = new a(jSONArrayOptJSONArray3.optJSONObject(i13));
                }
            } else {
                this.f2391h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                int length4 = jSONArrayOptJSONArray4.length();
                this.f2392i = new e[length4];
                for (int i14 = 0; i14 < length4; i14++) {
                    this.f2392i[i14] = new e(jSONArrayOptJSONArray4.optJSONObject(i14));
                }
                return;
            }
            this.f2392i = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$c */
    public static class c {

        /* renamed from: a */
        public final String f2396a;

        /* renamed from: b */
        public final e[] f2397b;

        public c(JSONObject jSONObject) {
            this.f2396a = jSONObject.optString("host");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f2397b = new e[length];
                for (int i11 = 0; i11 < length; i11++) {
                    this.f2397b[i11] = new e(jSONArrayOptJSONArray.optJSONObject(i11));
                }
                return;
            }
            this.f2397b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$d */
    public static class d {

        /* renamed from: a */
        public final String f2398a;

        /* renamed from: b */
        public final b[] f2399b;

        /* renamed from: c */
        public final c[] f2400c;

        /* renamed from: d */
        public final String f2401d;

        /* renamed from: e */
        public final String f2402e;

        /* renamed from: f */
        public final int f2403f;

        /* renamed from: g */
        public final int f2404g;

        /* renamed from: h */
        public final int f2405h;

        public d(JSONObject jSONObject) {
            this.f2398a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            this.f2401d = jSONObject.optString("uid", null);
            this.f2402e = jSONObject.optString("utdid", null);
            this.f2403f = jSONObject.optInt(DispatchConstants.CONFIG_VERSION);
            this.f2404g = jSONObject.optInt("fcl");
            this.f2405h = jSONObject.optInt("fct");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseMonitor.COUNT_POINT_DNS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f2399b = new b[length];
                for (int i11 = 0; i11 < length; i11++) {
                    this.f2399b[i11] = new b(jSONArrayOptJSONArray.optJSONObject(i11));
                }
            } else {
                this.f2399b = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f2400c = new c[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    this.f2400c[i12] = new c(jSONArrayOptJSONArray2.optJSONObject(i12));
                }
                return;
            }
            this.f2400c = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.l$e */
    public static class e {

        /* renamed from: a */
        public final String f2406a;

        /* renamed from: b */
        public final a f2407b;

        /* renamed from: c */
        public final String f2408c;

        public e(JSONObject jSONObject) {
            this.f2406a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
            this.f2408c = jSONObject.optString("path");
            this.f2407b = new a(jSONObject);
        }
    }

    /* renamed from: a */
    public static d m2628a(JSONObject jSONObject) {
        try {
            return new d(jSONObject);
        } catch (Exception e11) {
            ALog.m2653e("StrategyResultParser", "Parse HttpDns response failed.", null, e11, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
