package com.chaoxing.mobile.ocr;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WordsLocationOverlayView extends View {

    /* renamed from: a */
    public List<Rect> f72636a;

    /* renamed from: b */
    public List<Rect> f72637b;

    /* renamed from: c */
    public Paint f72638c;

    /* renamed from: d */
    public Paint f72639d;

    public WordsLocationOverlayView(Context context) {
        super(context);
        this.f72636a = new ArrayList();
        this.f72637b = new ArrayList();
        m77789c();
    }

    /* renamed from: a */
    public void m77787a() {
        this.f72636a.clear();
        invalidate();
    }

    /* renamed from: b */
    public void m77788b() {
        this.f72637b.clear();
        invalidate();
    }

    /* renamed from: c */
    public final void m77789c() {
        Paint paint = new Paint();
        this.f72638c = paint;
        paint.setAntiAlias(true);
        this.f72638c.setColor(SupportMenu.CATEGORY_MASK);
        this.f72638c.setStyle(Paint.Style.STROKE);
        this.f72638c.setStrokeWidth(TypedValue.applyDimension(1, 1.0f, getContext().getResources().getDisplayMetrics()));
        Paint paint2 = new Paint();
        this.f72639d = paint2;
        paint2.setAntiAlias(true);
        this.f72639d.setColor(Color.argb(48, 255, 0, 0));
        this.f72639d.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f72639d.setStrokeWidth(TypedValue.applyDimension(1, 1.0f, getContext().getResources().getDisplayMetrics()));
    }

    public void setLocationList(List<Rect> locationList) {
        this.f72636a.clear();
        this.f72636a.addAll(locationList);
        invalidate();
    }

    public void setSelectedLocationList(List<Rect> selectedLocationList) {
        this.f72637b.clear();
        this.f72637b.addAll(selectedLocationList);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<Rect> it = this.f72636a.iterator();
        while (it.hasNext()) {
            canvas.drawRect(it.next(), this.f72638c);
        }
        Iterator<Rect> it2 = this.f72637b.iterator();
        while (it2.hasNext()) {
            canvas.drawRect(it2.next(), this.f72639d);
        }
    }

    public WordsLocationOverlayView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f72636a = new ArrayList();
        this.f72637b = new ArrayList();
        m77789c();
    }

    public WordsLocationOverlayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f72636a = new ArrayList();
        this.f72637b = new ArrayList();
        m77789c();
    }

    public WordsLocationOverlayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f72636a = new ArrayList();
        this.f72637b = new ArrayList();
        m77789c();
    }
}
