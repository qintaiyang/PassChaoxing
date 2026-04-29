package com.alibaba.sdk.android.httpdns.p097f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.p094c.C4313a;
import com.alibaba.sdk.android.httpdns.p094c.C4314b;
import com.alibaba.sdk.android.httpdns.p094c.C4315c;
import com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d;
import com.alibaba.sdk.android.httpdns.p095d.C4322f;
import com.alibaba.sdk.android.httpdns.p099h.C4334a;
import com.alibaba.sdk.android.httpdns.p099h.C4336c;
import com.alibaba.sdk.android.httpdns.p107p.C4398c;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4326b implements InterfaceC4316d {

    /* renamed from: a */
    private float f9117a;

    /* renamed from: a */
    private final Context f9119a;

    /* renamed from: a */
    private final C4313a f9121a;

    /* renamed from: a */
    private C4314b f9122a;

    /* renamed from: a */
    private final C4315c f9123a;

    /* renamed from: a */
    private C4334a f9124a;

    /* renamed from: a */
    private C4336c f9125a;

    /* renamed from: a */
    private final String f9126a;

    /* renamed from: b */
    private C4314b f9129b;

    /* renamed from: b */
    private boolean f9132b;

    /* renamed from: c */
    private String f9133c;

    /* renamed from: d */
    private String f9136d;

    /* renamed from: a */
    private boolean f9128a = true;

    /* renamed from: b */
    private String f9130b = "http://";

    /* renamed from: a */
    private int f9118a = 2000;

    /* renamed from: c */
    private boolean f9135c = false;

    /* renamed from: d */
    private boolean f9137d = false;

    /* renamed from: e */
    private boolean f9139e = false;

    /* renamed from: a */
    private HttpDnsSettings.NetworkDetector f9120a = null;

    /* renamed from: a */
    protected ExecutorService f9127a = C4398c.m11721b();

    /* renamed from: b */
    protected ExecutorService f9131b = C4398c.m11724e();

    /* renamed from: c */
    protected ExecutorService f9134c = C4398c.m11719a();

    /* renamed from: e */
    private String f9138e = m11409a();

    /* renamed from: a */
    public float m11411a() {
        return this.f9117a;
    }

    /* renamed from: b */
    public C4314b m11430b() {
        return this.f9122a;
    }

    /* renamed from: c */
    public String m11435c() {
        return this.f9136d;
    }

    /* renamed from: d */
    public String m11439d() {
        return this.f9133c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4326b c4326b = (C4326b) obj;
            if (this.f9128a == c4326b.f9128a && this.f9118a == c4326b.f9118a && this.f9132b == c4326b.f9132b && this.f9135c == c4326b.f9135c && this.f9137d == c4326b.f9137d && CommonUtil.equals(this.f9119a, c4326b.f9119a) && CommonUtil.equals(this.f9122a, c4326b.f9122a) && CommonUtil.equals(this.f9129b, c4326b.f9129b) && CommonUtil.equals(this.f9123a, c4326b.f9123a) && CommonUtil.equals(this.f9126a, c4326b.f9126a) && CommonUtil.equals(this.f9130b, c4326b.f9130b) && CommonUtil.equals(this.f9133c, c4326b.f9133c) && CommonUtil.equals(this.f9121a, c4326b.f9121a) && CommonUtil.equals(this.f9127a, c4326b.f9127a) && CommonUtil.equals(this.f9131b, c4326b.f9131b) && CommonUtil.equals(this.f9134c, c4326b.f9134c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public int m11412a() {
        return this.f9118a;
    }

    /* renamed from: b */
    public String m11431b() {
        return this.f9126a;
    }

    /* renamed from: c */
    public ExecutorService m11436c() {
        return this.f9127a;
    }

    /* renamed from: d */
    public boolean m11440d() {
        return this.f9137d;
    }

    /* renamed from: e */
    public String m11441e() {
        return this.f9130b;
    }

    /* renamed from: f */
    public String m11442f() {
        return this.f9138e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9119a, Boolean.valueOf(this.f9128a), this.f9122a, this.f9129b, this.f9123a, this.f9126a, this.f9130b, this.f9133c, Integer.valueOf(this.f9118a), Boolean.valueOf(this.f9132b), Boolean.valueOf(this.f9135c), Boolean.valueOf(this.f9137d), this.f9121a, this.f9127a, this.f9131b, this.f9134c});
    }

    public C4326b(Context context, String str, String str2) {
        this.f9119a = context;
        this.f9126a = str;
        String strM11410a = m11410a(str);
        this.f9133c = strM11410a;
        this.f9122a = C4322f.m11394a(strM11410a);
        this.f9129b = C4322f.m11395b(this.f9133c);
        this.f9123a = new C4315c(this, this.f9122a.m11367b(), this.f9122a.m11366b(), this.f9122a.m11365a(), this.f9122a.m11364a());
        this.f9124a = new C4334a();
        C4313a c4313a = new C4313a();
        c4313a.m11357a(context, this);
        this.f9121a = c4313a;
        this.f9125a = new C4336c(this, str2);
    }

    /* renamed from: a */
    public Context m11413a() {
        return this.f9119a;
    }

    /* renamed from: b */
    public ExecutorService m11432b() {
        return this.f9131b;
    }

    /* renamed from: c */
    public void m11437c(boolean z11) {
        if (this.f9128a != z11) {
            this.f9128a = z11;
            m11420a();
        }
    }

    /* renamed from: a */
    public HttpDnsSettings.NetworkDetector m11414a() {
        return this.f9120a;
    }

    /* renamed from: b */
    public void m11433b(boolean z11) {
        this.f9139e = z11;
    }

    /* renamed from: c */
    public boolean m11438c() {
        return (!this.f9128a || this.f9132b || this.f9135c) ? false : true;
    }

    /* renamed from: a */
    public C4314b m11415a() {
        return this.f9129b;
    }

    /* renamed from: b */
    public boolean m11434b() {
        return this.f9139e;
    }

    /* renamed from: a */
    public C4315c m11416a() {
        return this.f9123a;
    }

    /* renamed from: a */
    public C4334a m11417a() {
        return this.f9124a;
    }

    /* renamed from: a */
    public C4336c m11418a() {
        return this.f9125a;
    }

    /* renamed from: a */
    private String m11409a() {
        String str;
        try {
            str = this.f9119a.getPackageManager().getPackageInfo(this.f9119a.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "unknown";
        }
        return Build.BRAND + "/" + Build.MODEL + ";Android/" + Build.VERSION.RELEASE + ";" + this.f9119a.getPackageName() + "/" + str + ";HTTPDNS/2.5.0";
    }

    /* renamed from: a */
    private String m11410a(String str) {
        InitConfig initConfig = InitConfig.getInitConfig(str);
        return initConfig == null ? "" : CommonUtil.fixRegion(initConfig.getRegion());
    }

    /* renamed from: a */
    public ExecutorService m11419a() {
        return this.f9134c;
    }

    /* renamed from: a */
    public void m11420a() {
        C4313a c4313a = this.f9121a;
        if (c4313a != null) {
            c4313a.m11358b(this.f9119a, this);
        }
    }

    /* renamed from: a */
    public void m11421a(float f11) {
        if (this.f9117a != f11) {
            this.f9117a = f11;
            m11420a();
        }
    }

    /* renamed from: a */
    public void m11422a(int i11) {
        if (this.f9118a != i11) {
            this.f9118a = i11;
            m11420a();
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11371a(SharedPreferences.Editor editor) {
        editor.putBoolean("enable", this.f9128a);
        editor.putFloat("observable_bench_marks", this.f9117a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11372a(SharedPreferences sharedPreferences) {
        this.f9128a = sharedPreferences.getBoolean("enable", true);
        this.f9117a = sharedPreferences.getFloat("observable_bench_marks", -1.0f);
    }

    /* renamed from: a */
    public void m11423a(HttpDnsSettings.NetworkDetector networkDetector) {
        this.f9120a = networkDetector;
    }

    /* renamed from: a */
    public void m11424a(String str) {
        this.f9136d = str;
    }

    /* renamed from: a */
    public void m11425a(boolean z11) {
        this.f9132b = z11;
    }

    /* renamed from: a */
    public boolean m11426a() {
        return this.f9122a.m11360a(this.f9123a);
    }

    /* renamed from: a */
    public boolean m11427a(String str) {
        if (this.f9133c.equals(str)) {
            return false;
        }
        this.f9133c = str;
        this.f9122a = C4322f.m11394a(str);
        this.f9129b = C4322f.m11395b(this.f9133c);
        this.f9123a.m11380b(this.f9133c, this.f9122a.m11367b(), this.f9122a.m11366b(), this.f9122a.m11365a(), this.f9122a.m11364a());
        return true;
    }

    /* renamed from: a */
    public boolean m11428a(boolean z11) {
        String str = this.f9130b;
        this.f9130b = z11 ? "https://" : "http://";
        if (!this.f9130b.equals(str)) {
            m11420a();
        }
        return !this.f9130b.equals(str);
    }

    /* renamed from: a */
    public InterfaceC4316d[] m11429a() {
        return new InterfaceC4316d[]{this, this.f9123a, this.f9124a};
    }
}
