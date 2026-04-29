package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WheelView extends View {

    /* renamed from: C */
    public static final int f99989C = 400;

    /* renamed from: D */
    public static final int f99990D = 1;

    /* renamed from: E */
    public static final int f99991E = -251698361;

    /* renamed from: F */
    public static final int f99992F = -16777216;

    /* renamed from: G */
    public static final int[] f99993G = {-15658735, 11184810, 11184810};

    /* renamed from: H */
    public static final int f99994H = 15;

    /* renamed from: I */
    public static final int f99995I = 35;

    /* renamed from: J */
    public static final int f99996J = 7;

    /* renamed from: K */
    public static final int f99997K = 10;

    /* renamed from: L */
    public static final int f99998L = 8;

    /* renamed from: M */
    public static final int f99999M = 10;

    /* renamed from: N */
    public static final int f100000N = 5;

    /* renamed from: A */
    public final int f100001A;

    /* renamed from: B */
    public Handler f100002B;

    /* renamed from: a */
    public InterfaceC26051h f100003a;

    /* renamed from: b */
    public int f100004b;

    /* renamed from: c */
    public int f100005c;

    /* renamed from: d */
    public int f100006d;

    /* renamed from: e */
    public int f100007e;

    /* renamed from: f */
    public int f100008f;

    /* renamed from: g */
    public TextPaint f100009g;

    /* renamed from: h */
    public TextPaint f100010h;

    /* renamed from: i */
    public StaticLayout f100011i;

    /* renamed from: j */
    public StaticLayout f100012j;

    /* renamed from: k */
    public StaticLayout f100013k;

    /* renamed from: l */
    public String f100014l;

    /* renamed from: m */
    public Drawable f100015m;

    /* renamed from: n */
    public GradientDrawable f100016n;

    /* renamed from: o */
    public GradientDrawable f100017o;

    /* renamed from: p */
    public boolean f100018p;

    /* renamed from: q */
    public int f100019q;

    /* renamed from: r */
    public GestureDetector f100020r;

    /* renamed from: s */
    public Scroller f100021s;

    /* renamed from: t */
    public int f100022t;

    /* renamed from: u */
    public boolean f100023u;

    /* renamed from: v */
    public int f100024v;

    /* renamed from: w */
    public List<InterfaceC26047d> f100025w;

    /* renamed from: x */
    public List<InterfaceC26048e> f100026x;

    /* renamed from: y */
    public GestureDetector.SimpleOnGestureListener f100027y;

    /* renamed from: z */
    public final int f100028z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.WheelView$a */
    public class C26042a extends GestureDetector.SimpleOnGestureListener {
        public C26042a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            if (!WheelView.this.f100018p) {
                return false;
            }
            WheelView.this.f100021s.forceFinished(true);
            WheelView.this.m106375s();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            WheelView wheelView = WheelView.this;
            wheelView.f100022t = (wheelView.f100004b * WheelView.this.getItemHeight()) + WheelView.this.f100019q;
            WheelView wheelView2 = WheelView.this;
            int iMo106226a = wheelView2.f100023u ? Integer.MAX_VALUE : wheelView2.f100003a.mo106226a() * WheelView.this.getItemHeight();
            WheelView wheelView3 = WheelView.this;
            wheelView3.f100021s.fling(0, WheelView.this.f100022t, 0, ((int) (-velocityY)) / 2, 0, 0, wheelView3.f100023u ? -iMo106226a : 0, iMo106226a);
            WheelView.this.setNextMessage(0);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            WheelView.this.m106370O();
            WheelView.this.m106377u((int) (-distanceY));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.widget.WheelView$b */
    public class HandlerC26043b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26043b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            WheelView.this.f100021s.computeScrollOffset();
            int currY = WheelView.this.f100021s.getCurrY();
            int i11 = WheelView.this.f100022t - currY;
            WheelView.this.f100022t = currY;
            if (i11 != 0) {
                WheelView.this.m106377u(i11);
            }
            if (Math.abs(currY - WheelView.this.f100021s.getFinalY()) < 1) {
                WheelView.this.f100021s.getFinalY();
                WheelView.this.f100021s.forceFinished(true);
            }
            if (!WheelView.this.f100021s.isFinished()) {
                WheelView.this.f100002B.sendEmptyMessage(msg.what);
            } else if (msg.what == 0) {
                WheelView.this.m106362G();
            } else {
                WheelView.this.m106382z();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public WheelView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100003a = null;
        this.f100004b = 0;
        this.f100005c = 0;
        this.f100006d = 0;
        this.f100007e = 5;
        this.f100008f = 0;
        this.f100023u = false;
        this.f100024v = 0;
        this.f100025w = new LinkedList();
        this.f100026x = new LinkedList();
        this.f100027y = new C26042a();
        this.f100028z = 0;
        this.f100001A = 1;
        this.f100002B = new HandlerC26043b();
        m106358C(context);
    }

    /* renamed from: E */
    public final void m106360E() {
        this.f100011i = null;
        this.f100013k = null;
        this.f100019q = 0;
    }

    public void setCurrentItem(int index) {
        m106369N(index, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getItemHeight() {
        int i11 = this.f100008f;
        if (i11 != 0) {
            return i11;
        }
        StaticLayout staticLayout = this.f100011i;
        if (staticLayout == null || staticLayout.getLineCount() <= 2) {
            return getHeight() / this.f100007e;
        }
        int lineTop = this.f100011i.getLineTop(2) - this.f100011i.getLineTop(1);
        this.f100008f = lineTop;
        return lineTop;
    }

    /* renamed from: A */
    public final int m106356A(Layout layout) {
        if (layout == null) {
            return 0;
        }
        return Math.max((getItemHeight() * this.f100007e) - 29, getSuggestedMinimumHeight());
    }

    /* renamed from: B */
    public final String m106357B(int index) {
        InterfaceC26051h interfaceC26051h = this.f100003a;
        if (interfaceC26051h == null || interfaceC26051h.mo106226a() == 0) {
            return null;
        }
        int iMo106226a = this.f100003a.mo106226a();
        if ((index < 0 || index >= iMo106226a) && !this.f100023u) {
            return null;
        }
        while (index < 0) {
            index += iMo106226a;
        }
        return this.f100003a.getItem(index % iMo106226a);
    }

    /* renamed from: C */
    public final void m106358C(Context context) {
        GestureDetector gestureDetector = new GestureDetector(context, this.f100027y);
        this.f100020r = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f100021s = new Scroller(context);
    }

    /* renamed from: D */
    public final void m106359D() {
        if (this.f100009g == null) {
            TextPaint textPaint = new TextPaint(33);
            this.f100009g = textPaint;
            int i11 = this.f100024v;
            if (i11 != 0) {
                textPaint.setTextSize(i11);
            } else {
                textPaint.setTextSize(35.0f);
            }
        }
        if (this.f100010h == null) {
            TextPaint textPaint2 = new TextPaint(37);
            this.f100010h = textPaint2;
            int i12 = this.f100024v;
            if (i12 != 0) {
                textPaint2.setTextSize(i12);
            } else {
                textPaint2.setTextSize(35.0f);
            }
            this.f100010h.setShadowLayer(0.1f, 0.0f, 0.1f, -4144960);
        }
        if (this.f100015m == null) {
            this.f100015m = getContext().getResources().getDrawable(C25727R.drawable.wheel_val);
        }
        if (this.f100016n == null) {
            this.f100016n = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, f99993G);
        }
        if (this.f100017o == null) {
            this.f100017o = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, f99993G);
        }
        setBackgroundResource(C25727R.drawable.wheel_bg);
    }

    /* renamed from: F */
    public boolean m106361F() {
        return this.f100023u;
    }

    /* renamed from: G */
    public final void m106362G() {
        if (this.f100003a == null) {
            return;
        }
        boolean z11 = false;
        this.f100022t = 0;
        int i11 = this.f100019q;
        int itemHeight = getItemHeight();
        int i12 = this.f100004b;
        if (i11 <= 0 ? i12 > 0 : i12 < this.f100003a.mo106226a()) {
            z11 = true;
        }
        if ((this.f100023u || z11) && Math.abs(i11) > itemHeight / 2.0f) {
            i11 = i11 < 0 ? i11 + itemHeight + 1 : i11 - (itemHeight + 1);
        }
        int i13 = i11;
        if (Math.abs(i13) <= 1) {
            m106382z();
        } else {
            this.f100021s.startScroll(0, 0, 0, i13, 400);
            setNextMessage(1);
        }
    }

    /* renamed from: H */
    public void m106363H(int oldValue, int newValue) {
        Iterator<InterfaceC26047d> it = this.f100025w.iterator();
        while (it.hasNext()) {
            it.next().m106441a(this, oldValue, newValue);
        }
    }

    /* renamed from: I */
    public void m106364I() {
        Iterator<InterfaceC26048e> it = this.f100026x.iterator();
        while (it.hasNext()) {
            it.next().mo105969X0(this);
        }
    }

    /* renamed from: J */
    public void m106365J() {
        Iterator<InterfaceC26048e> it = this.f100026x.iterator();
        while (it.hasNext()) {
            it.next().mo105968V2(this);
        }
    }

    /* renamed from: K */
    public void m106366K(InterfaceC26047d listener) {
        this.f100025w.remove(listener);
    }

    /* renamed from: L */
    public void m106367L(InterfaceC26048e listener) {
        this.f100026x.remove(listener);
    }

    /* renamed from: M */
    public void m106368M(int itemsToScroll, int time) {
        this.f100021s.forceFinished(true);
        this.f100022t = this.f100019q;
        int itemHeight = itemsToScroll * getItemHeight();
        Scroller scroller = this.f100021s;
        int i11 = this.f100022t;
        scroller.startScroll(0, i11, 0, itemHeight - i11, time);
        setNextMessage(0);
        m106370O();
    }

    /* renamed from: N */
    public void m106369N(int index, boolean animated) {
        InterfaceC26051h interfaceC26051h = this.f100003a;
        if (interfaceC26051h == null || interfaceC26051h.mo106226a() == 0) {
            return;
        }
        if (index < 0 || index >= this.f100003a.mo106226a()) {
            if (!this.f100023u) {
                return;
            }
            while (index < 0) {
                index += this.f100003a.mo106226a();
            }
            index %= this.f100003a.mo106226a();
        }
        int i11 = this.f100004b;
        if (index != i11) {
            if (animated) {
                m106368M(index - i11, 400);
                return;
            }
            m106360E();
            int i12 = this.f100004b;
            this.f100004b = index;
            m106363H(i12, index);
            invalidate();
        }
    }

    /* renamed from: O */
    public final void m106370O() {
        if (this.f100018p) {
            return;
        }
        this.f100018p = true;
        m106365J();
    }

    public InterfaceC26051h getAdapter() {
        return this.f100003a;
    }

    public int getCurrentItem() {
        return this.f100004b;
    }

    public String getLabel() {
        return this.f100014l;
    }

    public int getTextSize() {
        return this.f100024v;
    }

    public int getVisibleItems() {
        return this.f100007e;
    }

    /* renamed from: o */
    public void m106371o(InterfaceC26047d listener) {
        this.f100025w.add(listener);
    }

    /* renamed from: p */
    public void m106372p(InterfaceC26048e listener) {
        this.f100026x.add(listener);
    }

    /* renamed from: q */
    public final String m106373q(boolean useCurrentValue) {
        String strM106357B;
        StringBuilder sb2 = new StringBuilder();
        int i11 = (this.f100007e / 2) + 1;
        int i12 = this.f100004b - i11;
        while (true) {
            int i13 = this.f100004b;
            if (i12 > i13 + i11) {
                return sb2.toString();
            }
            if ((useCurrentValue || i12 != i13) && (strM106357B = m106357B(i12)) != null) {
                sb2.append(strM106357B);
            }
            if (i12 < this.f100004b + i11) {
                sb2.append("\n");
            }
            i12++;
        }
    }

    /* renamed from: s */
    public final void m106375s() {
        this.f100002B.removeMessages(0);
        this.f100002B.removeMessages(1);
    }

    public void setAdapter(InterfaceC26051h adapter) {
        this.f100003a = adapter;
        m106360E();
        invalidate();
    }

    public void setCyclic(boolean isCyclic) {
        this.f100023u = isCyclic;
        invalidate();
        m106360E();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f100021s.forceFinished(true);
        this.f100021s = new Scroller(getContext(), interpolator);
    }

    public void setLabel(String newLabel) {
        String str = this.f100014l;
        if (str == null || !str.equals(newLabel)) {
            this.f100014l = newLabel;
            this.f100012j = null;
            invalidate();
        }
    }

    public void setTextSize(int textSize) {
        this.f100024v = textSize;
    }

    public void setVisibleItems(int count) {
        this.f100007e = count;
        invalidate();
    }

    /* renamed from: t */
    public final void m106376t(int widthItems, int widthLabel) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2 = this.f100011i;
        if (staticLayout2 == null || staticLayout2.getWidth() > widthItems) {
            this.f100011i = new StaticLayout(m106373q(this.f100018p), this.f100009g, widthItems, widthLabel > 0 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER, 1.0f, 15.0f, false);
        } else {
            this.f100011i.increaseWidthTo(widthItems);
        }
        if (!this.f100018p && ((staticLayout = this.f100013k) == null || staticLayout.getWidth() > widthItems)) {
            String item = getAdapter() != null ? getAdapter().getItem(this.f100004b) : null;
            if (item == null) {
                item = "";
            }
            this.f100013k = new StaticLayout(item, this.f100010h, widthItems, widthLabel > 0 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER, 1.0f, 15.0f, false);
        } else if (this.f100018p) {
            this.f100013k = null;
        } else {
            this.f100013k.increaseWidthTo(widthItems);
        }
        if (widthLabel > 0) {
            StaticLayout staticLayout3 = this.f100012j;
            if (staticLayout3 == null || staticLayout3.getWidth() > widthLabel) {
                this.f100012j = new StaticLayout(this.f100014l, this.f100010h, widthLabel, Layout.Alignment.ALIGN_NORMAL, 1.0f, 15.0f, false);
            } else {
                this.f100012j.increaseWidthTo(widthLabel);
            }
        }
    }

    /* renamed from: u */
    public final void m106377u(int delta) {
        int i11 = this.f100019q + delta;
        this.f100019q = i11;
        int itemHeight = i11 / getItemHeight();
        int iMin = this.f100004b - itemHeight;
        if (this.f100023u && this.f100003a.mo106226a() > 0) {
            while (iMin < 0) {
                iMin += this.f100003a.mo106226a();
            }
            iMin %= this.f100003a.mo106226a();
        } else if (!this.f100018p) {
            iMin = Math.min(Math.max(iMin, 0), this.f100003a.mo106226a() - 1);
        } else if (iMin < 0) {
            itemHeight = this.f100004b;
            iMin = 0;
        } else if (iMin >= this.f100003a.mo106226a()) {
            itemHeight = (this.f100004b - this.f100003a.mo106226a()) + 1;
            iMin = this.f100003a.mo106226a() - 1;
        }
        int i12 = this.f100019q;
        if (iMin != this.f100004b) {
            m106369N(iMin, false);
        } else {
            invalidate();
        }
        int itemHeight2 = i12 - (itemHeight * getItemHeight());
        this.f100019q = itemHeight2;
        if (itemHeight2 > getHeight()) {
            this.f100019q = (this.f100019q % getHeight()) + getHeight();
        }
    }

    /* renamed from: x */
    public final void m106380x(Canvas canvas) {
        this.f100016n.setBounds(0, 0, getWidth(), getHeight() / this.f100007e);
        this.f100016n.draw(canvas);
        this.f100017o.setBounds(0, getHeight() - (getHeight() / this.f100007e), getWidth(), getHeight());
        this.f100017o.draw(canvas);
    }

    /* renamed from: y */
    public final void m106381y(Canvas canvas) {
        this.f100010h.setColor(f99991E);
        this.f100010h.drawableState = getDrawableState();
        this.f100011i.getLineBounds(this.f100007e / 2, new Rect());
        if (this.f100012j != null) {
            canvas.save();
            canvas.translate(this.f100011i.getWidth() + 8, r0.top);
            this.f100012j.draw(canvas);
            canvas.restore();
        }
        if (this.f100013k != null) {
            canvas.save();
            canvas.translate(0.0f, r0.top + this.f100019q);
            this.f100013k.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: z */
    public void m106382z() {
        if (this.f100018p) {
            m106364I();
            this.f100018p = false;
        }
        m106360E();
        invalidate();
    }

    private int getMaxTextLength() {
        InterfaceC26051h adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        int iMo106227b = adapter.mo106227b();
        if (iMo106227b > 0) {
            return iMo106227b;
        }
        String str = null;
        for (int iMax = Math.max(this.f100004b - (this.f100007e / 2), 0); iMax < Math.min(this.f100004b + this.f100007e, adapter.mo106226a()); iMax++) {
            String item = adapter.getItem(iMax);
            if (item != null && (str == null || str.length() < item.length())) {
                str = item;
            }
        }
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextMessage(int message) {
        m106375s();
        this.f100002B.sendEmptyMessage(message);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f100011i == null) {
            int i11 = this.f100005c;
            if (i11 == 0) {
                m106374r(getWidth(), 1073741824);
            } else {
                m106376t(i11, this.f100006d);
            }
        }
        if (this.f100005c > 0) {
            canvas.save();
            canvas.translate(10.0f, -7.0f);
            m106379w(canvas);
            m106381y(canvas);
            canvas.restore();
        }
        m106378v(canvas);
        m106380x(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int iM106374r = m106374r(size, mode);
        if (mode2 != 1073741824) {
            int iM106356A = m106356A(this.f100011i);
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(iM106356A, size2);
            } else {
                size2 = iM106356A;
            }
        }
        setMeasuredDimension(iM106374r, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (getAdapter() != null && !this.f100020r.onTouchEvent(event) && event.getAction() == 1) {
            m106362G();
        }
        return true;
    }

    /* renamed from: r */
    public final int m106374r(int widthSize, int mode) {
        m106359D();
        int maxTextLength = getMaxTextLength();
        if (maxTextLength > 0) {
            this.f100005c = (int) (maxTextLength * ((float) Math.ceil(Layout.getDesiredWidth("0", this.f100009g))));
        } else {
            this.f100005c = 0;
        }
        this.f100005c += 10;
        this.f100006d = 0;
        String str = this.f100014l;
        if (str != null && str.length() > 0) {
            this.f100006d = (int) Math.ceil(Layout.getDesiredWidth(this.f100014l, this.f100010h));
        }
        boolean z11 = true;
        if (mode != 1073741824) {
            int i11 = this.f100005c;
            int i12 = this.f100006d;
            int i13 = i11 + i12;
            int i14 = i13 + 20;
            if (i12 > 0) {
                i14 = i13 + 28;
            }
            int iMax = Math.max(i14, getSuggestedMinimumWidth());
            if (mode != Integer.MIN_VALUE || widthSize >= iMax) {
                widthSize = iMax;
                z11 = false;
            }
        }
        if (z11) {
            int i15 = widthSize - 28;
            if (i15 <= 0) {
                this.f100006d = 0;
                this.f100005c = 0;
            }
            if (this.f100006d > 0) {
                int i16 = (int) ((this.f100005c * i15) / (r1 + r0));
                this.f100005c = i16;
                this.f100006d = i15 - i16;
            } else {
                this.f100005c = widthSize - 20;
            }
        }
        int i17 = this.f100005c;
        if (i17 > 0) {
            m106376t(i17, this.f100006d);
        }
        return widthSize;
    }

    /* renamed from: v */
    public final void m106378v(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        this.f100015m.setBounds(0, height - itemHeight, getWidth(), height + itemHeight);
        this.f100015m.draw(canvas);
    }

    /* renamed from: w */
    public final void m106379w(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, (-this.f100011i.getLineTop(1)) + this.f100019q);
        this.f100009g.setColor(-16777216);
        this.f100009g.drawableState = getDrawableState();
        this.f100011i.draw(canvas);
        canvas.restore();
    }

    public WheelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100003a = null;
        this.f100004b = 0;
        this.f100005c = 0;
        this.f100006d = 0;
        this.f100007e = 5;
        this.f100008f = 0;
        this.f100023u = false;
        this.f100024v = 0;
        this.f100025w = new LinkedList();
        this.f100026x = new LinkedList();
        this.f100027y = new C26042a();
        this.f100028z = 0;
        this.f100001A = 1;
        this.f100002B = new HandlerC26043b();
        m106358C(context);
    }

    public WheelView(Context context) {
        super(context);
        this.f100003a = null;
        this.f100004b = 0;
        this.f100005c = 0;
        this.f100006d = 0;
        this.f100007e = 5;
        this.f100008f = 0;
        this.f100023u = false;
        this.f100024v = 0;
        this.f100025w = new LinkedList();
        this.f100026x = new LinkedList();
        this.f100027y = new C26042a();
        this.f100028z = 0;
        this.f100001A = 1;
        this.f100002B = new HandlerC26043b();
        m106358C(context);
    }
}
