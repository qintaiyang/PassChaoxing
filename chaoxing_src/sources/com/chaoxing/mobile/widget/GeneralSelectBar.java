package com.chaoxing.mobile.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GeneralSelectBar extends RelativeLayout {

    /* renamed from: o */
    public static final String f86297o = "GeneralSelectBar";

    /* renamed from: p */
    public static final float f86298p = -1.0f;

    /* renamed from: q */
    public static final int f86299q = -2;

    /* renamed from: a */
    public RadioGroup f86300a;

    /* renamed from: b */
    public LinearLayout f86301b;

    /* renamed from: c */
    public int f86302c;

    /* renamed from: d */
    public int f86303d;

    /* renamed from: e */
    public int f86304e;

    /* renamed from: f */
    public int f86305f;

    /* renamed from: g */
    public int f86306g;

    /* renamed from: h */
    public int f86307h;

    /* renamed from: i */
    public float f86308i;

    /* renamed from: j */
    public float f86309j;

    /* renamed from: k */
    public float f86310k;

    /* renamed from: l */
    public float f86311l;

    /* renamed from: m */
    public float f86312m;

    /* renamed from: n */
    public float f86313n;

    public GeneralSelectBar(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m93757b(int position, float positionOffset, float startOffset) {
        float f11 = position;
        this.f86308i = f11 + positionOffset + startOffset;
        this.f86309j = 1.0f - (2.0f * startOffset);
        this.f86310k = (((this.f86300a.getChildCount() - 1) - positionOffset) - f11) + startOffset;
        m93759d();
        requestLayout();
    }

    public GeneralSelectBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m93756a(Context context) {
        if (this.f86301b == null) {
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(this.f86307h, (ViewGroup) this, false);
            this.f86301b = linearLayout;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((ImageView) linearLayout.findViewById(C8207R.id.leftEmpty)).getLayoutParams();
            float f11 = this.f86308i;
            if (f11 != -1.0f) {
                layoutParams.weight = f11;
            } else {
                layoutParams.weight = 0.0f;
            }
            ImageView imageView = (ImageView) this.f86301b.findViewById(C8207R.id.scrollCube);
            imageView.setImageResource(this.f86302c);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            imageView.setPadding(this.f86305f, this.f86303d, this.f86306g, this.f86304e);
            float f12 = this.f86309j;
            if (f12 != -1.0f) {
                layoutParams2.weight = f12;
            } else {
                layoutParams2.weight = 1.0f;
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((ImageView) this.f86301b.findViewById(C8207R.id.rightEmpty)).getLayoutParams();
            float f13 = this.f86310k;
            if (f13 != -1.0f) {
                layoutParams3.weight = f13;
            } else {
                layoutParams3.weight = 1.0f;
            }
            addView(this.f86301b);
        }
    }

    /* renamed from: c */
    public final void m93758c(int childNum, float weight) {
        View childAt = this.f86301b.getChildAt(childNum);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
        layoutParams.weight = weight;
        childAt.setLayoutParams(layoutParams);
        childAt.invalidate();
    }

    /* renamed from: d */
    public final void m93759d() {
        if (this.f86301b != null) {
            m93758c(0, this.f86308i);
            m93758c(1, this.f86309j);
            m93758c(2, this.f86310k);
            this.f86311l = this.f86308i;
            this.f86312m = this.f86309j;
            this.f86313n = this.f86310k;
        }
    }

    public ImageView getCenterBackgroudView() {
        return (ImageView) this.f86301b.getChildAt(1);
    }

    public GeneralSelectBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86308i = -1.0f;
        this.f86309j = -1.0f;
        this.f86310k = -1.0f;
        setGravity(16);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C8207R.styleable.GeneralSelectBar);
        this.f86302c = typedArrayObtainStyledAttributes.getResourceId(C8207R.styleable.GeneralSelectBar_centerBlockBackgroundResource, 0);
        this.f86307h = typedArrayObtainStyledAttributes.getResourceId(C8207R.styleable.GeneralSelectBar_centerBlockLayoutResource, 0);
        this.f86303d = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.GeneralSelectBar_centerBlockPaddingTop, -2.0f);
        this.f86304e = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.GeneralSelectBar_centerBlockPaddingBottom, -2.0f);
        this.f86305f = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.GeneralSelectBar_centerBlockPaddingLeft, -2.0f);
        this.f86306g = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.GeneralSelectBar_centerBlockPaddingRight, -2.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f86302c != 0 && this.f86307h != 0 && this.f86304e != -2 && this.f86303d != -2 && this.f86306g != -2 && this.f86305f != -2) {
            m93756a(getContext());
            return;
        }
        throw new RuntimeException("should set center scroll block backgroud resource and padding.");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        RadioGroup radioGroup = (RadioGroup) findViewById(C8207R.id.rgContainer);
        this.f86300a = radioGroup;
        if (radioGroup != null) {
            radioGroup.bringToFront();
            invalidate();
            return;
        }
        throw new RuntimeException("must have an RadioGroup with id rgContainer in your xml");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
    }
}
