package io.reactivex.internal.util;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C34812h {

    /* renamed from: a */
    public final int f132037a;

    /* renamed from: b */
    public Object[] f132038b;

    /* renamed from: c */
    public Object[] f132039c;

    /* renamed from: d */
    public volatile int f132040d;

    /* renamed from: e */
    public int f132041e;

    /* renamed from: a */
    public void m138476a(Object obj) {
        if (this.f132040d == 0) {
            Object[] objArr = new Object[this.f132037a + 1];
            this.f132038b = objArr;
            this.f132039c = objArr;
            objArr[0] = obj;
            this.f132041e = 1;
            this.f132040d = 1;
            return;
        }
        int i11 = this.f132041e;
        int i12 = this.f132037a;
        if (i11 != i12) {
            this.f132039c[i11] = obj;
            this.f132041e = i11 + 1;
            this.f132040d++;
        } else {
            Object[] objArr2 = new Object[i12 + 1];
            objArr2[0] = obj;
            this.f132039c[i12] = objArr2;
            this.f132039c = objArr2;
            this.f132041e = 1;
            this.f132040d++;
        }
    }

    /* renamed from: b */
    public Object[] m138477b() {
        return this.f132038b;
    }

    /* renamed from: c */
    public int m138478c() {
        return this.f132040d;
    }

    public String toString() {
        int i11 = this.f132037a;
        int i12 = this.f132040d;
        ArrayList arrayList = new ArrayList(i12 + 1);
        Object[] objArrM138477b = m138477b();
        int i13 = 0;
        while (true) {
            int i14 = 0;
            while (i13 < i12) {
                arrayList.add(objArrM138477b[i14]);
                i13++;
                i14++;
                if (i14 == i11) {
                    break;
                }
            }
            return arrayList.toString();
            objArrM138477b = objArrM138477b[i11];
        }
    }

    public C34812h(int i11) {
        this.f132037a = i11;
    }
}
