package com.alibaba.sdk.android.httpdns.p064f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.p061c.C3787a;
import com.alibaba.sdk.android.httpdns.p061c.C3788b;
import com.alibaba.sdk.android.httpdns.p061c.C3789c;
import com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d;
import com.alibaba.sdk.android.httpdns.p062d.C3796f;
import com.alibaba.sdk.android.httpdns.p066h.C3808a;
import com.alibaba.sdk.android.httpdns.p066h.C3810c;
import com.alibaba.sdk.android.httpdns.p074p.C3872c;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3800b implements InterfaceC3790d {

    /* renamed from: a */
    private float f7390a;

    /* renamed from: a */
    private final Context f7392a;

    /* renamed from: a */
    private final C3787a f7394a;

    /* renamed from: a */
    private C3788b f7395a;

    /* renamed from: a */
    private final C3789c f7396a;

    /* renamed from: a */
    private C3808a f7397a;

    /* renamed from: a */
    private C3810c f7398a;

    /* renamed from: a */
    private final String f7399a;

    /* renamed from: b */
    private C3788b f7402b;

    /* renamed from: b */
    private boolean f7405b;

    /* renamed from: c */
    private String f7406c;

    /* renamed from: d */
    private String f7409d;

    /* renamed from: a */
    private boolean f7401a = true;

    /* renamed from: b */
    private String f7403b = "http://";

    /* renamed from: a */
    private int f7391a = 2000;

    /* renamed from: c */
    private boolean f7408c = false;

    /* renamed from: d */
    private boolean f7410d = false;

    /* renamed from: e */
    private boolean f7412e = false;

    /* renamed from: a */
    private HttpDnsSettings.NetworkDetector f7393a = null;

    /* renamed from: a */
    protected ExecutorService f7400a = C3872c.m8439b();

    /* renamed from: b */
    protected ExecutorService f7404b = C3872c.m8442e();

    /* renamed from: c */
    protected ExecutorService f7407c = C3872c.m8437a();

    /* renamed from: e */
    private String f7411e = m8127a();

    /* renamed from: a */
    public float m8129a() {
        return this.f7390a;
    }

    /* renamed from: b */
    public C3788b m8148b() {
        return this.f7395a;
    }

    /* renamed from: c */
    public String m8153c() {
        return this.f7409d;
    }

    /* renamed from: d */
    public String m8157d() {
        return this.f7406c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3800b c3800b = (C3800b) obj;
            if (this.f7401a == c3800b.f7401a && this.f7391a == c3800b.f7391a && this.f7405b == c3800b.f7405b && this.f7408c == c3800b.f7408c && this.f7410d == c3800b.f7410d && CommonUtil.equals(this.f7392a, c3800b.f7392a) && CommonUtil.equals(this.f7395a, c3800b.f7395a) && CommonUtil.equals(this.f7402b, c3800b.f7402b) && CommonUtil.equals(this.f7396a, c3800b.f7396a) && CommonUtil.equals(this.f7399a, c3800b.f7399a) && CommonUtil.equals(this.f7403b, c3800b.f7403b) && CommonUtil.equals(this.f7406c, c3800b.f7406c) && CommonUtil.equals(this.f7394a, c3800b.f7394a) && CommonUtil.equals(this.f7400a, c3800b.f7400a) && CommonUtil.equals(this.f7404b, c3800b.f7404b) && CommonUtil.equals(this.f7407c, c3800b.f7407c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public int m8130a() {
        return this.f7391a;
    }

    /* renamed from: b */
    public String m8149b() {
        return this.f7399a;
    }

    /* renamed from: c */
    public ExecutorService m8154c() {
        return this.f7400a;
    }

    /* renamed from: d */
    public boolean m8158d() {
        return this.f7410d;
    }

    /* renamed from: e */
    public String m8159e() {
        return this.f7403b;
    }

    /* renamed from: f */
    public String m8160f() {
        return this.f7411e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7392a, Boolean.valueOf(this.f7401a), this.f7395a, this.f7402b, this.f7396a, this.f7399a, this.f7403b, this.f7406c, Integer.valueOf(this.f7391a), Boolean.valueOf(this.f7405b), Boolean.valueOf(this.f7408c), Boolean.valueOf(this.f7410d), this.f7394a, this.f7400a, this.f7404b, this.f7407c});
    }

    public C3800b(Context context, String str, String str2) {
        this.f7392a = context;
        this.f7399a = str;
        String strM8128a = m8128a(str);
        this.f7406c = strM8128a;
        this.f7395a = C3796f.m8112a(strM8128a);
        this.f7402b = C3796f.m8113b(this.f7406c);
        this.f7396a = new C3789c(this, this.f7395a.m8085b(), this.f7395a.m8084b(), this.f7395a.m8083a(), this.f7395a.m8082a());
        this.f7397a = new C3808a();
        C3787a c3787a = new C3787a();
        c3787a.m8075a(context, this);
        this.f7394a = c3787a;
        this.f7398a = new C3810c(this, str2);
    }

    /* renamed from: a */
    public Context m8131a() {
        return this.f7392a;
    }

    /* renamed from: b */
    public ExecutorService m8150b() {
        return this.f7404b;
    }

    /* renamed from: c */
    public void m8155c(boolean z9) {
        if (this.f7401a != z9) {
            this.f7401a = z9;
            m8138a();
        }
    }

    /* renamed from: a */
    public HttpDnsSettings.NetworkDetector m8132a() {
        return this.f7393a;
    }

    /* renamed from: b */
    public void m8151b(boolean z9) {
        this.f7412e = z9;
    }

    /* renamed from: c */
    public boolean m8156c() {
        return (!this.f7401a || this.f7405b || this.f7408c) ? false : true;
    }

    /* renamed from: a */
    public C3788b m8133a() {
        return this.f7402b;
    }

    /* renamed from: b */
    public boolean m8152b() {
        return this.f7412e;
    }

    /* renamed from: a */
    public C3789c m8134a() {
        return this.f7396a;
    }

    /* renamed from: a */
    public C3808a m8135a() {
        return this.f7397a;
    }

    /* renamed from: a */
    public C3810c m8136a() {
        return this.f7398a;
    }

    /* renamed from: a */
    private String m8127a() {
        String str;
        try {
            str = this.f7392a.getPackageManager().getPackageInfo(this.f7392a.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "unknown";
        }
        return Build.BRAND + "/" + Build.MODEL + ";Android/" + Build.VERSION.RELEASE + C6273f.f19308b + this.f7392a.getPackageName() + "/" + str + ";HTTPDNS/2.5.0";
    }

    /* renamed from: a */
    private String m8128a(String str) {
        InitConfig initConfig = InitConfig.getInitConfig(str);
        return initConfig == null ? "" : CommonUtil.fixRegion(initConfig.getRegion());
    }

    /* renamed from: a */
    public ExecutorService m8137a() {
        return this.f7407c;
    }

    /* renamed from: a */
    public void m8138a() {
        C3787a c3787a = this.f7394a;
        if (c3787a != null) {
            c3787a.m8076b(this.f7392a, this);
        }
    }

    /* renamed from: a */
    public void m8139a(float f10) {
        if (this.f7390a != f10) {
            this.f7390a = f10;
            m8138a();
        }
    }

    /* renamed from: a */
    public void m8140a(int i9) {
        if (this.f7391a != i9) {
            this.f7391a = i9;
            m8138a();
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8089a(SharedPreferences.Editor editor) {
        editor.putBoolean("enable", this.f7401a);
        editor.putFloat("observable_bench_marks", this.f7390a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8090a(SharedPreferences sharedPreferences) {
        this.f7401a = sharedPreferences.getBoolean("enable", true);
        this.f7390a = sharedPreferences.getFloat("observable_bench_marks", -1.0f);
    }

    /* renamed from: a */
    public void m8141a(HttpDnsSettings.NetworkDetector networkDetector) {
        this.f7393a = networkDetector;
    }

    /* renamed from: a */
    public void m8142a(String str) {
        this.f7409d = str;
    }

    /* renamed from: a */
    public void m8143a(boolean z9) {
        this.f7405b = z9;
    }

    /* renamed from: a */
    public boolean m8144a() {
        return this.f7395a.m8078a(this.f7396a);
    }

    /* renamed from: a */
    public boolean m8145a(String str) {
        if (this.f7406c.equals(str)) {
            return false;
        }
        this.f7406c = str;
        this.f7395a = C3796f.m8112a(str);
        this.f7402b = C3796f.m8113b(this.f7406c);
        this.f7396a.m8098b(this.f7406c, this.f7395a.m8085b(), this.f7395a.m8084b(), this.f7395a.m8083a(), this.f7395a.m8082a());
        return true;
    }

    /* renamed from: a */
    public boolean m8146a(boolean z9) {
        String str = this.f7403b;
        this.f7403b = z9 ? "https://" : "http://";
        if (!this.f7403b.equals(str)) {
            m8138a();
        }
        return !this.f7403b.equals(str);
    }

    /* renamed from: a */
    public InterfaceC3790d[] m8147a() {
        return new InterfaceC3790d[]{this, this.f7396a, this.f7397a};
    }
}
