package p1028vv;

import android.content.ClipData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40809b {

    /* renamed from: d */
    public static final C40809b f148583d = new C40809b();

    /* renamed from: a */
    public C40808a f148584a;

    /* renamed from: b */
    public boolean f148585b;

    /* renamed from: c */
    public C40808a f148586c = new C40808a();

    /* renamed from: i */
    public void m165765i(C40808a data) {
        this.f148585b = false;
        m165759b();
        C6335d.m22919d().mo22935D("单选剪切板add = " + data.m165754e());
        this.f148584a = data;
    }

    /* renamed from: j */
    public void m165766j(C40808a data) {
        this.f148585b = true;
        m165758a();
        if (data == null || data.m165753d() <= 0) {
            return;
        }
        m165760c();
        this.f148586c.m165750a(data.m165752c(0));
        this.f148586c.m165755i(data.m165754e());
        C6335d.m22919d().mo22935D("多选剪切板add = " + data.m165754e());
    }

    /* renamed from: d */
    public static C40809b m165757d() {
        return f148583d;
    }

    /* renamed from: a */
    public void m165758a() {
        C40808a c40808a = this.f148584a;
        if (c40808a != null) {
            c40808a.m165751b();
        }
    }

    /* renamed from: b */
    public void m165759b() {
        C40808a c40808a = this.f148586c;
        if (c40808a != null) {
            c40808a.m165751b();
        }
    }

    /* renamed from: e */
    public C40808a m165761e() {
        return this.f148584a;
    }

    /* renamed from: f */
    public C40808a m165762f() {
        return this.f148586c;
    }

    /* renamed from: g */
    public boolean m165763g() {
        return this.f148585b && this.f148586c.m165753d() > 0;
    }

    /* renamed from: h */
    public boolean m165764h() {
        C40808a c40808a = this.f148584a;
        return c40808a == null || c40808a.m165753d() == 0;
    }

    /* renamed from: c */
    public void m165760c() {
        C32778a.m133243c(C8104e.m30969l().m30979m()).m133251i(ClipData.newPlainText("attachment", "不支持在此处粘贴附件"));
    }
}
