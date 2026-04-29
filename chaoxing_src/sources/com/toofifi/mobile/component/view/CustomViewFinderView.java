package com.toofifi.mobile.component.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import com.google.zxing.C26985l;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.toofifi.mobile.C30454R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CustomViewFinderView extends ViewfinderView {

    /* renamed from: o */
    public static float f116663o;

    /* renamed from: a */
    public int f116664a;

    /* renamed from: b */
    public int f116665b;

    /* renamed from: c */
    public int f116666c;

    /* renamed from: d */
    public Rect f116667d;

    /* renamed from: e */
    public float f116668e;

    /* renamed from: f */
    public float f116669f;

    /* renamed from: g */
    public int f116670g;

    /* renamed from: h */
    public float f116671h;

    /* renamed from: i */
    public LinearGradient f116672i;

    /* renamed from: j */
    public float[] f116673j;

    /* renamed from: k */
    public float f116674k;

    /* renamed from: l */
    public int f116675l;

    /* renamed from: m */
    public int f116676m;

    /* renamed from: n */
    public int[] f116677n;

    @SuppressLint({"DrawAllocation"})
    /* renamed from: b */
    public void m124087b(Canvas canvas) {
        Rect rect;
        Paint paint;
        int i11;
        Canvas canvas2;
        refreshSizes();
        if (((ViewfinderView) this).framingRect == null || (rect = ((ViewfinderView) this).previewFramingRect) == null) {
            return;
        }
        Rect rect2 = this.f116667d;
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (((ViewfinderView) this).resultBitmap != null) {
            paint = ((ViewfinderView) this).paint;
            i11 = ((ViewfinderView) this).resultColor;
        } else {
            paint = ((ViewfinderView) this).paint;
            i11 = ((ViewfinderView) this).maskColor;
        }
        paint.setColor(i11);
        float f11 = width;
        canvas.drawRect(0.0f, 0.0f, f11, rect2.top, ((ViewfinderView) this).paint);
        canvas.drawRect(0.0f, rect2.top, rect2.left, rect2.bottom + 1, ((ViewfinderView) this).paint);
        canvas.drawRect(rect2.right + 1, rect2.top, f11, rect2.bottom + 1, ((ViewfinderView) this).paint);
        canvas.drawRect(0.0f, rect2.bottom + 1, f11, height, ((ViewfinderView) this).paint);
        ((ViewfinderView) this).paint.setColor(this.f116666c);
        float f12 = rect2.left;
        float f13 = this.f116668e;
        canvas.drawRect(f12 - f13, rect2.top - f13, (rect2.width() * this.f116669f) + f12, rect2.top, ((ViewfinderView) this).paint);
        float f14 = rect2.left;
        float f15 = f14 - this.f116668e;
        float f16 = rect2.top;
        canvas.drawRect(f15, f16, f14, f16 + (rect2.height() * this.f116669f), ((ViewfinderView) this).paint);
        float fWidth = rect2.right - (rect2.width() * this.f116669f);
        float f17 = rect2.top;
        float f18 = this.f116668e;
        canvas.drawRect(fWidth, f17 - f18, rect2.right + f18, f17, ((ViewfinderView) this).paint);
        float f19 = rect2.right;
        float f21 = rect2.top;
        float f22 = this.f116668e;
        canvas.drawRect(f19, f21 - f22, f22 + f19, (rect2.height() * this.f116669f) + f21, ((ViewfinderView) this).paint);
        float f23 = rect2.left;
        canvas.drawRect(f23 - this.f116668e, rect2.bottom, (rect2.width() * this.f116669f) + f23, this.f116668e + rect2.bottom, ((ViewfinderView) this).paint);
        canvas.drawRect(rect2.left - this.f116668e, rect2.bottom - (rect2.height() * this.f116669f), rect2.left, rect2.bottom, ((ViewfinderView) this).paint);
        float fWidth2 = rect2.right - (rect2.width() * this.f116669f);
        float f24 = rect2.bottom;
        float f25 = rect2.right;
        float f26 = this.f116668e;
        canvas.drawRect(fWidth2, f24, f25 + f26, f24 + f26, ((ViewfinderView) this).paint);
        float f27 = rect2.right;
        float fHeight = rect2.bottom - (rect2.height() * this.f116669f);
        float f28 = rect2.right;
        float f29 = this.f116668e;
        canvas.drawRect(f27, fHeight, f28 + f29, rect2.bottom + f29, ((ViewfinderView) this).paint);
        if (((ViewfinderView) this).resultBitmap != null) {
            ((ViewfinderView) this).paint.setAlpha(160);
            canvas.drawBitmap(((ViewfinderView) this).resultBitmap, (Rect) null, rect2, ((ViewfinderView) this).paint);
            canvas2 = canvas;
        } else {
            int i12 = (int) (this.f116670g + this.f116671h);
            this.f116670g = i12;
            if (i12 > rect2.height()) {
                this.f116670g = 0;
            }
            float f31 = rect2.left;
            float f32 = rect2.top + this.f116670g;
            LinearGradient linearGradient = new LinearGradient(f31, f32, rect2.right, f32, this.f116677n, this.f116673j, Shader.TileMode.CLAMP);
            this.f116672i = linearGradient;
            ((ViewfinderView) this).paint.setShader(linearGradient);
            float f33 = rect2.left;
            float f34 = rect2.top + this.f116670g;
            canvas.drawRect(f33, f34, rect2.right, this.f116674k + f34, ((ViewfinderView) this).paint);
            canvas2 = canvas;
            ((ViewfinderView) this).paint.setShader(null);
            int iWidth = rect2.width() / rect.width();
            int iHeight = rect2.height() / rect.height();
            List<C26985l> list = ((ViewfinderView) this).possibleResultPoints;
            List<C26985l> list2 = ((ViewfinderView) this).lastPossibleResultPoints;
            int i13 = rect2.left;
            int i14 = rect2.top;
            if (list.isEmpty()) {
                ((ViewfinderView) this).lastPossibleResultPoints = null;
            } else {
                ((ViewfinderView) this).possibleResultPoints = new ArrayList(5);
                ((ViewfinderView) this).lastPossibleResultPoints = list;
                ((ViewfinderView) this).paint.setAlpha(160);
                ((ViewfinderView) this).paint.setColor(((ViewfinderView) this).resultPointColor);
                for (C26985l c26985l : list) {
                    canvas2.drawCircle(i13 + (c26985l.m108620c() * iWidth), i14 + (c26985l.m108621d() * iHeight), 6.0f, ((ViewfinderView) this).paint);
                }
            }
            if (list2 != null) {
                ((ViewfinderView) this).paint.setAlpha(80);
                ((ViewfinderView) this).paint.setColor(((ViewfinderView) this).resultPointColor);
                for (C26985l c26985l2 : list2) {
                    canvas2.drawCircle(i13 + (c26985l2.m108620c() * iWidth), i14 + (c26985l2.m108621d() * iHeight), 3.0f, ((ViewfinderView) this).paint);
                }
            }
        }
        postInvalidateDelayed(16L, rect2.left, rect2.top, rect2.right, rect2.bottom);
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setTextSize(f116663o * 16.0f);
        paint2.setTextAlign(Paint.Align.CENTER);
        float f35 = width / 2;
        canvas2.drawText(getResources().getString(C30454R.string.bottom_hint), f35, rect2.bottom + (f116663o * 40.0f), paint2);
        canvas2.drawText(getResources().getString(C30454R.string.bottom_hint2), f35, (float) (rect2.bottom + (f116663o * 40.0f * 1.5d)), paint2);
    }

    public CustomViewFinderView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f116664a = 0;
        this.f116665b = 0;
        this.f116666c = getContext().getResources().getColor(C30454R.color.c_a_green);
        this.f116668e = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.f116669f = 0.05f;
        this.f116670g = 0;
        this.f116671h = TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.f116673j = new float[]{0.0f, 0.5f, 1.0f};
        this.f116674k = TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.f116675l = getContext().getResources().getColor(C30454R.color.c_a_green);
        int color = getContext().getResources().getColor(C30454R.color.c_a_green);
        this.f116676m = color;
        this.f116677n = new int[]{color, this.f116675l, color};
        m124086a();
    }

    /* renamed from: a */
    public final void m124086a() {
        WindowManager windowManager = ((Activity) getContext()).getWindowManager();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        f116663o = displayMetrics.density;
        int i11 = displayMetrics.widthPixels;
        this.f116664a = i11;
        int i12 = displayMetrics.heightPixels;
        this.f116665b = i12;
        int i13 = (i11 * 3) / 5;
        int i14 = i11 / 5;
        int i15 = i12 / 4;
        this.f116667d = new Rect(i14, i15, i13 + i14, i13 + i15);
    }
}
