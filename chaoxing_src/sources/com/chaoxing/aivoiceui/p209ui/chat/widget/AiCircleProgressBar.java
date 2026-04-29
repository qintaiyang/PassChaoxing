package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.view.ShapeImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCircleProgressBar extends ShapeImageView {

    /* renamed from: c */
    public Paint f18487c;

    /* renamed from: d */
    public Paint f18488d;

    /* renamed from: e */
    public float f18489e;

    /* renamed from: f */
    public float f18490f;

    /* renamed from: g */
    public final RectF f18491g;

    /* renamed from: h */
    public int f18492h;

    public AiCircleProgressBar(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m21609c() {
        setEnabled(true);
        getShapeDrawableBuilder().m170098L0((int) C5659d.m18810a(getContext(), 1.0f)).m170108R();
        setImageResource(C5947R.drawable.cxai_ic_file_upload_retry);
        setVisibility(0);
    }

    public AiCircleProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18489e = 30.0f;
        this.f18490f = 3.0f;
        this.f18491g = new RectF();
        this.f18492h = 0;
        m21607a();
    }

    /* renamed from: b */
    public final void m21608b() {
        this.f18491g.left = ((getWidth() / 2.0f) - this.f18489e) + ((this.f18490f * 3.0f) / 2.0f);
        this.f18491g.top = ((getHeight() / 2.0f) - this.f18489e) + ((this.f18490f * 3.0f) / 2.0f);
        this.f18491g.right = ((getWidth() / 2.0f) + this.f18489e) - ((this.f18490f * 3.0f) / 2.0f);
        this.f18491g.bottom = ((getHeight() / 2.0f) + this.f18489e) - ((this.f18490f * 3.0f) / 2.0f);
    }

    public void setCircleRadius(float f11) {
        this.f18489e = f11;
    }

    /* renamed from: a */
    private void m21607a() {
        this.f18490f = C5659d.m18810a(getContext(), 1.0f);
        Paint paint = new Paint();
        this.f18487c = paint;
        paint.setAntiAlias(true);
        this.f18487c.setColor(-1);
        this.f18487c.setStrokeWidth(this.f18490f);
        this.f18487c.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f18488d = paint2;
        paint2.setAntiAlias(true);
        this.f18488d.setColor(-1);
        this.f18488d.setStyle(Paint.Style.FILL);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (isEnabled()) {
            return;
        }
        canvas.save();
        if (this.f18491g.width() == 0.0f) {
            m21608b();
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f18489e, this.f18487c);
        canvas.drawArc(this.f18491g, -90.0f, this.f18492h, true, this.f18488d);
        canvas.restore();
    }

    @MainThread
    public void setProgress(int i11) {
        if (isEnabled()) {
            getShapeDrawableBuilder().m170098L0(0).m170108R();
            setImageResource(0);
        }
        setEnabled(false);
        this.f18492h = (int) Math.min(360.0f, (i11 * 360.0f) / 100.0f);
        postInvalidate();
        setVisibility(0);
    }
}
