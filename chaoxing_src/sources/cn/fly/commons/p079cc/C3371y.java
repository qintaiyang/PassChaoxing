package cn.fly.commons.p079cc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: cn.fly.commons.cc.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3371y {

    /* renamed from: a */
    private String f5006a;

    /* renamed from: b */
    private int f5007b;

    /* renamed from: c */
    private C3364r f5008c;

    /* renamed from: d */
    private int f5009d;

    /* renamed from: e */
    private int f5010e;

    /* renamed from: f */
    private C3368v f5011f;

    /* renamed from: cn.fly.commons.cc.y$a */
    public static class a implements InterfaceC3365s<a> {

        /* renamed from: a */
        public Throwable f5012a;

        /* renamed from: b */
        public Object f5013b;

        /* renamed from: a */
        public boolean m6758a() {
            return this.f5012a != null;
        }

        @Override // cn.fly.commons.p079cc.InterfaceC3365s
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean mo6648a(a aVar, Class<a> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
            if ("isError".equals(str) && objArr.length == 0) {
                objArr2[0] = Boolean.valueOf(aVar.m6758a());
                return true;
            }
            if ("getError".equals(str) && objArr.length == 0) {
                objArr2[0] = aVar.f5012a;
                return true;
            }
            if (!"getResult".equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = aVar.f5013b;
            return true;
        }
    }

    /* renamed from: a */
    public C3371y m6756a(C3364r c3364r, String str, int i11) {
        if (this.f5007b <= 1) {
            return this;
        }
        ArrayList<C3370x> arrayList = new ArrayList<>();
        m6754a(str, i11, arrayList, 0);
        return new C3371y(null, 1, arrayList, new ArrayList(), 0, arrayList.size(), c3364r);
    }

    /* renamed from: b */
    public LinkedList<Object> mo6757b(Object... objArr) throws Throwable {
        C3364r c3364rM6690b = this.f5008c.m6690b();
        int i11 = this.f5007b;
        if (i11 != 0) {
            if (objArr.length == i11) {
                for (int length = objArr.length - 1; length >= 0; length--) {
                    c3364rM6690b.m6685a(objArr[length]);
                }
            } else if (objArr.length < i11) {
                for (int length2 = objArr.length; length2 < this.f5007b; length2++) {
                    c3364rM6690b.m6685a((Object) null);
                }
                for (int length3 = objArr.length - 1; length3 >= 0; length3--) {
                    c3364rM6690b.m6685a(objArr[length3]);
                }
            } else {
                ArrayList arrayList = new ArrayList(0);
                for (int i12 = this.f5007b - 1; i12 < objArr.length; i12++) {
                    arrayList.add(objArr[i12]);
                }
                c3364rM6690b.m6685a(arrayList);
                for (int i13 = this.f5007b - 2; i13 >= 0; i13--) {
                    c3364rM6690b.m6685a(objArr[i13]);
                }
            }
        }
        LinkedList<Object> linkedList = new LinkedList<>();
        this.f5011f.m6709a(this.f5009d, this.f5010e, c3364rM6690b, linkedList);
        return linkedList;
    }

    public C3371y(String str, int i11, ArrayList<C3370x> arrayList, ArrayList<Object> arrayList2, int i12, int i13, C3364r c3364r) {
        this.f5006a = str;
        this.f5007b = i11;
        this.f5011f = new C3368v(arrayList, arrayList2);
        this.f5009d = i12;
        this.f5010e = i13;
        this.f5008c = c3364r;
    }

    /* renamed from: a */
    private void m6754a(String str, int i11, ArrayList<C3370x> arrayList, int i12) {
        if (i12 != 0) {
            C3370x c3370x = new C3370x(29);
            c3370x.f4981b = str;
            c3370x.f4982c = i11;
            c3370x.f4988i = 1;
            arrayList.add(c3370x);
        }
        C3370x c3370x2 = new C3370x(1);
        c3370x2.f4981b = str;
        c3370x2.f4982c = i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("arg");
        int i13 = i12 + 1;
        sb2.append(i13);
        c3370x2.f4987h = sb2.toString();
        arrayList.add(c3370x2);
        int i14 = this.f5007b;
        if (i12 < i14 - 1) {
            m6754a(str, i11, arrayList, i13);
            C3370x c3370x3 = new C3370x(28);
            c3370x3.f4981b = str;
            c3370x3.f4982c = i11;
            arrayList.add(c3370x3);
        } else {
            for (int i15 = i14 - 1; i15 >= 0; i15 += -1) {
                C3370x c3370x4 = new C3370x(3);
                c3370x4.f4981b = str;
                c3370x4.f4982c = i11;
                c3370x4.f4987h = "arg" + (i15 + 1);
                arrayList.add(c3370x4);
            }
            if (this.f5006a == null) {
                C3370x c3370x5 = new C3370x(2);
                c3370x5.f4981b = str;
                c3370x5.f4982c = i11;
                c3370x5.f4996q = this;
                arrayList.add(c3370x5);
                C3370x c3370x6 = new C3370x(32);
                c3370x6.f4981b = str;
                c3370x6.f4982c = i11;
                c3370x6.f4988i = this.f5007b;
                arrayList.add(c3370x6);
            } else {
                C3370x c3370x7 = new C3370x(31);
                c3370x7.f4981b = str;
                c3370x7.f4982c = i11;
                c3370x7.f4987h = this.f5006a;
                c3370x7.f4988i = this.f5007b;
                arrayList.add(c3370x7);
            }
            Iterator<C3370x> it = this.f5011f.m6708a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().f4980a == 28) {
                    C3370x c3370x8 = new C3370x(28);
                    c3370x8.f4981b = str;
                    c3370x8.f4982c = i11;
                    arrayList.add(c3370x8);
                    break;
                }
            }
        }
        if (i12 != 0) {
            C3370x c3370x9 = new C3370x(30);
            c3370x9.f4981b = str;
            c3370x9.f4982c = i11;
            arrayList.add(c3370x9);
        }
    }

    /* renamed from: a */
    public a m6755a(Object... objArr) {
        a aVar = new a();
        try {
            LinkedList<Object> linkedListMo6757b = mo6757b(objArr);
            if (linkedListMo6757b.isEmpty()) {
                return aVar;
            }
            aVar.f5013b = linkedListMo6757b.get(0);
            return aVar;
        } catch (Throwable th2) {
            aVar.f5012a = th2;
            return aVar;
        }
    }

    /* renamed from: a */
    public static C3371y m6753a(String str, int i11, ArrayList<C3370x> arrayList, ArrayList<Object> arrayList2, int i12, int i13, C3364r c3364r) {
        return new C3371y(str, i11, arrayList, arrayList2, i12, i13, c3364r) { // from class: cn.fly.commons.cc.y.1
            @Override // cn.fly.commons.p079cc.C3371y
            /* renamed from: b */
            public LinkedList<Object> mo6757b(Object... objArr) throws Throwable {
                return new LinkedList<>();
            }
        };
    }
}
