package p933rx.internal.util;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39913f {

    /* renamed from: a */
    public final int f145546a;

    /* renamed from: b */
    public Object[] f145547b;

    /* renamed from: c */
    public Object[] f145548c;

    /* renamed from: d */
    public volatile int f145549d;

    /* renamed from: e */
    public int f145550e;

    /* renamed from: a */
    public void m162193a(Object obj) {
        if (this.f145549d == 0) {
            Object[] objArr = new Object[this.f145546a + 1];
            this.f145547b = objArr;
            this.f145548c = objArr;
            objArr[0] = obj;
            this.f145550e = 1;
            this.f145549d = 1;
            return;
        }
        int i11 = this.f145550e;
        int i12 = this.f145546a;
        if (i11 != i12) {
            this.f145548c[i11] = obj;
            this.f145550e = i11 + 1;
            this.f145549d++;
        } else {
            Object[] objArr2 = new Object[i12 + 1];
            objArr2[0] = obj;
            this.f145548c[i12] = objArr2;
            this.f145548c = objArr2;
            this.f145550e = 1;
            this.f145549d++;
        }
    }

    /* renamed from: b */
    public int m162194b() {
        return this.f145546a;
    }

    /* renamed from: c */
    public Object[] m162195c() {
        return this.f145547b;
    }

    /* renamed from: d */
    public int m162196d() {
        return this.f145550e;
    }

    /* renamed from: e */
    public int m162197e() {
        return this.f145549d;
    }

    /* renamed from: f */
    public Object[] m162198f() {
        return this.f145548c;
    }

    /* renamed from: g */
    public List<Object> m162199g() {
        int i11 = this.f145546a;
        int i12 = this.f145549d;
        ArrayList arrayList = new ArrayList(i12 + 1);
        Object[] objArrM162195c = m162195c();
        int i13 = 0;
        while (true) {
            int i14 = 0;
            while (i13 < i12) {
                arrayList.add(objArrM162195c[i14]);
                i13++;
                i14++;
                if (i14 == i11) {
                    break;
                }
            }
            return arrayList;
            objArrM162195c = objArrM162195c[i11];
        }
    }

    public C39913f(int i11) {
        this.f145546a = i11;
    }

    public String toString() {
        return m162199g().toString();
    }
}
