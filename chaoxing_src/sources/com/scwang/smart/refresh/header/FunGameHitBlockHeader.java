package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.header.fungame.FunGameView;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32702f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FunGameHitBlockHeader extends FunGameView {

    /* renamed from: V0 */
    public static final int f114118V0 = 5;

    /* renamed from: W0 */
    public static final int f114119W0 = 3;

    /* renamed from: X0 */
    public static final float f114120X0 = 0.01806f;

    /* renamed from: Y0 */
    public static final float f114121Y0 = 0.8f;

    /* renamed from: Z0 */
    public static final float f114122Z0 = 0.08f;

    /* renamed from: a1 */
    public static final int f114123a1 = 30;

    /* renamed from: b1 */
    public static final float f114124b1 = 1.0f;

    /* renamed from: c1 */
    public static final int f114125c1 = 3;

    /* renamed from: C0 */
    public int f114126C0;

    /* renamed from: P */
    public float f114127P;

    /* renamed from: P0 */
    public int f114128P0;

    /* renamed from: Q */
    public float f114129Q;

    /* renamed from: R */
    public float f114130R;

    /* renamed from: S */
    public Paint f114131S;

    /* renamed from: T */
    public float f114132T;

    /* renamed from: U */
    public float f114133U;

    /* renamed from: V */
    public float f114134V;

    /* renamed from: W */
    public float f114135W;

    /* renamed from: a0 */
    public List<Point> f114136a0;

    /* renamed from: b0 */
    public boolean f114137b0;

    /* renamed from: c0 */
    public int f114138c0;

    public FunGameHitBlockHeader(Context context) {
        this(context, null);
    }

    /* renamed from: x */
    public void m121738x(Canvas canvas) {
        Canvas canvas2;
        int i11 = 0;
        while (true) {
            int i12 = this.f114126C0;
            if (i11 >= i12 * 5) {
                return;
            }
            int i13 = i11 / i12;
            int i14 = i11 % i12;
            Iterator<Point> it = this.f114136a0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f114131S.setColor(ColorUtils.setAlphaComponent(this.f114345E, 255 / (i14 + 1)));
                    float f11 = this.f114132T;
                    float f12 = this.f114129Q;
                    float f13 = f11 + (i14 * (f12 + 1.0f));
                    float f14 = i13;
                    float f15 = this.f114127P;
                    float f16 = (f14 * (f15 + 1.0f)) + 1.0f;
                    canvas2 = canvas;
                    canvas2.drawRect(f13, f16, f13 + f12, f16 + f15, this.f114131S);
                    break;
                }
                if (it.next().equals(i14, i13)) {
                    canvas2 = canvas;
                    break;
                }
            }
            i11++;
            canvas = canvas2;
        }
    }

    public FunGameHitBlockHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.FunGameHitBlockHeader);
        this.f114128P0 = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.FunGameHitBlockHeader_srlBallSpeed, InterpolatorC35245b.m140257c(3.0f));
        this.f114126C0 = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.FunGameHitBlockHeader_srlBlockHorizontalNum, 3);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameHitBlockHeader_fghBallSpeed)) {
            this.f114128P0 = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.FunGameHitBlockHeader_fghBallSpeed, InterpolatorC35245b.m140257c(3.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameHitBlockHeader_fghBlockHorizontalNum)) {
            this.f114126C0 = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.FunGameHitBlockHeader_fghBlockHorizontalNum, 3);
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f114131S = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f114130R = InterpolatorC35245b.m140257c(4.0f);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView
    /* renamed from: t */
    public void mo121728t() {
        this.f114134V = this.f114133U - (this.f114130R * 3.0f);
        this.f114135W = (int) (this.f114326e * 0.5f);
        this.f114342B = 1.0f;
        this.f114138c0 = 30;
        this.f114137b0 = true;
        List<Point> list = this.f114136a0;
        if (list == null) {
            this.f114136a0 = new ArrayList();
        } else {
            list.clear();
        }
    }

    /* renamed from: u */
    public boolean m121735u(float f11, float f12) {
        boolean z11;
        int i11 = (int) ((((f11 - this.f114132T) - this.f114130R) - this.f114128P0) / this.f114129Q);
        if (i11 == this.f114126C0) {
            i11--;
        }
        int i12 = (int) (f12 / this.f114127P);
        if (i12 == 5) {
            i12--;
        }
        Point point = new Point();
        point.set(i11, i12);
        Iterator<Point> it = this.f114136a0.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            if (it.next().equals(point.x, point.y)) {
                z11 = true;
                break;
            }
        }
        if (!z11) {
            this.f114136a0.add(point);
        }
        return !z11;
    }

    /* renamed from: v */
    public boolean m121736v(float f11) {
        float f12 = f11 - this.f114342B;
        return f12 >= 0.0f && f12 <= ((float) this.f114343C);
    }

    /* renamed from: w */
    public void m121737w(Canvas canvas, int i11) {
        this.f114362z.setColor(this.f114347G);
        float f11 = this.f114134V;
        if (f11 <= this.f114132T + (this.f114126C0 * this.f114129Q) + ((r2 - 1) * 1.0f) + this.f114130R && m121735u(f11, this.f114135W)) {
            this.f114137b0 = false;
        }
        float f12 = this.f114134V;
        float f13 = this.f114132T;
        float f14 = this.f114130R;
        if (f12 <= f13 + f14) {
            this.f114137b0 = false;
        }
        float f15 = f12 + f14;
        float f16 = this.f114133U;
        if (f15 < f16 || f12 - f14 >= f16 + this.f114129Q) {
            if (f12 > i11) {
                this.f114344D = 2;
            }
        } else if (m121736v(this.f114135W)) {
            if (this.f114136a0.size() == this.f114126C0 * 5) {
                this.f114344D = 2;
                return;
            }
            this.f114137b0 = true;
        }
        float f17 = this.f114135W;
        float f18 = this.f114130R;
        if (f17 <= f18 + 1.0f) {
            this.f114138c0 = 150;
        } else if (f17 >= (this.f114326e - f18) - 1.0f) {
            this.f114138c0 = 210;
        }
        if (this.f114137b0) {
            this.f114134V -= this.f114128P0;
        } else {
            this.f114134V += this.f114128P0;
        }
        float fTan = f17 - (((float) Math.tan(Math.toRadians(this.f114138c0))) * this.f114128P0);
        this.f114135W = fTan;
        canvas.drawCircle(this.f114134V, fTan, this.f114130R, this.f114362z);
        invalidate();
    }

    /* renamed from: y */
    public void m121739y(Canvas canvas) {
        this.f114362z.setColor(this.f114346F);
        float f11 = this.f114133U;
        float f12 = this.f114342B;
        canvas.drawRect(f11, f12, f11 + this.f114129Q, f12 + this.f114343C, this.f114362z);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView, com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        int measuredWidth = getMeasuredWidth();
        float f11 = ((i11 * 1.0f) / 5.0f) - 1.0f;
        this.f114127P = f11;
        float f12 = measuredWidth;
        this.f114129Q = 0.01806f * f12;
        this.f114132T = 0.08f * f12;
        this.f114133U = f12 * 0.8f;
        this.f114343C = (int) (f11 * 1.6f);
        super.mo121650d(interfaceC32702f, i11, i12);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameView
    /* renamed from: p */
    public void mo121727p(Canvas canvas, int i11, int i12) {
        m121738x(canvas);
        m121739y(canvas);
        int i13 = this.f114344D;
        if (i13 != 1 && i13 != 3 && i13 != 4 && !isInEditMode()) {
            return;
        }
        m121737w(canvas, i11);
    }
}
