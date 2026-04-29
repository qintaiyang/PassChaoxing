package com.chaoxing.aivoiceui.p209ui.coze.menu;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeImageHeader extends View {

    /* renamed from: a */
    public final Paint f18534a;

    /* renamed from: b */
    public final Xfermode f18535b;

    /* renamed from: c */
    public final Bitmap f18536c;

    /* renamed from: d */
    public int f18537d;

    /* renamed from: e */
    public int f18538e;

    /* renamed from: f */
    public Matrix f18539f;

    /* renamed from: g */
    public Path f18540g;

    public CozeImageHeader(@NonNull Context context) {
        this(context, null);
    }

    public CozeImageHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m21652a(int i11, int i12) {
        if (this.f18537d == i11 && this.f18538e == i12) {
            return;
        }
        this.f18537d = i11;
        this.f18538e = i12;
        Matrix matrix = new Matrix();
        this.f18539f = matrix;
        float f11 = i11;
        float f12 = i12;
        matrix.setScale((f11 * 1.0f) / this.f18536c.getWidth(), (1.0f * f12) / this.f18536c.getHeight());
        this.f18540g = new Path();
        RectF rectF = new RectF(0.84f * f11, 0.0f, f11, f12);
        float fM18810a = C5659d.m18810a(getContext(), 15.0f);
        this.f18540g.addRoundRect(rectF, new float[]{fM18810a, fM18810a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
    }

    public CozeImageHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint();
        this.f18534a = paint;
        paint.setAntiAlias(true);
        this.f18535b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f18536c = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C5947R.drawable.cxai_bg_top);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f18534a, 31);
        m21652a(getWidth(), getHeight());
        canvas.drawBitmap(this.f18536c, this.f18539f, this.f18534a);
        this.f18534a.setXfermode(this.f18535b);
        canvas.drawPath(this.f18540g, this.f18534a);
        this.f18534a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }
}
