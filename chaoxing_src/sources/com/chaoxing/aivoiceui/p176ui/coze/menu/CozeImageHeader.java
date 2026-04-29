package com.chaoxing.aivoiceui.p176ui.coze.menu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeImageHeader extends View {

    /* renamed from: a */
    public final Paint f16807a;

    /* renamed from: b */
    public final Xfermode f16808b;

    /* renamed from: c */
    public final Bitmap f16809c;

    /* renamed from: d */
    public int f16810d;

    /* renamed from: e */
    public int f16811e;

    /* renamed from: f */
    public Matrix f16812f;

    /* renamed from: g */
    public Path f16813g;

    public CozeImageHeader(@NonNull Context context) {
        this(context, null);
    }

    public CozeImageHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18403a(int i9, int i10) {
        if (this.f16810d == i9 && this.f16811e == i10) {
            return;
        }
        this.f16810d = i9;
        this.f16811e = i10;
        Matrix matrix = new Matrix();
        this.f16812f = matrix;
        float f10 = i9;
        float f11 = i10;
        matrix.setScale((f10 * 1.0f) / this.f16809c.getWidth(), (1.0f * f11) / this.f16809c.getHeight());
        this.f16813g = new Path();
        RectF rectF = new RectF(0.84f * f10, 0.0f, f10, f11);
        float fM15540a = C5133d.m15540a(getContext(), 15.0f);
        this.f16813g.addRoundRect(rectF, new float[]{fM15540a, fM15540a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
    }

    public CozeImageHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Paint paint = new Paint();
        this.f16807a = paint;
        paint.setAntiAlias(true);
        this.f16808b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f16809c = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C5421R.drawable.cxai_bg_top);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f16807a, 31);
        m18403a(getWidth(), getHeight());
        canvas.drawBitmap(this.f16809c, this.f16812f, this.f16807a);
        this.f16807a.setXfermode(this.f16808b);
        canvas.drawPath(this.f16813g, this.f16807a);
        this.f16807a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }
}
