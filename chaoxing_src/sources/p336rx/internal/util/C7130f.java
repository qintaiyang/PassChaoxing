package p336rx.internal.util;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7130f {

    /* renamed from: a */
    public final int f22322a;

    /* renamed from: b */
    public Object[] f22323b;

    /* renamed from: c */
    public Object[] f22324c;

    /* renamed from: d */
    public volatile int f22325d;

    /* renamed from: e */
    public int f22326e;

    /* renamed from: a */
    public void m23747a(Object obj) {
        if (this.f22325d == 0) {
            Object[] objArr = new Object[this.f22322a + 1];
            this.f22323b = objArr;
            this.f22324c = objArr;
            objArr[0] = obj;
            this.f22326e = 1;
            this.f22325d = 1;
            return;
        }
        int i9 = this.f22326e;
        int i10 = this.f22322a;
        if (i9 != i10) {
            this.f22324c[i9] = obj;
            this.f22326e = i9 + 1;
            this.f22325d++;
        } else {
            Object[] objArr2 = new Object[i10 + 1];
            objArr2[0] = obj;
            this.f22324c[i10] = objArr2;
            this.f22324c = objArr2;
            this.f22326e = 1;
            this.f22325d++;
        }
    }

    /* renamed from: b */
    public int m23748b() {
        return this.f22322a;
    }

    /* renamed from: c */
    public Object[] m23749c() {
        return this.f22323b;
    }

    /* renamed from: d */
    public int m23750d() {
        return this.f22326e;
    }

    /* renamed from: e */
    public int m23751e() {
        return this.f22325d;
    }

    /* renamed from: f */
    public Object[] m23752f() {
        return this.f22324c;
    }

    /* renamed from: g */
    public List<Object> m23753g() {
        int i9 = this.f22322a;
        int i10 = this.f22325d;
        ArrayList arrayList = new ArrayList(i10 + 1);
        Object[] objArrM23749c = m23749c();
        int i11 = 0;
        while (true) {
            int i12 = 0;
            while (i11 < i10) {
                arrayList.add(objArrM23749c[i12]);
                i11++;
                i12++;
                if (i12 == i9) {
                    break;
                }
            }
            return arrayList;
            objArrM23749c = objArrM23749c[i9];
        }
    }

    public C7130f(int i9) {
        this.f22322a = i9;
    }

    public String toString() {
        return m23753g().toString();
    }
}
