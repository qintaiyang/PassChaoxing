package p802o5;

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
public class C38095b {

    /* renamed from: d */
    public static final int f140679d = 3;

    /* renamed from: e */
    public static final C38095b f140680e = new C38095b();

    /* renamed from: a */
    public final ArrayDeque<C38096c> f140681a = new ArrayDeque<>();

    /* renamed from: b */
    public final Map<C38096c, C38097d> f140682b = new HashMap();

    /* renamed from: c */
    public final List<InterfaceC38094a> f140683c = new CopyOnWriteArrayList();

    /* renamed from: e */
    public static C38095b m156824e() {
        return f140680e;
    }

    /* renamed from: a */
    public void m156825a(InterfaceC38094a callback) {
        if (this.f140683c.contains(callback)) {
            return;
        }
        this.f140683c.add(callback);
    }

    /* renamed from: b */
    public void m156826b(@NonNull String url) {
        C38097d c38097dRemove;
        C38096c c38096c = new C38096c(url);
        if (this.f140681a.contains(c38096c)) {
            this.f140681a.remove();
            return;
        }
        for (C38096c c38096c2 : this.f140682b.keySet()) {
            if (c38096c.equals(c38096c2) && (c38097dRemove = this.f140682b.remove(c38096c2)) != null) {
                c38097dRemove.m156847a();
            }
        }
    }

    /* renamed from: c */
    public void m156827c() {
        this.f140681a.clear();
        Iterator<C38096c> it = this.f140682b.keySet().iterator();
        while (it.hasNext()) {
            C38097d c38097dRemove = this.f140682b.remove(it.next());
            if (c38097dRemove != null) {
                c38097dRemove.m156847a();
            }
        }
    }

    /* renamed from: d */
    public void m156828d(@NonNull String url, String dir, String name) {
        C38096c c38096c = new C38096c(url);
        c38096c.m156840d(dir);
        c38096c.m156841e(name);
        if (this.f140682b.size() == 3) {
            if (this.f140681a.contains(c38096c)) {
                return;
            }
            this.f140681a.add(c38096c);
        } else {
            if (this.f140682b.containsKey(c38096c)) {
                return;
            }
            m156836m(c38096c);
        }
    }

    /* renamed from: f */
    public boolean m156829f(String url) {
        C38096c c38096c = new C38096c(url);
        return this.f140682b.containsKey(c38096c) || this.f140681a.contains(c38096c);
    }

    /* renamed from: g */
    public void m156830g(C38096c param, int errCode, String msg) {
        this.f140682b.remove(param);
        m156835l();
        for (InterfaceC38094a interfaceC38094a : this.f140683c) {
            if (interfaceC38094a != null) {
                interfaceC38094a.mo20984d(param.m156839c(), errCode, msg);
            }
        }
    }

    /* renamed from: h */
    public void m156831h(C38096c param, long currentOffset, long totalLength) {
        long j11;
        long j12;
        for (InterfaceC38094a interfaceC38094a : this.f140683c) {
            if (interfaceC38094a != null) {
                j11 = currentOffset;
                j12 = totalLength;
                interfaceC38094a.mo20985e(param.m156839c(), j11, j12);
            } else {
                j11 = currentOffset;
                j12 = totalLength;
            }
            currentOffset = j11;
            totalLength = j12;
        }
    }

    /* renamed from: i */
    public void m156832i(C38096c param) {
        for (InterfaceC38094a interfaceC38094a : this.f140683c) {
            if (interfaceC38094a != null) {
                interfaceC38094a.mo20982a(param.m156839c());
            }
        }
    }

    /* renamed from: j */
    public void m156833j(C38096c param) {
        this.f140682b.remove(param);
        m156835l();
        for (InterfaceC38094a interfaceC38094a : this.f140683c) {
            if (interfaceC38094a != null) {
                interfaceC38094a.mo20983b(param.m156839c());
            }
        }
    }

    /* renamed from: k */
    public void m156834k(InterfaceC38094a callback) {
        this.f140683c.remove(callback);
    }

    /* renamed from: l */
    public final void m156835l() {
        C38096c c38096cPoll = this.f140681a.poll();
        if (c38096cPoll != null) {
            m156836m(c38096cPoll);
        }
    }

    /* renamed from: m */
    public final void m156836m(@NonNull C38096c param) {
        C38097d c38097d = new C38097d();
        c38097d.m156848b(param);
        this.f140682b.put(param, c38097d);
    }
}
