package p734l5;

import android.content.Context;
import com.chaoxing.aicore.config.C5689c;
import com.chaoxing.aicore.recognize.C5872a;
import com.chaoxing.aicore.wakeup.C5940a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37324a {

    /* renamed from: e */
    public static final C37324a f137896e = new C37324a();

    /* renamed from: a */
    public final C5940a f137897a = new C5940a();

    /* renamed from: b */
    public final C5872a f137898b = new C5872a();

    /* renamed from: c */
    public final List<InterfaceC37327d> f137899c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final List<InterfaceC37325b> f137900d = new CopyOnWriteArrayList();

    /* renamed from: f */
    public static C37324a m153572f() {
        return f137896e;
    }

    /* renamed from: a */
    public void m153573a(InterfaceC37325b listener) {
        if (this.f137900d.contains(listener)) {
            return;
        }
        this.f137900d.add(listener);
    }

    /* renamed from: b */
    public void m153574b(InterfaceC37327d listener) {
        if (this.f137899c.contains(listener)) {
            return;
        }
        this.f137899c.add(listener);
    }

    /* renamed from: c */
    public void m153575c() {
        this.f137898b.m19687h();
    }

    /* renamed from: d */
    public void m153576d() {
        this.f137897a.m20224j();
    }

    /* renamed from: e */
    public void m153577e() {
        this.f137897a.m20223i();
    }

    /* renamed from: g */
    public boolean m153578g() {
        return this.f137897a.m20218d();
    }

    /* renamed from: i */
    public void m153580i(int code, String reason) {
        Iterator<InterfaceC37325b> it = this.f137900d.iterator();
        while (it.hasNext()) {
            it.next().mo20704b(code, reason);
        }
        m153579h();
    }

    /* renamed from: j */
    public void m153581j(String text, boolean isEnd) {
        Iterator<InterfaceC37325b> it = this.f137900d.iterator();
        while (it.hasNext()) {
            it.next().mo20703a(text, isEnd);
        }
    }

    /* renamed from: k */
    public void m153582k(int db2) {
        Iterator<InterfaceC37325b> it = this.f137900d.iterator();
        while (it.hasNext()) {
            it.next().mo20705c(db2);
        }
    }

    /* renamed from: l */
    public void m153583l() {
        this.f137897a.m20221g(false);
        if (this.f137898b.m19690k()) {
            return;
        }
        Iterator<InterfaceC37327d> it = this.f137899c.iterator();
        while (it.hasNext()) {
            it.next().mo94012a();
        }
    }

    /* renamed from: m */
    public void m153584m(InterfaceC37325b listener) {
        this.f137900d.remove(listener);
    }

    /* renamed from: n */
    public void m153585n(InterfaceC37327d listener) {
        this.f137899c.remove(listener);
    }

    /* renamed from: o */
    public void m153586o(Context context, C5689c mediaConfig) {
        this.f137898b.m19693n(context, mediaConfig);
    }

    /* renamed from: p */
    public void m153587p(Context context, C5689c mediaConfig) {
        this.f137897a.m20222h(context, mediaConfig);
    }

    /* renamed from: q */
    public void m153588q() {
        this.f137898b.m19694o();
    }

    /* renamed from: r */
    public void m153589r() {
        this.f137898b.m19695p();
    }

    /* renamed from: h */
    public void m153579h() {
        m153589r();
        Iterator<InterfaceC37325b> it = this.f137900d.iterator();
        while (it.hasNext()) {
            it.next().mo153590d();
        }
    }
}
