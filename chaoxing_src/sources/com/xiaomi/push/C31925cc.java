package com.xiaomi.push;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p056c2.C3087b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31925cc {

    /* renamed from: a */
    private long f122125a;

    /* renamed from: a */
    public String f122126a;

    /* renamed from: b */
    public String f122129b;

    /* renamed from: c */
    public String f122130c;

    /* renamed from: d */
    public String f122131d;

    /* renamed from: e */
    public String f122132e;

    /* renamed from: f */
    public String f122133f;

    /* renamed from: g */
    public String f122134g;

    /* renamed from: h */
    protected String f122135h;

    /* renamed from: i */
    private String f122136i;

    /* renamed from: a */
    private ArrayList<C31932cj> f122127a = new ArrayList<>();

    /* renamed from: a */
    private double f122124a = 0.1d;

    /* renamed from: j */
    private String f122137j = "s.mi1.cc";

    /* renamed from: b */
    private long f122128b = 86400000;

    /* renamed from: a */
    public boolean m128928a() {
        return TextUtils.equals(this.f122126a, C31929cg.m128948a());
    }

    /* renamed from: b */
    public boolean mo128933b() {
        return System.currentTimeMillis() - this.f122125a < this.f122128b;
    }

    /* renamed from: c */
    public boolean m128934c() {
        long j11 = this.f122128b;
        if (864000000 >= j11) {
            j11 = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = this.f122125a;
        if (jCurrentTimeMillis - j12 <= j11) {
            return jCurrentTimeMillis - j12 > this.f122128b && this.f122126a.startsWith("WIFI-");
        }
        return true;
    }

    /* renamed from: a */
    public boolean m128929a(C31925cc c31925cc) {
        return TextUtils.equals(this.f122126a, c31925cc.f122126a);
    }

    /* renamed from: b */
    public void m128931b(String str, long j11, long j12) {
        m128923a(str, 0, j11, j12, null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f122126a);
        sb2.append("\n");
        sb2.append(m128914a());
        Iterator<C31932cj> it = this.f122127a.iterator();
        while (it.hasNext()) {
            C31932cj next = it.next();
            sb2.append("\n");
            sb2.append(next.toString());
        }
        sb2.append("\n");
        return sb2.toString();
    }

    public C31925cc(String str) {
        this.f122126a = "";
        if (!TextUtils.isEmpty(str)) {
            this.f122125a = System.currentTimeMillis();
            this.f122127a.add(new C31932cj(str, -1));
            this.f122126a = C31929cg.m128948a();
            this.f122129b = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: a */
    public void m128920a(long j11) {
        if (j11 > 0) {
            this.f122128b = j11;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j11);
    }

    /* renamed from: b */
    public void m128932b(String str, long j11, long j12, Exception exc) {
        m128923a(str, -1, j11, j12, exc);
    }

    /* renamed from: b */
    public void m128930b(String str) {
        this.f122137j = str;
    }

    /* renamed from: c */
    private synchronized void m128912c(String str) {
        Iterator<C31932cj> it = this.f122127a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f122164a, str)) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public ArrayList<String> m128916a(String str) throws NumberFormatException {
        if (!TextUtils.isEmpty(str)) {
            URL url = new URL(str);
            if (TextUtils.equals(url.getHost(), this.f122129b)) {
                ArrayList<String> arrayList = new ArrayList<>();
                Iterator<String> it = mo128917a(true).iterator();
                while (it.hasNext()) {
                    C31927ce c31927ceM128942a = C31927ce.m128942a(it.next(), url.getPort());
                    arrayList.add(new URL(url.getProtocol(), c31927ceM128942a.m128945a(), c31927ceM128942a.m128944a(), url.getFile()).toString());
                }
                return arrayList;
            }
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        throw new IllegalArgumentException("the url is empty.");
    }

    /* renamed from: a */
    public void m128924a(String str, long j11, long j12) {
        try {
            m128931b(new URL(str).getHost(), j11, j12);
        } catch (MalformedURLException unused) {
        }
    }

    /* renamed from: a */
    public void m128925a(String str, long j11, long j12, Exception exc) {
        try {
            m128932b(new URL(str).getHost(), j11, j12, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* renamed from: a */
    public void m128923a(String str, int i11, long j11, long j12, Exception exc) {
        mo128926a(str, new C31924cb(i11, j11, j12, exc));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r1.m128993a(r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void mo128926a(String str, C31924cb c31924cb) {
        Iterator<C31932cj> it = this.f122127a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C31932cj next = it.next();
            if (TextUtils.equals(str, next.f122164a)) {
                break;
            }
        }
    }

    /* renamed from: a */
    public synchronized ArrayList<String> m128915a() {
        return mo128917a(false);
    }

    /* renamed from: a */
    public synchronized ArrayList<String> mo128917a(boolean z11) {
        ArrayList<String> arrayList;
        try {
            int size = this.f122127a.size();
            C31932cj[] c31932cjArr = new C31932cj[size];
            this.f122127a.toArray(c31932cjArr);
            Arrays.sort(c31932cjArr);
            arrayList = new ArrayList<>();
            for (int i11 = 0; i11 < size; i11++) {
                C31932cj c31932cj = c31932cjArr[i11];
                if (z11) {
                    arrayList.add(c31932cj.f122164a);
                } else {
                    int iIndexOf = c31932cj.f122164a.indexOf(Constants.COLON_SEPARATOR);
                    if (iIndexOf != -1) {
                        arrayList.add(c31932cj.f122164a.substring(0, iIndexOf));
                    } else {
                        arrayList.add(c31932cj.f122164a);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized void m128922a(String str) {
        m128921a(new C31932cj(str));
    }

    /* renamed from: a */
    public synchronized void m128921a(C31932cj c31932cj) {
        m128912c(c31932cj.f122164a);
        this.f122127a.add(c31932cj);
    }

    /* renamed from: a */
    public synchronized void m128927a(String[] strArr) {
        int i11;
        try {
            int size = this.f122127a.size() - 1;
            while (true) {
                i11 = 0;
                if (size < 0) {
                    break;
                }
                int length = strArr.length;
                while (true) {
                    if (i11 < length) {
                        if (TextUtils.equals(this.f122127a.get(size).f122164a, strArr[i11])) {
                            this.f122127a.remove(size);
                            break;
                        }
                        i11++;
                    }
                }
                size--;
            }
            Iterator<C31932cj> it = this.f122127a.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int i13 = it.next().f122162a;
                if (i13 > i12) {
                    i12 = i13;
                }
            }
            while (i11 < strArr.length) {
                m128921a(new C31932cj(strArr[i11], (strArr.length + i12) - i11));
                i11++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized String m128914a() {
        if (!TextUtils.isEmpty(this.f122136i)) {
            return this.f122136i;
        }
        if (TextUtils.isEmpty(this.f122132e)) {
            return "hardcode_isp";
        }
        String strM128765a = C31897bb.m128765a(new String[]{this.f122132e, this.f122130c, this.f122131d, this.f122134g, this.f122133f}, "_");
        this.f122136i = strM128765a;
        return strM128765a;
    }

    /* renamed from: a */
    public void m128919a(double d11) {
        this.f122124a = d11;
    }

    /* renamed from: a */
    public synchronized JSONObject m128918a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(C3087b.f3580k, this.f122126a);
            jSONObject.put(RemoteMessageConst.TTL, this.f122128b);
            jSONObject.put("pct", this.f122124a);
            jSONObject.put("ts", this.f122125a);
            jSONObject.put("city", this.f122131d);
            jSONObject.put("prv", this.f122130c);
            jSONObject.put(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE, this.f122134g);
            jSONObject.put("isp", this.f122132e);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f122133f);
            jSONObject.put("host", this.f122129b);
            jSONObject.put("xf", this.f122135h);
            JSONArray jSONArray = new JSONArray();
            Iterator<C31932cj> it = this.f122127a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m128992a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public synchronized C31925cc m128913a(JSONObject jSONObject) {
        this.f122126a = jSONObject.optString(C3087b.f3580k);
        this.f122128b = jSONObject.getLong(RemoteMessageConst.TTL);
        this.f122124a = jSONObject.getDouble("pct");
        this.f122125a = jSONObject.getLong("ts");
        this.f122131d = jSONObject.optString("city");
        this.f122130c = jSONObject.optString("prv");
        this.f122134g = jSONObject.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
        this.f122132e = jSONObject.optString("isp");
        this.f122133f = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        this.f122129b = jSONObject.optString("host");
        this.f122135h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            m128921a(new C31932cj().m128991a(jSONArray.getJSONObject(i11)));
        }
        return this;
    }
}
