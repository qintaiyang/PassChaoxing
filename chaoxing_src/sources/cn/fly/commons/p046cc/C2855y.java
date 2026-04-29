package cn.fly.commons.p046cc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: cn.fly.commons.cc.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2855y {

    /* renamed from: a */
    private String f3299a;

    /* renamed from: b */
    private int f3300b;

    /* renamed from: c */
    private C2848r f3301c;

    /* renamed from: d */
    private int f3302d;

    /* renamed from: e */
    private int f3303e;

    /* renamed from: f */
    private C2852v f3304f;

    /* renamed from: cn.fly.commons.cc.y$a */
    public static class a implements InterfaceC2849s<a> {

        /* renamed from: a */
        public Throwable f3305a;

        /* renamed from: b */
        public Object f3306b;

        /* renamed from: a */
        public boolean m3467a() {
            return this.f3305a != null;
        }

        @Override // cn.fly.commons.p046cc.InterfaceC2849s
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean mo3357a(a aVar, Class<a> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
            if ("isError".equals(str) && objArr.length == 0) {
                objArr2[0] = Boolean.valueOf(aVar.m3467a());
                return true;
            }
            if ("getError".equals(str) && objArr.length == 0) {
                objArr2[0] = aVar.f3305a;
                return true;
            }
            if (!"getResult".equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = aVar.f3306b;
            return true;
        }
    }

    /* renamed from: a */
    public C2855y m3465a(C2848r c2848r, String str, int i9) {
        if (this.f3300b <= 1) {
            return this;
        }
        ArrayList<C2854x> arrayList = new ArrayList<>();
        m3463a(str, i9, arrayList, 0);
        return new C2855y(null, 1, arrayList, new ArrayList(), 0, arrayList.size(), c2848r);
    }

    /* renamed from: b */
    public LinkedList<Object> mo3466b(Object... objArr) throws Throwable {
        C2848r c2848rM3399b = this.f3301c.m3399b();
        int i9 = this.f3300b;
        if (i9 != 0) {
            if (objArr.length == i9) {
                for (int length = objArr.length - 1; length >= 0; length--) {
                    c2848rM3399b.m3394a(objArr[length]);
                }
            } else if (objArr.length < i9) {
                for (int length2 = objArr.length; length2 < this.f3300b; length2++) {
                    c2848rM3399b.m3394a((Object) null);
                }
                for (int length3 = objArr.length - 1; length3 >= 0; length3--) {
                    c2848rM3399b.m3394a(objArr[length3]);
                }
            } else {
                ArrayList arrayList = new ArrayList(0);
                for (int i10 = this.f3300b - 1; i10 < objArr.length; i10++) {
                    arrayList.add(objArr[i10]);
                }
                c2848rM3399b.m3394a(arrayList);
                for (int i11 = this.f3300b - 2; i11 >= 0; i11--) {
                    c2848rM3399b.m3394a(objArr[i11]);
                }
            }
        }
        LinkedList<Object> linkedList = new LinkedList<>();
        this.f3304f.m3418a(this.f3302d, this.f3303e, c2848rM3399b, linkedList);
        return linkedList;
    }

    public C2855y(String str, int i9, ArrayList<C2854x> arrayList, ArrayList<Object> arrayList2, int i10, int i11, C2848r c2848r) {
        this.f3299a = str;
        this.f3300b = i9;
        this.f3304f = new C2852v(arrayList, arrayList2);
        this.f3302d = i10;
        this.f3303e = i11;
        this.f3301c = c2848r;
    }

    /* renamed from: a */
    private void m3463a(String str, int i9, ArrayList<C2854x> arrayList, int i10) {
        if (i10 != 0) {
            C2854x c2854x = new C2854x(29);
            c2854x.f3274b = str;
            c2854x.f3275c = i9;
            c2854x.f3281i = 1;
            arrayList.add(c2854x);
        }
        C2854x c2854x2 = new C2854x(1);
        c2854x2.f3274b = str;
        c2854x2.f3275c = i9;
        StringBuilder sb = new StringBuilder();
        sb.append("arg");
        int i11 = i10 + 1;
        sb.append(i11);
        c2854x2.f3280h = sb.toString();
        arrayList.add(c2854x2);
        int i12 = this.f3300b;
        if (i10 < i12 - 1) {
            m3463a(str, i9, arrayList, i11);
            C2854x c2854x3 = new C2854x(28);
            c2854x3.f3274b = str;
            c2854x3.f3275c = i9;
            arrayList.add(c2854x3);
        } else {
            for (int i13 = i12 - 1; i13 >= 0; i13 += -1) {
                C2854x c2854x4 = new C2854x(3);
                c2854x4.f3274b = str;
                c2854x4.f3275c = i9;
                c2854x4.f3280h = "arg" + (i13 + 1);
                arrayList.add(c2854x4);
            }
            if (this.f3299a == null) {
                C2854x c2854x5 = new C2854x(2);
                c2854x5.f3274b = str;
                c2854x5.f3275c = i9;
                c2854x5.f3289q = this;
                arrayList.add(c2854x5);
                C2854x c2854x6 = new C2854x(32);
                c2854x6.f3274b = str;
                c2854x6.f3275c = i9;
                c2854x6.f3281i = this.f3300b;
                arrayList.add(c2854x6);
            } else {
                C2854x c2854x7 = new C2854x(31);
                c2854x7.f3274b = str;
                c2854x7.f3275c = i9;
                c2854x7.f3280h = this.f3299a;
                c2854x7.f3281i = this.f3300b;
                arrayList.add(c2854x7);
            }
            Iterator<C2854x> it = this.f3304f.m3417a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().f3273a == 28) {
                    C2854x c2854x8 = new C2854x(28);
                    c2854x8.f3274b = str;
                    c2854x8.f3275c = i9;
                    arrayList.add(c2854x8);
                    break;
                }
            }
        }
        if (i10 != 0) {
            C2854x c2854x9 = new C2854x(30);
            c2854x9.f3274b = str;
            c2854x9.f3275c = i9;
            arrayList.add(c2854x9);
        }
    }

    /* renamed from: a */
    public a m3464a(Object... objArr) {
        a aVar = new a();
        try {
            LinkedList<Object> linkedListMo3466b = mo3466b(objArr);
            if (linkedListMo3466b.isEmpty()) {
                return aVar;
            }
            aVar.f3306b = linkedListMo3466b.get(0);
            return aVar;
        } catch (Throwable th) {
            aVar.f3305a = th;
            return aVar;
        }
    }

    /* renamed from: a */
    public static C2855y m3462a(String str, int i9, ArrayList<C2854x> arrayList, ArrayList<Object> arrayList2, int i10, int i11, C2848r c2848r) {
        return new C2855y(str, i9, arrayList, arrayList2, i10, i11, c2848r) { // from class: cn.fly.commons.cc.y.1
            @Override // cn.fly.commons.p046cc.C2855y
            /* renamed from: b */
            public LinkedList<Object> mo3466b(Object... objArr) throws Throwable {
                return new LinkedList<>();
            }
        };
    }
}
