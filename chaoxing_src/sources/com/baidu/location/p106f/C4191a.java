package com.baidu.location.p106f;

import com.alipay.sdk.app.PayTask;

/* renamed from: com.baidu.location.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4191a {

    /* renamed from: a */
    public int f9666a;

    /* renamed from: b */
    public long f9667b;

    /* renamed from: c */
    public int f9668c;

    /* renamed from: d */
    public int f9669d;

    /* renamed from: e */
    public int f9670e;

    /* renamed from: f */
    public int f9671f;

    /* renamed from: g */
    public long f9672g;

    /* renamed from: h */
    public int f9673h;

    /* renamed from: i */
    public char f9674i;

    /* renamed from: j */
    public int f9675j;

    /* renamed from: k */
    public boolean f9676k;

    /* renamed from: l */
    public int f9677l;

    /* renamed from: m */
    public int f9678m;

    /* renamed from: n */
    public String f9679n;

    /* renamed from: o */
    public String f9680o;

    /* renamed from: p */
    public String f9681p;

    /* renamed from: q */
    public boolean f9682q;

    public C4191a() {
        this.f9666a = -1;
        this.f9667b = -1L;
        this.f9668c = -1;
        this.f9669d = -1;
        this.f9670e = Integer.MAX_VALUE;
        this.f9671f = Integer.MAX_VALUE;
        this.f9672g = 0L;
        this.f9673h = -1;
        this.f9674i = '0';
        this.f9675j = Integer.MAX_VALUE;
        this.f9676k = false;
        this.f9677l = 0;
        this.f9678m = 0;
        this.f9679n = null;
        this.f9680o = null;
        this.f9681p = null;
        this.f9682q = false;
        this.f9672g = System.currentTimeMillis();
    }

    /* renamed from: a */
    public boolean m10201a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = this.f9672g;
        return jCurrentTimeMillis - j9 > 0 && jCurrentTimeMillis - j9 < PayTask.f7964j;
    }

    public C4191a(int i9, long j9, int i10, int i11, int i12, char c10, int i13) {
        this.f9670e = Integer.MAX_VALUE;
        this.f9671f = Integer.MAX_VALUE;
        this.f9672g = 0L;
        this.f9675j = Integer.MAX_VALUE;
        this.f9676k = false;
        this.f9677l = 0;
        this.f9678m = 0;
        this.f9679n = null;
        this.f9680o = null;
        this.f9681p = null;
        this.f9682q = false;
        this.f9666a = i9;
        this.f9667b = j9;
        this.f9668c = i10;
        this.f9669d = i11;
        this.f9673h = i12;
        this.f9674i = c10;
        this.f9672g = System.currentTimeMillis();
        this.f9675j = i13;
    }

    /* renamed from: a */
    public boolean m10202a(C4191a c4191a) {
        if (this.f9666a != c4191a.f9666a || this.f9667b != c4191a.f9667b || this.f9669d != c4191a.f9669d || this.f9668c != c4191a.f9668c) {
            return false;
        }
        String str = this.f9680o;
        if (str == null || !str.equals(c4191a.f9680o)) {
            return this.f9680o == null && c4191a.f9680o == null;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m10203b() {
        return this.f9666a > -1 && this.f9667b > 0;
    }

    /* renamed from: c */
    public boolean m10204c() {
        return this.f9666a == -1 && this.f9667b == -1 && this.f9669d == -1 && this.f9668c == -1;
    }

    /* renamed from: d */
    public boolean m10205d() {
        return this.f9666a > -1 && this.f9667b > -1 && this.f9669d == -1 && this.f9668c == -1;
    }

    /* renamed from: e */
    public boolean m10206e() {
        return this.f9666a > -1 && this.f9667b > -1 && this.f9669d > -1 && this.f9668c > -1;
    }

    public C4191a(C4191a c4191a) {
        this(c4191a.f9666a, c4191a.f9667b, c4191a.f9668c, c4191a.f9669d, c4191a.f9673h, c4191a.f9674i, c4191a.f9675j);
        this.f9672g = c4191a.f9672g;
        this.f9679n = c4191a.f9679n;
        this.f9677l = c4191a.f9677l;
        this.f9681p = c4191a.f9681p;
        this.f9678m = c4191a.f9678m;
        this.f9680o = c4191a.f9680o;
    }
}
