package cn.com.chinatelecom.account.api.p038d;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.ClientUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import p264l2.C6120a;
import p284n2.C6273f;

/* renamed from: cn.com.chinatelecom.account.api.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2737e {

    /* renamed from: l */
    private String f2461l;

    /* renamed from: o */
    private int f2464o;

    /* renamed from: q */
    private long f2466q;

    /* renamed from: t */
    private int f2469t;

    /* renamed from: w */
    private long f2472w;

    /* renamed from: r */
    private long f2467r = -1;

    /* renamed from: u */
    private StringBuffer f2470u = new StringBuffer();

    /* renamed from: c */
    private String f2452c = "";

    /* renamed from: e */
    private String f2454e = "";

    /* renamed from: n */
    private String f2463n = "";

    /* renamed from: m */
    private String f2462m = "";

    /* renamed from: p */
    private String f2465p = "";

    /* renamed from: a */
    private String f2450a = "1.2";

    /* renamed from: v */
    private long f2471v = SystemClock.uptimeMillis();

    /* renamed from: b */
    private String f2451b = m2515a(System.currentTimeMillis());

    /* renamed from: d */
    private String f2453d = C2712a.f2320a;

    /* renamed from: f */
    private String f2455f = "";

    /* renamed from: g */
    private String f2456g = Build.BRAND;

    /* renamed from: h */
    private String f2457h = Build.MODEL;

    /* renamed from: i */
    private String f2458i = "Android";

    /* renamed from: j */
    private String f2459j = Build.VERSION.RELEASE;

    /* renamed from: k */
    private String f2460k = ClientUtils.getSdkVersion();

    /* renamed from: s */
    private String f2468s = "0";

    /* renamed from: a */
    public C2737e m2516a(int i9) {
        this.f2464o = i9;
        return this;
    }

    /* renamed from: b */
    public C2737e m2519b(int i9) {
        this.f2469t = i9;
        return this;
    }

    /* renamed from: c */
    public C2737e m2523c(String str) {
        this.f2462m = str;
        return this;
    }

    /* renamed from: a */
    public C2737e m2517a(String str) {
        this.f2454e = str;
        return this;
    }

    /* renamed from: b */
    public C2737e m2520b(long j9) {
        if (j9 > 0) {
            this.f2466q = j9;
        }
        return this;
    }

    /* renamed from: c */
    public void m2524c() {
        this.f2471v = SystemClock.uptimeMillis();
    }

    /* renamed from: d */
    public C2737e m2526d(String str) {
        this.f2463n = str;
        return this;
    }

    /* renamed from: e */
    public C2737e m2527e(String str) {
        this.f2465p = str;
        return this;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DispatchConstants.VERSION, this.f2450a);
            jSONObject.put(DispatchConstants.TIMESTAMP, this.f2451b);
            jSONObject.put("tag", this.f2452c);
            jSONObject.put("ai", this.f2453d);
            jSONObject.put("di", this.f2454e);
            jSONObject.put("ns", this.f2455f);
            jSONObject.put("br", this.f2456g);
            jSONObject.put("ml", this.f2457h);
            jSONObject.put("os", this.f2458i);
            jSONObject.put("ov", this.f2459j);
            jSONObject.put(C6120a.f18908q, this.f2460k);
            jSONObject.put("ri", this.f2461l);
            jSONObject.put("api", this.f2462m);
            jSONObject.put("p", this.f2463n);
            jSONObject.put("rt", this.f2464o);
            jSONObject.put("msg", this.f2465p);
            jSONObject.put("st", this.f2466q);
            jSONObject.put("tt", this.f2467r);
            jSONObject.put("ot", this.f2468s);
            jSONObject.put("rec", this.f2469t);
            jSONObject.put("ep", this.f2470u.toString());
            return jSONObject.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public C2737e(String str) {
        this.f2461l = str;
    }

    /* renamed from: a */
    public String m2518a() {
        return this.f2461l;
    }

    /* renamed from: b */
    public C2737e m2521b(String str) {
        this.f2455f = str;
        return this;
    }

    /* renamed from: c */
    public void m2525c(long j9) {
        this.f2467r = j9;
    }

    /* renamed from: f */
    public C2737e m2528f(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f2468s = str;
        }
        return this;
    }

    /* renamed from: g */
    public C2737e m2529g(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.f2470u;
            stringBuffer.append(str);
            stringBuffer.append(C6273f.f19308b);
        }
        return this;
    }

    /* renamed from: a */
    public static String m2515a(long j9) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA).format(new Date(j9));
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public void m2522b() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f2472w = jUptimeMillis;
        if (this.f2467r == -1) {
            this.f2467r = jUptimeMillis - this.f2471v;
        }
    }
}
