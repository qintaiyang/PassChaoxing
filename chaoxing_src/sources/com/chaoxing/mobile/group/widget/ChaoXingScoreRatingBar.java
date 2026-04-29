package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChaoXingScoreRatingBar extends View {

    /* renamed from: a */
    public int f56941a;

    /* renamed from: b */
    public int f56942b;

    /* renamed from: c */
    public Drawable f56943c;

    /* renamed from: d */
    public Drawable f56944d;

    /* renamed from: e */
    public int f56945e;

    /* renamed from: f */
    public int f56946f;

    /* renamed from: g */
    public float f56947g;

    /* renamed from: h */
    public boolean f56948h;

    /* renamed from: i */
    public InterfaceC15968a f56949i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.ChaoXingScoreRatingBar$a */
    public interface InterfaceC15968a {
        /* renamed from: a */
        void mo56082a(int progress);
    }

    public ChaoXingScoreRatingBar(Context context) {
        this(context, null);
    }

    public synchronized int getMax() {
        return this.f56941a;
    }

    public synchronized int getProgress() {
        return this.f56942b;
    }

    public synchronized void setMax(int max) {
        this.f56941a = max;
    }

    public synchronized void setProgress(int progress) {
        int i11 = this.f56941a;
        if (progress > i11) {
            progress = i11;
        } else if (progress < 0) {
            progress = 0;
        }
        this.f56942b = progress;
        postInvalidate();
    }

    public ChaoXingScoreRatingBar(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f56941a = 100;
        this.f56945e = 5;
        this.f56948h = false;
        this.f56943c = AppCompatResources.getDrawable(context, C8207R.drawable.star_yellow);
        this.f56944d = AppCompatResources.getDrawable(context, C8207R.drawable.star_grey);
    }

    private int getProgressPerStar() {
        return this.f56941a / this.f56945e;
    }

    /* renamed from: a */
    public final void m61803a(Canvas canvas) {
        Rect rect = new Rect(0, 0, this.f56944d.getIntrinsicWidth(), this.f56944d.getIntrinsicHeight());
        for (int i11 = 0; i11 < this.f56945e; i11++) {
            this.f56944d.setBounds(rect);
            this.f56944d.draw(canvas);
            rect.offset(this.f56944d.getIntrinsicWidth() + this.f56946f, 0);
        }
    }

    /* renamed from: b */
    public final void m61804b(Canvas canvas) {
        int i11 = (this.f56942b * this.f56945e) / this.f56941a;
        Rect rect = new Rect(0, 0, this.f56943c.getIntrinsicWidth(), this.f56943c.getIntrinsicHeight());
        for (int i12 = 0; i12 < i11; i12++) {
            this.f56943c.setBounds(rect);
            this.f56943c.draw(canvas);
            rect.offset(this.f56943c.getIntrinsicWidth() + this.f56946f, 0);
        }
        int progressPerStar = getProgressPerStar();
        int intrinsicWidth = ((this.f56942b % progressPerStar) * this.f56943c.getIntrinsicWidth()) / progressPerStar;
        rect.right = rect.left + intrinsicWidth;
        canvas.save();
        canvas.translate(rect.left, 0.0f);
        canvas.clipRect(0, 0, intrinsicWidth, rect.bottom);
        Drawable drawable = this.f56943c;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f56943c.getIntrinsicHeight());
        this.f56943c.draw(canvas);
        canvas.restore();
    }

    /* renamed from: c */
    public final boolean m61805c(MotionEvent event) {
        if (this.f56948h) {
            return true;
        }
        if (Math.abs(event.getX() - this.f56947g) > ViewConfiguration.get(getContext()).getScaledTouchSlop() || event.getEventTime() - event.getDownTime() > ViewConfiguration.getLongPressTimeout()) {
            this.f56948h = true;
        }
        return this.f56948h;
    }

    public void setOnProgressChangeListener(InterfaceC15968a onProgressChangeListener) {
        this.f56949i = onProgressChangeListener;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m61803a(canvas);
        m61804b(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (mode != 1073741824) {
            size = this.f56943c.getIntrinsicWidth() * this.f56945e;
        }
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode2 != 1073741824) {
            size2 = this.f56943c.getIntrinsicHeight();
        }
        setMeasuredDimension(size, size2);
        int intrinsicWidth = this.f56943c.getIntrinsicWidth();
        int i11 = this.f56945e;
        this.f56946f = (size - (intrinsicWidth * i11)) / (i11 - 1);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float x11 = event.getX();
        int action = event.getAction();
        boolean z11 = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && !m61805c(event)) {
                    return true;
                }
            } else if (!m61805c(event)) {
                z11 = true;
            }
            int progressPerStar = getProgressPerStar();
            int intrinsicWidth = progressPerStar * ((int) ((this.f56946f + x11) / (this.f56943c.getIntrinsicWidth() + this.f56946f)));
            float intrinsicWidth2 = x11 - ((this.f56943c.getIntrinsicWidth() + this.f56946f) * r8);
            if (intrinsicWidth2 > 0.0f) {
                if (z11) {
                    intrinsicWidth += progressPerStar;
                } else {
                    intrinsicWidth = (int) (intrinsicWidth + ((intrinsicWidth2 * progressPerStar) / this.f56943c.getIntrinsicWidth()));
                }
            }
            setProgress(intrinsicWidth);
            InterfaceC15968a interfaceC15968a = this.f56949i;
            if (interfaceC15968a != null) {
                interfaceC15968a.mo56082a(intrinsicWidth);
            }
            return true;
        }
        this.f56947g = x11;
        this.f56948h = false;
        return true;
    }
}
