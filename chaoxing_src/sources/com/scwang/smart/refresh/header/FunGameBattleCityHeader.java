package com.scwang.smart.refresh.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.header.fungame.FunGameView;
import e20.InterfaceC32702f;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FunGameBattleCityHeader extends FunGameView {

    /* renamed from: Y0 */
    public static int f114097Y0 = 3;

    /* renamed from: Z0 */
    public static final float f114098Z0 = 0.33333334f;

    /* renamed from: a1 */
    public static final int f114099a1 = 360;

    /* renamed from: b1 */
    public static final int f114100b1 = 60;

    /* renamed from: c1 */
    public static final int f114101c1 = 8;

    /* renamed from: C0 */
    public int f114102C0;

    /* renamed from: P */
    public SparseArray<Queue<RectF>> f114103P;

    /* renamed from: P0 */
    public int f114104P0;

    /* renamed from: Q */
    public Queue<Point> f114105Q;

    /* renamed from: R */
    public Point f114106R;

    /* renamed from: S */
    public Random f114107S;

    /* renamed from: T */
    public float f114108T;

    /* renamed from: U */
    public int f114109U;

    /* renamed from: V */
    public int f114110V;

    /* renamed from: V0 */
    public int f114111V0;

    /* renamed from: W */
    public int f114112W;

    /* renamed from: W0 */
    public int f114113W0;

    /* renamed from: X0 */
    public boolean f114114X0;

    /* renamed from: a0 */
    public int f114115a0;

    /* renamed from: b0 */
    public int f114116b0;

    /* renamed from: c0 */
    public int f114117c0;

    public FunGameBattleCityHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView
    /* renamed from: t */
    public void mo121728t() {
        this.f114344D = 0;
        this.f114342B = this.f114350n;
        this.f114115a0 = InterpolatorC35245b.m140257c(1.0f);
        this.f114116b0 = InterpolatorC35245b.m140257c(4.0f);
        this.f114111V0 = 8;
        this.f114113W0 = 0;
        this.f114114X0 = true;
        this.f114109U = this.f114343C + this.f114112W + 60;
        this.f114110V = 360;
        this.f114103P = new SparseArray<>();
        for (int i11 = 0; i11 < f114097Y0; i11++) {
            this.f114103P.put(i11, new LinkedList());
        }
        this.f114105Q = new LinkedList();
    }

    public FunGameBattleCityHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114115a0 = 1;
        this.f114116b0 = 4;
        this.f114114X0 = true;
        this.f114107S = new Random();
    }

    /* renamed from: A */
    public void m121722A(Canvas canvas, int i11) {
        this.f114362z.setColor(this.f114346F);
        boolean zM121730v = m121730v(m121725D((int) this.f114342B), i11 - this.f114343C, this.f114342B);
        boolean zM121730v2 = m121730v(m121725D((int) (this.f114342B + this.f114343C)), i11 - r4, this.f114342B + this.f114343C);
        if (zM121730v || zM121730v2) {
            this.f114344D = 2;
        }
        int i12 = this.f114343C;
        float f11 = this.f114342B;
        float f12 = this.f114350n;
        canvas.drawRect(i11 - i12, f11 + f12, i11, f11 + i12 + f12, this.f114362z);
        int i13 = this.f114343C;
        int i14 = this.f114112W;
        float f13 = this.f114342B;
        canvas.drawRect((i11 - i13) - i14, f13 + ((i13 - i14) * 0.5f), i11 - i13, f13 + ((i13 - i14) * 0.5f) + i14, this.f114362z);
    }

    /* renamed from: B */
    public void m121723B(Canvas canvas, RectF rectF) {
        float f11 = rectF.left;
        int i11 = this.f114115a0;
        rectF.set(f11 + i11, rectF.top, rectF.right + i11, rectF.bottom);
        canvas.drawRect(rectF, this.f114362z);
        float f12 = rectF.top;
        int i12 = this.f114343C;
        int i13 = this.f114112W;
        float f13 = f12 + ((i12 - i13) * 0.5f);
        float f14 = rectF.right;
        canvas.drawRect(f14, f13, f14 + i13, f13 + i13, this.f114362z);
    }

    /* renamed from: C */
    public RectF m121724C(int i11) {
        float f11 = -(this.f114112W + this.f114343C);
        float f12 = (i11 * r0) + this.f114350n;
        return new RectF(f11, f12, (this.f114112W * 2.5f) + f11, this.f114343C + f12);
    }

    /* renamed from: D */
    public int m121725D(int i11) {
        int i12 = this.f114326e;
        int i13 = f114097Y0;
        int i14 = i11 / (i12 / i13);
        if (i14 >= i13) {
            i14 = i13 - 1;
        }
        if (i14 < 0) {
            return 0;
        }
        return i14;
    }

    /* renamed from: E */
    public void m121726E() {
        this.f114111V0 += 8;
        this.f114115a0 += InterpolatorC35245b.m140257c(1.0f);
        this.f114116b0 += InterpolatorC35245b.m140257c(1.0f);
        this.f114113W0 = 0;
        int i11 = this.f114109U;
        if (i11 > 12) {
            this.f114109U = i11 - 12;
        }
        int i12 = this.f114110V;
        if (i12 > 30) {
            this.f114110V = i12 - 30;
        }
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView, com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114343C = i11 / f114097Y0;
        int iFloor = (int) Math.floor((r0 * 0.33333334f) + 0.5f);
        this.f114112W = iFloor;
        this.f114108T = (iFloor - (this.f114350n * 2.0f)) * 0.5f;
        super.mo121650d(interfaceC32702f, i11, i12);
    }

    /* renamed from: u */
    public int m121729u() {
        return this.f114107S.nextInt(f114097Y0);
    }

    /* renamed from: v */
    public boolean m121730v(int i11, float f11, float f12) {
        RectF rectFPeek = this.f114103P.get(i11).peek();
        return rectFPeek != null && rectFPeek.contains(f11, f12);
    }

    /* renamed from: w */
    public boolean m121731w(Point point) {
        int iM121725D = m121725D(point.y);
        RectF rectFPeek = this.f114103P.get(iM121725D).peek();
        if (rectFPeek == null || !rectFPeek.contains(point.x, point.y)) {
            return false;
        }
        int i11 = this.f114113W0 + 1;
        this.f114113W0 = i11;
        if (i11 == this.f114111V0) {
            m121726E();
        }
        this.f114103P.get(iM121725D).poll();
        return true;
    }

    /* renamed from: x */
    public void m121732x(Canvas canvas, Point point) {
        int i11 = point.x - this.f114116b0;
        point.x = i11;
        canvas.drawCircle(i11, point.y, this.f114108T, this.f114362z);
    }

    /* renamed from: y */
    public void m121733y(Canvas canvas, int i11) {
        this.f114362z.setColor(this.f114347G);
        int i12 = this.f114102C0 + this.f114116b0;
        this.f114102C0 = i12;
        boolean z11 = false;
        if (i12 / this.f114110V == 1) {
            this.f114102C0 = 0;
        }
        if (this.f114102C0 == 0) {
            Point point = new Point();
            int i13 = this.f114343C;
            point.x = (i11 - i13) - this.f114112W;
            point.y = (int) (this.f114342B + (i13 * 0.5f));
            this.f114105Q.offer(point);
        }
        for (Point point2 : this.f114105Q) {
            if (m121731w(point2)) {
                this.f114106R = point2;
            } else {
                if (point2.x + this.f114108T <= 0.0f) {
                    z11 = true;
                }
                m121732x(canvas, point2);
            }
        }
        if (z11) {
            this.f114105Q.poll();
        }
        this.f114105Q.remove(this.f114106R);
        this.f114106R = null;
    }

    /* renamed from: z */
    public void m121734z(Canvas canvas, int i11) {
        this.f114362z.setColor(this.f114345E);
        int i12 = this.f114117c0 + this.f114115a0;
        this.f114117c0 = i12;
        if (i12 / this.f114109U == 1 || this.f114114X0) {
            this.f114117c0 = 0;
            this.f114114X0 = false;
        }
        int iM121729u = m121729u();
        boolean z11 = false;
        for (int i13 = 0; i13 < f114097Y0; i13++) {
            Queue<RectF> queue = this.f114103P.get(i13);
            if (this.f114117c0 == 0 && i13 == iM121729u) {
                queue.offer(m121724C(i13));
            }
            Iterator<RectF> it = queue.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RectF next = it.next();
                if (next.left >= i11) {
                    int i14 = this.f114104P0 + 1;
                    this.f114104P0 = i14;
                    if (i14 >= 8) {
                        this.f114344D = 2;
                        z11 = true;
                        break;
                    }
                    z11 = true;
                } else {
                    m121723B(canvas, next);
                }
            }
            if (this.f114344D == 2) {
                break;
            }
            if (z11) {
                queue.poll();
                z11 = false;
            }
        }
        invalidate();
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView
    /* renamed from: p */
    public void mo121727p(Canvas canvas, int i11, int i12) {
        m121722A(canvas, i11);
        int i13 = this.f114344D;
        if (i13 == 1 || i13 == 3 || i13 == 4) {
            m121734z(canvas, i11);
            m121733y(canvas, i11);
        }
        if (isInEditMode()) {
            int i14 = this.f114343C;
            m121723B(canvas, new RectF(i14, 0.0f, i14 * 2, i14));
            int i15 = this.f114343C;
            m121723B(canvas, new RectF(0.0f, i15, i15, i15 * 2));
            int i16 = this.f114343C;
            m121723B(canvas, new RectF(i16 * 3, i16 * 2, i16 * 4, i16 * 3));
        }
    }
}
