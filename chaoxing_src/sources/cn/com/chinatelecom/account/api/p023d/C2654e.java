package cn.com.chinatelecom.account.api.p023d;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.ClientUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2654e {

    /* renamed from: l */
    private String f2219l;

    /* renamed from: o */
    private int f2222o;

    /* renamed from: q */
    private long f2224q;

    /* renamed from: t */
    private int f2227t;

    /* renamed from: w */
    private long f2230w;

    /* renamed from: r */
    private long f2225r = -1;

    /* renamed from: u */
    private StringBuffer f2228u = new StringBuffer();

    /* renamed from: c */
    private String f2210c = "";

    /* renamed from: e */
    private String f2212e = "";

    /* renamed from: n */
    private String f2221n = "";

    /* renamed from: m */
    private String f2220m = "";

    /* renamed from: p */
    private String f2223p = "";

    /* renamed from: a */
    private String f2208a = "1.2";

    /* renamed from: v */
    private long f2229v = SystemClock.uptimeMillis();

    /* renamed from: b */
    private String f2209b = m2210a(System.currentTimeMillis());

    /* renamed from: d */
    private String f2211d = C2629a.f2078a;

    /* renamed from: f */
    private String f2213f = "";

    /* renamed from: g */
    private String f2214g = Build.BRAND;

    /* renamed from: h */
    private String f2215h = Build.MODEL;

    /* renamed from: i */
    private String f2216i = "Android";

    /* renamed from: j */
    private String f2217j = Build.VERSION.RELEASE;

    /* renamed from: k */
    private String f2218k = ClientUtils.getSdkVersion();

    /* renamed from: s */
    private String f2226s = "0";

    /* renamed from: a */
    public C2654e m2211a(int i2) {
        this.f2222o = i2;
        return this;
    }

    /* renamed from: b */
    public C2654e m2214b(int i2) {
        this.f2227t = i2;
        return this;
    }

    /* renamed from: c */
    public C2654e m2218c(String str) {
        this.f2220m = str;
        return this;
    }

    /* renamed from: a */
    public C2654e m2212a(String str) {
        this.f2212e = str;
        return this;
    }

    /* renamed from: b */
    public C2654e m2215b(long j2) {
        if (j2 > 0) {
            this.f2224q = j2;
        }
        return this;
    }

    /* renamed from: c */
    public void m2219c() {
        this.f2229v = SystemClock.uptimeMillis();
    }

    /* renamed from: d */
    public C2654e m2221d(String str) {
        this.f2221n = str;
        return this;
    }

    /* renamed from: e */
    public C2654e m2222e(String str) {
        this.f2223p = str;
        return this;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DispatchConstants.VERSION, this.f2208a);
            jSONObject.put(DispatchConstants.TIMESTAMP, this.f2209b);
            jSONObject.put("tag", this.f2210c);
            jSONObject.put("ai", this.f2211d);
            jSONObject.put("di", this.f2212e);
            jSONObject.put("ns", this.f2213f);
            jSONObject.put("br", this.f2214g);
            jSONObject.put("ml", this.f2215h);
            jSONObject.put("os", this.f2216i);
            jSONObject.put("ov", this.f2217j);
            jSONObject.put("sv", this.f2218k);
            jSONObject.put("ri", this.f2219l);
            jSONObject.put("api", this.f2220m);
            jSONObject.put("p", this.f2221n);
            jSONObject.put("rt", this.f2222o);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.f2223p);
            jSONObject.put("st", this.f2224q);
            jSONObject.put("tt", this.f2225r);
            jSONObject.put("ot", this.f2226s);
            jSONObject.put("rec", this.f2227t);
            jSONObject.put("ep", this.f2228u.toString());
            return jSONObject.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public C2654e(String str) {
        this.f2219l = str;
    }

    /* renamed from: a */
    public String m2213a() {
        return this.f2219l;
    }

    /* renamed from: b */
    public C2654e m2216b(String str) {
        this.f2213f = str;
        return this;
    }

    /* renamed from: c */
    public void m2220c(long j2) {
        this.f2225r = j2;
    }

    /* renamed from: f */
    public C2654e m2223f(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f2226s = str;
        }
        return this;
    }

    /* renamed from: g */
    public C2654e m2224g(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.f2228u;
            stringBuffer.append(str);
            stringBuffer.append(";");
        }
        return this;
    }

    /* renamed from: a */
    public static String m2210a(long j2) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA).format(new Date(j2));
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public void m2217b() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f2230w = jUptimeMillis;
        if (this.f2225r == -1) {
            this.f2225r = jUptimeMillis - this.f2229v;
        }
    }
}
