package p297o5;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6334b {

    /* renamed from: d */
    public static final int f19545d = 3;

    /* renamed from: e */
    public static final C6334b f19546e = new C6334b();

    /* renamed from: a */
    public final ArrayDeque<C6335c> f19547a = new ArrayDeque<>();

    /* renamed from: b */
    public final Map<C6335c, C6336d> f19548b = new HashMap();

    /* renamed from: c */
    public final List<InterfaceC6333a> f19549c = new CopyOnWriteArrayList();

    /* renamed from: e */
    public static C6334b m21117e() {
        return f19546e;
    }

    /* renamed from: a */
    public void m21118a(InterfaceC6333a callback) {
        if (this.f19549c.contains(callback)) {
            return;
        }
        this.f19549c.add(callback);
    }

    /* renamed from: b */
    public void m21119b(@NonNull String url) {
        C6336d c6336dRemove;
        C6335c c6335c = new C6335c(url);
        if (this.f19547a.contains(c6335c)) {
            this.f19547a.remove();
            return;
        }
        for (C6335c c6335c2 : this.f19548b.keySet()) {
            if (c6335c.equals(c6335c2) && (c6336dRemove = this.f19548b.remove(c6335c2)) != null) {
                c6336dRemove.m21140a();
            }
        }
    }

    /* renamed from: c */
    public void m21120c() {
        this.f19547a.clear();
        Iterator<C6335c> it = this.f19548b.keySet().iterator();
        while (it.hasNext()) {
            C6336d c6336dRemove = this.f19548b.remove(it.next());
            if (c6336dRemove != null) {
                c6336dRemove.m21140a();
            }
        }
    }

    /* renamed from: d */
    public void m21121d(@NonNull String url, String dir, String name) {
        C6335c c6335c = new C6335c(url);
        c6335c.m21133d(dir);
        c6335c.m21134e(name);
        if (this.f19548b.size() == 3) {
            if (this.f19547a.contains(c6335c)) {
                return;
            }
            this.f19547a.add(c6335c);
        } else {
            if (this.f19548b.containsKey(c6335c)) {
                return;
            }
            m21129m(c6335c);
        }
    }

    /* renamed from: f */
    public boolean m21122f(String url) {
        C6335c c6335c = new C6335c(url);
        return this.f19548b.containsKey(c6335c) || this.f19547a.contains(c6335c);
    }

    /* renamed from: g */
    public void m21123g(C6335c param, int errCode, String msg) {
        this.f19548b.remove(param);
        m21128l();
        for (InterfaceC6333a interfaceC6333a : this.f19549c) {
            if (interfaceC6333a != null) {
                interfaceC6333a.mo17730d(param.m21132c(), errCode, msg);
            }
        }
    }

    /* renamed from: h */
    public void m21124h(C6335c param, long currentOffset, long totalLength) {
        long j9;
        long j10;
        for (InterfaceC6333a interfaceC6333a : this.f19549c) {
            if (interfaceC6333a != null) {
                j9 = currentOffset;
                j10 = totalLength;
                interfaceC6333a.mo17731e(param.m21132c(), j9, j10);
            } else {
                j9 = currentOffset;
                j10 = totalLength;
            }
            currentOffset = j9;
            totalLength = j10;
        }
    }

    /* renamed from: i */
    public void m21125i(C6335c param) {
        for (InterfaceC6333a interfaceC6333a : this.f19549c) {
            if (interfaceC6333a != null) {
                interfaceC6333a.mo17728a(param.m21132c());
            }
        }
    }

    /* renamed from: j */
    public void m21126j(C6335c param) {
        this.f19548b.remove(param);
        m21128l();
        for (InterfaceC6333a interfaceC6333a : this.f19549c) {
            if (interfaceC6333a != null) {
                interfaceC6333a.mo17729b(param.m21132c());
            }
        }
    }

    /* renamed from: k */
    public void m21127k(InterfaceC6333a callback) {
        this.f19549c.remove(callback);
    }

    /* renamed from: l */
    public final void m21128l() {
        C6335c c6335cPoll = this.f19547a.poll();
        if (c6335cPoll != null) {
            m21129m(c6335cPoll);
        }
    }

    /* renamed from: m */
    public final void m21129m(@NonNull C6335c param) {
        C6336d c6336d = new C6336d();
        c6336d.m21141b(param);
        this.f19548b.put(param, c6336d);
    }
}
