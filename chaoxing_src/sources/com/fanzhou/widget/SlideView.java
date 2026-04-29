package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SlideView extends RelativeLayout {

    /* renamed from: a */
    public boolean f100596a;

    public SlideView(Context context) {
        super(context);
        this.f100596a = true;
    }

    /* renamed from: a */
    public boolean m107174a() {
        return this.f100596a;
    }

    /* renamed from: b */
    public void m107175b() {
        View viewFindViewById = findViewById(C25727R.id.item_view);
        View viewFindViewById2 = findViewById(C25727R.id.options);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            return;
        }
        if (this.f100596a) {
            viewFindViewById2.setVisibility(0);
        } else {
            viewFindViewById2.setVisibility(8);
        }
        viewFindViewById2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewFindViewById2.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        viewFindViewById.setLayoutParams(marginLayoutParams);
    }

    public void setSlide(boolean slide) {
        this.f100596a = slide;
    }

    public SlideView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100596a = true;
    }

    public SlideView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100596a = true;
    }
}
