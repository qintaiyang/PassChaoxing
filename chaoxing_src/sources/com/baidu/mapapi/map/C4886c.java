package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.map.C4886c.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.map.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4886c<T extends a> {

    /* renamed from: a */
    private final C4884a f13318a;

    /* renamed from: b */
    private final int f13319b;

    /* renamed from: c */
    private List<T> f13320c;

    /* renamed from: d */
    private List<C4886c<T>> f13321d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.c$a */
    public static abstract class a {
        public abstract Point getPoint();
    }

    public C4886c(C4884a c4884a) {
        this(c4884a, 0);
    }

    /* renamed from: a */
    public void m14562a(T t11) {
        Point point = t11.getPoint();
        if (this.f13318a.m14559a(point.x, point.y)) {
            m14561a(point.x, point.y, t11);
        }
    }

    private C4886c(double d11, double d12, double d13, double d14, int i11) {
        this(new C4884a(d11, d12, d13, d14), i11);
    }

    private C4886c(C4884a c4884a, int i11) {
        this.f13321d = null;
        this.f13318a = c4884a;
        this.f13319b = i11;
    }

    /* renamed from: a */
    private void m14561a(double d11, double d12, T t11) {
        List<C4886c<T>> list = this.f13321d;
        if (list != null) {
            C4884a c4884a = this.f13318a;
            if (d12 < c4884a.f13305f) {
                if (d11 < c4884a.f13304e) {
                    list.get(0).m14561a(d11, d12, t11);
                    return;
                } else {
                    list.get(1).m14561a(d11, d12, t11);
                    return;
                }
            }
            if (d11 < c4884a.f13304e) {
                list.get(2).m14561a(d11, d12, t11);
                return;
            } else {
                list.get(3).m14561a(d11, d12, t11);
                return;
            }
        }
        if (this.f13320c == null) {
            this.f13320c = new ArrayList();
        }
        this.f13320c.add(t11);
        if (this.f13320c.size() <= 40 || this.f13319b >= 40) {
            return;
        }
        m14560a();
    }

    /* renamed from: a */
    private void m14560a() {
        ArrayList arrayList = new ArrayList(4);
        this.f13321d = arrayList;
        C4884a c4884a = this.f13318a;
        arrayList.add(new C4886c(c4884a.f13300a, c4884a.f13304e, c4884a.f13301b, c4884a.f13305f, this.f13319b + 1));
        List<C4886c<T>> list = this.f13321d;
        C4884a c4884a2 = this.f13318a;
        list.add(new C4886c<>(c4884a2.f13304e, c4884a2.f13302c, c4884a2.f13301b, c4884a2.f13305f, this.f13319b + 1));
        List<C4886c<T>> list2 = this.f13321d;
        C4884a c4884a3 = this.f13318a;
        list2.add(new C4886c<>(c4884a3.f13300a, c4884a3.f13304e, c4884a3.f13305f, c4884a3.f13303d, this.f13319b + 1));
        List<C4886c<T>> list3 = this.f13321d;
        C4884a c4884a4 = this.f13318a;
        list3.add(new C4886c<>(c4884a4.f13304e, c4884a4.f13302c, c4884a4.f13305f, c4884a4.f13303d, this.f13319b + 1));
        List<T> list4 = this.f13320c;
        this.f13320c = null;
        Iterator<T> it = list4.iterator();
        while (it.hasNext()) {
            m14561a(r7.getPoint().x, r7.getPoint().y, it.next());
        }
    }
}
