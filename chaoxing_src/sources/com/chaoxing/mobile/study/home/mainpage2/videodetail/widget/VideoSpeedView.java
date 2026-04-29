package com.chaoxing.mobile.study.home.mainpage2.videodetail.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import ie.C33961g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoSpeedView extends RelativeLayout {

    /* renamed from: a */
    public ArcView f83256a;

    /* renamed from: b */
    public TextView f83257b;

    /* renamed from: c */
    public Direction f83258c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ArcView extends View {

        /* renamed from: a */
        public Rect f83259a;

        /* renamed from: b */
        public Path f83260b;

        /* renamed from: c */
        public Paint f83261c;

        /* renamed from: d */
        public int f83262d;

        /* renamed from: e */
        public Direction f83263e;

        public ArcView(Context context) {
            this(context, null);
        }

        public ArcView(Context context, @Nullable AttributeSet attrs) {
            this(context, attrs, 0);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            if (this.f83263e == Direction.RIGHT) {
                this.f83259a.set(0, 0, getMeasuredWidth() - this.f83262d, getMeasuredHeight());
                canvas.drawRect(this.f83259a, this.f83261c);
                this.f83260b.moveTo(getMeasuredWidth() - this.f83262d, 0.0f);
                this.f83260b.quadTo(getMeasuredWidth() + this.f83262d, getMeasuredHeight() >> 1, getMeasuredWidth() - this.f83262d, getMeasuredHeight());
            } else {
                this.f83259a.set(this.f83262d, 0, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRect(this.f83259a, this.f83261c);
                this.f83260b.moveTo(this.f83262d, 0.0f);
                this.f83260b.quadTo(-this.f83262d, getMeasuredHeight() >> 1, this.f83262d, getMeasuredHeight());
            }
            canvas.drawPath(this.f83260b, this.f83261c);
        }

        public void setArcDirection(Direction direction) {
            this.f83263e = direction;
            invalidate();
        }

        public ArcView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
            super(context, attrs, defStyleAttr);
            this.f83259a = new Rect(0, 0, 0, 0);
            this.f83260b = new Path();
            this.f83263e = Direction.LEFT;
            this.f83262d = C33961g.m137143a(getContext(), 40.0f);
            Paint paint = new Paint();
            this.f83261c = paint;
            paint.setAntiAlias(true);
            this.f83261c.setStyle(Paint.Style.FILL);
            this.f83261c.setColor(Color.parseColor("#3EFFFFFF"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Direction {
        LEFT,
        RIGHT
    }

    public VideoSpeedView(Context context) {
        super(context);
        this.f83258c = Direction.LEFT;
        m90152a();
    }

    /* renamed from: a */
    public final void m90152a() {
        ArcView arcView = new ArcView(getContext());
        this.f83256a = arcView;
        addView(arcView);
        TextView textView = new TextView(getContext());
        this.f83257b = textView;
        textView.setTextSize(2, 14.0f);
        this.f83257b.setSingleLine();
        this.f83257b.setEllipsize(TextUtils.TruncateAt.END);
        this.f83257b.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f83257b.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 5.0f));
        addView(this.f83257b);
        setDirection(this.f83258c);
    }

    /* renamed from: b */
    public final void m90153b() {
        this.f83256a.setArcDirection(this.f83258c);
    }

    /* renamed from: c */
    public final void m90154c() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f83257b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        if (this.f83258c == Direction.LEFT) {
            layoutParams.addRule(15);
            layoutParams.addRule(9);
            layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 20.0f);
            layoutParams.rightMargin = 0;
            this.f83257b.setText("3X快进中");
            this.f83257b.setGravity(3);
            this.f83257b.setCompoundDrawablesRelativeWithIntrinsicBounds(C8207R.drawable.ic_main_video_fast, 0, 0, 0);
        } else {
            layoutParams.addRule(15);
            layoutParams.addRule(11);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 20.0f);
            this.f83257b.setText("3X快退中");
            this.f83257b.setGravity(5);
            this.f83257b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C8207R.drawable.ic_main_video_slow, 0);
        }
        this.f83257b.setLayoutParams(layoutParams);
    }

    public void setDirection(Direction direction) {
        this.f83258c = direction;
        m90153b();
        m90154c();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() / 2) - C6514d.m23592a(getContext(), 50.0f)), 1073741824), heightMeasureSpec);
    }

    public VideoSpeedView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f83258c = Direction.LEFT;
        m90152a();
    }

    public VideoSpeedView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83258c = Direction.LEFT;
        m90152a();
    }
}
