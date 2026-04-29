package com.baidu.platform.comapi.map.p191d0;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5195a {

    /* renamed from: a */
    public static final a f15006a = new a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* renamed from: b */
    public static final a f15007b = new a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));

    /* renamed from: c */
    public static final a f15008c = new a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$a */
    public static class a {

        /* renamed from: a */
        public b f15009a;

        /* renamed from: b */
        public b f15010b;

        /* renamed from: a */
        public b m16376a() {
            b bVar = this.f15009a;
            double d11 = bVar.f15011a;
            b bVar2 = this.f15010b;
            return new b((d11 + bVar2.f15011a) / 2.0d, (bVar.f15012b + bVar2.f15012b) / 2.0d);
        }

        /* renamed from: a */
        public static a m16375a(MotionEvent motionEvent) {
            return new a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }

        /* renamed from: b */
        public double m16377b() {
            b bVar = this.f15009a;
            double d11 = bVar.f15011a;
            b bVar2 = this.f15010b;
            double d12 = d11 - bVar2.f15011a;
            double d13 = bVar.f15012b - bVar2.f15012b;
            return Math.sqrt((d12 * d12) + (d13 * d13));
        }

        /* renamed from: c */
        public d m16378c() {
            b bVar = this.f15010b;
            double d11 = bVar.f15011a;
            b bVar2 = this.f15009a;
            return new d(d11 - bVar2.f15011a, bVar.f15012b - bVar2.f15012b);
        }

        public String toString() {
            return a.class.getSimpleName() + "  a : " + this.f15009a.toString() + " b : " + this.f15010b.toString();
        }

        public a(b bVar, b bVar2) {
            this.f15009a = bVar;
            this.f15010b = bVar2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$b */
    public static class b {

        /* renamed from: a */
        public double f15011a;

        /* renamed from: b */
        public double f15012b;

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f15011a + " y : " + this.f15012b;
        }

        public b(double d11, double d12) {
            this.f15011a = d11;
            this.f15012b = d12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$c */
    public static class c {

        /* renamed from: a */
        public final double f15013a;

        /* renamed from: b */
        public final double f15014b;

        /* renamed from: c */
        public final d f15015c;

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f15013a + " scale : " + (this.f15014b * 100.0d) + " move : " + this.f15015c.toString();
        }

        public c(a aVar, a aVar2) {
            this.f15015c = new d(aVar.m16376a(), aVar2.m16376a());
            this.f15014b = aVar2.m16377b() / aVar.m16377b();
            this.f15013a = d.m16379a(aVar.m16378c(), aVar2.m16378c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$d */
    public static class d {

        /* renamed from: a */
        public double f15016a;

        /* renamed from: b */
        public double f15017b;

        public d(double d11, double d12) {
            this.f15016a = d11;
            this.f15017b = d12;
        }

        /* renamed from: a */
        public static double m16379a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.f15017b, dVar.f15016a) - Math.atan2(dVar2.f15017b, dVar2.f15016a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f15016a + " y : " + this.f15017b;
        }

        public d(b bVar, b bVar2) {
            this.f15016a = bVar2.f15011a - bVar.f15011a;
            this.f15017b = bVar2.f15012b - bVar.f15012b;
        }
    }
}
