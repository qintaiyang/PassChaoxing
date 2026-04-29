package com.chaoxing.mobile.conferencehx;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MemberViewGroup extends ViewGroup {

    /* renamed from: m */
    public static final String f36958m = "EaseViewGroup1";

    /* renamed from: n */
    public static final int f36959n = 9;

    /* renamed from: a */
    public InterfaceC10903a f36960a;

    /* renamed from: b */
    public InterfaceC10905c f36961b;

    /* renamed from: c */
    public InterfaceC10904b f36962c;

    /* renamed from: d */
    public Scroller f36963d;

    /* renamed from: e */
    public float f36964e;

    /* renamed from: f */
    public PointF f36965f;

    /* renamed from: g */
    public int f36966g;

    /* renamed from: h */
    public int f36967h;

    /* renamed from: i */
    public int f36968i;

    /* renamed from: j */
    public int f36969j;

    /* renamed from: k */
    public View f36970k;

    /* renamed from: l */
    public int f36971l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.MemberViewGroup$a */
    public interface InterfaceC10903a {
        /* renamed from: a */
        void mo41559a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.MemberViewGroup$b */
    public interface InterfaceC10904b {
        /* renamed from: a */
        void m41560a(int count);

        /* renamed from: b */
        void m41561b(int page);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.MemberViewGroup$c */
    public interface InterfaceC10905c {
        /* renamed from: a */
        void m41562a(boolean isFullScreenMode, @Nullable View fullScreenView);
    }

    public MemberViewGroup(Context context) {
        super(context);
        this.f36964e = 0.0f;
        this.f36965f = new PointF();
        this.f36966g = 0;
        this.f36967h = 0;
        this.f36968i = 0;
        this.f36969j = 0;
        m41552g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new ViewGroup.MarginLayoutParams(getContext(), attrs);
    }

    /* renamed from: j */
    public final void m41555j(View view) {
        this.f36970k = null;
        if (this.f36969j == 1) {
            m41546a();
        } else {
            int iIndexOfChild = (indexOfChild(view) / 9) * 9;
            int childCount = getChildCount() - iIndexOfChild > 9 ? iIndexOfChild + 9 : getChildCount();
            int i11 = this.f36966g / 3;
            while (iIndexOfChild < childCount) {
                m41557l(getChildAt(iIndexOfChild), i11);
                iIndexOfChild++;
            }
        }
        InterfaceC10905c interfaceC10905c = this.f36961b;
        if (interfaceC10905c != null) {
            interfaceC10905c.m41562a(m41553h(), this.f36970k);
        }
    }

    /* renamed from: k */
    public final void m41556k(int index, boolean smooth) {
        if (smooth) {
            m41558m(this.f36966g * index, 0);
        } else {
            scrollTo(this.f36966g * index, 0);
        }
        InterfaceC10904b interfaceC10904b = this.f36962c;
        if (interfaceC10904b != null && index != this.f36968i) {
            interfaceC10904b.m41561b(index);
        }
        this.f36968i = index;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return true;
    }

    /* renamed from: c */
    public int m41548c() {
        return this.f36968i;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f36963d.computeScrollOffset()) {
            scrollTo(this.f36963d.getCurrX(), this.f36963d.getCurrY());
            postInvalidate();
        }
    }

    /* renamed from: d */
    public final Pair<Integer, View> m41549d(int x11, int y11) {
        int i11 = this.f36968i * 9;
        int childCount = getChildCount() - i11 <= 9 ? getChildCount() - i11 : 9;
        for (int i12 = i11; i12 < i11 + childCount; i12++) {
            View childAt = getChildAt(i12);
            int[] iArr = new int[2];
            childAt.getLocationOnScreen(iArr);
            int i13 = iArr[0];
            int i14 = iArr[1];
            if (new Rect(i13, i14, childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + i14).contains(x11, y11)) {
                return new Pair<>(Integer.valueOf(i12), childAt);
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m41550e(View view) {
        this.f36970k = view;
        int iIndexOfChild = (indexOfChild(view) / 9) * 9;
        int childCount = getChildCount() - iIndexOfChild > 9 ? iIndexOfChild + 9 : getChildCount();
        while (iIndexOfChild < childCount) {
            View childAt = getChildAt(iIndexOfChild);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (view == childAt) {
                layoutParams.width = this.f36966g;
                layoutParams.height = this.f36967h;
            } else {
                layoutParams.width = 0;
                layoutParams.height = 0;
            }
            childAt.setLayoutParams(layoutParams);
            iIndexOfChild++;
        }
        InterfaceC10905c interfaceC10905c = this.f36961b;
        if (interfaceC10905c != null) {
            interfaceC10905c.m41562a(m41553h(), this.f36970k);
        }
    }

    /* renamed from: g */
    public final void m41552g() {
        this.f36963d = new Scroller(getContext());
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        this.f36966g = point.x;
        this.f36967h = point.y;
        this.f36971l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp2) {
        return new ViewGroup.MarginLayoutParams(lp2);
    }

    public View getFullScreenView() {
        return this.f36970k;
    }

    public int getPageCount() {
        return this.f36969j;
    }

    /* renamed from: h */
    public boolean m41553h() {
        return this.f36970k != null;
    }

    /* renamed from: m */
    public final void m41558m(int x11, int y11) {
        EMLog.m113212i(f36958m, "smoothScrollTo: " + getScrollX() + ", target : " + x11);
        this.f36963d.startScroll(getScrollX(), 0, x11 - getScrollX(), y11 - getScrollY());
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        int iMax;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int childCount = getChildCount();
        int i12 = 0;
        int iMax2 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (8 == childAt.getVisibility()) {
                i11 = size;
            } else {
                measureChild(childAt, widthMeasureSpec, heightMeasureSpec);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i11 = size;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i16 = i13 + measuredWidth;
                if (i16 > (i11 - getPaddingLeft()) - getPaddingRight()) {
                    iMax2 = Math.max(iMax2, i13);
                    i15 += i14;
                    iMax = measuredHeight;
                } else {
                    iMax = Math.max(i14, measuredHeight);
                    measuredWidth = i16;
                }
                if (i12 == childCount - 1) {
                    iMax2 = Math.max(iMax2, measuredWidth);
                    i15 += measuredHeight;
                }
                i14 = iMax;
                i13 = measuredWidth;
            }
            i12++;
            size = i11;
        }
        int paddingRight = size;
        if (mode != 1073741824) {
            paddingRight = getPaddingRight() + iMax2 + getPaddingLeft();
        }
        int i17 = this.f36969j * paddingRight;
        if (mode2 != 1073741824) {
            size2 = i15 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(i17, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f36963d.isFinished()) {
            return true;
        }
        int action = event.getAction();
        if (action == 0) {
            this.f36965f.x = event.getX();
            this.f36965f.y = event.getY();
            EMLog.m113212i(f36958m, "onInterceptTouchEvent ACTION_DOWN: downPointX: " + this.f36965f.x);
            this.f36964e = event.getX();
        } else if (action == 1) {
            EMLog.m113212i(f36958m, "onTouchEvent: " + getScrollX());
            float x11 = this.f36965f.x - event.getX();
            if (Math.abs(x11) < this.f36971l && Math.abs(this.f36965f.y - event.getY()) < this.f36971l) {
                m41554i((int) event.getX(), (int) event.getY());
            } else {
                if (m41553h()) {
                    return true;
                }
                if (Math.abs(x11) < this.f36966g / 3) {
                    m41556k(this.f36968i, true);
                } else {
                    int i11 = this.f36968i;
                    if (x11 < 0.0f) {
                        if (i11 > 0) {
                            i11--;
                        }
                    } else if (i11 < this.f36969j - 1) {
                        i11++;
                    }
                    m41556k(i11, true);
                }
            }
            this.f36965f.set(0.0f, 0.0f);
        } else {
            if (action != 2 || m41553h()) {
                return true;
            }
            float x12 = event.getX();
            EMLog.m113212i(f36958m, "onInterceptTouchEvent: move action: " + x12);
            float f11 = this.f36964e - x12;
            this.f36964e = x12;
            int i12 = this.f36968i;
            if ((i12 == 0 && f11 < 0.0f) || (i12 == this.f36969j - 1 && f11 > 0.0f)) {
                f11 /= 5.0f;
            }
            scrollBy((int) f11, 0);
        }
        return true;
    }

    public void setOnItemClickListener(InterfaceC10903a listener) {
        this.f36960a = listener;
    }

    public void setOnPageStatusListener(InterfaceC10904b listener) {
        this.f36962c = listener;
    }

    public void setOnScreenModeChangeListener(InterfaceC10905c listener) {
        this.f36961b = listener;
    }

    /* renamed from: a */
    public final void m41546a() {
        int childCount = getChildCount();
        int i11 = this.f36966g;
        if (childCount > 4) {
            i11 /= 3;
        } else if (childCount > 1) {
            i11 /= 2;
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            m41557l(getChildAt(i12), i11);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        super.addView(child);
        m41547b();
        if (m41553h()) {
            EMLog.m113212i(f36958m, "addView, isFullScreenMode: " + m41553h());
            return;
        }
        if (this.f36969j == 1) {
            m41546a();
        } else {
            m41557l(child, this.f36966g / 3);
        }
        m41556k(this.f36969j - 1, false);
    }

    /* renamed from: b */
    public final void m41547b() {
        InterfaceC10904b interfaceC10904b;
        int childCount = ((getChildCount() - 1) / 9) + 1;
        if (this.f36969j != childCount && (interfaceC10904b = this.f36962c) != null) {
            interfaceC10904b.m41560a(childCount);
        }
        this.f36969j = childCount;
    }

    /* renamed from: f */
    public final void m41551f(View v11, int index) {
        if (m41553h()) {
            m41555j(v11);
        }
        InterfaceC10903a interfaceC10903a = this.f36960a;
        if (interfaceC10903a != null) {
            interfaceC10903a.mo41559a(v11, index);
        }
    }

    /* renamed from: i */
    public void m41554i(int x11, int y11) {
        Pair<Integer, View> pairM41549d = m41549d(x11, y11);
        if (pairM41549d == null) {
            EMLog.m113212i(f36958m, "onTouchEvent: no child on click point.");
            return;
        }
        EMLog.m113212i(f36958m, "onTouchEvent: child click , index: " + pairM41549d.first + ", child view: " + pairM41549d.second);
        m41551f((View) pairM41549d.second, ((Integer) pairM41549d.first).intValue());
    }

    /* renamed from: l */
    public final void m41557l(View target, int viewBorder) {
        ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
        layoutParams.width = viewBorder;
        layoutParams.height = viewBorder;
        target.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        int i11;
        int i12;
        int i13;
        int i14;
        int childCount = getChildCount();
        int i15 = this.f36966g;
        int i16 = 0;
        int paddingLeft = 0;
        int paddingTop = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < childCount) {
            int i19 = i16 + 1;
            if (i19 % 9 == 1) {
                int i21 = i19 / 9;
                paddingLeft = (this.f36966g * i21) + getPaddingLeft();
                paddingTop = getPaddingTop();
                i15 = this.f36966g * (i21 + 1);
                i18 = paddingLeft;
            }
            View childAt = getChildAt(i16);
            if (8 != childAt.getVisibility()) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int i22 = marginLayoutParams.leftMargin;
                int i23 = measuredWidth + i22 + marginLayoutParams.rightMargin;
                int i24 = marginLayoutParams.topMargin;
                int i25 = measuredHeight + i24 + marginLayoutParams.bottomMargin;
                int i26 = paddingLeft + i23;
                if (i26 > i15) {
                    paddingTop += i17;
                    i11 = i22 + i18;
                    i12 = i24 + paddingTop;
                    i13 = measuredWidth + i11;
                    i14 = measuredHeight + i12;
                    i26 = i18 + i23;
                } else {
                    i11 = i22 + paddingLeft;
                    i12 = i24 + paddingTop;
                    i13 = measuredWidth + i11;
                    i14 = measuredHeight + i12;
                }
                childAt.layout(i11, i12, i13, i14);
                paddingLeft = i26;
                i17 = i25;
            }
            i16 = i19;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        m41547b();
        int i11 = this.f36968i;
        if (i11 == this.f36969j) {
            i11--;
            this.f36968i = i11;
        }
        if (m41553h()) {
            if (this.f36970k == view) {
                m41555j(view);
            }
        } else {
            if (this.f36969j == 1) {
                m41546a();
            }
            m41556k(i11, false);
        }
    }

    public MemberViewGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f36964e = 0.0f;
        this.f36965f = new PointF();
        this.f36966g = 0;
        this.f36967h = 0;
        this.f36968i = 0;
        this.f36969j = 0;
        m41552g();
    }

    public MemberViewGroup(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f36964e = 0.0f;
        this.f36965f = new PointF();
        this.f36966g = 0;
        this.f36967h = 0;
        this.f36968i = 0;
        this.f36969j = 0;
        m41552g();
    }
}
