package com.chaoxing.mobile.group.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chaoxing.mobile.C8207R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StarRatingView extends LinearLayout {

    /* renamed from: a */
    public Drawable f56811a;

    /* renamed from: b */
    public Drawable f56812b;

    /* renamed from: c */
    public Drawable f56813c;

    /* renamed from: d */
    public boolean f56814d;

    /* renamed from: e */
    public float f56815e;

    /* renamed from: f */
    public List<ImageView> f56816f;

    /* renamed from: g */
    public float[] f56817g;

    /* renamed from: h */
    public float f56818h;

    /* renamed from: i */
    public float f56819i;

    /* renamed from: j */
    public int f56820j;

    /* renamed from: k */
    public InterfaceC15956a f56821k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.util.StarRatingView$a */
    public interface InterfaceC15956a {
        /* renamed from: a */
        void m61595a(int rate);
    }

    public StarRatingView(Context context) {
        super(context);
        this.f56817g = new float[11];
    }

    /* renamed from: a */
    public final int m61594a(float x11) {
        float f11 = x11 - this.f56820j;
        int i11 = 0;
        while (true) {
            float[] fArr = this.f56817g;
            if (i11 >= fArr.length) {
                return 10;
            }
            if (fArr[i11] > f11) {
                return i11;
            }
            i11++;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f56814d) {
            return super.onTouchEvent(event);
        }
        setRate(m61594a(event.getX()));
        return true;
    }

    public void setOnRateChangeListener(InterfaceC15956a l11) {
        this.f56821k = l11;
    }

    public StarRatingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f56817g = new float[11];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.StarRatingView);
        this.f56811a = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.StarRatingView_stat_on);
        this.f56812b = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.StarRatingView_stat_off);
        this.f56813c = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.StarRatingView_stat_half);
        this.f56814d = typedArrayObtainStyledAttributes.getBoolean(C8207R.styleable.StarRatingView_ratable, false);
        this.f56819i = this.f56811a.getIntrinsicWidth() / 2;
        float intrinsicWidth = this.f56811a.getIntrinsicWidth();
        this.f56818h = intrinsicWidth;
        this.f56815e = typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.StarRatingView_star_padding, intrinsicWidth / 3.0f);
        this.f56820j = getPaddingLeft();
        this.f56816f = new ArrayList();
        for (int i11 = 0; i11 < 5; i11++) {
            ImageView imageView = new ImageView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 != 0 && i11 != 4) {
                float f11 = this.f56815e;
                layoutParams.setMargins(((int) f11) / 2, 0, ((int) f11) / 2, 0);
                float[] fArr = this.f56817g;
                int i12 = i11 * 2;
                float f12 = i11;
                float f13 = (this.f56818h * f12) + (f12 * this.f56815e);
                fArr[i12] = f13;
                fArr[i12 + 1] = f13 + (this.f56819i / 2.0f);
            }
            if (i11 == 0) {
                layoutParams.setMargins(0, 0, ((int) this.f56815e) / 2, 0);
                float[] fArr2 = this.f56817g;
                fArr2[0] = 0.0f;
                fArr2[1] = this.f56819i;
            }
            if (i11 == 4) {
                layoutParams.setMargins(((int) this.f56815e) / 2, 0, 0, 0);
                float[] fArr3 = this.f56817g;
                int i13 = i11 * 2;
                float f14 = i11;
                float f15 = (this.f56818h * f14) + (f14 * this.f56815e);
                fArr3[i13] = f15;
                float f16 = this.f56819i;
                fArr3[i13 + 1] = f15 + (f16 / 2.0f);
                fArr3[10] = fArr3[9] + (f16 / 2.0f);
            }
            imageView.setLayoutParams(layoutParams);
            imageView.setImageDrawable(this.f56812b);
            this.f56816f.add(imageView);
            addView(this.f56816f.get(i11));
        }
        setOrientation(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setRate(int rate) {
        boolean z11;
        InterfaceC15956a interfaceC15956a;
        removeAllViews();
        int i11 = rate / 2;
        if (rate % 2 == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        for (int i12 = 0; i12 < this.f56816f.size(); i12++) {
            if (i12 < i11) {
                this.f56816f.get(i12).setImageDrawable(this.f56811a);
            } else {
                this.f56816f.get(i12).setImageDrawable(this.f56812b);
            }
            if (z11 && i12 == i11) {
                this.f56816f.get(i12).setImageDrawable(this.f56813c);
            }
            addView(this.f56816f.get(i12));
        }
        if (this.f56814d && (interfaceC15956a = this.f56821k) != null) {
            interfaceC15956a.m61595a(rate);
        }
    }
}
