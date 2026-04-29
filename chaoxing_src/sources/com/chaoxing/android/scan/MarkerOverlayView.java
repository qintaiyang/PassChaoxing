package com.chaoxing.android.scan;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.airbnb.lottie.LottieAnimationView;
import com.chaoxing.android.scan.ScanResult;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MarkerOverlayView extends FrameLayout {

    /* renamed from: a */
    public ScanResult f19894a;

    /* renamed from: b */
    public InterfaceC6448a f19895b;

    /* renamed from: c */
    public final Paint f19896c;

    /* renamed from: d */
    public final Paint f19897d;

    /* renamed from: e */
    public final Path f19898e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.MarkerOverlayView$a */
    public interface InterfaceC6448a {
        /* renamed from: a */
        void mo23447a(ScanResult scanResult, int i11);
    }

    public MarkerOverlayView(Context context) {
        this(context, null);
    }

    public MarkerOverlayView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m23444b(Canvas canvas) {
        ScanResult scanResult = this.f19894a;
        if (scanResult != null) {
            for (ScanResult.Scan scan : scanResult.scans) {
                Point[] pointArr = scan.cornerPoints;
                Path path = this.f19898e;
                path.reset();
                Point point = pointArr[0];
                path.moveTo(point.x, point.y);
                Point point2 = pointArr[1];
                path.lineTo(point2.x, point2.y);
                Point point3 = pointArr[2];
                path.lineTo(point3.x, point3.y);
                Point point4 = pointArr[3];
                path.lineTo(point4.x, point4.y);
                Point point5 = pointArr[0];
                path.lineTo(point5.x, point5.y);
                canvas.drawPath(path, this.f19897d);
            }
        }
    }

    /* renamed from: c */
    public void m23445c() {
        this.f19897d.setColor(SupportMenu.CATEGORY_MASK);
        this.f19897d.setStyle(Paint.Style.STROKE);
        this.f19897d.setStrokeWidth(TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
    }

    /* renamed from: d */
    public void m23446d(@Nullable ScanResult scanResult) {
        this.f19894a = scanResult;
        postInvalidate();
        removeAllViews();
        if (scanResult == null) {
            return;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 42.0f, getResources().getDisplayMetrics());
        final int i11 = 0;
        while (true) {
            ScanResult.Scan[] scanArr = scanResult.scans;
            if (i11 >= scanArr.length) {
                return;
            }
            ScanResult.Scan scan = scanArr[i11];
            Point[] pointArr = scan.cornerPoints;
            int iMax = Math.max(pointArr[0].x, pointArr[3].x);
            int iMax2 = Math.max(pointArr[0].y, pointArr[1].y);
            int iMin = Math.min(pointArr[1].x, pointArr[2].x);
            int iMin2 = iMax2 + ((Math.min(pointArr[2].y, pointArr[3].y) - iMax2) / 2);
            float f11 = iMax + ((iMin - iMax) / 2);
            float f12 = iApplyDimension / 2.0f;
            float f13 = f11 - f12;
            float f14 = iMin2 - f12;
            LottieAnimationView lottieAnimationView = new LottieAnimationView(getContext());
            lottieAnimationView.setAnimation(C6451R.raw.cx_scan_result_arrow);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("第");
            int i12 = i11 + 1;
            sb2.append(i12);
            sb2.append("个识别码");
            sb2.append(scan.content);
            lottieAnimationView.setContentDescription(sb2.toString());
            lottieAnimationView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MarkerOverlayView.m23443a(this.f20011a, i11, view);
                }
            });
            addView(lottieAnimationView, iApplyDimension, iApplyDimension);
            lottieAnimationView.setTranslationX(f13);
            lottieAnimationView.setTranslationY(f14);
            lottieAnimationView.setRepeatCount(Integer.MAX_VALUE);
            lottieAnimationView.m9206C();
            i11 = i12;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f19894a != null) {
            if (motionEvent.getAction() == 0) {
                return true;
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                ScanResult.Scan[] scanArr = this.f19894a.scans;
                int i11 = 0;
                while (true) {
                    if (i11 >= scanArr.length) {
                        break;
                    }
                    Point[] pointArr = scanArr[i11].cornerPoints;
                    int iMax = Math.max(pointArr[0].x, pointArr[3].x);
                    int iMax2 = Math.max(pointArr[0].y, pointArr[1].y);
                    int iMin = Math.min(pointArr[1].x, pointArr[2].x);
                    int iMin2 = Math.min(pointArr[2].y, pointArr[3].y);
                    if (new RectF(Math.min(iMax, iMin), Math.min(iMax2, iMin2), Math.max(iMax, iMin), Math.max(iMax2, iMin2)).contains(x11, y11)) {
                        InterfaceC6448a interfaceC6448a = this.f19895b;
                        if (interfaceC6448a != null) {
                            interfaceC6448a.mo23447a(this.f19894a, i11);
                        }
                    } else {
                        i11++;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnCodeClickListener(InterfaceC6448a interfaceC6448a) {
        this.f19895b = interfaceC6448a;
    }

    public MarkerOverlayView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m23443a(MarkerOverlayView markerOverlayView, int i11, View view) {
        markerOverlayView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6448a interfaceC6448a = markerOverlayView.f19895b;
        if (interfaceC6448a != null) {
            interfaceC6448a.mo23447a(markerOverlayView.f19894a, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public MarkerOverlayView(Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19896c = new Paint(1);
        this.f19897d = new Paint(1);
        this.f19898e = new Path();
        setWillNotDraw(false);
        m23445c();
    }
}
