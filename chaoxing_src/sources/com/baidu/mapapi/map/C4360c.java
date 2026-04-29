package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.map.C4360c.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.map.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4360c<T extends a> {

    /* renamed from: a */
    private final C4358a f11591a;

    /* renamed from: b */
    private final int f11592b;

    /* renamed from: c */
    private List<T> f11593c;

    /* renamed from: d */
    private List<C4360c<T>> f11594d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.c$a */
    public static abstract class a {
        public abstract Point getPoint();
    }

    public C4360c(C4358a c4358a) {
        this(c4358a, 0);
    }

    /* renamed from: a */
    public void m11281a(T t9) {
        Point point = t9.getPoint();
        if (this.f11591a.m11278a(point.x, point.y)) {
            m11280a(point.x, point.y, t9);
        }
    }

    private C4360c(double d10, double d11, double d12, double d13, int i9) {
        this(new C4358a(d10, d11, d12, d13), i9);
    }

    private C4360c(C4358a c4358a, int i9) {
        this.f11594d = null;
        this.f11591a = c4358a;
        this.f11592b = i9;
    }

    /* renamed from: a */
    private void m11280a(double d10, double d11, T t9) {
        List<C4360c<T>> list = this.f11594d;
        if (list != null) {
            C4358a c4358a = this.f11591a;
            if (d11 < c4358a.f11578f) {
                if (d10 < c4358a.f11577e) {
                    list.get(0).m11280a(d10, d11, t9);
                    return;
                } else {
                    list.get(1).m11280a(d10, d11, t9);
                    return;
                }
            }
            if (d10 < c4358a.f11577e) {
                list.get(2).m11280a(d10, d11, t9);
                return;
            } else {
                list.get(3).m11280a(d10, d11, t9);
                return;
            }
        }
        if (this.f11593c == null) {
            this.f11593c = new ArrayList();
        }
        this.f11593c.add(t9);
        if (this.f11593c.size() <= 40 || this.f11592b >= 40) {
            return;
        }
        m11279a();
    }

    /* renamed from: a */
    private void m11279a() {
        ArrayList arrayList = new ArrayList(4);
        this.f11594d = arrayList;
        C4358a c4358a = this.f11591a;
        arrayList.add(new C4360c(c4358a.f11573a, c4358a.f11577e, c4358a.f11574b, c4358a.f11578f, this.f11592b + 1));
        List<C4360c<T>> list = this.f11594d;
        C4358a c4358a2 = this.f11591a;
        list.add(new C4360c<>(c4358a2.f11577e, c4358a2.f11575c, c4358a2.f11574b, c4358a2.f11578f, this.f11592b + 1));
        List<C4360c<T>> list2 = this.f11594d;
        C4358a c4358a3 = this.f11591a;
        list2.add(new C4360c<>(c4358a3.f11573a, c4358a3.f11577e, c4358a3.f11578f, c4358a3.f11576d, this.f11592b + 1));
        List<C4360c<T>> list3 = this.f11594d;
        C4358a c4358a4 = this.f11591a;
        list3.add(new C4360c<>(c4358a4.f11577e, c4358a4.f11575c, c4358a4.f11578f, c4358a4.f11576d, this.f11592b + 1));
        List<T> list4 = this.f11593c;
        this.f11593c = null;
        Iterator<T> it = list4.iterator();
        while (it.hasNext()) {
            m11280a(r7.getPoint().x, r7.getPoint().y, it.next());
        }
    }
}
