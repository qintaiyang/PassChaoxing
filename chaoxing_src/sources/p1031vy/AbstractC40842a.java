package p1031vy;

import android.app.NotificationManager;
import bz.C3035a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC40842a {

    /* renamed from: a */
    public int f148638a;

    /* renamed from: b */
    public int f148639b;

    /* renamed from: c */
    public int f148640c;

    /* renamed from: d */
    public String f148641d;

    /* renamed from: e */
    public String f148642e;

    /* renamed from: f */
    public int f148643f = 0;

    /* renamed from: g */
    public int f148644g = 0;

    /* renamed from: h */
    public NotificationManager f148645h;

    /* renamed from: r */
    public abstract void m165835r(boolean z11, int i11, boolean z12);

    /* renamed from: b */
    public String m165819b() {
        return this.f148642e;
    }

    /* renamed from: c */
    public int m165820c() {
        return this.f148638a;
    }

    /* renamed from: d */
    public int m165821d() {
        return this.f148644g;
    }

    /* renamed from: e */
    public NotificationManager m165822e() {
        if (this.f148645h == null) {
            this.f148645h = (NotificationManager) C3035a.m4776a().getSystemService("notification");
        }
        return this.f148645h;
    }

    /* renamed from: f */
    public int m165823f() {
        return this.f148639b;
    }

    /* renamed from: g */
    public int m165824g() {
        int i11 = this.f148643f;
        this.f148644g = i11;
        return i11;
    }

    /* renamed from: h */
    public String m165825h() {
        return this.f148641d;
    }

    /* renamed from: i */
    public int m165826i() {
        return this.f148640c;
    }

    /* renamed from: j */
    public boolean m165827j() {
        return this.f148644g != this.f148643f;
    }

    /* renamed from: k */
    public void m165828k(String str) {
        this.f148642e = str;
    }

    /* renamed from: l */
    public void m165829l(int i11) {
        this.f148638a = i11;
    }

    /* renamed from: m */
    public void m165830m(int i11) {
        this.f148639b = i11;
    }

    /* renamed from: n */
    public void m165831n(int i11) {
        this.f148643f = i11;
    }

    /* renamed from: o */
    public void m165832o(String str) {
        this.f148641d = str;
    }

    /* renamed from: p */
    public void m165833p(int i11) {
        this.f148640c = i11;
    }

    /* renamed from: s */
    public void m165836s(int i11, int i12) {
        this.f148639b = i11;
        this.f148640c = i12;
        m165834q(true);
    }

    /* renamed from: t */
    public void m165837t(int i11) {
        this.f148643f = i11;
    }

    public AbstractC40842a(int i11, String str, String str2) {
        this.f148638a = i11;
        this.f148641d = str;
        this.f148642e = str2;
    }

    /* renamed from: a */
    public void m165818a() {
        m165822e().cancel(this.f148638a);
    }

    /* renamed from: q */
    public void m165834q(boolean z11) {
        m165835r(m165827j(), m165824g(), z11);
    }
}
