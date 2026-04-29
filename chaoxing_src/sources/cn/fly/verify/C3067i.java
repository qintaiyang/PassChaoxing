package cn.fly.verify;

import android.app.Activity;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.p055ui.component.LoginAdapter;

/* renamed from: cn.fly.verify.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3067i {

    /* renamed from: a */
    private static C3067i f4871a;

    /* renamed from: b */
    private String f4872b;

    /* renamed from: c */
    private C3040a f4873c;

    /* renamed from: d */
    private UiSettings f4874d;

    /* renamed from: e */
    private LandUiSettings f4875e;

    /* renamed from: f */
    private String f4876f;

    /* renamed from: g */
    private Class<? extends LoginAdapter> f4877g;

    /* renamed from: j */
    private int f4880j;

    /* renamed from: l */
    private Activity f4882l;

    /* renamed from: p */
    private boolean f4886p;

    /* renamed from: h */
    private volatile boolean f4878h = true;

    /* renamed from: i */
    private boolean f4879i = false;

    /* renamed from: k */
    private boolean f4881k = true;

    /* renamed from: m */
    private boolean f4883m = true;

    /* renamed from: n */
    private boolean f4884n = true;

    /* renamed from: o */
    private boolean f4885o = true;

    /* renamed from: a */
    public static C3067i m5558a() {
        if (f4871a == null) {
            synchronized (C3067i.class) {
                try {
                    if (f4871a == null) {
                        f4871a = new C3067i();
                    }
                } finally {
                }
            }
        }
        return f4871a;
    }

    /* renamed from: b */
    public C3040a m5567b() {
        return this.f4873c;
    }

    /* renamed from: c */
    public UiSettings m5570c() {
        return this.f4874d;
    }

    /* renamed from: d */
    public LandUiSettings m5572d() {
        return this.f4875e;
    }

    /* renamed from: e */
    public String m5574e() {
        return this.f4876f;
    }

    /* renamed from: f */
    public Class<? extends LoginAdapter> m5576f() {
        return this.f4877g;
    }

    /* renamed from: a */
    public void m5559a(int i9) {
        this.f4880j = i9;
    }

    /* renamed from: b */
    public void m5568b(int i9) {
        String str;
        C3051ak.m5477a().m5478a(i9);
        if (i9 == 1) {
            str = "CMCC";
        } else if (i9 == 2) {
            str = "CUCC";
        } else if (i9 != 3) {
            return;
        } else {
            str = "CTCC";
        }
        this.f4872b = str;
    }

    /* renamed from: c */
    public void m5571c(boolean z9) {
        this.f4881k = z9;
    }

    /* renamed from: d */
    public void m5573d(boolean z9) {
        this.f4884n = z9;
    }

    /* renamed from: e */
    public void m5575e(boolean z9) {
        this.f4885o = z9;
    }

    /* renamed from: f */
    public void m5577f(boolean z9) {
        this.f4886p = z9;
    }

    /* renamed from: g */
    public boolean m5578g() {
        return this.f4878h;
    }

    /* renamed from: h */
    public boolean m5579h() {
        return this.f4879i;
    }

    /* renamed from: i */
    public int m5580i() {
        return this.f4880j;
    }

    /* renamed from: j */
    public String m5581j() {
        return this.f4872b;
    }

    /* renamed from: k */
    public boolean m5582k() {
        return this.f4881k;
    }

    /* renamed from: l */
    public Activity m5583l() {
        return this.f4882l;
    }

    /* renamed from: m */
    public boolean m5584m() {
        return this.f4884n;
    }

    /* renamed from: n */
    public boolean m5585n() {
        return this.f4885o;
    }

    /* renamed from: o */
    public boolean m5586o() {
        return this.f4886p;
    }

    private C3067i() {
    }

    /* renamed from: a */
    public void m5560a(Activity activity) {
        this.f4882l = activity;
    }

    /* renamed from: b */
    public void m5569b(boolean z9) {
        this.f4879i = z9;
    }

    /* renamed from: a */
    public void m5561a(C3040a c3040a) {
        this.f4873c = c3040a;
    }

    /* renamed from: a */
    public void m5562a(LandUiSettings landUiSettings) {
        this.f4875e = landUiSettings;
    }

    /* renamed from: a */
    public void m5563a(UiSettings uiSettings) {
        this.f4874d = uiSettings;
    }

    /* renamed from: a */
    public void m5564a(Class<? extends LoginAdapter> cls) {
        this.f4877g = cls;
    }

    /* renamed from: a */
    public void m5565a(String str) {
        this.f4876f = str;
    }

    /* renamed from: a */
    public void m5566a(boolean z9) {
        this.f4878h = z9;
    }
}
