package cn.com.chinatelecom.account.api.p071d;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.ClientUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import p731l2.C37307a;

/* renamed from: cn.com.chinatelecom.account.api.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3250e {

    /* renamed from: l */
    private String f4162l;

    /* renamed from: o */
    private int f4165o;

    /* renamed from: q */
    private long f4167q;

    /* renamed from: t */
    private int f4170t;

    /* renamed from: w */
    private long f4173w;

    /* renamed from: r */
    private long f4168r = -1;

    /* renamed from: u */
    private StringBuffer f4171u = new StringBuffer();

    /* renamed from: c */
    private String f4153c = "";

    /* renamed from: e */
    private String f4155e = "";

    /* renamed from: n */
    private String f4164n = "";

    /* renamed from: m */
    private String f4163m = "";

    /* renamed from: p */
    private String f4166p = "";

    /* renamed from: a */
    private String f4151a = "1.2";

    /* renamed from: v */
    private long f4172v = SystemClock.uptimeMillis();

    /* renamed from: b */
    private String f4152b = m5806a(System.currentTimeMillis());

    /* renamed from: d */
    private String f4154d = C3225a.f4021a;

    /* renamed from: f */
    private String f4156f = "";

    /* renamed from: g */
    private String f4157g = Build.BRAND;

    /* renamed from: h */
    private String f4158h = Build.MODEL;

    /* renamed from: i */
    private String f4159i = "Android";

    /* renamed from: j */
    private String f4160j = Build.VERSION.RELEASE;

    /* renamed from: k */
    private String f4161k = ClientUtils.getSdkVersion();

    /* renamed from: s */
    private String f4169s = "0";

    /* renamed from: a */
    public C3250e m5807a(int i11) {
        this.f4165o = i11;
        return this;
    }

    /* renamed from: b */
    public C3250e m5810b(int i11) {
        this.f4170t = i11;
        return this;
    }

    /* renamed from: c */
    public C3250e m5814c(String str) {
        this.f4163m = str;
        return this;
    }

    /* renamed from: a */
    public C3250e m5808a(String str) {
        this.f4155e = str;
        return this;
    }

    /* renamed from: b */
    public C3250e m5811b(long j11) {
        if (j11 > 0) {
            this.f4167q = j11;
        }
        return this;
    }

    /* renamed from: c */
    public void m5815c() {
        this.f4172v = SystemClock.uptimeMillis();
    }

    /* renamed from: d */
    public C3250e m5817d(String str) {
        this.f4164n = str;
        return this;
    }

    /* renamed from: e */
    public C3250e m5818e(String str) {
        this.f4166p = str;
        return this;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", this.f4151a);
            jSONObject.put("t", this.f4152b);
            jSONObject.put("tag", this.f4153c);
            jSONObject.put("ai", this.f4154d);
            jSONObject.put(AppIconSetting.DEFAULT_LARGE_ICON, this.f4155e);
            jSONObject.put(NotificationStyle.NOTIFICATION_STYLE, this.f4156f);
            jSONObject.put(BrightRemindSetting.BRIGHT_REMIND, this.f4157g);
            jSONObject.put("ml", this.f4158h);
            jSONObject.put("os", this.f4159i);
            jSONObject.put("ov", this.f4160j);
            jSONObject.put(C37307a.f137772q, this.f4161k);
            jSONObject.put("ri", this.f4162l);
            jSONObject.put("api", this.f4163m);
            jSONObject.put("p", this.f4164n);
            jSONObject.put("rt", this.f4165o);
            jSONObject.put("msg", this.f4166p);
            jSONObject.put("st", this.f4167q);
            jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, this.f4168r);
            jSONObject.put("ot", this.f4169s);
            jSONObject.put("rec", this.f4170t);
            jSONObject.put("ep", this.f4171u.toString());
            return jSONObject.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public C3250e(String str) {
        this.f4162l = str;
    }

    /* renamed from: a */
    public String m5809a() {
        return this.f4162l;
    }

    /* renamed from: b */
    public C3250e m5812b(String str) {
        this.f4156f = str;
        return this;
    }

    /* renamed from: c */
    public void m5816c(long j11) {
        this.f4168r = j11;
    }

    /* renamed from: f */
    public C3250e m5819f(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4169s = str;
        }
        return this;
    }

    /* renamed from: g */
    public C3250e m5820g(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.f4171u;
            stringBuffer.append(str);
            stringBuffer.append(";");
        }
        return this;
    }

    /* renamed from: a */
    public static String m5806a(long j11) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA).format(new Date(j11));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public void m5813b() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f4173w = jUptimeMillis;
        if (this.f4168r == -1) {
            this.f4168r = jUptimeMillis - this.f4172v;
        }
    }
}
