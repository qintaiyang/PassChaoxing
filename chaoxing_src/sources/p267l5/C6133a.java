package p267l5;

import android.content.Context;
import com.chaoxing.aicore.config.C5163c;
import com.chaoxing.aicore.recognize.C5346a;
import com.chaoxing.aicore.wakeup.C5414a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6133a {

    /* renamed from: e */
    public static final C6133a f19020e = new C6133a();

    /* renamed from: a */
    public final C5414a f19021a = new C5414a();

    /* renamed from: b */
    public final C5346a f19022b = new C5346a();

    /* renamed from: c */
    public final List<InterfaceC6136d> f19023c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final List<InterfaceC6134b> f19024d = new CopyOnWriteArrayList();

    /* renamed from: f */
    public static C6133a m20597f() {
        return f19020e;
    }

    /* renamed from: a */
    public void m20598a(InterfaceC6134b listener) {
        if (this.f19024d.contains(listener)) {
            return;
        }
        this.f19024d.add(listener);
    }

    /* renamed from: b */
    public void m20599b(InterfaceC6136d listener) {
        if (this.f19023c.contains(listener)) {
            return;
        }
        this.f19023c.add(listener);
    }

    /* renamed from: c */
    public void m20600c() {
        this.f19022b.m16427h();
    }

    /* renamed from: d */
    public void m20601d() {
        this.f19021a.m16965j();
    }

    /* renamed from: e */
    public void m20602e() {
        this.f19021a.m16964i();
    }

    /* renamed from: g */
    public boolean m20603g() {
        return this.f19021a.m16959d();
    }

    /* renamed from: i */
    public void m20605i(int code, String reason) {
        Iterator<InterfaceC6134b> it = this.f19024d.iterator();
        while (it.hasNext()) {
            it.next().mo17445b(code, reason);
        }
        m20604h();
    }

    /* renamed from: j */
    public void m20606j(String text, boolean isEnd) {
        Iterator<InterfaceC6134b> it = this.f19024d.iterator();
        while (it.hasNext()) {
            it.next().mo17444a(text, isEnd);
        }
    }

    /* renamed from: k */
    public void m20607k(int db) {
        Iterator<InterfaceC6134b> it = this.f19024d.iterator();
        while (it.hasNext()) {
            it.next().mo17446c(db);
        }
    }

    /* renamed from: l */
    public void m20608l() {
        this.f19021a.m16962g(false);
        if (this.f19022b.m16430k()) {
            return;
        }
        Iterator<InterfaceC6136d> it = this.f19023c.iterator();
        while (it.hasNext()) {
            it.next().m20616a();
        }
    }

    /* renamed from: m */
    public void m20609m(InterfaceC6134b listener) {
        this.f19024d.remove(listener);
    }

    /* renamed from: n */
    public void m20610n(InterfaceC6136d listener) {
        this.f19023c.remove(listener);
    }

    /* renamed from: o */
    public void m20611o(Context context, C5163c mediaConfig) {
        this.f19022b.m16433n(context, mediaConfig);
    }

    /* renamed from: p */
    public void m20612p(Context context, C5163c mediaConfig) {
        this.f19021a.m16963h(context, mediaConfig);
    }

    /* renamed from: q */
    public void m20613q() {
        this.f19022b.m16434o();
    }

    /* renamed from: r */
    public void m20614r() {
        this.f19022b.m16435p();
    }

    /* renamed from: h */
    public void m20604h() {
        m20614r();
        Iterator<InterfaceC6134b> it = this.f19024d.iterator();
        while (it.hasNext()) {
            it.next().mo20615d();
        }
    }
}
