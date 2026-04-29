package com.baidu.platform.comapi.map.p191d0.p193f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p191d0.C5195a;
import com.baidu.platform.comapi.map.p191d0.C5198d;
import com.baidu.platform.comapi.map.p191d0.p192e.C5200b;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5202b implements C5200b.a {

    /* renamed from: a */
    private LinkedList<C5195a.a> f15053a = new LinkedList<>();

    /* renamed from: b */
    private C5198d f15054b;

    /* renamed from: c */
    private MapController f15055c;

    /* renamed from: d */
    private boolean f15056d;

    /* renamed from: e */
    private AbstractC5201a f15057e;

    /* renamed from: f */
    private int f15058f;

    @Override // com.baidu.platform.comapi.map.p191d0.p192e.C5200b.a
    /* renamed from: a */
    public boolean mo16409a(C5200b c5200b, MotionEvent motionEvent) {
        m16416d(c5200b);
        if (this.f15053a.size() == 1) {
            this.f15057e.mo16411a(c5200b);
        }
        this.f15057e.mo16413a(c5200b, motionEvent);
        return true;
    }

    /* renamed from: c */
    private void m16415c(C5200b c5200b) {
        if (this.f15055c.isOverlookGestureEnable()) {
            this.f15057e.mo16412a(c5200b, (Pair<C5195a.d, C5195a.d>) null);
            C5203c c5203c = new C5203c(this.f15055c);
            this.f15057e = c5203c;
            c5203c.mo16411a(c5200b);
        }
    }

    /* renamed from: d */
    private void m16416d(C5200b c5200b) {
        if (this.f15053a.size() < 5) {
            this.f15053a.addLast(c5200b.f15047c);
            this.f15054b.m16396a(c5200b.f15048d);
        } else if (!this.f15056d && this.f15053a.size() == 5 && m16414a()) {
            m16415c(c5200b);
        }
    }

    @Override // com.baidu.platform.comapi.map.p191d0.p192e.C5200b.a
    /* renamed from: b */
    public boolean mo16410b(C5200b c5200b) {
        this.f15053a.clear();
        this.f15054b.m16397b();
        this.f15057e = new C5204d(this.f15055c);
        this.f15056d = false;
        return true;
    }

    public C5202b(MapController mapController) {
        C5198d c5198d = new C5198d();
        this.f15054b = c5198d;
        this.f15056d = false;
        this.f15055c = mapController;
        this.f15058f = c5198d.f15039c / 3;
    }

    @Override // com.baidu.platform.comapi.map.p191d0.p192e.C5200b.a
    /* renamed from: a */
    public boolean mo16408a(C5200b c5200b) {
        Pair<C5195a.d, C5195a.d> pairM16398c = this.f15054b.m16398c();
        this.f15054b.m16395a();
        this.f15057e.mo16412a(c5200b, pairM16398c);
        return true;
    }

    /* renamed from: a */
    private boolean m16414a() {
        int iM16379a;
        double dM16379a;
        this.f15056d = true;
        Iterator<C5195a.a> it = this.f15053a.iterator();
        while (it.hasNext()) {
            double dM16379a2 = C5195a.d.m16379a(C5195a.f15006a.m16378c(), it.next().m16378c());
            if (Math.abs(dM16379a2) > 45.0d && Math.abs(dM16379a2) < 135.0d) {
                return false;
            }
        }
        Pair<C5195a.d, C5195a.d> pairM16398c = this.f15054b.m16398c();
        C5195a.d dVar = (C5195a.d) pairM16398c.first;
        C5195a.d dVar2 = (C5195a.d) pairM16398c.second;
        boolean z11 = Math.abs(dVar.f15017b) > ((double) this.f15058f) && Math.abs(dVar2.f15017b) > ((double) this.f15058f);
        C5195a.a first = this.f15053a.getFirst();
        C5195a.a last = this.f15053a.getLast();
        C5195a.a aVar = new C5195a.a(last.f15009a, first.f15009a);
        C5195a.a aVar2 = new C5195a.a(last.f15010b, first.f15010b);
        if (dVar.f15017b > 0.0d && dVar2.f15017b > 0.0d) {
            C5195a.d dVarM16378c = aVar.m16378c();
            C5195a.a aVar3 = C5195a.f15008c;
            iM16379a = (int) C5195a.d.m16379a(dVarM16378c, aVar3.m16378c());
            dM16379a = C5195a.d.m16379a(aVar2.m16378c(), aVar3.m16378c());
        } else {
            C5195a.d dVarM16378c2 = aVar.m16378c();
            C5195a.a aVar4 = C5195a.f15007b;
            iM16379a = (int) C5195a.d.m16379a(dVarM16378c2, aVar4.m16378c());
            dM16379a = C5195a.d.m16379a(aVar2.m16378c(), aVar4.m16378c());
        }
        return z11 && (Math.abs(iM16379a) < 40 && Math.abs((int) dM16379a) < 40);
    }
}
