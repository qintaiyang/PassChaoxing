package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelectBar4OpenCourse extends LinearLayout {

    /* renamed from: h */
    public static final String f86414h = "SelectBar4OpenCourse";

    /* renamed from: a */
    public int f86415a;

    /* renamed from: b */
    public boolean f86416b;

    /* renamed from: c */
    public Paint f86417c;

    /* renamed from: d */
    public RectF f86418d;

    /* renamed from: e */
    public RectF f86419e;

    /* renamed from: f */
    public int f86420f;

    /* renamed from: g */
    public InterfaceC23395c f86421g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.SelectBar4OpenCourse$a */
    public class ViewOnClickListenerC23393a implements View.OnClickListener {
        public ViewOnClickListenerC23393a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectBar4OpenCourse.this.m93814e(((Integer) v11.getTag()).intValue());
            if (SelectBar4OpenCourse.this.f86421g != null) {
                SelectBar4OpenCourse.this.f86421g.onClick(v11);
            } else {
                C6335d.m22919d().mo22907e(SelectBar4OpenCourse.f86414h, "selectedViewOnClick is null, is it should be null?");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.SelectBar4OpenCourse$b */
    public class RunnableC23394b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC23394b(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SelectBar4OpenCourse selectBar4OpenCourse = SelectBar4OpenCourse.this;
            selectBar4OpenCourse.m93821l(selectBar4OpenCourse.getChildAt(this.val$position), SelectBar4OpenCourse.this.f86419e);
            SelectBar4OpenCourse selectBar4OpenCourse2 = SelectBar4OpenCourse.this;
            selectBar4OpenCourse2.m93821l(selectBar4OpenCourse2.getChildAt(this.val$position), SelectBar4OpenCourse.this.f86418d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.SelectBar4OpenCourse$c */
    public interface InterfaceC23395c {
        void moveAnimationOver();

        void onClick(View view);
    }

    public SelectBar4OpenCourse(Context context) {
        this(context, null);
    }

    private void setTextColor(View v11) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof TextView) {
                if (childAt.equals(v11)) {
                    ((TextView) childAt).setTextColor(-1);
                } else {
                    ((TextView) childAt).setTextColor(getResources().getColor(C8207R.color.normal_blue));
                }
            }
        }
    }

    public SelectBar4OpenCourse(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86416b = false;
        this.f86420f = 0;
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.f86417c = paint;
        paint.setAntiAlias(true);
        this.f86415a = computeVerticalScrollOffset();
    }

    /* renamed from: h */
    public final void m93817h(View initRectView) {
        if (this.f86418d == null) {
            this.f86418d = new RectF(m93816g(initRectView), m93819j(initRectView), m93818i(initRectView), m93815f(initRectView));
        }
        if (this.f86419e == null) {
            this.f86419e = new RectF(m93816g(initRectView), m93819j(initRectView), m93818i(initRectView), m93815f(initRectView));
        }
    }

    /* renamed from: l */
    public final void m93821l(View v11, RectF rectF) {
        if (rectF == null) {
            return;
        }
        rectF.left = m93816g(v11);
        rectF.right = m93818i(v11);
        rectF.top = m93819j(v11);
        rectF.bottom = m93815f(v11);
    }

    public void setCurItem(final int position) {
        this.f86420f = position;
        post(new RunnableC23394b(position));
    }

    public void setSelectedViewOnClickListener(InterfaceC23395c selectedViewOnClickListener) {
        this.f86421g = selectedViewOnClickListener;
    }

    /* renamed from: e */
    public void m93814e(int position) {
        View childAt = getChildAt(position);
        m93821l(childAt, this.f86419e);
        setTextColor(childAt);
        this.f86416b = true;
        invalidate();
    }

    /* renamed from: f */
    public final int m93815f(View v11) {
        return v11.getBottom();
    }

    /* renamed from: g */
    public final int m93816g(View v11) {
        return v11.getLeft();
    }

    /* renamed from: i */
    public final int m93818i(View v11) {
        return v11.getRight();
    }

    /* renamed from: j */
    public final int m93819j(View v11) {
        return v11.getTop();
    }

    /* renamed from: k */
    public final void m93820k() {
        int childCount = getChildCount();
        if (childCount != 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                TextView textView = (TextView) getChildAt(i11);
                textView.getLayoutParams().width = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() / childCount;
                ViewOnClickListenerC23393a viewOnClickListenerC23393a = new ViewOnClickListenerC23393a();
                textView.setTag(Integer.valueOf(i11));
                textView.setOnClickListener(viewOnClickListenerC23393a);
                if (i11 == childCount - 1) {
                    setTextColor(textView);
                }
            }
            return;
        }
        throw new RuntimeException("at least put one text view in the xml for SelectBar4Erya");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 10;
        this.f86417c.setColor(getContext().getResources().getColor(C8207R.color.normal_blue));
        this.f86417c.setStyle(Paint.Style.FILL);
        m93817h((TextView) getChildAt(this.f86420f));
        float f11 = width;
        if (Math.abs(this.f86418d.left - this.f86419e.left) < f11) {
            RectF rectF = this.f86418d;
            RectF rectF2 = this.f86419e;
            rectF.left = rectF2.left;
            rectF.right = rectF2.right;
        }
        RectF rectF3 = this.f86418d;
        float f12 = rectF3.left;
        if (f12 > this.f86419e.left) {
            rectF3.left = f12 - f11;
            rectF3.right -= f11;
            invalidate();
        }
        RectF rectF4 = this.f86418d;
        float f13 = rectF4.left;
        if (f13 < this.f86419e.left) {
            rectF4.left = f13 + f11;
            rectF4.right += f11;
            invalidate();
        }
        if (this.f86418d.left == this.f86419e.left && this.f86416b) {
            InterfaceC23395c interfaceC23395c = this.f86421g;
            if (interfaceC23395c != null) {
                interfaceC23395c.moveAnimationOver();
            } else {
                C6335d.m22919d().mo22907e(f86414h, "selectedViewOnClick is null, is it should be null?");
            }
            this.f86416b = false;
        }
        canvas.drawRoundRect(this.f86418d, (int) C6514d.m23592a(getContext(), 2.0f), (int) C6514d.m23592a(getContext(), 2.0f), this.f86417c);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m93820k();
    }
}
