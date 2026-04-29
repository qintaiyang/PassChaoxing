package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p900qw.C39333e;
import pw.AbstractC39145f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BufferedSeekBar extends SeekBar {

    /* renamed from: a */
    public AbstractC39145f f86197a;

    /* renamed from: b */
    public boolean f86198b;

    /* renamed from: c */
    public boolean f86199c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.BufferedSeekBar$a */
    public class C23371a extends C39333e {
        public C23371a() {
        }

        @Override // pw.AbstractC39140a, pw.AbstractC39146g
        /* renamed from: K */
        public void mo93695K(Canvas canvas) {
            super.mo93695K(canvas);
            BufferedSeekBar.this.postInvalidate();
        }
    }

    public BufferedSeekBar(Context context) {
        super(context);
        this.f86198b = true;
        m93693c();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m93692b(canvas);
    }

    /* renamed from: c */
    public void m93693c() {
        this.f86197a = new C23371a();
    }

    /* renamed from: d */
    public boolean m93694d() {
        return this.f86198b && isEnabled() && getSecondaryProgress() < getMax() && (this.f86199c || getProgress() >= getSecondaryProgress());
    }

    public void setEnableBuffer(boolean enable) {
        this.f86198b = enable;
        invalidate();
    }

    public void setShowOnBuffing(boolean showOnBuffing) {
        this.f86199c = showOnBuffing;
        invalidate();
    }

    public void setSpriteColor(int color) {
        this.f86197a.mo159368v(color);
    }

    /* renamed from: a */
    public final int m93691a(float dp2) {
        return (int) ((getResources().getDisplayMetrics().density * dp2) + 0.5f);
    }

    /* renamed from: b */
    public void m93692b(Canvas canvas) {
        if (m93694d()) {
            if (!this.f86197a.isRunning()) {
                this.f86197a.start();
            }
            Drawable thumb = getThumb();
            if (thumb != null) {
                Rect bounds = thumb.getBounds();
                int intrinsicWidth = getThumb().getIntrinsicWidth();
                this.f86197a.setBounds(new Rect((bounds.left + intrinsicWidth) - getThumbOffset(), bounds.top + m93691a(2.0f), ((bounds.right + intrinsicWidth) - getThumbOffset()) - m93691a(4.0f), bounds.bottom - m93691a(2.0f)));
                this.f86197a.draw(canvas);
                return;
            }
            return;
        }
        this.f86197a.stop();
    }

    public BufferedSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86198b = true;
        m93693c();
    }

    public BufferedSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f86198b = true;
        m93693c();
    }
}
