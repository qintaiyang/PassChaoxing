package cn.fly.commons.p031cc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: cn.fly.commons.cc.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2772y {

    /* renamed from: a */
    private String f3057a;

    /* renamed from: b */
    private int f3058b;

    /* renamed from: c */
    private C2765r f3059c;

    /* renamed from: d */
    private int f3060d;

    /* renamed from: e */
    private int f3061e;

    /* renamed from: f */
    private C2769v f3062f;

    /* renamed from: cn.fly.commons.cc.y$a */
    public static class a implements InterfaceC2766s<a> {

        /* renamed from: a */
        public Throwable f3063a;

        /* renamed from: b */
        public Object f3064b;

        /* renamed from: a */
        public boolean m3188a() {
            return this.f3063a != null;
        }

        @Override // cn.fly.commons.p031cc.InterfaceC2766s
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean mo3078a(a aVar, Class<a> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
            if ("isError".equals(str) && objArr.length == 0) {
                objArr2[0] = Boolean.valueOf(aVar.m3188a());
                return true;
            }
            if ("getError".equals(str) && objArr.length == 0) {
                objArr2[0] = aVar.f3063a;
                return true;
            }
            if (!"getResult".equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = aVar.f3064b;
            return true;
        }
    }

    /* renamed from: a */
    public C2772y m3186a(C2765r c2765r, String str, int i2) {
        if (this.f3058b <= 1) {
            return this;
        }
        ArrayList<C2771x> arrayList = new ArrayList<>();
        m3184a(str, i2, arrayList, 0);
        return new C2772y(null, 1, arrayList, new ArrayList(), 0, arrayList.size(), c2765r);
    }

    /* renamed from: b */
    public LinkedList<Object> mo3187b(Object... objArr) throws Throwable {
        C2765r c2765rM3120b = this.f3059c.m3120b();
        int i2 = this.f3058b;
        if (i2 != 0) {
            if (objArr.length == i2) {
                for (int length = objArr.length - 1; length >= 0; length--) {
                    c2765rM3120b.m3115a(objArr[length]);
                }
            } else if (objArr.length < i2) {
                for (int length2 = objArr.length; length2 < this.f3058b; length2++) {
                    c2765rM3120b.m3115a((Object) null);
                }
                for (int length3 = objArr.length - 1; length3 >= 0; length3--) {
                    c2765rM3120b.m3115a(objArr[length3]);
                }
            } else {
                ArrayList arrayList = new ArrayList(0);
                for (int i3 = this.f3058b - 1; i3 < objArr.length; i3++) {
                    arrayList.add(objArr[i3]);
                }
                c2765rM3120b.m3115a(arrayList);
                for (int i4 = this.f3058b - 2; i4 >= 0; i4--) {
                    c2765rM3120b.m3115a(objArr[i4]);
                }
            }
        }
        LinkedList<Object> linkedList = new LinkedList<>();
        this.f3062f.m3139a(this.f3060d, this.f3061e, c2765rM3120b, linkedList);
        return linkedList;
    }

    public C2772y(String str, int i2, ArrayList<C2771x> arrayList, ArrayList<Object> arrayList2, int i3, int i4, C2765r c2765r) {
        this.f3057a = str;
        this.f3058b = i2;
        this.f3062f = new C2769v(arrayList, arrayList2);
        this.f3060d = i3;
        this.f3061e = i4;
        this.f3059c = c2765r;
    }

    /* renamed from: a */
    private void m3184a(String str, int i2, ArrayList<C2771x> arrayList, int i3) {
        if (i3 != 0) {
            C2771x c2771x = new C2771x(29);
            c2771x.f3032b = str;
            c2771x.f3033c = i2;
            c2771x.f3039i = 1;
            arrayList.add(c2771x);
        }
        C2771x c2771x2 = new C2771x(1);
        c2771x2.f3032b = str;
        c2771x2.f3033c = i2;
        StringBuilder sb = new StringBuilder();
        sb.append("arg");
        int i4 = i3 + 1;
        sb.append(i4);
        c2771x2.f3038h = sb.toString();
        arrayList.add(c2771x2);
        int i5 = this.f3058b;
        if (i3 < i5 - 1) {
            m3184a(str, i2, arrayList, i4);
            C2771x c2771x3 = new C2771x(28);
            c2771x3.f3032b = str;
            c2771x3.f3033c = i2;
            arrayList.add(c2771x3);
        } else {
            for (int i6 = i5 - 1; i6 >= 0; i6 += -1) {
                C2771x c2771x4 = new C2771x(3);
                c2771x4.f3032b = str;
                c2771x4.f3033c = i2;
                c2771x4.f3038h = "arg" + (i6 + 1);
                arrayList.add(c2771x4);
            }
            if (this.f3057a == null) {
                C2771x c2771x5 = new C2771x(2);
                c2771x5.f3032b = str;
                c2771x5.f3033c = i2;
                c2771x5.f3047q = this;
                arrayList.add(c2771x5);
                C2771x c2771x6 = new C2771x(32);
                c2771x6.f3032b = str;
                c2771x6.f3033c = i2;
                c2771x6.f3039i = this.f3058b;
                arrayList.add(c2771x6);
            } else {
                C2771x c2771x7 = new C2771x(31);
                c2771x7.f3032b = str;
                c2771x7.f3033c = i2;
                c2771x7.f3038h = this.f3057a;
                c2771x7.f3039i = this.f3058b;
                arrayList.add(c2771x7);
            }
            Iterator<C2771x> it = this.f3062f.m3138a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().f3031a == 28) {
                    C2771x c2771x8 = new C2771x(28);
                    c2771x8.f3032b = str;
                    c2771x8.f3033c = i2;
                    arrayList.add(c2771x8);
                    break;
                }
            }
        }
        if (i3 != 0) {
            C2771x c2771x9 = new C2771x(30);
            c2771x9.f3032b = str;
            c2771x9.f3033c = i2;
            arrayList.add(c2771x9);
        }
    }

    /* renamed from: a */
    public a m3185a(Object... objArr) {
        a aVar = new a();
        try {
            LinkedList<Object> linkedListMo3187b = mo3187b(objArr);
            if (linkedListMo3187b.isEmpty()) {
                return aVar;
            }
            aVar.f3064b = linkedListMo3187b.get(0);
            return aVar;
        } catch (Throwable th) {
            aVar.f3063a = th;
            return aVar;
        }
    }

    /* renamed from: a */
    public static C2772y m3183a(String str, int i2, ArrayList<C2771x> arrayList, ArrayList<Object> arrayList2, int i3, int i4, C2765r c2765r) {
        return new C2772y(str, i2, arrayList, arrayList2, i3, i4, c2765r) { // from class: cn.fly.commons.cc.y.1
            @Override // cn.fly.commons.p031cc.C2772y
            /* renamed from: b */
            public LinkedList<Object> mo3187b(Object... objArr) throws Throwable {
                return new LinkedList<>();
            }
        };
    }
}
