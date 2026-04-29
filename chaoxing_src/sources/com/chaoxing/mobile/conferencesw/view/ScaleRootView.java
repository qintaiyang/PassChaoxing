package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScaleRootView extends FrameLayout {

    /* renamed from: j */
    public static final float f38859j = 3.0f;

    /* renamed from: k */
    public static final float f38860k = 1.0f;

    /* renamed from: l */
    public static final float f38861l = 30.0f;

    /* renamed from: a */
    public boolean f38862a;

    /* renamed from: b */
    public ViewGroup f38863b;

    /* renamed from: c */
    public Point f38864c;

    /* renamed from: d */
    public float f38865d;

    /* renamed from: e */
    public float f38866e;

    /* renamed from: f */
    public UserStatusData f38867f;

    /* renamed from: g */
    public long f38868g;

    /* renamed from: h */
    public InterfaceC11409a f38869h;

    /* renamed from: i */
    public boolean f38870i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.ScaleRootView$a */
    public interface InterfaceC11409a {
        /* renamed from: a */
        void m43826a(UserStatusData statusData);
    }

    public ScaleRootView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public final float m43824f(MotionEvent event) {
        try {
            float x11 = event.getX(0) - event.getX(1);
            float y11 = event.getY(0) - event.getY(1);
            return (float) Math.sqrt((x11 * x11) + (y11 * y11));
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z("ScaleRootView spacing error:", e11);
            return 0.0f;
        }
    }

    public ScaleRootView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f38862a = false;
        this.f38864c = new Point();
        this.f38866e = 1.0f;
        this.f38870i = false;
        LessonOnlineManager.m41732W3(getContext()).m41948P8(this.f38866e);
    }

    /* renamed from: a */
    public void m43819a(ViewGroup surfaceView, ViewGroup.MarginLayoutParams params) {
        this.f38863b = surfaceView;
        surfaceView.setTranslationX(0.0f);
        this.f38863b.setTranslationY(0.0f);
        super.addView(surfaceView, params);
    }

    /* renamed from: b */
    public final Point m43820b(MotionEvent event) {
        Point point = new Point();
        if (!this.f38862a || event.getPointerCount() <= 1) {
            point.set((int) event.getX(), (int) event.getY());
        } else {
            point.set((int) ((event.getX(0) + event.getX(1)) / 2.0f), (int) ((event.getY(0) + event.getY(1)) / 2.0f));
        }
        point.offset(-this.f38863b.getLeft(), -this.f38863b.getTop());
        return point;
    }

    /* renamed from: c */
    public boolean m43821c() {
        return this.f38870i;
    }

    /* renamed from: d */
    public void m43822d() {
        if (this.f38863b == null || C11350s1.m43545A().m43569G() == null) {
            return;
        }
        LessonOnlineManager.m41732W3(getContext()).m41948P8(1.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f38863b.getLayoutParams();
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        this.f38863b.setLayoutParams(marginLayoutParams);
        this.f38866e = 1.0f;
        this.f38863b.setTranslationX(0.0f);
        this.f38863b.setTranslationY(0.0f);
    }

    /* renamed from: e */
    public final void m43823e() {
        float scaleX = this.f38863b.getScaleX();
        if (scaleX == 1.0f) {
            return;
        }
        this.f38866e *= scaleX;
        LessonOnlineManager.m41732W3(getContext()).m41948P8(this.f38866e);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f38863b.getLayoutParams();
        marginLayoutParams.width = (int) (getWidth() * this.f38866e);
        marginLayoutParams.height = (int) (getHeight() * this.f38866e);
        this.f38863b.setLayoutParams(marginLayoutParams);
        this.f38863b.setScaleX(1.0f);
        this.f38863b.setScaleY(1.0f);
    }

    /* renamed from: g */
    public final void m43825g(float transX, float transY) {
        float width;
        float f11;
        float f12;
        float height;
        float f13;
        float f14;
        float width2 = this.f38863b.getWidth() * this.f38866e;
        float height2 = this.f38863b.getHeight() * this.f38866e;
        PointF pointF = new PointF(getWidth() / 2, getHeight() / 2);
        RectF rectF = new RectF();
        float f15 = width2 / 2.0f;
        float f16 = (pointF.x + transX) - f15;
        rectF.left = f16;
        float f17 = height2 / 2.0f;
        float f18 = (pointF.y + transY) - f17;
        rectF.top = f18;
        rectF.right = f16 + width2;
        rectF.bottom = f18 + height2;
        if (width2 <= getWidth()) {
            if (rectF.left < 0.0f) {
                f12 = pointF.x;
                transX = f15 - f12;
            } else if (rectF.right > getWidth()) {
                width = getWidth() - f15;
                f11 = pointF.x;
                transX = width - f11;
            }
        } else if (rectF.left > 0.0f) {
            f12 = pointF.x;
            transX = f15 - f12;
        } else if (rectF.right < getWidth()) {
            width = getWidth() - f15;
            f11 = pointF.x;
            transX = width - f11;
        }
        if (height2 <= getHeight()) {
            if (rectF.top < 0.0f) {
                f14 = pointF.y;
                transY = f17 - f14;
            } else if (rectF.bottom > getHeight()) {
                height = getHeight() - f17;
                f13 = pointF.y;
                transY = height - f13;
            }
        } else if (rectF.top > 0.0f) {
            f14 = pointF.y;
            transY = f17 - f14;
        } else if (rectF.bottom < getHeight()) {
            height = getHeight() - f17;
            f13 = pointF.y;
            transY = height - f13;
        }
        C6335d.m22919d().mo22909i("ScaleRootView", "translationView2:" + transX + "," + transY);
        this.f38863b.setTranslationX(transX);
        this.f38863b.setTranslationY(transY);
    }

    public ViewGroup getMeetingSurfaceView() {
        return this.f38863b;
    }

    public UserStatusData getUserStatusData() {
        return this.f38867f;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0125 A[PHI: r9
  0x0125: PHI (r9v11 float) = (r9v0 float), (r9v1 float) binds: [B:63:0x0123, B:66:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC11409a interfaceC11409a;
        if (this.f38870i || this.f38863b == null) {
            return false;
        }
        if (this.f38867f != null && C11350s1.m43545A().m43619y() != null) {
            if (TextUtils.equals(this.f38867f.mUid + "", C11350s1.m43545A().m43619y().mUid + "")) {
                if (event.getAction() == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j11 = this.f38868g;
                    if (jCurrentTimeMillis - j11 > 1000) {
                        this.f38868g = jCurrentTimeMillis;
                    } else if (jCurrentTimeMillis - j11 <= 500 && (interfaceC11409a = this.f38869h) != null) {
                        interfaceC11409a.m43826a(null);
                    }
                }
                return false;
            }
        }
        int action = event.getAction() & 255;
        if (action == 0) {
            Point pointM43820b = m43820b(event);
            this.f38864c.set(pointM43820b.x, pointM43820b.y);
        } else if (action == 1) {
            this.f38862a = false;
            m43823e();
        } else if (action == 2) {
            Point pointM43820b2 = m43820b(event);
            Point point = this.f38864c;
            if (point.x == Integer.MIN_VALUE) {
                point.set(pointM43820b2.x, pointM43820b2.y);
                return true;
            }
            float translationX = this.f38863b.getTranslationX();
            if (Float.isNaN(translationX) || Float.isInfinite(translationX)) {
                translationX = 0.0f;
            }
            float translationY = this.f38863b.getTranslationY();
            if (Float.isNaN(translationY) || Float.isInfinite(translationY)) {
                translationY = 0.0f;
            }
            if (!this.f38862a) {
                int i11 = pointM43820b2.x;
                Point point2 = this.f38864c;
                m43825g(translationX + (i11 - point2.x), translationY + (pointM43820b2.y - point2.y));
                this.f38864c.set(pointM43820b2.x, pointM43820b2.y);
            } else if (event.getPointerCount() < 2) {
                this.f38862a = false;
                this.f38865d = 0.0f;
                this.f38864c.set(Integer.MIN_VALUE, Integer.MIN_VALUE);
            } else {
                float fM43824f = m43824f(event);
                float scaleX = this.f38863b.getScaleX();
                float f11 = this.f38865d;
                if (f11 != 0.0f) {
                    float f12 = (fM43824f / f11) * scaleX;
                    float f13 = this.f38866e;
                    float f14 = 3.0f;
                    if (f13 * f12 > 3.0f) {
                        f12 = f14 / f13;
                        if (!Float.isNaN(f12) && !Float.isInfinite(f12)) {
                            this.f38863b.setScaleX(f12);
                            this.f38863b.setScaleY(f12);
                            LessonOnlineManager.m41732W3(getContext()).m41948P8(this.f38866e * f12);
                            PointF pointF = new PointF(this.f38863b.getWidth() / 2, this.f38863b.getHeight() / 2);
                            pointF.offset(-this.f38863b.getLeft(), -this.f38863b.getTop());
                            PointF pointF2 = new PointF(this.f38864c);
                            pointF2.offset(-this.f38863b.getLeft(), -this.f38863b.getTop());
                            float f15 = pointF2.x;
                            float f16 = pointF.x;
                            float f17 = f12 / scaleX;
                            translationX += f15 - (f16 + ((f15 - f16) * f17));
                            float f18 = pointF2.y;
                            float f19 = pointF.y;
                            translationY += f18 - (f19 + ((f18 - f19) * f17));
                            this.f38865d = fM43824f;
                            int i112 = pointM43820b2.x;
                            Point point22 = this.f38864c;
                            m43825g(translationX + (i112 - point22.x), translationY + (pointM43820b2.y - point22.y));
                            this.f38864c.set(pointM43820b2.x, pointM43820b2.y);
                        }
                    } else {
                        f14 = 1.0f;
                        if (f13 * f12 < 1.0f) {
                        }
                        if (!Float.isNaN(f12)) {
                            this.f38863b.setScaleX(f12);
                            this.f38863b.setScaleY(f12);
                            LessonOnlineManager.m41732W3(getContext()).m41948P8(this.f38866e * f12);
                            PointF pointF3 = new PointF(this.f38863b.getWidth() / 2, this.f38863b.getHeight() / 2);
                            pointF3.offset(-this.f38863b.getLeft(), -this.f38863b.getTop());
                            PointF pointF22 = new PointF(this.f38864c);
                            pointF22.offset(-this.f38863b.getLeft(), -this.f38863b.getTop());
                            float f152 = pointF22.x;
                            float f162 = pointF3.x;
                            float f172 = f12 / scaleX;
                            translationX += f152 - (f162 + ((f152 - f162) * f172));
                            float f182 = pointF22.y;
                            float f192 = pointF3.y;
                            translationY += f182 - (f192 + ((f182 - f192) * f172));
                            this.f38865d = fM43824f;
                            int i1122 = pointM43820b2.x;
                            Point point222 = this.f38864c;
                            m43825g(translationX + (i1122 - point222.x), translationY + (pointM43820b2.y - point222.y));
                            this.f38864c.set(pointM43820b2.x, pointM43820b2.y);
                        }
                    }
                }
            }
        } else if (action != 5) {
            if (action == 6) {
                this.f38862a = false;
                this.f38865d = 0.0f;
                this.f38864c.set(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
        } else if (event.getPointerCount() >= 2) {
            this.f38862a = true;
            this.f38865d = m43824f(event);
            Point pointM43820b3 = m43820b(event);
            this.f38864c.set(pointM43820b3.x, pointM43820b3.y);
        }
        return true;
    }

    public void setListener(InterfaceC11409a listener) {
        this.f38869h = listener;
    }

    public void setShowMinium(boolean showMinium) {
        this.f38870i = showMinium;
    }

    public void setUserStatusData(UserStatusData userStatusData) {
        this.f38867f = userStatusData;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m43822d();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        ViewGroup viewGroup = this.f38863b;
        if (viewGroup != null && view.equals(viewGroup)) {
            this.f38863b = null;
        }
    }
}
