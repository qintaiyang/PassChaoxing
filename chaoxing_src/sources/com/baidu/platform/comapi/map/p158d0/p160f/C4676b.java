package com.baidu.platform.comapi.map.p158d0.p160f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p158d0.C4669a;
import com.baidu.platform.comapi.map.p158d0.C4672d;
import com.baidu.platform.comapi.map.p158d0.p159e.C4674b;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4676b implements C4674b.a {

    /* renamed from: a */
    private LinkedList<C4669a.a> f13326a = new LinkedList<>();

    /* renamed from: b */
    private C4672d f13327b;

    /* renamed from: c */
    private MapController f13328c;

    /* renamed from: d */
    private boolean f13329d;

    /* renamed from: e */
    private AbstractC4675a f13330e;

    /* renamed from: f */
    private int f13331f;

    @Override // com.baidu.platform.comapi.map.p158d0.p159e.C4674b.a
    /* renamed from: a */
    public boolean mo13128a(C4674b c4674b, MotionEvent motionEvent) {
        m13135d(c4674b);
        if (this.f13326a.size() == 1) {
            this.f13330e.mo13130a(c4674b);
        }
        this.f13330e.mo13132a(c4674b, motionEvent);
        return true;
    }

    /* renamed from: c */
    private void m13134c(C4674b c4674b) {
        if (this.f13328c.isOverlookGestureEnable()) {
            this.f13330e.mo13131a(c4674b, (Pair<C4669a.d, C4669a.d>) null);
            C4677c c4677c = new C4677c(this.f13328c);
            this.f13330e = c4677c;
            c4677c.mo13130a(c4674b);
        }
    }

    /* renamed from: d */
    private void m13135d(C4674b c4674b) {
        if (this.f13326a.size() < 5) {
            this.f13326a.addLast(c4674b.f13320c);
            this.f13327b.m13115a(c4674b.f13321d);
        } else if (!this.f13329d && this.f13326a.size() == 5 && m13133a()) {
            m13134c(c4674b);
        }
    }

    @Override // com.baidu.platform.comapi.map.p158d0.p159e.C4674b.a
    /* renamed from: b */
    public boolean mo13129b(C4674b c4674b) {
        this.f13326a.clear();
        this.f13327b.m13116b();
        this.f13330e = new C4678d(this.f13328c);
        this.f13329d = false;
        return true;
    }

    public C4676b(MapController mapController) {
        C4672d c4672d = new C4672d();
        this.f13327b = c4672d;
        this.f13329d = false;
        this.f13328c = mapController;
        this.f13331f = c4672d.f13312c / 3;
    }

    @Override // com.baidu.platform.comapi.map.p158d0.p159e.C4674b.a
    /* renamed from: a */
    public boolean mo13127a(C4674b c4674b) {
        Pair<C4669a.d, C4669a.d> pairM13117c = this.f13327b.m13117c();
        this.f13327b.m13114a();
        this.f13330e.mo13131a(c4674b, pairM13117c);
        return true;
    }

    /* renamed from: a */
    private boolean m13133a() {
        int iM13098a;
        double dM13098a;
        this.f13329d = true;
        Iterator<C4669a.a> it = this.f13326a.iterator();
        while (it.hasNext()) {
            double dM13098a2 = C4669a.d.m13098a(C4669a.f13279a.m13097c(), it.next().m13097c());
            if (Math.abs(dM13098a2) > 45.0d && Math.abs(dM13098a2) < 135.0d) {
                return false;
            }
        }
        Pair<C4669a.d, C4669a.d> pairM13117c = this.f13327b.m13117c();
        C4669a.d dVar = (C4669a.d) pairM13117c.first;
        C4669a.d dVar2 = (C4669a.d) pairM13117c.second;
        boolean z9 = Math.abs(dVar.f13290b) > ((double) this.f13331f) && Math.abs(dVar2.f13290b) > ((double) this.f13331f);
        C4669a.a first = this.f13326a.getFirst();
        C4669a.a last = this.f13326a.getLast();
        C4669a.a aVar = new C4669a.a(last.f13282a, first.f13282a);
        C4669a.a aVar2 = new C4669a.a(last.f13283b, first.f13283b);
        if (dVar.f13290b > 0.0d && dVar2.f13290b > 0.0d) {
            C4669a.d dVarM13097c = aVar.m13097c();
            C4669a.a aVar3 = C4669a.f13281c;
            iM13098a = (int) C4669a.d.m13098a(dVarM13097c, aVar3.m13097c());
            dM13098a = C4669a.d.m13098a(aVar2.m13097c(), aVar3.m13097c());
        } else {
            C4669a.d dVarM13097c2 = aVar.m13097c();
            C4669a.a aVar4 = C4669a.f13280b;
            iM13098a = (int) C4669a.d.m13098a(dVarM13097c2, aVar4.m13097c());
            dM13098a = C4669a.d.m13098a(aVar2.m13097c(), aVar4.m13097c());
        }
        return z9 && (Math.abs(iM13098a) < 40 && Math.abs((int) dM13098a) < 40);
    }
}
