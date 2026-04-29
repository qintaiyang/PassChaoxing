package com.chaoxing.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ReturnButton extends View {
    private int center_X;
    private int center_Y;
    private Paint paint;
    Path path;
    private int size;
    private float strokeWidth;

    public ReturnButton(Context context, int i11) {
        this(context);
        this.size = i11;
        int i12 = i11 / 2;
        this.center_X = i12;
        this.center_Y = i12;
        this.strokeWidth = i11 / 15.0f;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.paint.setColor(-1);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.strokeWidth);
        this.path = new Path();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13 = this.size;
        setMeasuredDimension(i13, i13 / 2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.path;
        float f11 = this.strokeWidth;
        path.moveTo(f11, f11 / 2.0f);
        this.path.lineTo(this.center_X, this.center_Y - (this.strokeWidth / 2.0f));
        Path path2 = this.path;
        float f12 = this.size;
        float f13 = this.strokeWidth;
        path2.lineTo(f12 - f13, f13 / 2.0f);
        canvas.drawPath(this.path, this.paint);
    }

    public ReturnButton(Context context) {
        super(context);
    }
}
