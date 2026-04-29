package kg;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.util.C26117w;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35311b {

    /* renamed from: m */
    public static final int f133332m = 0;

    /* renamed from: n */
    public static final int f133333n = 1;

    /* renamed from: o */
    public static final int f133334o = 2;

    /* renamed from: a */
    public String f133335a;

    /* renamed from: b */
    public boolean f133336b;

    /* renamed from: c */
    public String f133337c;

    /* renamed from: d */
    public String f133338d;

    /* renamed from: e */
    public String f133339e;

    /* renamed from: f */
    public String f133340f;

    /* renamed from: g */
    public Resource f133341g;

    /* renamed from: h */
    public boolean f133342h;

    /* renamed from: i */
    public String f133343i;

    /* renamed from: j */
    public String f133344j;

    /* renamed from: k */
    public String f133345k = "";

    /* renamed from: l */
    public int f133346l;

    /* renamed from: a */
    public String m140631a() {
        return this.f133337c;
    }

    /* renamed from: b */
    public String m140632b() {
        return this.f133340f;
    }

    /* renamed from: c */
    public Resource m140633c() {
        return this.f133341g;
    }

    /* renamed from: d */
    public String m140634d() {
        return this.f133338d;
    }

    /* renamed from: e */
    public int m140635e() {
        return this.f133346l;
    }

    /* renamed from: f */
    public String m140636f() {
        return this.f133343i;
    }

    /* renamed from: g */
    public String m140637g() {
        return this.f133335a;
    }

    /* renamed from: h */
    public String m140638h() {
        if (this.f133342h) {
            return this.f133335a;
        }
        if (C26117w.m106867s(this.f133335a) || !this.f133335a.contains(C3734b.f7400h)) {
            return this.f133335a;
        }
        String str = this.f133335a;
        String strSubstring = str.substring(str.lastIndexOf(C3734b.f7400h) + 1, this.f133335a.length());
        this.f133345k = strSubstring;
        if (C0117a.m582d(strSubstring)) {
            return this.f133335a;
        }
        String str2 = this.f133335a;
        return str2.substring(0, str2.lastIndexOf(C3734b.f7400h));
    }

    /* renamed from: i */
    public String m140639i() {
        return this.f133339e;
    }

    /* renamed from: j */
    public String m140640j() {
        return this.f133345k;
    }

    /* renamed from: k */
    public String m140641k() {
        return this.f133344j;
    }

    /* renamed from: l */
    public boolean m140642l() {
        return this.f133342h;
    }

    /* renamed from: m */
    public boolean m140643m() {
        return this.f133336b;
    }

    /* renamed from: n */
    public void m140644n(String courseId) {
        this.f133337c = courseId;
    }

    /* renamed from: o */
    public void m140645o(String courseName) {
        this.f133340f = courseName;
    }

    /* renamed from: p */
    public void m140646p(Resource mCurrentResource) {
        this.f133341g = mCurrentResource;
    }

    /* renamed from: q */
    public void m140647q(String dataId) {
        this.f133338d = dataId;
    }

    /* renamed from: r */
    public void m140648r(boolean folder) {
        this.f133342h = folder;
    }

    /* renamed from: s */
    public void m140649s(int folderStatus) {
        this.f133346l = folderStatus;
    }

    /* renamed from: t */
    public void m140650t(String isOpen) {
        this.f133343i = isOpen;
        if (C26117w.m106865q(isOpen)) {
            this.f133343i = "0";
        }
    }

    /* renamed from: u */
    public void m140651u(String name) {
        this.f133335a = name;
    }

    /* renamed from: v */
    public void m140652v(boolean rename) {
        this.f133336b = rename;
    }

    /* renamed from: w */
    public void m140653w(String rootId) {
        this.f133339e = rootId;
    }

    /* renamed from: x */
    public void m140654x(String suffix) {
        this.f133345k = suffix;
    }

    /* renamed from: y */
    public void m140655y(String unitId) {
        this.f133344j = unitId;
    }
}
