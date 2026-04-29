package com.chaoxing.mobile.study.home.record.commonuse;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordPageIndicator extends LinearLayout {
    public RecordPageIndicator(Context context) {
        this(context, null);
    }

    public void setIndicatorCount(int count) {
        if (count < 2) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int i11 = 0;
        while (i11 < count) {
            View c22634a = new C22634a(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = (int) C6514d.m23592a(getContext(), 4.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 4.0f);
            layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 5.0f);
            c22634a.setLayoutParams(layoutParams);
            c22634a.setSelected(i11 == 0);
            addView(c22634a);
            i11++;
        }
        setVisibility(0);
    }

    public void setSelectIndicator(int index) {
        int i11 = 0;
        while (i11 < getChildCount()) {
            getChildAt(i11).setSelected(index == i11);
            i11++;
        }
        requestLayout();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.commonuse.RecordPageIndicator$a */
    public static class C22634a extends View {

        /* renamed from: a */
        public final Paint f83619a;

        /* renamed from: b */
        public final RectF f83620b;

        public C22634a(Context context) {
            super(context);
            Paint paint = new Paint();
            this.f83619a = paint;
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            this.f83620b = new RectF();
        }

        /* renamed from: a */
        public final int m90592a() {
            if (isSelected()) {
                return -16737793;
            }
            return -2564635;
        }

        @Override // android.view.View
        public void draw(@NonNull Canvas canvas) {
            super.draw(canvas);
            this.f83619a.setColor(m90592a());
            canvas.save();
            this.f83620b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            canvas.drawRoundRect(this.f83620b, (getMeasuredHeight() * 1.0f) / 2.0f, (getMeasuredHeight() * 1.0f) / 2.0f, this.f83619a);
            canvas.restore();
        }
    }

    public RecordPageIndicator(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RecordPageIndicator(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(0);
    }

    /* renamed from: a */
    public boolean m90591a() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
