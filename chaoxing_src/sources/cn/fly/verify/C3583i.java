package cn.fly.verify;

import android.app.Activity;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.p088ui.component.LoginAdapter;

/* renamed from: cn.fly.verify.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3583i {

    /* renamed from: a */
    private static C3583i f6578a;

    /* renamed from: b */
    private String f6579b;

    /* renamed from: c */
    private C3556a f6580c;

    /* renamed from: d */
    private UiSettings f6581d;

    /* renamed from: e */
    private LandUiSettings f6582e;

    /* renamed from: f */
    private String f6583f;

    /* renamed from: g */
    private Class<? extends LoginAdapter> f6584g;

    /* renamed from: j */
    private int f6587j;

    /* renamed from: l */
    private Activity f6589l;

    /* renamed from: p */
    private boolean f6593p;

    /* renamed from: h */
    private volatile boolean f6585h = true;

    /* renamed from: i */
    private boolean f6586i = false;

    /* renamed from: k */
    private boolean f6588k = true;

    /* renamed from: m */
    private boolean f6590m = true;

    /* renamed from: n */
    private boolean f6591n = true;

    /* renamed from: o */
    private boolean f6592o = true;

    /* renamed from: a */
    public static C3583i m8849a() {
        if (f6578a == null) {
            synchronized (C3583i.class) {
                try {
                    if (f6578a == null) {
                        f6578a = new C3583i();
                    }
                } finally {
                }
            }
        }
        return f6578a;
    }

    /* renamed from: b */
    public C3556a m8858b() {
        return this.f6580c;
    }

    /* renamed from: c */
    public UiSettings m8861c() {
        return this.f6581d;
    }

    /* renamed from: d */
    public LandUiSettings m8863d() {
        return this.f6582e;
    }

    /* renamed from: e */
    public String m8865e() {
        return this.f6583f;
    }

    /* renamed from: f */
    public Class<? extends LoginAdapter> m8867f() {
        return this.f6584g;
    }

    /* renamed from: a */
    public void m8850a(int i11) {
        this.f6587j = i11;
    }

    /* renamed from: b */
    public void m8859b(int i11) {
        String str;
        C3567ak.m8768a().m8769a(i11);
        if (i11 == 1) {
            str = "CMCC";
        } else if (i11 == 2) {
            str = "CUCC";
        } else if (i11 != 3) {
            return;
        } else {
            str = "CTCC";
        }
        this.f6579b = str;
    }

    /* renamed from: c */
    public void m8862c(boolean z11) {
        this.f6588k = z11;
    }

    /* renamed from: d */
    public void m8864d(boolean z11) {
        this.f6591n = z11;
    }

    /* renamed from: e */
    public void m8866e(boolean z11) {
        this.f6592o = z11;
    }

    /* renamed from: f */
    public void m8868f(boolean z11) {
        this.f6593p = z11;
    }

    /* renamed from: g */
    public boolean m8869g() {
        return this.f6585h;
    }

    /* renamed from: h */
    public boolean m8870h() {
        return this.f6586i;
    }

    /* renamed from: i */
    public int m8871i() {
        return this.f6587j;
    }

    /* renamed from: j */
    public String m8872j() {
        return this.f6579b;
    }

    /* renamed from: k */
    public boolean m8873k() {
        return this.f6588k;
    }

    /* renamed from: l */
    public Activity m8874l() {
        return this.f6589l;
    }

    /* renamed from: m */
    public boolean m8875m() {
        return this.f6591n;
    }

    /* renamed from: n */
    public boolean m8876n() {
        return this.f6592o;
    }

    /* renamed from: o */
    public boolean m8877o() {
        return this.f6593p;
    }

    private C3583i() {
    }

    /* renamed from: a */
    public void m8851a(Activity activity) {
        this.f6589l = activity;
    }

    /* renamed from: b */
    public void m8860b(boolean z11) {
        this.f6586i = z11;
    }

    /* renamed from: a */
    public void m8852a(C3556a c3556a) {
        this.f6580c = c3556a;
    }

    /* renamed from: a */
    public void m8853a(LandUiSettings landUiSettings) {
        this.f6582e = landUiSettings;
    }

    /* renamed from: a */
    public void m8854a(UiSettings uiSettings) {
        this.f6581d = uiSettings;
    }

    /* renamed from: a */
    public void m8855a(Class<? extends LoginAdapter> cls) {
        this.f6584g = cls;
    }

    /* renamed from: a */
    public void m8856a(String str) {
        this.f6583f = str;
    }

    /* renamed from: a */
    public void m8857a(boolean z11) {
        this.f6585h = z11;
    }
}
