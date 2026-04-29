package tz;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import tz.AbstractC40389a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40392d extends AbstractC40389a {

    /* renamed from: b */
    public ArrayList<AbstractC40389a> f147168b = new ArrayList<>();

    /* renamed from: c */
    public HashMap<AbstractC40389a, f> f147169c = new HashMap<>();

    /* renamed from: d */
    public ArrayList<f> f147170d = new ArrayList<>();

    /* renamed from: e */
    public ArrayList<f> f147171e = new ArrayList<>();

    /* renamed from: f */
    public boolean f147172f = true;

    /* renamed from: g */
    public b f147173g = null;

    /* renamed from: h */
    public boolean f147174h = false;

    /* renamed from: i */
    public boolean f147175i = false;

    /* renamed from: j */
    public long f147176j = 0;

    /* renamed from: k */
    public C40405q f147177k = null;

    /* renamed from: l */
    public long f147178l = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$a */
    public class a extends AbstractC40391c {

        /* renamed from: a */
        public boolean f147179a = false;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f147180b;

        @Override // tz.AbstractC40391c, tz.AbstractC40389a.a
        /* renamed from: c */
        public void mo120738c(AbstractC40389a abstractC40389a) {
            this.f147179a = true;
        }

        public a(ArrayList arrayList) {
            this.f147180b = arrayList;
        }

        @Override // tz.AbstractC40391c, tz.AbstractC40389a.a
        /* renamed from: a */
        public void mo120736a(AbstractC40389a abstractC40389a) {
            if (this.f147179a) {
                return;
            }
            int size = this.f147180b.size();
            for (int i11 = 0; i11 < size; i11++) {
                f fVar = (f) this.f147180b.get(i11);
                fVar.f147193a.mo164042s();
                C40392d.this.f147168b.add(fVar.f147193a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$b */
    public class b implements AbstractC40389a.a {

        /* renamed from: a */
        public C40392d f147182a;

        public b(C40392d c40392d) {
            this.f147182a = c40392d;
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: c */
        public void mo120738c(AbstractC40389a abstractC40389a) {
            ArrayList<AbstractC40389a.a> arrayList;
            C40392d c40392d = C40392d.this;
            if (c40392d.f147174h || c40392d.f147168b.size() != 0 || (arrayList = C40392d.this.f147152a) == null) {
                return;
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                C40392d.this.f147152a.get(i11).mo120738c(this.f147182a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: a */
        public void mo120736a(AbstractC40389a abstractC40389a) {
            abstractC40389a.m164035l(this);
            C40392d.this.f147168b.remove(abstractC40389a);
            ((f) this.f147182a.f147169c.get(abstractC40389a)).f147198f = true;
            if (!C40392d.this.f147174h) {
                ArrayList arrayList = this.f147182a.f147171e;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (!((f) arrayList.get(i11)).f147198f) {
                        return;
                    }
                }
                ArrayList<AbstractC40389a.a> arrayList2 = C40392d.this.f147152a;
                if (arrayList2 != null) {
                    ArrayList arrayList3 = (ArrayList) arrayList2.clone();
                    int size2 = arrayList3.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        ((AbstractC40389a.a) arrayList3.get(i12)).mo120736a(this.f147182a);
                    }
                }
                this.f147182a.f147175i = false;
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: b */
        public void mo120737b(AbstractC40389a abstractC40389a) {
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: e */
        public void mo120740e(AbstractC40389a abstractC40389a) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$c */
    public class c {

        /* renamed from: a */
        public f f147184a;

        /* renamed from: a */
        public c m164062a(long j11) {
            C40405q c40405qM164195W = C40405q.m164195W(0.0f, 1.0f);
            c40405qM164195W.mo164036m(j11);
            m164063b(c40405qM164195W);
            return this;
        }

        public c(AbstractC40389a abstractC40389a) {
            f fVar = (f) C40392d.this.f147169c.get(abstractC40389a);
            this.f147184a = fVar;
            if (fVar == null) {
                this.f147184a = new f(abstractC40389a);
                C40392d.this.f147169c.put(abstractC40389a, this.f147184a);
                C40392d.this.f147170d.add(this.f147184a);
            }
        }

        /* renamed from: b */
        public c m164063b(AbstractC40389a abstractC40389a) {
            f fVar = (f) C40392d.this.f147169c.get(abstractC40389a);
            if (fVar == null) {
                fVar = new f(abstractC40389a);
                C40392d.this.f147169c.put(abstractC40389a, fVar);
                C40392d.this.f147170d.add(fVar);
            }
            this.f147184a.m164067a(new d(fVar, 1));
            return this;
        }

        /* renamed from: c */
        public c m164064c(AbstractC40389a abstractC40389a) {
            f fVar = (f) C40392d.this.f147169c.get(abstractC40389a);
            if (fVar == null) {
                fVar = new f(abstractC40389a);
                C40392d.this.f147169c.put(abstractC40389a, fVar);
                C40392d.this.f147170d.add(fVar);
            }
            fVar.m164067a(new d(this.f147184a, 1));
            return this;
        }

        /* renamed from: d */
        public c m164065d(AbstractC40389a abstractC40389a) {
            f fVar = (f) C40392d.this.f147169c.get(abstractC40389a);
            if (fVar == null) {
                fVar = new f(abstractC40389a);
                C40392d.this.f147169c.put(abstractC40389a, fVar);
                C40392d.this.f147170d.add(fVar);
            }
            fVar.m164067a(new d(this.f147184a, 0));
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$e */
    public static class e implements AbstractC40389a.a {

        /* renamed from: a */
        public C40392d f147190a;

        /* renamed from: b */
        public f f147191b;

        /* renamed from: c */
        public int f147192c;

        @Override // tz.AbstractC40389a.a
        /* renamed from: a */
        public void mo120736a(AbstractC40389a abstractC40389a) {
            if (this.f147192c == 1) {
                m164066d(abstractC40389a);
            }
        }

        /* renamed from: d */
        public final void m164066d(AbstractC40389a abstractC40389a) {
            d dVar;
            if (this.f147190a.f147174h) {
                return;
            }
            int size = this.f147191b.f147195c.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    dVar = null;
                    break;
                }
                dVar = this.f147191b.f147195c.get(i11);
                if (dVar.f147189b == this.f147192c && dVar.f147188a.f147193a == abstractC40389a) {
                    abstractC40389a.m164035l(this);
                    break;
                }
                i11++;
            }
            this.f147191b.f147195c.remove(dVar);
            if (this.f147191b.f147195c.size() == 0) {
                this.f147191b.f147193a.mo164042s();
                this.f147190a.f147168b.add(this.f147191b.f147193a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: e */
        public void mo120740e(AbstractC40389a abstractC40389a) {
            if (this.f147192c == 0) {
                m164066d(abstractC40389a);
            }
        }

        public e(C40392d c40392d, f fVar, int i11) {
            this.f147190a = c40392d;
            this.f147191b = fVar;
            this.f147192c = i11;
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: b */
        public void mo120737b(AbstractC40389a abstractC40389a) {
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: c */
        public void mo120738c(AbstractC40389a abstractC40389a) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$f */
    public static class f implements Cloneable {

        /* renamed from: a */
        public AbstractC40389a f147193a;

        /* renamed from: b */
        public ArrayList<d> f147194b = null;

        /* renamed from: c */
        public ArrayList<d> f147195c = null;

        /* renamed from: d */
        public ArrayList<f> f147196d = null;

        /* renamed from: e */
        public ArrayList<f> f147197e = null;

        /* renamed from: f */
        public boolean f147198f = false;

        /* renamed from: a */
        public void m164067a(d dVar) {
            if (this.f147194b == null) {
                this.f147194b = new ArrayList<>();
                this.f147196d = new ArrayList<>();
            }
            this.f147194b.add(dVar);
            if (!this.f147196d.contains(dVar.f147188a)) {
                this.f147196d.add(dVar.f147188a);
            }
            f fVar = dVar.f147188a;
            if (fVar.f147197e == null) {
                fVar.f147197e = new ArrayList<>();
            }
            fVar.f147197e.add(this);
        }

        public f(AbstractC40389a abstractC40389a) {
            this.f147193a = abstractC40389a;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public f clone() {
            try {
                f fVar = (f) super.clone();
                fVar.f147193a = this.f147193a.clone();
                return fVar;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: c */
    public void mo164028c() {
        this.f147174h = true;
        if (mo164033j()) {
            if (this.f147171e.size() != this.f147170d.size()) {
                m164059G();
                Iterator<f> it = this.f147171e.iterator();
                while (it.hasNext()) {
                    f next = it.next();
                    if (this.f147173g == null) {
                        this.f147173g = new b(this);
                    }
                    next.f147193a.m164026a(this.f147173g);
                }
            }
            C40405q c40405q = this.f147177k;
            if (c40405q != null) {
                c40405q.cancel();
            }
            if (this.f147171e.size() > 0) {
                Iterator<f> it2 = this.f147171e.iterator();
                while (it2.hasNext()) {
                    it2.next().f147193a.mo164028c();
                }
            }
            ArrayList<AbstractC40389a.a> arrayList = this.f147152a;
            if (arrayList != null) {
                Iterator it3 = ((ArrayList) arrayList.clone()).iterator();
                while (it3.hasNext()) {
                    ((AbstractC40389a.a) it3.next()).mo120736a(this);
                }
            }
            this.f147175i = false;
        }
    }

    @Override // tz.AbstractC40389a
    public void cancel() {
        ArrayList arrayList;
        this.f147174h = true;
        if (mo164033j()) {
            ArrayList<AbstractC40389a.a> arrayList2 = this.f147152a;
            if (arrayList2 != null) {
                arrayList = (ArrayList) arrayList2.clone();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC40389a.a) it.next()).mo120738c(this);
                }
            } else {
                arrayList = null;
            }
            C40405q c40405q = this.f147177k;
            if (c40405q != null && c40405q.mo164032g()) {
                this.f147177k.cancel();
            } else if (this.f147171e.size() > 0) {
                Iterator<f> it2 = this.f147171e.iterator();
                while (it2.hasNext()) {
                    it2.next().f147193a.cancel();
                }
            }
            if (arrayList != null) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((AbstractC40389a.a) it3.next()).mo120736a(this);
                }
            }
            this.f147175i = false;
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: s */
    public void mo164042s() {
        this.f147174h = false;
        this.f147175i = true;
        m164059G();
        int size = this.f147171e.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = this.f147171e.get(i11);
            ArrayList<AbstractC40389a.a> arrayListM164030e = fVar.f147193a.m164030e();
            if (arrayListM164030e != null && arrayListM164030e.size() > 0) {
                Iterator it = new ArrayList(arrayListM164030e).iterator();
                while (it.hasNext()) {
                    AbstractC40389a.a aVar = (AbstractC40389a.a) it.next();
                    if ((aVar instanceof e) || (aVar instanceof b)) {
                        fVar.f147193a.m164035l(aVar);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < size; i12++) {
            f fVar2 = this.f147171e.get(i12);
            if (this.f147173g == null) {
                this.f147173g = new b(this);
            }
            ArrayList<d> arrayList2 = fVar2.f147194b;
            if (arrayList2 == null || arrayList2.size() == 0) {
                arrayList.add(fVar2);
            } else {
                int size2 = fVar2.f147194b.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    d dVar = fVar2.f147194b.get(i13);
                    dVar.f147188a.f147193a.m164026a(new e(this, fVar2, dVar.f147189b));
                }
                fVar2.f147195c = (ArrayList) fVar2.f147194b.clone();
            }
            fVar2.f147193a.m164026a(this.f147173g);
        }
        if (this.f147176j <= 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                f fVar3 = (f) it2.next();
                fVar3.f147193a.mo164042s();
                this.f147168b.add(fVar3.f147193a);
            }
        } else {
            C40405q c40405qM164195W = C40405q.m164195W(0.0f, 1.0f);
            this.f147177k = c40405qM164195W;
            c40405qM164195W.mo164036m(this.f147176j);
            this.f147177k.m164026a(new a(arrayList));
            this.f147177k.mo164042s();
        }
        ArrayList<AbstractC40389a.a> arrayList3 = this.f147152a;
        if (arrayList3 != null) {
            ArrayList arrayList4 = (ArrayList) arrayList3.clone();
            int size3 = arrayList4.size();
            for (int i14 = 0; i14 < size3; i14++) {
                ((AbstractC40389a.a) arrayList4.get(i14)).mo120740e(this);
            }
        }
        if (this.f147170d.size() == 0 && this.f147176j == 0) {
            this.f147175i = false;
            ArrayList<AbstractC40389a.a> arrayList5 = this.f147152a;
            if (arrayList5 != null) {
                ArrayList arrayList6 = (ArrayList) arrayList5.clone();
                int size4 = arrayList6.size();
                for (int i15 = 0; i15 < size4; i15++) {
                    ((AbstractC40389a.a) arrayList6.get(i15)).mo120736a(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.d$d */
    public static class d {

        /* renamed from: c */
        public static final int f147186c = 0;

        /* renamed from: d */
        public static final int f147187d = 1;

        /* renamed from: a */
        public f f147188a;

        /* renamed from: b */
        public int f147189b;

        public d(f fVar, int i11) {
            this.f147188a = fVar;
            this.f147189b = i11;
        }
    }

    /* renamed from: A */
    public c m164053A(AbstractC40389a abstractC40389a) {
        if (abstractC40389a == null) {
            return null;
        }
        this.f147172f = true;
        return new c(abstractC40389a);
    }

    /* renamed from: B */
    public void m164054B(List<AbstractC40389a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f147172f = true;
        int i11 = 0;
        if (list.size() == 1) {
            m164053A(list.get(0));
            return;
        }
        while (i11 < list.size() - 1) {
            c cVarM164053A = m164053A(list.get(i11));
            i11++;
            cVarM164053A.m164064c(list.get(i11));
        }
    }

    /* renamed from: C */
    public void m164055C(AbstractC40389a... abstractC40389aArr) {
        if (abstractC40389aArr != null) {
            this.f147172f = true;
            int i11 = 0;
            if (abstractC40389aArr.length == 1) {
                m164053A(abstractC40389aArr[0]);
                return;
            }
            while (i11 < abstractC40389aArr.length - 1) {
                c cVarM164053A = m164053A(abstractC40389aArr[i11]);
                i11++;
                cVarM164053A.m164064c(abstractC40389aArr[i11]);
            }
        }
    }

    /* renamed from: D */
    public void m164056D(Collection<AbstractC40389a> collection) {
        if (collection == null || collection.size() <= 0) {
            return;
        }
        this.f147172f = true;
        c cVarM164053A = null;
        for (AbstractC40389a abstractC40389a : collection) {
            if (cVarM164053A == null) {
                cVarM164053A = m164053A(abstractC40389a);
            } else {
                cVarM164053A.m164065d(abstractC40389a);
            }
        }
    }

    /* renamed from: E */
    public void m164057E(AbstractC40389a... abstractC40389aArr) {
        if (abstractC40389aArr != null) {
            this.f147172f = true;
            c cVarM164053A = m164053A(abstractC40389aArr[0]);
            for (int i11 = 1; i11 < abstractC40389aArr.length; i11++) {
                cVarM164053A.m164065d(abstractC40389aArr[i11]);
            }
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C40392d mo164036m(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("duration must be a value of zero or greater");
        }
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            it.next().f147193a.mo164036m(j11);
        }
        this.f147178l = j11;
        return this;
    }

    /* renamed from: G */
    public final void m164059G() {
        if (!this.f147172f) {
            int size = this.f147170d.size();
            for (int i11 = 0; i11 < size; i11++) {
                f fVar = this.f147170d.get(i11);
                ArrayList<d> arrayList = fVar.f147194b;
                if (arrayList != null && arrayList.size() > 0) {
                    int size2 = fVar.f147194b.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        d dVar = fVar.f147194b.get(i12);
                        if (fVar.f147196d == null) {
                            fVar.f147196d = new ArrayList<>();
                        }
                        if (!fVar.f147196d.contains(dVar.f147188a)) {
                            fVar.f147196d.add(dVar.f147188a);
                        }
                    }
                }
                fVar.f147198f = false;
            }
            return;
        }
        this.f147171e.clear();
        ArrayList arrayList2 = new ArrayList();
        int size3 = this.f147170d.size();
        for (int i13 = 0; i13 < size3; i13++) {
            f fVar2 = this.f147170d.get(i13);
            ArrayList<d> arrayList3 = fVar2.f147194b;
            if (arrayList3 == null || arrayList3.size() == 0) {
                arrayList2.add(fVar2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        while (arrayList2.size() > 0) {
            int size4 = arrayList2.size();
            for (int i14 = 0; i14 < size4; i14++) {
                f fVar3 = (f) arrayList2.get(i14);
                this.f147171e.add(fVar3);
                ArrayList<f> arrayList5 = fVar3.f147197e;
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        f fVar4 = fVar3.f147197e.get(i15);
                        fVar4.f147196d.remove(fVar3);
                        if (fVar4.f147196d.size() == 0) {
                            arrayList4.add(fVar4);
                        }
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList4);
            arrayList4.clear();
        }
        this.f147172f = false;
        if (this.f147171e.size() != this.f147170d.size()) {
            throw new IllegalStateException("Circular dependencies cannot exist in AnimatorSet");
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: d */
    public long mo164029d() {
        return this.f147178l;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: f */
    public long mo164031f() {
        return this.f147176j;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: g */
    public boolean mo164032g() {
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            if (it.next().f147193a.mo164032g()) {
                return true;
            }
        }
        return false;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: j */
    public boolean mo164033j() {
        return this.f147175i;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: n */
    public void mo164037n(Interpolator interpolator) {
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            it.next().f147193a.mo164037n(interpolator);
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: o */
    public void mo164038o(long j11) {
        this.f147176j = j11;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: p */
    public void mo164039p(Object obj) {
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            AbstractC40389a abstractC40389a = it.next().f147193a;
            if (abstractC40389a instanceof C40392d) {
                ((C40392d) abstractC40389a).mo164039p(obj);
            } else if (abstractC40389a instanceof C40400l) {
                ((C40400l) abstractC40389a).mo164039p(obj);
            }
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: q */
    public void mo164040q() {
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            it.next().f147193a.mo164040q();
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: r */
    public void mo164041r() {
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            it.next().f147193a.mo164041r();
        }
    }

    /* renamed from: z */
    public ArrayList<AbstractC40389a> m164061z() {
        ArrayList<AbstractC40389a> arrayList = new ArrayList<>();
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f147193a);
        }
        return arrayList;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C40392d clone() {
        C40392d c40392d = (C40392d) super.clone();
        c40392d.f147172f = true;
        c40392d.f147174h = false;
        c40392d.f147175i = false;
        c40392d.f147168b = new ArrayList<>();
        c40392d.f147169c = new HashMap<>();
        c40392d.f147170d = new ArrayList<>();
        c40392d.f147171e = new ArrayList<>();
        HashMap map = new HashMap();
        Iterator<f> it = this.f147170d.iterator();
        while (it.hasNext()) {
            f next = it.next();
            f fVarClone = next.clone();
            map.put(next, fVarClone);
            c40392d.f147170d.add(fVarClone);
            c40392d.f147169c.put(fVarClone.f147193a, fVarClone);
            ArrayList arrayList = null;
            fVarClone.f147194b = null;
            fVarClone.f147195c = null;
            fVarClone.f147197e = null;
            fVarClone.f147196d = null;
            ArrayList<AbstractC40389a.a> arrayListM164030e = fVarClone.f147193a.m164030e();
            if (arrayListM164030e != null) {
                Iterator<AbstractC40389a.a> it2 = arrayListM164030e.iterator();
                while (it2.hasNext()) {
                    AbstractC40389a.a next2 = it2.next();
                    if (next2 instanceof b) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(next2);
                    }
                }
                if (arrayList != null) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayListM164030e.remove((AbstractC40389a.a) it3.next());
                    }
                }
            }
        }
        Iterator<f> it4 = this.f147170d.iterator();
        while (it4.hasNext()) {
            f next3 = it4.next();
            f fVar = (f) map.get(next3);
            ArrayList<d> arrayList2 = next3.f147194b;
            if (arrayList2 != null) {
                Iterator<d> it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    d next4 = it5.next();
                    fVar.m164067a(new d((f) map.get(next4.f147188a), next4.f147189b));
                }
            }
        }
        return c40392d;
    }
}
