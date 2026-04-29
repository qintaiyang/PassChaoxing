package com.chaoxing.reader.note;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23764f {

    /* renamed from: c */
    public float f88884c;

    /* renamed from: d */
    public float f88885d;

    /* renamed from: e */
    public float f88886e;

    /* renamed from: f */
    public float f88887f;

    /* renamed from: g */
    public float f88888g;

    /* renamed from: h */
    public float f88889h;

    /* renamed from: i */
    public float f88890i;

    /* renamed from: j */
    public float f88891j;

    /* renamed from: k */
    public float f88892k;

    /* renamed from: l */
    public float f88893l;

    /* renamed from: m */
    public float f88894m;

    /* renamed from: n */
    public float f88895n;

    /* renamed from: p */
    public int f88897p;

    /* renamed from: b */
    public final float f88883b = 1.0f;

    /* renamed from: o */
    public int f88896o = 3;

    /* renamed from: a */
    public Path f88882a = new Path();

    /* renamed from: q */
    public List<PointF> f88898q = new ArrayList();

    /* renamed from: C */
    public void m96146C(float offsetx, float offsety) {
        for (int i11 = 0; i11 < this.f88898q.size(); i11++) {
            PointF pointF = this.f88898q.get(i11);
            pointF.x += offsetx;
            pointF.y += offsety;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m96148b(Canvas canvas, Paint paint, List<PointF> points, float padding, float zoom) {
        this.f88897p = (int) padding;
        if (points == null) {
            points = this.f88898q;
        }
        float f11 = (this.f88892k * zoom) + padding;
        float f12 = (this.f88893l * zoom) + padding;
        Path path = new Path();
        path.reset();
        int size = points.size();
        int i11 = 0;
        for (PointF pointF : points) {
            float f13 = ((pointF.x + this.f88892k) * zoom) + padding;
            float f14 = ((pointF.y + this.f88893l) * zoom) + padding;
            if (i11 == 0) {
                path.moveTo(f13, f14);
            } else {
                float fAbs = Math.abs(f13 - f11);
                float fAbs2 = Math.abs(f14 - f12);
                if (fAbs >= 1.0f || fAbs2 >= 1.0f) {
                    path.quadTo(f11, f12, (f13 + f11) / 2.0f, (f14 + f12) / 2.0f);
                }
                if (i11 != size - 1) {
                    path.lineTo(f11, f12);
                }
                i11++;
            }
            f12 = f14;
            f11 = f13;
            if (i11 != size - 1) {
            }
            i11++;
        }
        canvas.drawPath(path, paint);
    }

    /* renamed from: u */
    public final double m96167u(double x12, double y12, double x22, double y22) {
        double d11 = x12 - x22;
        double d12 = y12 - y22;
        return Math.sqrt((d11 * d11) + (d12 * d12));
    }

    /* renamed from: A */
    public void m96144A(Path mPath) {
        this.f88882a = mPath;
    }

    /* renamed from: B */
    public void m96145B(List<PointF> mPoints) {
        List<PointF> list = this.f88898q;
        if (list != null) {
            list.clear();
        }
        this.f88898q = mPoints;
    }

    /* renamed from: a */
    public void m96147a(Canvas canvas, Paint paint) {
        canvas.drawPath(this.f88882a, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m96149c(Canvas canvas, Paint paint, List<PointF> points, float padding, float zoom) {
        this.f88897p = (int) padding;
        List<PointF> list = points == null ? this.f88898q : points;
        float f11 = (this.f88892k * zoom) + padding;
        float f12 = (this.f88893l * zoom) + padding;
        int i11 = 0;
        float f13 = list.get(0).x;
        float f14 = list.get(0).y;
        Path path = new Path();
        path.reset();
        int size = list.size();
        for (PointF pointF : list) {
            float f15 = (((pointF.x - f13) + this.f88892k) * zoom) + padding;
            float f16 = (((pointF.y - f14) + this.f88893l) * zoom) + padding;
            if (i11 == 0) {
                path.moveTo(f15, f16);
            } else {
                float fAbs = Math.abs(f15 - f11);
                float fAbs2 = Math.abs(f16 - f12);
                if (fAbs >= 1.0f || fAbs2 >= 1.0f) {
                    path.quadTo(f11, f12, (f15 + f11) / 2.0f, (f16 + f12) / 2.0f);
                }
                if (i11 != size - 1) {
                    path.lineTo(f11, f12);
                }
                i11++;
            }
            f12 = f16;
            f11 = f15;
            if (i11 != size - 1) {
            }
            i11++;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m96150d(Canvas canvas, Paint paint, List<PointF> points, float zoom) {
        if (points == null) {
            points = this.f88898q;
        }
        Path path = new Path();
        path.reset();
        int size = points.size();
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i11 = 0;
        for (PointF pointF : points) {
            float f13 = pointF.x * zoom;
            float f14 = pointF.y * zoom;
            if (i11 == 0) {
                path.moveTo(f13, f14);
            } else {
                float fAbs = Math.abs(f13 - f11);
                float fAbs2 = Math.abs(f14 - f12);
                if (fAbs >= 1.0f || fAbs2 >= 1.0f) {
                    path.quadTo(f11, f12, (f13 + f11) / 2.0f, (f14 + f12) / 2.0f);
                }
                if (i11 != size - 1) {
                    path.lineTo(f11, f12);
                }
                i11++;
            }
            f12 = f14;
            f11 = f13;
            if (i11 != size - 1) {
            }
            i11++;
        }
        canvas.drawPath(path, paint);
    }

    /* renamed from: e */
    public int m96151e() {
        return this.f88896o;
    }

    /* renamed from: f */
    public float m96152f() {
        return this.f88890i;
    }

    /* renamed from: g */
    public float m96153g() {
        return this.f88891j;
    }

    /* renamed from: h */
    public final void m96154h(float x11, float y11) {
        if (x11 < this.f88888g) {
            this.f88888g = x11;
        }
        if (x11 > this.f88890i) {
            this.f88890i = x11;
        }
        if (y11 < this.f88889h) {
            this.f88889h = y11;
        }
        if (y11 > this.f88891j) {
            this.f88891j = y11;
        }
    }

    /* renamed from: i */
    public float m96155i() {
        return this.f88888g;
    }

    /* renamed from: j */
    public float m96156j() {
        return this.f88889h;
    }

    /* renamed from: k */
    public int m96157k() {
        return this.f88898q.size();
    }

    /* renamed from: l */
    public float m96158l() {
        return this.f88892k;
    }

    /* renamed from: m */
    public float m96159m() {
        return this.f88893l;
    }

    /* renamed from: n */
    public Path m96160n() {
        return this.f88882a;
    }

    /* renamed from: o */
    public List<PointF> m96161o() {
        return this.f88898q;
    }

    /* renamed from: p */
    public Rect m96162p(float x11, float y11, float zoom) {
        float f11 = this.f88886e;
        float f12 = this.f88887f;
        float fAbs = Math.abs(x11 - f11);
        float fAbs2 = Math.abs(y11 - f12);
        if (fAbs < 1.0f && fAbs2 < 1.0f) {
            return null;
        }
        Rect rect = new Rect();
        float f13 = this.f88894m;
        int i11 = this.f88896o;
        float f14 = this.f88895n;
        rect.set(((int) f13) - i11, ((int) f14) - i11, ((int) f13) + i11, ((int) f14) + i11);
        float f15 = (x11 + f11) / 2.0f;
        this.f88894m = f15;
        float f16 = (y11 + f12) / 2.0f;
        this.f88895n = f16;
        this.f88882a.quadTo(f11, f12, f15, f16);
        int i12 = (int) f11;
        int i13 = this.f88896o;
        int i14 = (int) f12;
        rect.union(i12 - i13, i14 - i13, i12 + i13, i14 + i13);
        int i15 = (int) f15;
        int i16 = this.f88896o;
        int i17 = (int) f16;
        rect.union(i15 - i16, i17 - i16, i15 + i16, i17 + i16);
        this.f88886e = x11;
        this.f88887f = y11;
        this.f88898q.add(new PointF((x11 - this.f88884c) / zoom, (y11 - this.f88885d) / zoom));
        m96154h(x11, y11);
        return rect;
    }

    /* renamed from: q */
    public Rect m96163q(float x11, float y11, float zoom, float offsetx, float offsety) {
        float f11 = this.f88886e;
        float f12 = this.f88887f;
        float fAbs = Math.abs(x11 - f11);
        float fAbs2 = Math.abs(y11 - f12);
        if (fAbs < 1.0f && fAbs2 < 1.0f) {
            return null;
        }
        Rect rect = new Rect();
        float f13 = this.f88894m;
        int i11 = this.f88896o;
        float f14 = this.f88895n;
        rect.set(((int) f13) - i11, ((int) f14) - i11, ((int) f13) + i11, ((int) f14) + i11);
        float f15 = (x11 + f11) / 2.0f;
        this.f88894m = f15;
        float f16 = (y11 + f12) / 2.0f;
        this.f88895n = f16;
        this.f88882a.quadTo(f11, f12, f15, f16);
        int i12 = (int) f11;
        int i13 = this.f88896o;
        int i14 = (int) f12;
        rect.union(i12 - i13, i14 - i13, i12 + i13, i14 + i13);
        int i15 = (int) f15;
        int i16 = this.f88896o;
        int i17 = (int) f16;
        rect.union(i15 - i16, i17 - i16, i15 + i16, i17 + i16);
        this.f88886e = x11;
        this.f88887f = y11;
        this.f88898q.add(new PointF((x11 - offsetx) / zoom, (y11 - offsety) / zoom));
        m96154h(x11, y11);
        return rect;
    }

    /* renamed from: t */
    public void m96166t(float zoom, float ltx, float lty) {
        this.f88882a.lineTo(this.f88886e, this.f88887f);
        this.f88882a.reset();
        this.f88892k = (this.f88884c - ltx) / zoom;
        this.f88893l = (this.f88885d - lty) / zoom;
    }

    public String toString() {
        String str = "LiberalLine [mPoints = ";
        for (PointF pointF : this.f88898q) {
            str = str + "-->(x=" + pointF.x + ", y=" + pointF.y + ")";
        }
        return str + "]";
    }

    /* renamed from: v */
    public boolean m96168v(float x02, float y02) {
        C23764f c23764f = this;
        int i11 = 0;
        while (i11 < c23764f.f88898q.size() - 1) {
            PointF pointF = c23764f.f88898q.get(i11);
            int i12 = i11 + 1;
            PointF pointF2 = c23764f.f88898q.get(i12);
            if (c23764f.m96169w(pointF.x, pointF.y, pointF2.x, pointF2.y, x02 - c23764f.f88897p, y02) < 10.0d) {
                return true;
            }
            c23764f = this;
            i11 = i12;
        }
        return false;
    }

    /* renamed from: x */
    public void m96170x(int border) {
        this.f88896o = border;
    }

    /* renamed from: y */
    public void m96171y(float mOffsetX) {
        this.f88892k = mOffsetX;
    }

    /* renamed from: z */
    public void m96172z(float mOffsetY) {
        this.f88893l = mOffsetY;
    }

    /* renamed from: r */
    public void m96164r(float x11, float y11, float zoom) {
        this.f88888g = Float.MAX_VALUE;
        this.f88889h = Float.MAX_VALUE;
        this.f88890i = Float.MIN_VALUE;
        this.f88891j = Float.MIN_VALUE;
        this.f88882a.reset();
        this.f88882a.moveTo(x11, y11);
        this.f88898q.clear();
        this.f88898q.add(new PointF(0.0f, 0.0f));
        this.f88886e = x11;
        this.f88887f = y11;
        this.f88884c = x11;
        this.f88885d = y11;
        m96154h(x11, y11);
        this.f88894m = x11;
        this.f88895n = y11;
    }

    /* renamed from: s */
    public void m96165s(float x11, float y11, float zoom, float offsetx, float offsety) {
        this.f88888g = Float.MAX_VALUE;
        this.f88889h = Float.MAX_VALUE;
        this.f88890i = Float.MIN_VALUE;
        this.f88891j = Float.MIN_VALUE;
        this.f88882a.reset();
        this.f88882a.moveTo(x11, y11);
        this.f88898q.clear();
        this.f88898q.add(new PointF((x11 - offsetx) / zoom, (y11 - offsety) / zoom));
        this.f88886e = x11;
        this.f88887f = y11;
        this.f88884c = x11;
        this.f88885d = y11;
        m96154h(x11, y11);
        this.f88894m = x11;
        this.f88895n = y11;
    }

    /* renamed from: w */
    public final double m96169w(double x12, double y12, double x22, double y22, double x02, double y02) {
        double dM96167u = m96167u(x12, y12, x22, y22);
        double dM96167u2 = m96167u(x12, y12, x02, y02);
        double dM96167u3 = m96167u(x22, y22, x02, y02);
        if ((dM96167u3 + dM96167u2) - dM96167u < 1.0d) {
            return 0.0d;
        }
        if (dM96167u > 1.0E-6d) {
            double d11 = dM96167u3 * dM96167u3;
            double d12 = dM96167u * dM96167u;
            double d13 = dM96167u2 * dM96167u2;
            if (d11 < d12 + d13) {
                if (d13 >= d12 + d11) {
                    return dM96167u3;
                }
                double d14 = ((dM96167u + dM96167u2) + dM96167u3) / 2.0d;
                return (Math.sqrt((((d14 - dM96167u) * d14) * (d14 - dM96167u2)) * (d14 - dM96167u3)) * 2.0d) / dM96167u;
            }
        }
        return dM96167u2;
    }
}
