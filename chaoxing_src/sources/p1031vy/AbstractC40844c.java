package p1031vy;

import com.liulishuo.filedownloader.AbstractC28813k;
import com.liulishuo.filedownloader.C28812j;
import com.liulishuo.filedownloader.InterfaceC28803a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vy.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC40844c extends AbstractC28813k {

    /* renamed from: a */
    public final C40843b f148647a;

    /* renamed from: n */
    public abstract AbstractC40842a m165848n(InterfaceC28803a interfaceC28803a);

    /* renamed from: p */
    public boolean m165850p(InterfaceC28803a interfaceC28803a) {
        return false;
    }

    /* renamed from: r */
    public boolean m165852r(InterfaceC28803a interfaceC28803a, AbstractC40842a abstractC40842a) {
        return false;
    }

    /* renamed from: l */
    public void m165846l(int i11) {
        InterfaceC28803a.b bVarM114846d;
        if (i11 == 0 || (bVarM114846d = C28812j.m114841f().m114846d(i11)) == null) {
            return;
        }
        m165847m(bVarM114846d.mo114767p());
    }

    /* renamed from: q */
    public C40843b m165851q() {
        return this.f148647a;
    }

    public AbstractC40844c(C40843b c40843b) {
        if (c40843b != null) {
            this.f148647a = c40843b;
            return;
        }
        throw new IllegalArgumentException("helper must not be null!");
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: b */
    public void mo114851b(InterfaceC28803a interfaceC28803a) {
        m165849o(interfaceC28803a);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: d */
    public void mo114852d(InterfaceC28803a interfaceC28803a, Throwable th2) {
        m165849o(interfaceC28803a);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: f */
    public void mo114827f(InterfaceC28803a interfaceC28803a, int i11, int i12) {
        m165849o(interfaceC28803a);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: g */
    public void mo114828g(InterfaceC28803a interfaceC28803a, int i11, int i12) {
        m165847m(interfaceC28803a);
        m165853s(interfaceC28803a);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: h */
    public void mo114829h(InterfaceC28803a interfaceC28803a, int i11, int i12) {
        m165854t(interfaceC28803a, i11, i12);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: i */
    public void mo114830i(InterfaceC28803a interfaceC28803a, Throwable th2, int i11, int i12) {
        super.mo114830i(interfaceC28803a, th2, i11, i12);
        m165853s(interfaceC28803a);
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: j */
    public void mo114854j(InterfaceC28803a interfaceC28803a) {
        super.mo114854j(interfaceC28803a);
        m165853s(interfaceC28803a);
    }

    /* renamed from: m */
    public void m165847m(InterfaceC28803a interfaceC28803a) {
        AbstractC40842a abstractC40842aM165848n;
        if (!m165850p(interfaceC28803a) && (abstractC40842aM165848n = m165848n(interfaceC28803a)) != null) {
            this.f148647a.m165838a(abstractC40842aM165848n);
        }
    }

    /* renamed from: o */
    public void m165849o(InterfaceC28803a interfaceC28803a) {
        if (!m165850p(interfaceC28803a)) {
            this.f148647a.m165844g(interfaceC28803a.getId(), interfaceC28803a.getStatus());
            AbstractC40842a abstractC40842aM165843f = this.f148647a.m165843f(interfaceC28803a.getId());
            if (!m165852r(interfaceC28803a, abstractC40842aM165843f) && abstractC40842aM165843f != null) {
                abstractC40842aM165843f.m165818a();
            }
        }
    }

    /* renamed from: s */
    public void m165853s(InterfaceC28803a interfaceC28803a) {
        if (m165850p(interfaceC28803a)) {
            return;
        }
        this.f148647a.m165844g(interfaceC28803a.getId(), interfaceC28803a.getStatus());
    }

    /* renamed from: t */
    public void m165854t(InterfaceC28803a interfaceC28803a, int i11, int i12) {
        if (m165850p(interfaceC28803a)) {
            return;
        }
        this.f148647a.m165845h(interfaceC28803a.getId(), interfaceC28803a.mo114723Q(), interfaceC28803a.mo114719M());
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: a */
    public void mo114850a(InterfaceC28803a interfaceC28803a) {
    }

    @Override // com.liulishuo.filedownloader.AbstractC28813k
    /* renamed from: k */
    public void mo114855k(InterfaceC28803a interfaceC28803a) {
    }
}
