package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.view.ShapeImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCircleProgressBar extends ShapeImageView {

    /* renamed from: c */
    public Paint f16760c;

    /* renamed from: d */
    public Paint f16761d;

    /* renamed from: e */
    public float f16762e;

    /* renamed from: f */
    public float f16763f;

    /* renamed from: g */
    public final RectF f16764g;

    /* renamed from: h */
    public int f16765h;

    public AiCircleProgressBar(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public void m18360c() {
        setEnabled(true);
        getShapeDrawableBuilder().L0((int) C5133d.m15540a(getContext(), 1.0f)).R();
        setImageResource(C5421R.drawable.cxai_ic_file_upload_retry);
        setVisibility(0);
    }

    public AiCircleProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16762e = 30.0f;
        this.f16763f = 3.0f;
        this.f16764g = new RectF();
        this.f16765h = 0;
        m18358a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m18359b() {
        this.f16764g.left = ((getWidth() / 2.0f) - this.f16762e) + ((this.f16763f * 3.0f) / 2.0f);
        this.f16764g.top = ((getHeight() / 2.0f) - this.f16762e) + ((this.f16763f * 3.0f) / 2.0f);
        this.f16764g.right = ((getWidth() / 2.0f) + this.f16762e) - ((this.f16763f * 3.0f) / 2.0f);
        this.f16764g.bottom = ((getHeight() / 2.0f) + this.f16762e) - ((this.f16763f * 3.0f) / 2.0f);
    }

    public void setCircleRadius(float f10) {
        this.f16762e = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m18358a() {
        this.f16763f = C5133d.m15540a(getContext(), 1.0f);
        Paint paint = new Paint();
        this.f16760c = paint;
        paint.setAntiAlias(true);
        this.f16760c.setColor(-1);
        this.f16760c.setStrokeWidth(this.f16763f);
        this.f16760c.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f16761d = paint2;
        paint2.setAntiAlias(true);
        this.f16761d.setColor(-1);
        this.f16761d.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(@NonNull Canvas canvas) {
        super/*android.widget.ImageView*/.onDraw(canvas);
        if (isEnabled()) {
            return;
        }
        canvas.save();
        if (this.f16764g.width() == 0.0f) {
            m18359b();
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f16762e, this.f16760c);
        canvas.drawArc(this.f16764g, -90.0f, this.f16765h, true, this.f16761d);
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public void setProgress(int i9) {
        if (isEnabled()) {
            getShapeDrawableBuilder().L0(0).R();
            setImageResource(0);
        }
        setEnabled(false);
        this.f16765h = (int) Math.min(360.0f, (i9 * 360.0f) / 100.0f);
        postInvalidate();
        setVisibility(0);
    }
}
