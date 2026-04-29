package p559ez;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.download.C28841g;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32918c {

    /* renamed from: a */
    public final int f126829a;

    /* renamed from: b */
    public final String f126830b;

    /* renamed from: c */
    public String f126831c;

    /* renamed from: d */
    @NonNull
    public final File f126832d;

    /* renamed from: e */
    @Nullable
    public File f126833e;

    /* renamed from: f */
    public final C28841g.a f126834f;

    /* renamed from: g */
    public final List<C32916a> f126835g = new ArrayList();

    /* renamed from: h */
    public final boolean f126836h;

    /* renamed from: i */
    public boolean f126837i;

    public C32918c(int i11, @NonNull String str, @NonNull File file, @Nullable String str2) {
        this.f126829a = i11;
        this.f126830b = str;
        this.f126832d = file;
        if (C28829c.m115087u(str2)) {
            this.f126834f = new C28841g.a();
            this.f126836h = true;
        } else {
            this.f126834f = new C28841g.a(str2);
            this.f126836h = false;
            this.f126833e = new File(file, str2);
        }
    }

    /* renamed from: a */
    public void m133871a(C32916a c32916a) {
        this.f126835g.add(c32916a);
    }

    /* renamed from: b */
    public C32918c m133872b() {
        C32918c c32918c = new C32918c(this.f126829a, this.f126830b, this.f126832d, this.f126834f.m115220a(), this.f126836h);
        c32918c.f126837i = this.f126837i;
        Iterator<C32916a> it = this.f126835g.iterator();
        while (it.hasNext()) {
            c32918c.f126835g.add(it.next().m133858a());
        }
        return c32918c;
    }

    /* renamed from: c */
    public C32918c m133873c(int i11) {
        C32918c c32918c = new C32918c(i11, this.f126830b, this.f126832d, this.f126834f.m115220a(), this.f126836h);
        c32918c.f126837i = this.f126837i;
        Iterator<C32916a> it = this.f126835g.iterator();
        while (it.hasNext()) {
            c32918c.f126835g.add(it.next().m133858a());
        }
        return c32918c;
    }

    /* renamed from: d */
    public C32918c m133874d(int i11, String str) {
        C32918c c32918c = new C32918c(i11, str, this.f126832d, this.f126834f.m115220a(), this.f126836h);
        c32918c.f126837i = this.f126837i;
        Iterator<C32916a> it = this.f126835g.iterator();
        while (it.hasNext()) {
            c32918c.f126835g.add(it.next().m133858a());
        }
        return c32918c;
    }

    /* renamed from: e */
    public C32916a m133875e(int i11) {
        return this.f126835g.get(i11);
    }

    /* renamed from: f */
    public int m133876f() {
        return this.f126835g.size();
    }

    @Nullable
    /* renamed from: g */
    public String m133877g() {
        return this.f126831c;
    }

    @Nullable
    /* renamed from: h */
    public File m133878h() {
        String strM115220a = this.f126834f.m115220a();
        if (strM115220a == null) {
            return null;
        }
        if (this.f126833e == null) {
            this.f126833e = new File(this.f126832d, strM115220a);
        }
        return this.f126833e;
    }

    @Nullable
    /* renamed from: i */
    public String m133879i() {
        return this.f126834f.m115220a();
    }

    /* renamed from: j */
    public C28841g.a m133880j() {
        return this.f126834f;
    }

    /* renamed from: k */
    public int m133881k() {
        return this.f126829a;
    }

    /* renamed from: m */
    public long m133883m() {
        Object[] array = this.f126835g.toArray();
        long jM133860c = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof C32916a) {
                    jM133860c += ((C32916a) obj).m133860c();
                }
            }
        }
        return jM133860c;
    }

    /* renamed from: n */
    public String m133884n() {
        return this.f126830b;
    }

    /* renamed from: o */
    public boolean m133885o() {
        return this.f126837i;
    }

    /* renamed from: p */
    public boolean m133886p(int i11) {
        return i11 == this.f126835g.size() - 1;
    }

    /* renamed from: q */
    public boolean m133887q(C28854g c28854g) {
        if (!this.f126832d.equals(c28854g.mo115044d()) || !this.f126830b.equals(c28854g.mo115046h())) {
            return false;
        }
        String strMo115042b = c28854g.mo115042b();
        if (strMo115042b != null && strMo115042b.equals(this.f126834f.m115220a())) {
            return true;
        }
        if (this.f126836h && c28854g.m115278R()) {
            return strMo115042b == null || strMo115042b.equals(this.f126834f.m115220a());
        }
        return false;
    }

    /* renamed from: r */
    public boolean m133888r() {
        return this.f126835g.size() == 1;
    }

    /* renamed from: s */
    public boolean m133889s() {
        return this.f126836h;
    }

    /* renamed from: t */
    public void m133890t() {
        this.f126835g.clear();
    }

    public String toString() {
        return "id[" + this.f126829a + "] url[" + this.f126830b + "] etag[" + this.f126831c + "] taskOnlyProvidedParentPath[" + this.f126836h + "] parent path[" + this.f126832d + "] filename[" + this.f126834f.m115220a() + "] block(s):" + this.f126835g.toString();
    }

    /* renamed from: u */
    public void m133891u() {
        this.f126835g.clear();
        this.f126831c = null;
    }

    /* renamed from: v */
    public void m133892v(C32918c c32918c) {
        this.f126835g.clear();
        this.f126835g.addAll(c32918c.f126835g);
    }

    /* renamed from: w */
    public void m133893w(boolean z11) {
        this.f126837i = z11;
    }

    /* renamed from: x */
    public void m133894x(String str) {
        this.f126831c = str;
    }

    /* renamed from: l */
    public long m133882l() {
        if (m133885o()) {
            return m133883m();
        }
        Object[] array = this.f126835g.toArray();
        long jM133859b = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof C32916a) {
                    jM133859b += ((C32916a) obj).m133859b();
                }
            }
        }
        return jM133859b;
    }

    public C32918c(int i11, @NonNull String str, @NonNull File file, @Nullable String str2, boolean z11) {
        this.f126829a = i11;
        this.f126830b = str;
        this.f126832d = file;
        if (C28829c.m115087u(str2)) {
            this.f126834f = new C28841g.a();
        } else {
            this.f126834f = new C28841g.a(str2);
        }
        this.f126836h = z11;
    }
}
