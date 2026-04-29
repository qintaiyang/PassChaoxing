package com.baidu.platform.comapi.map.p158d0;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4669a {

    /* renamed from: a */
    public static final a f13279a = new a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* renamed from: b */
    public static final a f13280b = new a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));

    /* renamed from: c */
    public static final a f13281c = new a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$a */
    public static class a {

        /* renamed from: a */
        public b f13282a;

        /* renamed from: b */
        public b f13283b;

        /* renamed from: a */
        public b m13095a() {
            b bVar = this.f13282a;
            double d10 = bVar.f13284a;
            b bVar2 = this.f13283b;
            return new b((d10 + bVar2.f13284a) / 2.0d, (bVar.f13285b + bVar2.f13285b) / 2.0d);
        }

        /* renamed from: a */
        public static a m13094a(MotionEvent motionEvent) {
            return new a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }

        /* renamed from: b */
        public double m13096b() {
            b bVar = this.f13282a;
            double d10 = bVar.f13284a;
            b bVar2 = this.f13283b;
            double d11 = d10 - bVar2.f13284a;
            double d12 = bVar.f13285b - bVar2.f13285b;
            return Math.sqrt((d11 * d11) + (d12 * d12));
        }

        /* renamed from: c */
        public d m13097c() {
            b bVar = this.f13283b;
            double d10 = bVar.f13284a;
            b bVar2 = this.f13282a;
            return new d(d10 - bVar2.f13284a, bVar.f13285b - bVar2.f13285b);
        }

        public String toString() {
            return a.class.getSimpleName() + "  a : " + this.f13282a.toString() + " b : " + this.f13283b.toString();
        }

        public a(b bVar, b bVar2) {
            this.f13282a = bVar;
            this.f13283b = bVar2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$b */
    public static class b {

        /* renamed from: a */
        public double f13284a;

        /* renamed from: b */
        public double f13285b;

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f13284a + " y : " + this.f13285b;
        }

        public b(double d10, double d11) {
            this.f13284a = d10;
            this.f13285b = d11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$c */
    public static class c {

        /* renamed from: a */
        public final double f13286a;

        /* renamed from: b */
        public final double f13287b;

        /* renamed from: c */
        public final d f13288c;

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f13286a + " scale : " + (this.f13287b * 100.0d) + " move : " + this.f13288c.toString();
        }

        public c(a aVar, a aVar2) {
            this.f13288c = new d(aVar.m13095a(), aVar2.m13095a());
            this.f13287b = aVar2.m13096b() / aVar.m13096b();
            this.f13286a = d.m13098a(aVar.m13097c(), aVar2.m13097c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.a$d */
    public static class d {

        /* renamed from: a */
        public double f13289a;

        /* renamed from: b */
        public double f13290b;

        public d(double d10, double d11) {
            this.f13289a = d10;
            this.f13290b = d11;
        }

        /* renamed from: a */
        public static double m13098a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.f13290b, dVar.f13289a) - Math.atan2(dVar2.f13290b, dVar2.f13289a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f13289a + " y : " + this.f13290b;
        }

        public d(b bVar, b bVar2) {
            this.f13289a = bVar2.f13284a - bVar.f13284a;
            this.f13290b = bVar2.f13285b - bVar.f13285b;
        }
    }
}
