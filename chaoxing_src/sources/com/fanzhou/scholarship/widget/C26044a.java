package com.fanzhou.scholarship.widget;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26044a {

    /* renamed from: a */
    public List<c> f100030a;

    /* renamed from: b */
    public int f100031b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.a$a */
    public class a {

        /* renamed from: a */
        public int f100032a;

        /* renamed from: b */
        public List<b> f100033b;

        public a() {
        }

        /* renamed from: a */
        public boolean m106405a(int a11) {
            List<b> list = this.f100033b;
            if (list == null) {
                return false;
            }
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().m106406a(a11)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.a$b */
    public class b {

        /* renamed from: a */
        public int f100035a;

        /* renamed from: b */
        public int f100036b;

        public b() {
        }

        /* renamed from: a */
        public boolean m106406a(int a11) {
            return a11 >= this.f100035a && a11 <= this.f100036b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.a$c */
    public class c {

        /* renamed from: a */
        public int f100038a;

        /* renamed from: b */
        public List<a> f100039b;

        /* renamed from: c */
        public int f100040c;

        /* renamed from: c */
        public void m106409c() {
            this.f100040c = 0;
        }

        public c() {
        }

        /* renamed from: a */
        public int m106407a() {
            List<a> list = this.f100039b;
            if (list == null || list.size() == 0) {
                return -1;
            }
            return this.f100039b.get(0).f100032a;
        }

        /* renamed from: b */
        public List<a> m106408b() {
            return this.f100039b;
        }

        /* renamed from: d */
        public void m106410d() {
            List<a> list = this.f100039b;
            if (list == null || list.size() == 0) {
                this.f100040c = 0;
            } else {
                this.f100040c = this.f100039b.size() - 1;
            }
        }

        /* renamed from: e */
        public int m106411e() {
            List<a> list = this.f100039b;
            if (list == null || list.size() == 0) {
                return -2;
            }
            return this.f100039b.get(r0.size() - 1).f100032a;
        }

        /* renamed from: f */
        public int m106412f() {
            if (this.f100039b == null || this.f100040c > r0.size() - 2) {
                return -2;
            }
            int i11 = this.f100040c + 1;
            this.f100040c = i11;
            return this.f100039b.get(i11).f100032a;
        }

        /* renamed from: g */
        public int m106413g() {
            List<a> list;
            int i11 = this.f100040c;
            if (i11 < 1 || (list = this.f100039b) == null) {
                return -1;
            }
            int i12 = i11 - 1;
            this.f100040c = i12;
            return list.get(i12).f100032a;
        }

        /* renamed from: h */
        public int m106414h() {
            if (this.f100039b == null || this.f100040c > r0.size() - 2) {
                return -2;
            }
            return this.f100039b.get(this.f100040c + 1).f100032a;
        }

        /* renamed from: i */
        public int m106415i() {
            int i11;
            List<a> list = this.f100039b;
            if (list == null || (i11 = this.f100040c) < 1) {
                return -1;
            }
            return list.get(i11 - 1).f100032a;
        }

        /* renamed from: j */
        public void m106416j(List<a> monthList) {
            this.f100039b = monthList;
        }

        /* renamed from: k */
        public a m106417k() {
            List<a> list = this.f100039b;
            if (list != null) {
                return list.get(this.f100040c);
            }
            a aVar = C26044a.this.new a();
            aVar.f100032a = 1;
            return aVar;
        }
    }

    /* renamed from: c */
    public List<a> m106385c(int year) {
        for (c cVar : this.f100030a) {
            if (cVar.f100038a == year) {
                return cVar.f100039b;
            }
        }
        return null;
    }

    /* renamed from: e */
    public c m106387e(int year) {
        for (c cVar : this.f100030a) {
            if (cVar.f100038a == year) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: f */
    public List<c> m106388f() {
        return this.f100030a;
    }

    /* renamed from: g */
    public List<Integer> m106389g() {
        if (this.f100030a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<c> it = this.f100030a.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().f100038a));
        }
        return arrayList;
    }

    /* renamed from: i */
    public void m106391i(List<Integer> years) {
        this.f100030a = new ArrayList();
        Iterator<Integer> it = years.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            c cVar = new c();
            cVar.f100038a = iIntValue;
            cVar.f100039b = null;
            this.f100030a.add(cVar);
        }
        this.f100031b = this.f100030a.size() - 1;
    }

    /* renamed from: j */
    public c m106392j() {
        if (this.f100030a == null || this.f100031b > r0.size() - 2) {
            return null;
        }
        int i11 = this.f100031b + 1;
        this.f100031b = i11;
        c cVar = this.f100030a.get(i11);
        cVar.m106409c();
        return cVar;
    }

    /* renamed from: l */
    public void m106394l() {
        this.f100031b++;
    }

    /* renamed from: n */
    public void m106396n() {
        this.f100031b--;
    }

    /* renamed from: o */
    public c m106397o() {
        List<c> list;
        int i11 = this.f100031b;
        if (i11 < 1 || (list = this.f100030a) == null) {
            return null;
        }
        int i12 = i11 - 1;
        this.f100031b = i12;
        c cVar = list.get(i12);
        cVar.m106410d();
        return cVar;
    }

    /* renamed from: p */
    public int m106398p() {
        if (this.f100030a == null || this.f100031b > r0.size() - 2) {
            return -1;
        }
        return this.f100030a.get(this.f100031b + 1).f100038a;
    }

    /* renamed from: q */
    public int m106399q() {
        int i11;
        List<c> list = this.f100030a;
        if (list == null || (i11 = this.f100031b) < 1) {
            return -1;
        }
        return list.get(i11 - 1).f100038a;
    }

    /* renamed from: r */
    public boolean m106400r(int yearIndex, int monthIndex) {
        List<a> list;
        List<c> list2 = this.f100030a;
        if (list2 != null && yearIndex >= 0 && yearIndex < list2.size()) {
            int i11 = this.f100031b;
            this.f100031b = yearIndex;
            c cVarM106404v = m106404v();
            if (cVarM106404v != null && (list = cVarM106404v.f100039b) != null && monthIndex >= 0 && monthIndex < list.size()) {
                cVarM106404v.f100040c = monthIndex;
                return true;
            }
            this.f100031b = i11;
        }
        return false;
    }

    /* renamed from: s */
    public void m106401s(int year, List<Integer> monthList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = monthList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            a aVar = new a();
            aVar.f100032a = iIntValue;
            aVar.f100033b = null;
            arrayList.add(aVar);
        }
        for (c cVar : this.f100030a) {
            if (cVar.f100038a == year) {
                cVar.f100039b = arrayList;
                cVar.f100040c = arrayList.size() - 1;
                return;
            }
        }
    }

    /* renamed from: u */
    public void m106403u(a month, List<Integer> days) {
        month.f100033b = new ArrayList();
        if (days.size() == 0) {
            return;
        }
        int i11 = 0;
        if (days.size() == 1) {
            b bVar = new b();
            bVar.f100035a = days.get(0).intValue();
            bVar.f100036b = days.get(0).intValue();
            month.f100033b.add(bVar);
            return;
        }
        int i12 = 0;
        while (i11 < days.size() - 1) {
            int i13 = i11 + 1;
            if (days.get(i11).intValue() + 1 != days.get(i13).intValue()) {
                b bVar2 = new b();
                bVar2.f100035a = days.get(i12).intValue();
                bVar2.f100036b = days.get(i11).intValue();
                month.f100033b.add(bVar2);
                i12 = i13;
            }
            i11 = i13;
        }
        b bVar3 = new b();
        bVar3.f100035a = days.get(i12).intValue();
        bVar3.f100036b = days.get(days.size() - 1).intValue();
        month.f100033b.add(bVar3);
    }

    /* renamed from: v */
    public c m106404v() {
        return this.f100030a.get(this.f100031b);
    }

    /* renamed from: a */
    public List<b> m106383a(int year, int month) {
        a aVarM106384b = m106384b(year, month);
        if (aVarM106384b == null) {
            return null;
        }
        return aVarM106384b.f100033b;
    }

    /* renamed from: b */
    public a m106384b(int year, int month) {
        c cVarM106387e = m106387e(year);
        if (cVarM106387e != null) {
            for (a aVar : cVarM106387e.f100039b) {
                if (aVar != null && aVar.f100032a == month) {
                    return aVar;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: d */
    public List<Integer> m106386d(int year) {
        List<a> listM106385c = m106385c(year);
        if (listM106385c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = listM106385c.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().f100032a));
        }
        return arrayList;
    }

    /* renamed from: h */
    public boolean m106390h(int day) {
        a aVarM106417k;
        c cVarM106404v = m106404v();
        if (cVarM106404v == null || (aVarM106417k = cVarM106404v.m106417k()) == null) {
            return false;
        }
        return aVarM106417k.m106405a(day);
    }

    /* renamed from: k */
    public void m106393k() {
        m106404v().f100040c++;
    }

    /* renamed from: m */
    public void m106395m() {
        c cVarM106404v = m106404v();
        cVarM106404v.f100040c--;
    }

    /* renamed from: t */
    public void m106402t(int year, int month, List<Integer> days) {
        c cVarM106387e = m106387e(year);
        if (cVarM106387e.f100039b == null) {
            cVarM106387e.f100039b = new ArrayList();
            a aVar = new a();
            aVar.f100032a = month;
            cVarM106387e.f100039b.add(aVar);
            m106403u(aVar, days);
            return;
        }
        a aVarM106384b = m106384b(year, month);
        if (aVarM106384b == null) {
            aVarM106384b = new a();
            aVarM106384b.f100032a = month;
            cVarM106387e.f100039b.add(aVarM106384b);
        }
        m106403u(aVarM106384b, days);
    }
}
