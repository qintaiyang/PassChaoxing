package com.daimajia.swipe;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SwipeLayout extends FrameLayout {

    /* renamed from: C */
    @Deprecated
    public static final int f96955C = -1;

    /* renamed from: D */
    public static final int f96956D = 1;

    /* renamed from: E */
    public static final int f96957E = 2;

    /* renamed from: F */
    public static final int f96958F = 4;

    /* renamed from: G */
    public static final int f96959G = 8;

    /* renamed from: H */
    public static final DragEdge f96960H = DragEdge.Right;

    /* renamed from: A */
    public Rect f96961A;

    /* renamed from: B */
    public GestureDetector f96962B;

    /* renamed from: a */
    public int f96963a;

    /* renamed from: b */
    public DragEdge f96964b;

    /* renamed from: c */
    public ViewDragHelper f96965c;

    /* renamed from: d */
    public int f96966d;

    /* renamed from: e */
    public LinkedHashMap<DragEdge, View> f96967e;

    /* renamed from: f */
    public ShowMode f96968f;

    /* renamed from: g */
    public float[] f96969g;

    /* renamed from: h */
    public List<InterfaceC25448j> f96970h;

    /* renamed from: i */
    public List<InterfaceC25446h> f96971i;

    /* renamed from: j */
    public Map<View, ArrayList<InterfaceC25445g>> f96972j;

    /* renamed from: k */
    public Map<View, Boolean> f96973k;

    /* renamed from: l */
    public Map<View, Rect> f96974l;

    /* renamed from: m */
    public InterfaceC25443e f96975m;

    /* renamed from: n */
    public boolean f96976n;

    /* renamed from: o */
    public boolean[] f96977o;

    /* renamed from: p */
    public boolean f96978p;

    /* renamed from: q */
    public float f96979q;

    /* renamed from: r */
    public float f96980r;

    /* renamed from: s */
    public ViewDragHelper.Callback f96981s;

    /* renamed from: t */
    public int f96982t;

    /* renamed from: u */
    public List<InterfaceC25444f> f96983u;

    /* renamed from: v */
    public boolean f96984v;

    /* renamed from: w */
    public float f96985w;

    /* renamed from: x */
    public float f96986x;

    /* renamed from: y */
    public View.OnClickListener f96987y;

    /* renamed from: z */
    public View.OnLongClickListener f96988z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DragEdge {
        Left,
        Top,
        Right,
        Bottom
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShowMode {
        LayDown,
        PullOut
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        Middle,
        Open,
        Close
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$a */
    public class C25439a extends ViewDragHelper.Callback {

        /* renamed from: a */
        public boolean f96989a = true;

        public C25439a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i11, int i12) {
            if (view == SwipeLayout.this.getSurfaceView()) {
                int i13 = C25442d.f96993a[SwipeLayout.this.f96964b.ordinal()];
                if (i13 == 1 || i13 == 2) {
                    return SwipeLayout.this.getPaddingLeft();
                }
                if (i13 != 3) {
                    if (i13 == 4) {
                        if (i11 > SwipeLayout.this.getPaddingLeft()) {
                            return SwipeLayout.this.getPaddingLeft();
                        }
                        if (i11 < SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.f96966d) {
                            return SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.f96966d;
                        }
                    }
                } else {
                    if (i11 < SwipeLayout.this.getPaddingLeft()) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i11 > SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.f96966d) {
                        return SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.f96966d;
                    }
                }
            } else if (SwipeLayout.this.getCurrentBottomView() == view) {
                int i14 = C25442d.f96993a[SwipeLayout.this.f96964b.ordinal()];
                if (i14 == 1 || i14 == 2) {
                    return SwipeLayout.this.getPaddingLeft();
                }
                if (i14 != 3) {
                    if (i14 == 4 && SwipeLayout.this.f96968f == ShowMode.PullOut && i11 < SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.f96966d) {
                        return SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.f96966d;
                    }
                } else if (SwipeLayout.this.f96968f == ShowMode.PullOut && i11 > SwipeLayout.this.getPaddingLeft()) {
                    return SwipeLayout.this.getPaddingLeft();
                }
            }
            return i11;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i11, int i12) {
            if (view == SwipeLayout.this.getSurfaceView()) {
                int i13 = C25442d.f96993a[SwipeLayout.this.f96964b.ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 == 3 || i13 == 4) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                    } else {
                        if (i11 < SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f96966d) {
                            return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f96966d;
                        }
                        if (i11 > SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                    }
                } else {
                    if (i11 < SwipeLayout.this.getPaddingTop()) {
                        return SwipeLayout.this.getPaddingTop();
                    }
                    if (i11 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f96966d) {
                        return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f96966d;
                    }
                }
            } else {
                View surfaceView = SwipeLayout.this.getSurfaceView();
                int top2 = surfaceView == null ? 0 : surfaceView.getTop();
                int i14 = C25442d.f96993a[SwipeLayout.this.f96964b.ordinal()];
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (i14 == 3 || i14 == 4) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                    } else if (SwipeLayout.this.f96968f != ShowMode.PullOut) {
                        int i15 = top2 + i12;
                        if (i15 >= SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                        if (i15 <= SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f96966d) {
                            return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f96966d;
                        }
                    } else if (i11 < SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.f96966d) {
                        return SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.f96966d;
                    }
                } else if (SwipeLayout.this.f96968f != ShowMode.PullOut) {
                    int i16 = top2 + i12;
                    if (i16 < SwipeLayout.this.getPaddingTop()) {
                        return SwipeLayout.this.getPaddingTop();
                    }
                    if (i16 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f96966d) {
                        return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f96966d;
                    }
                } else if (i11 > SwipeLayout.this.getPaddingTop()) {
                    return SwipeLayout.this.getPaddingTop();
                }
            }
            return i11;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return SwipeLayout.this.f96966d;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return SwipeLayout.this.f96966d;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i11, int i12, int i13, int i14) {
            View surfaceView = SwipeLayout.this.getSurfaceView();
            if (surfaceView == null) {
                return;
            }
            View currentBottomView = SwipeLayout.this.getCurrentBottomView();
            int left = surfaceView.getLeft();
            int right = surfaceView.getRight();
            int top2 = surfaceView.getTop();
            int bottom = surfaceView.getBottom();
            if (view == surfaceView) {
                if (SwipeLayout.this.f96968f == ShowMode.PullOut && currentBottomView != null) {
                    if (SwipeLayout.this.f96964b == DragEdge.Left || SwipeLayout.this.f96964b == DragEdge.Right) {
                        currentBottomView.offsetLeftAndRight(i13);
                    } else {
                        currentBottomView.offsetTopAndBottom(i14);
                    }
                }
            } else if (SwipeLayout.this.getBottomViews().contains(view)) {
                if (SwipeLayout.this.f96968f == ShowMode.PullOut) {
                    surfaceView.offsetLeftAndRight(i13);
                    surfaceView.offsetTopAndBottom(i14);
                } else {
                    SwipeLayout swipeLayout = SwipeLayout.this;
                    Rect rectM104086z = swipeLayout.m104086z(swipeLayout.f96964b);
                    if (currentBottomView != null) {
                        currentBottomView.layout(rectM104086z.left, rectM104086z.top, rectM104086z.right, rectM104086z.bottom);
                    }
                    int left2 = surfaceView.getLeft() + i13;
                    int top3 = surfaceView.getTop() + i14;
                    if (SwipeLayout.this.f96964b == DragEdge.Left && left2 < SwipeLayout.this.getPaddingLeft()) {
                        left2 = SwipeLayout.this.getPaddingLeft();
                    } else if (SwipeLayout.this.f96964b == DragEdge.Right && left2 > SwipeLayout.this.getPaddingLeft()) {
                        left2 = SwipeLayout.this.getPaddingLeft();
                    } else if (SwipeLayout.this.f96964b == DragEdge.Top && top3 < SwipeLayout.this.getPaddingTop()) {
                        top3 = SwipeLayout.this.getPaddingTop();
                    } else if (SwipeLayout.this.f96964b == DragEdge.Bottom && top3 > SwipeLayout.this.getPaddingTop()) {
                        top3 = SwipeLayout.this.getPaddingTop();
                    }
                    surfaceView.layout(left2, top3, SwipeLayout.this.getMeasuredWidth() + left2, SwipeLayout.this.getMeasuredHeight() + top3);
                }
            }
            SwipeLayout.this.m104032C(left, top2, right, bottom);
            SwipeLayout.this.m104033D(left, top2, i13, i14);
            SwipeLayout.this.invalidate();
            SwipeLayout.this.m104080t();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i11) {
            boolean z11 = view == SwipeLayout.this.getSurfaceView() || SwipeLayout.this.getBottomViews().contains(view);
            if (z11) {
                this.f96989a = SwipeLayout.this.getOpenStatus() == Status.Close;
            }
            return z11;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f11, float f12) {
            super.onViewReleased(view, f11, f12);
            SwipeLayout.this.m104057b0(f11, f12, this.f96989a);
            Iterator it = SwipeLayout.this.f96970h.iterator();
            while (it.hasNext()) {
                ((InterfaceC25448j) it.next()).mo104094d(SwipeLayout.this, f11, f12);
            }
            SwipeLayout.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.daimajia.swipe.SwipeLayout$b */
    public class ViewOnClickListenerC25440b implements View.OnClickListener {
        public ViewOnClickListenerC25440b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            SwipeLayout.this.m104055Z();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.daimajia.swipe.SwipeLayout$c */
    public class ViewOnLongClickListenerC25441c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC25441c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) throws NoSuchMethodException, SecurityException {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            SwipeLayout.this.m104056a0();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$e */
    public interface InterfaceC25443e {
        /* renamed from: a */
        void m104087a(SwipeLayout swipeLayout, boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$f */
    public interface InterfaceC25444f {
        /* renamed from: a */
        void mo104088a(SwipeLayout swipeLayout);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$g */
    public interface InterfaceC25445g {
        /* renamed from: a */
        void m104089a(View view, DragEdge dragEdge, float f11, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$h */
    public interface InterfaceC25446h {
        /* renamed from: a */
        boolean m104090a(MotionEvent motionEvent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$i */
    public class C25447i extends GestureDetector.SimpleOnGestureListener {
        public C25447i() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (SwipeLayout.this.f96975m != null) {
                View currentBottomView = SwipeLayout.this.getCurrentBottomView();
                View surfaceView = SwipeLayout.this.getSurfaceView();
                if (currentBottomView == null || motionEvent.getX() <= currentBottomView.getLeft() || motionEvent.getX() >= currentBottomView.getRight() || motionEvent.getY() <= currentBottomView.getTop() || motionEvent.getY() >= currentBottomView.getBottom()) {
                    currentBottomView = surfaceView;
                }
                SwipeLayout.this.f96975m.m104087a(SwipeLayout.this, currentBottomView == surfaceView);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SwipeLayout.this.f96978p && SwipeLayout.this.m104044O(motionEvent)) {
                SwipeLayout.this.m104083w();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$j */
    public interface InterfaceC25448j {
        /* renamed from: a */
        void mo104091a(SwipeLayout swipeLayout);

        /* renamed from: b */
        void mo104092b(SwipeLayout swipeLayout, int i11, int i12);

        /* renamed from: c */
        void mo104093c(SwipeLayout swipeLayout);

        /* renamed from: d */
        void mo104094d(SwipeLayout swipeLayout, float f11, float f12);

        /* renamed from: e */
        void mo104095e(SwipeLayout swipeLayout);

        /* renamed from: f */
        void mo104096f(SwipeLayout swipeLayout);
    }

    public SwipeLayout(Context context) {
        this(context, null);
    }

    /* renamed from: T */
    public void m104049T() {
        m104053X(true, true);
    }

    /* renamed from: V */
    public void m104051V(boolean z11) {
        m104053X(z11, true);
    }

    /* renamed from: m */
    public void m104069m(DragEdge dragEdge, View view) {
        m104071n(dragEdge, view, null);
    }

    /* renamed from: n0 */
    public void m104072n0() {
        m104074o0(true);
    }

    /* renamed from: q */
    public void m104077q(int[] iArr, InterfaceC25445g interfaceC25445g) {
        for (int i11 : iArr) {
            m104075p(i11, interfaceC25445g);
        }
    }

    @Deprecated
    public void setDragEdges(List<DragEdge> list) {
        m104082v();
        int iMin = Math.min(list.size(), getChildCount() - 1);
        for (int i11 = 0; i11 < iMin; i11++) {
            this.f96967e.put(list.get(i11), getChildAt(i11));
        }
        if (list.size() == 0 || list.contains(f96960H)) {
            setCurrentDragEdge(f96960H);
        } else {
            setCurrentDragEdge(list.get(0));
        }
    }

    /* renamed from: w */
    public void m104083w() {
        m104085y(true, true);
    }

    /* renamed from: x */
    public void m104084x(boolean z11) {
        m104085y(z11, true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daimajia.swipe.SwipeLayout$d */
    public static /* synthetic */ class C25442d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f96993a;

        static {
            int[] iArr = new int[DragEdge.values().length];
            f96993a = iArr;
            try {
                iArr[DragEdge.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96993a[DragEdge.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f96993a[DragEdge.Left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f96993a[DragEdge.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public SwipeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getCurrentOffset() {
        DragEdge dragEdge = this.f96964b;
        if (dragEdge == null) {
            return 0.0f;
        }
        return this.f96969g[dragEdge.ordinal()];
    }

    private void setCurrentDragEdge(DragEdge dragEdge) {
        this.f96964b = dragEdge;
        m104076p0();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f4  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m104032C(int i11, int i12, int i13, int i14) {
        float f11;
        int height;
        Iterator<InterfaceC25445g> it;
        if (this.f96972j.isEmpty()) {
            return;
        }
        for (Map.Entry<View, ArrayList<InterfaceC25445g>> entry : this.f96972j.entrySet()) {
            View key = entry.getKey();
            Rect rectM104036G = m104036G(key);
            if (m104045P(key, rectM104036G, this.f96964b, i11, i12, i13, i14)) {
                this.f96973k.put(key, Boolean.FALSE);
                int paddingTop = 0;
                float f12 = 0.0f;
                if (getShowMode() == ShowMode.LayDown) {
                    int i15 = C25442d.f96993a[this.f96964b.ordinal()];
                    if (i15 == 1) {
                        paddingTop = rectM104036G.top - i12;
                        f11 = paddingTop;
                        height = key.getHeight();
                    } else if (i15 == 2) {
                        paddingTop = rectM104036G.bottom - i14;
                        f11 = paddingTop;
                        height = key.getHeight();
                    } else if (i15 != 3) {
                        if (i15 == 4) {
                            paddingTop = rectM104036G.right - i13;
                            f11 = paddingTop;
                            height = key.getWidth();
                        }
                        it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            it.next().m104089a(key, this.f96964b, Math.abs(f12), paddingTop);
                            if (Math.abs(f12) == 1.0f) {
                                this.f96973k.put(key, Boolean.TRUE);
                            }
                        }
                    } else {
                        paddingTop = rectM104036G.left - i11;
                        f11 = paddingTop;
                        height = key.getWidth();
                    }
                    f12 = f11 / height;
                    it = entry.getValue().iterator();
                    while (it.hasNext()) {
                    }
                } else {
                    if (getShowMode() == ShowMode.PullOut) {
                        int i16 = C25442d.f96993a[this.f96964b.ordinal()];
                        if (i16 == 1) {
                            paddingTop = rectM104036G.bottom - getPaddingTop();
                            f11 = paddingTop;
                            height = key.getHeight();
                        } else if (i16 == 2) {
                            paddingTop = rectM104036G.top - getHeight();
                            f11 = paddingTop;
                            height = key.getHeight();
                        } else if (i16 == 3) {
                            paddingTop = rectM104036G.right - getPaddingLeft();
                            f11 = paddingTop;
                            height = key.getWidth();
                        } else if (i16 == 4) {
                            paddingTop = rectM104036G.left - getWidth();
                            f11 = paddingTop;
                            height = key.getWidth();
                        }
                        f12 = f11 / height;
                    }
                    it = entry.getValue().iterator();
                    while (it.hasNext()) {
                    }
                }
            }
            if (m104046Q(key, rectM104036G, this.f96964b, i11, i12, i13, i14)) {
                this.f96973k.put(key, Boolean.TRUE);
                Iterator<InterfaceC25445g> it2 = entry.getValue().iterator();
                while (it2.hasNext()) {
                    InterfaceC25445g next = it2.next();
                    DragEdge dragEdge = this.f96964b;
                    if (dragEdge == DragEdge.Left || dragEdge == DragEdge.Right) {
                        next.m104089a(key, dragEdge, 1.0f, key.getWidth());
                    } else {
                        next.m104089a(key, dragEdge, 1.0f, key.getHeight());
                    }
                }
            }
        }
    }

    /* renamed from: G */
    public Rect m104036G(View view) {
        Rect rect = new Rect(view.getLeft(), view.getTop(), 0, 0);
        View view2 = view;
        while (view2.getParent() != null && view2 != getRootView() && (view2 = (View) view2.getParent()) != this) {
            rect.left += view2.getLeft();
            rect.top += view2.getTop();
        }
        rect.right = rect.left + view.getMeasuredWidth();
        rect.bottom = rect.top + view.getMeasuredHeight();
        return rect;
    }

    /* renamed from: I */
    public boolean m104038I() {
        LinkedHashMap<DragEdge, View> linkedHashMap = this.f96967e;
        DragEdge dragEdge = DragEdge.Bottom;
        View view = linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f96977o[dragEdge.ordinal()];
    }

    /* renamed from: J */
    public boolean m104039J() {
        return this.f96978p;
    }

    /* renamed from: K */
    public boolean m104040K() {
        LinkedHashMap<DragEdge, View> linkedHashMap = this.f96967e;
        DragEdge dragEdge = DragEdge.Left;
        View view = linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f96977o[dragEdge.ordinal()];
    }

    /* renamed from: L */
    public boolean m104041L() {
        LinkedHashMap<DragEdge, View> linkedHashMap = this.f96967e;
        DragEdge dragEdge = DragEdge.Right;
        View view = linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f96977o[dragEdge.ordinal()];
    }

    /* renamed from: M */
    public boolean m104042M() {
        return this.f96976n;
    }

    /* renamed from: N */
    public boolean m104043N() {
        LinkedHashMap<DragEdge, View> linkedHashMap = this.f96967e;
        DragEdge dragEdge = DragEdge.Top;
        View view = linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f96977o[dragEdge.ordinal()];
    }

    /* renamed from: P */
    public boolean m104045P(View view, Rect rect, DragEdge dragEdge, int i11, int i12, int i13, int i14) {
        int i15 = rect.left;
        int i16 = rect.right;
        int i17 = rect.top;
        int i18 = rect.bottom;
        if (getShowMode() == ShowMode.LayDown) {
            int i19 = C25442d.f96993a[dragEdge.ordinal()];
            return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 == 4 && i13 > i15 && i13 <= i16 : i11 < i16 && i11 >= i15 : i14 > i17 && i14 <= i18 : i12 >= i17 && i12 < i18;
        }
        if (getShowMode() != ShowMode.PullOut) {
            return false;
        }
        int i21 = C25442d.f96993a[dragEdge.ordinal()];
        return i21 != 1 ? i21 != 2 ? i21 != 3 ? i21 == 4 && i15 <= getWidth() && i16 > getWidth() : i16 >= getPaddingLeft() && i15 < getPaddingLeft() : i17 < getHeight() && i17 >= getPaddingTop() : i17 < getPaddingTop() && i18 >= getPaddingTop();
    }

    /* renamed from: Q */
    public boolean m104046Q(View view, Rect rect, DragEdge dragEdge, int i11, int i12, int i13, int i14) {
        if (this.f96973k.get(view).booleanValue()) {
            return false;
        }
        int i15 = rect.left;
        int i16 = rect.right;
        int i17 = rect.top;
        int i18 = rect.bottom;
        if (getShowMode() == ShowMode.LayDown) {
            if ((dragEdge == DragEdge.Right && i13 <= i15) || ((dragEdge == DragEdge.Left && i11 >= i16) || ((dragEdge == DragEdge.Top && i12 >= i18) || (dragEdge == DragEdge.Bottom && i14 <= i17)))) {
                return true;
            }
        } else if (getShowMode() == ShowMode.PullOut && ((dragEdge == DragEdge.Right && i16 <= getWidth()) || ((dragEdge == DragEdge.Left && i15 >= getPaddingLeft()) || ((dragEdge == DragEdge.Top && i17 >= getPaddingTop()) || (dragEdge == DragEdge.Bottom && i18 <= getHeight()))))) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        int iIntValue;
        if (view == null) {
            return;
        }
        try {
            iIntValue = ((Integer) layoutParams.getClass().getField("gravity").get(layoutParams)).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue <= 0) {
            Iterator<Map.Entry<DragEdge, View>> it = this.f96967e.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<DragEdge, View> next = it.next();
                if (next.getValue() == null) {
                    this.f96967e.put(next.getKey(), view);
                    break;
                }
            }
        } else {
            int absoluteGravity = GravityCompat.getAbsoluteGravity(iIntValue, ViewCompat.getLayoutDirection(this));
            if ((absoluteGravity & 3) == 3) {
                this.f96967e.put(DragEdge.Left, view);
            }
            if ((absoluteGravity & 5) == 5) {
                this.f96967e.put(DragEdge.Right, view);
            }
            if ((absoluteGravity & 48) == 48) {
                this.f96967e.put(DragEdge.Top, view);
            }
            if ((absoluteGravity & 80) == 80) {
                this.f96967e.put(DragEdge.Bottom, view);
            }
        }
        if (view.getParent() == this) {
            return;
        }
        super.addView(view, i11, layoutParams);
    }

    /* renamed from: b0 */
    public void m104057b0(float f11, float f12, boolean z11) {
        float minVelocity = this.f96965c.getMinVelocity();
        View surfaceView = getSurfaceView();
        DragEdge dragEdge = this.f96964b;
        if (dragEdge == null || surfaceView == null) {
            return;
        }
        float f13 = z11 ? this.f96980r : this.f96979q;
        if (dragEdge == DragEdge.Left) {
            if (f11 > minVelocity) {
                m104049T();
                return;
            }
            if (f11 < (-minVelocity)) {
                m104083w();
                return;
            } else if ((getSurfaceView().getLeft() * 1.0f) / this.f96966d > f13) {
                m104049T();
                return;
            } else {
                m104083w();
                return;
            }
        }
        if (dragEdge == DragEdge.Right) {
            if (f11 > minVelocity) {
                m104083w();
                return;
            }
            if (f11 < (-minVelocity)) {
                m104049T();
                return;
            } else if (((-getSurfaceView().getLeft()) * 1.0f) / this.f96966d > f13) {
                m104049T();
                return;
            } else {
                m104083w();
                return;
            }
        }
        if (dragEdge == DragEdge.Top) {
            if (f12 > minVelocity) {
                m104049T();
                return;
            }
            if (f12 < (-minVelocity)) {
                m104083w();
                return;
            } else if ((getSurfaceView().getTop() * 1.0f) / this.f96966d > f13) {
                m104049T();
                return;
            } else {
                m104083w();
                return;
            }
        }
        if (dragEdge == DragEdge.Bottom) {
            if (f12 > minVelocity) {
                m104083w();
                return;
            }
            if (f12 < (-minVelocity)) {
                m104049T();
            } else if (((-getSurfaceView().getTop()) * 1.0f) / this.f96966d > f13) {
                m104049T();
            } else {
                m104083w();
            }
        }
    }

    /* renamed from: d0 */
    public void m104059d0() {
        this.f96971i.clear();
    }

    /* renamed from: e0 */
    public void m104060e0() {
        this.f96970h.clear();
    }

    /* renamed from: f0 */
    public void m104061f0(InterfaceC25444f interfaceC25444f) {
        List<InterfaceC25444f> list = this.f96983u;
        if (list != null) {
            list.remove(interfaceC25444f);
        }
    }

    public List<View> getBottomViews() {
        ArrayList arrayList = new ArrayList();
        for (DragEdge dragEdge : DragEdge.values()) {
            arrayList.add(this.f96967e.get(dragEdge));
        }
        return arrayList;
    }

    public int getDragDistance() {
        return this.f96966d;
    }

    public DragEdge getDragEdge() {
        return this.f96964b;
    }

    public Map<DragEdge, View> getDragEdgeMap() {
        return this.f96967e;
    }

    @Deprecated
    public List<DragEdge> getDragEdges() {
        return new ArrayList(this.f96967e.keySet());
    }

    public ShowMode getShowMode() {
        return this.f96968f;
    }

    public float getWillOpenPercentAfterClose() {
        return this.f96980r;
    }

    public float getWillOpenPercentAfterOpen() {
        return this.f96979q;
    }

    /* renamed from: h0 */
    public void m104063h0(InterfaceC25446h interfaceC25446h) {
        this.f96971i.remove(interfaceC25446h);
    }

    /* renamed from: i0 */
    public void m104064i0(InterfaceC25448j interfaceC25448j) {
        this.f96970h.remove(interfaceC25448j);
    }

    @Deprecated
    /* renamed from: k0 */
    public void m104066k0(int i11, int i12, int i13, int i14) {
        m104069m(DragEdge.Left, findViewById(i11));
        m104069m(DragEdge.Right, findViewById(i12));
        m104069m(DragEdge.Top, findViewById(i13));
        m104069m(DragEdge.Bottom, findViewById(i14));
    }

    /* renamed from: n */
    public void m104071n(DragEdge dragEdge, View view, ViewGroup.LayoutParams layoutParams) {
        int i11;
        if (view == null) {
            return;
        }
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        int i12 = C25442d.f96993a[dragEdge.ordinal()];
        if (i12 == 1) {
            i11 = 48;
        } else if (i12 != 2) {
            i11 = 3;
            if (i12 != 3) {
                i11 = i12 != 4 ? -1 : 5;
            }
        } else {
            i11 = 80;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i11;
        }
        addView(view, 0, layoutParams);
    }

    /* renamed from: o */
    public void m104073o(InterfaceC25444f interfaceC25444f) {
        if (this.f96983u == null) {
            this.f96983u = new ArrayList();
        }
        this.f96983u.add(interfaceC25444f);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        for (Map.Entry entry : new HashMap(this.f96967e).entrySet()) {
            if (entry.getValue() == view) {
                this.f96967e.remove(entry.getKey());
            }
        }
    }

    /* renamed from: r */
    public void m104078r(InterfaceC25446h interfaceC25446h) {
        this.f96971i.add(interfaceC25446h);
    }

    /* renamed from: s */
    public void m104079s(InterfaceC25448j interfaceC25448j) {
        this.f96970h.add(interfaceC25448j);
    }

    public void setBottomSwipeEnabled(boolean z11) {
        this.f96977o[DragEdge.Bottom.ordinal()] = z11;
    }

    public void setClickToClose(boolean z11) {
        this.f96978p = z11;
    }

    public void setDragDistance(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f96966d = m104035F(i11);
        requestLayout();
    }

    public void setLeftSwipeEnabled(boolean z11) {
        this.f96977o[DragEdge.Left.ordinal()] = z11;
    }

    public void setOnDoubleClickListener(InterfaceC25443e interfaceC25443e) {
        this.f96975m = interfaceC25443e;
    }

    public void setRightSwipeEnabled(boolean z11) {
        this.f96977o[DragEdge.Right.ordinal()] = z11;
    }

    public void setShowMode(ShowMode showMode) {
        this.f96968f = showMode;
        requestLayout();
    }

    public void setSwipeEnabled(boolean z11) {
        this.f96976n = z11;
    }

    public void setTopSwipeEnabled(boolean z11) {
        this.f96977o[DragEdge.Top.ordinal()] = z11;
    }

    public void setWillOpenPercentAfterClose(float f11) {
        this.f96980r = f11;
    }

    public void setWillOpenPercentAfterOpen(float f11) {
        this.f96979q = f11;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m104081u(MotionEvent motionEvent) {
        boolean z11;
        DragEdge dragEdge;
        if (this.f96984v) {
            return;
        }
        Status openStatus = getOpenStatus();
        Status status = Status.Middle;
        if (openStatus == status) {
            this.f96984v = true;
            return;
        }
        Status openStatus2 = getOpenStatus();
        float rawX = motionEvent.getRawX() - this.f96985w;
        float rawY = motionEvent.getRawY() - this.f96986x;
        float degrees = (float) Math.toDegrees(Math.atan(Math.abs(rawY / rawX)));
        Status openStatus3 = getOpenStatus();
        Status status2 = Status.Close;
        if (openStatus3 == status2) {
            if (degrees < 45.0f) {
                if (rawX > 0.0f && m104040K()) {
                    dragEdge = DragEdge.Left;
                } else if (rawX >= 0.0f || !m104041L()) {
                    return;
                } else {
                    dragEdge = DragEdge.Right;
                }
            } else if (rawY > 0.0f && m104043N()) {
                dragEdge = DragEdge.Top;
            } else if (rawY >= 0.0f || !m104038I()) {
                return;
            } else {
                dragEdge = DragEdge.Bottom;
            }
            setCurrentDragEdge(dragEdge);
        }
        DragEdge dragEdge2 = this.f96964b;
        if (dragEdge2 != DragEdge.Right) {
            z11 = false;
        } else {
            boolean z12 = (openStatus2 == Status.Open && rawX > ((float) this.f96963a)) || (openStatus2 == status2 && rawX < ((float) (-this.f96963a))) || openStatus2 == status;
            if (degrees > 30.0f || !z12) {
                z11 = true;
            }
        }
        if (dragEdge2 == DragEdge.Left) {
            boolean z13 = (openStatus2 == Status.Open && rawX < ((float) (-this.f96963a))) || (openStatus2 == status2 && rawX > ((float) this.f96963a)) || openStatus2 == status;
            if (degrees > 30.0f || !z13) {
                z11 = true;
            }
        }
        if (dragEdge2 == DragEdge.Top) {
            boolean z14 = (openStatus2 == Status.Open && rawY < ((float) (-this.f96963a))) || (openStatus2 == status2 && rawY > ((float) this.f96963a)) || openStatus2 == status;
            if (degrees < 60.0f || !z14) {
                z11 = true;
            }
        }
        if (dragEdge2 == DragEdge.Bottom) {
            boolean z15 = (openStatus2 == Status.Open && rawY > ((float) this.f96963a)) || (openStatus2 == status2 && rawY < ((float) (-this.f96963a))) || openStatus2 == status;
            if (degrees < 60.0f || !z15) {
                z11 = true;
            }
        }
        this.f96984v = !z11;
    }

    /* renamed from: v */
    public void m104082v() {
        this.f96967e.clear();
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f96964b = f96960H;
        this.f96966d = 0;
        this.f96967e = new LinkedHashMap<>();
        this.f96969g = new float[4];
        this.f96970h = new ArrayList();
        this.f96971i = new ArrayList();
        this.f96972j = new HashMap();
        this.f96973k = new HashMap();
        this.f96974l = new HashMap();
        this.f96976n = true;
        this.f96977o = new boolean[]{true, true, true, true};
        this.f96978p = false;
        this.f96979q = 0.75f;
        this.f96980r = 0.25f;
        this.f96981s = new C25439a();
        this.f96982t = 0;
        this.f96985w = -1.0f;
        this.f96986x = -1.0f;
        this.f96962B = new GestureDetector(getContext(), new C25447i());
        this.f96965c = ViewDragHelper.create(this, this.f96981s);
        this.f96963a = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C25438R.styleable.SwipeLayout);
        int i12 = typedArrayObtainStyledAttributes.getInt(C25438R.styleable.SwipeLayout_drag_edge, 2);
        float[] fArr = this.f96969g;
        DragEdge dragEdge = DragEdge.Left;
        fArr[dragEdge.ordinal()] = typedArrayObtainStyledAttributes.getDimension(C25438R.styleable.SwipeLayout_leftEdgeSwipeOffset, 0.0f);
        float[] fArr2 = this.f96969g;
        DragEdge dragEdge2 = DragEdge.Right;
        fArr2[dragEdge2.ordinal()] = typedArrayObtainStyledAttributes.getDimension(C25438R.styleable.SwipeLayout_rightEdgeSwipeOffset, 0.0f);
        float[] fArr3 = this.f96969g;
        DragEdge dragEdge3 = DragEdge.Top;
        fArr3[dragEdge3.ordinal()] = typedArrayObtainStyledAttributes.getDimension(C25438R.styleable.SwipeLayout_topEdgeSwipeOffset, 0.0f);
        float[] fArr4 = this.f96969g;
        DragEdge dragEdge4 = DragEdge.Bottom;
        fArr4[dragEdge4.ordinal()] = typedArrayObtainStyledAttributes.getDimension(C25438R.styleable.SwipeLayout_bottomEdgeSwipeOffset, 0.0f);
        setClickToClose(typedArrayObtainStyledAttributes.getBoolean(C25438R.styleable.SwipeLayout_clickToClose, this.f96978p));
        if ((i12 & 1) == 1) {
            this.f96967e.put(dragEdge, null);
        }
        if ((i12 & 4) == 4) {
            this.f96967e.put(dragEdge3, null);
        }
        if ((i12 & 2) == 2) {
            this.f96967e.put(dragEdge2, null);
        }
        if ((i12 & 8) == 8) {
            this.f96967e.put(dragEdge4, null);
        }
        this.f96968f = ShowMode.values()[typedArrayObtainStyledAttributes.getInt(C25438R.styleable.SwipeLayout_show_mode, ShowMode.PullOut.ordinal())];
        typedArrayObtainStyledAttributes.recycle();
    }

    private AdapterView getAdapterView() {
        ViewParent parent = getParent();
        if (parent instanceof AdapterView) {
            return (AdapterView) parent;
        }
        return null;
    }

    /* renamed from: A */
    public final Rect m104030A(ShowMode showMode, Rect rect) {
        View currentBottomView = getCurrentBottomView();
        int i11 = rect.left;
        int i12 = rect.top;
        int i13 = rect.right;
        int i14 = rect.bottom;
        if (showMode == ShowMode.PullOut) {
            DragEdge dragEdge = this.f96964b;
            DragEdge dragEdge2 = DragEdge.Left;
            if (dragEdge == dragEdge2) {
                i11 -= this.f96966d;
            } else if (dragEdge == DragEdge.Right) {
                i11 = i13;
            } else {
                i12 = dragEdge == DragEdge.Top ? i12 - this.f96966d : i14;
            }
            int measuredWidth = 0;
            if (dragEdge != dragEdge2 && dragEdge != DragEdge.Right) {
                if (currentBottomView != null) {
                    measuredWidth = currentBottomView.getMeasuredHeight();
                }
                i14 = i12 + measuredWidth;
                i13 = rect.right;
            } else {
                if (currentBottomView != null) {
                    measuredWidth = currentBottomView.getMeasuredWidth();
                }
                i13 = measuredWidth + i11;
            }
        } else if (showMode == ShowMode.LayDown) {
            DragEdge dragEdge3 = this.f96964b;
            if (dragEdge3 == DragEdge.Left) {
                i13 = i11 + this.f96966d;
            } else if (dragEdge3 == DragEdge.Right) {
                i11 = i13 - this.f96966d;
            } else if (dragEdge3 == DragEdge.Top) {
                i14 = i12 + this.f96966d;
            } else {
                i12 = i14 - this.f96966d;
            }
        }
        return new Rect(i11, i12, i13, i14);
    }

    /* renamed from: B */
    public final Rect m104031B(boolean z11) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (z11) {
            DragEdge dragEdge = this.f96964b;
            if (dragEdge == DragEdge.Left) {
                paddingLeft = this.f96966d + getPaddingLeft();
            } else if (dragEdge == DragEdge.Right) {
                paddingLeft = getPaddingLeft() - this.f96966d;
            } else if (dragEdge == DragEdge.Top) {
                paddingTop = this.f96966d + getPaddingTop();
            } else {
                paddingTop = getPaddingTop() - this.f96966d;
            }
        }
        return new Rect(paddingLeft, paddingTop, getMeasuredWidth() + paddingLeft, getMeasuredHeight() + paddingTop);
    }

    /* renamed from: D */
    public void m104033D(int i11, int i12, int i13, int i14) {
        DragEdge dragEdge = getDragEdge();
        boolean z11 = false;
        if (dragEdge != DragEdge.Left ? dragEdge != DragEdge.Right ? dragEdge != DragEdge.Top ? dragEdge != DragEdge.Bottom || i14 <= 0 : i14 >= 0 : i13 <= 0 : i13 >= 0) {
            z11 = true;
        }
        m104034E(i11, i12, z11);
    }

    /* renamed from: E */
    public void m104034E(int i11, int i12, boolean z11) {
        m104065j0();
        Status openStatus = getOpenStatus();
        if (!this.f96970h.isEmpty()) {
            this.f96982t++;
            for (InterfaceC25448j interfaceC25448j : this.f96970h) {
                if (this.f96982t == 1) {
                    if (z11) {
                        interfaceC25448j.mo104096f(this);
                    } else {
                        interfaceC25448j.mo104093c(this);
                    }
                }
                interfaceC25448j.mo104092b(this, i11 - getPaddingLeft(), i12 - getPaddingTop());
            }
            if (openStatus == Status.Close) {
                Iterator<InterfaceC25448j> it = this.f96970h.iterator();
                while (it.hasNext()) {
                    it.next().mo104095e(this);
                }
                this.f96982t = 0;
            }
            if (openStatus == Status.Open) {
                View currentBottomView = getCurrentBottomView();
                if (currentBottomView != null) {
                    currentBottomView.setEnabled(true);
                }
                Iterator<InterfaceC25448j> it2 = this.f96970h.iterator();
                while (it2.hasNext()) {
                    it2.next().mo104091a(this);
                }
                this.f96982t = 0;
            }
        }
    }

    /* renamed from: F */
    public final int m104035F(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: H */
    public final boolean m104037H() {
        if (getAdapterView() != null) {
            return true;
        }
        return false;
    }

    /* renamed from: O */
    public final boolean m104044O(MotionEvent motionEvent) {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return false;
        }
        if (this.f96961A == null) {
            this.f96961A = new Rect();
        }
        surfaceView.getHitRect(this.f96961A);
        return this.f96961A.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    /* renamed from: R */
    public void m104047R() {
        View surfaceView = getSurfaceView();
        Rect rectM104031B = this.f96974l.get(surfaceView);
        if (rectM104031B == null) {
            rectM104031B = m104031B(false);
        }
        if (surfaceView != null) {
            surfaceView.layout(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
            bringChildToFront(surfaceView);
        }
        View currentBottomView = getCurrentBottomView();
        Rect rectM104030A = this.f96974l.get(currentBottomView);
        if (rectM104030A == null) {
            rectM104030A = m104030A(ShowMode.LayDown, rectM104031B);
        }
        if (currentBottomView != null) {
            currentBottomView.layout(rectM104030A.left, rectM104030A.top, rectM104030A.right, rectM104030A.bottom);
        }
    }

    /* renamed from: S */
    public void m104048S() {
        View surfaceView = getSurfaceView();
        Rect rectM104031B = this.f96974l.get(surfaceView);
        if (rectM104031B == null) {
            rectM104031B = m104031B(false);
        }
        if (surfaceView != null) {
            surfaceView.layout(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
            bringChildToFront(surfaceView);
        }
        View currentBottomView = getCurrentBottomView();
        Rect rectM104030A = this.f96974l.get(currentBottomView);
        if (rectM104030A == null) {
            rectM104030A = m104030A(ShowMode.PullOut, rectM104031B);
        }
        if (currentBottomView != null) {
            currentBottomView.layout(rectM104030A.left, rectM104030A.top, rectM104030A.right, rectM104030A.bottom);
        }
    }

    /* renamed from: U */
    public void m104050U(DragEdge dragEdge) {
        setCurrentDragEdge(dragEdge);
        m104053X(true, true);
    }

    /* renamed from: W */
    public void m104052W(boolean z11, DragEdge dragEdge) {
        setCurrentDragEdge(dragEdge);
        m104053X(z11, true);
    }

    /* renamed from: X */
    public void m104053X(boolean z11, boolean z12) {
        View surfaceView = getSurfaceView();
        View currentBottomView = getCurrentBottomView();
        if (surfaceView == null) {
            return;
        }
        Rect rectM104031B = m104031B(true);
        if (z11) {
            this.f96965c.smoothSlideViewTo(surfaceView, rectM104031B.left, rectM104031B.top);
        } else {
            int left = rectM104031B.left - surfaceView.getLeft();
            int top2 = rectM104031B.top - surfaceView.getTop();
            surfaceView.layout(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
            ShowMode showMode = getShowMode();
            ShowMode showMode2 = ShowMode.PullOut;
            if (showMode == showMode2) {
                Rect rectM104030A = m104030A(showMode2, rectM104031B);
                if (currentBottomView != null) {
                    currentBottomView.layout(rectM104030A.left, rectM104030A.top, rectM104030A.right, rectM104030A.bottom);
                }
            }
            if (z12) {
                m104032C(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
                m104033D(rectM104031B.left, rectM104031B.top, left, top2);
            } else {
                m104065j0();
            }
        }
        invalidate();
    }

    /* renamed from: Y */
    public void m104054Y(boolean z11, boolean z12, DragEdge dragEdge) {
        setCurrentDragEdge(dragEdge);
        m104053X(z11, z12);
    }

    /* renamed from: Z */
    public final void m104055Z() {
        AdapterView adapterView;
        int positionForView;
        if (getOpenStatus() == Status.Close) {
            ViewParent parent = getParent();
            if ((parent instanceof AdapterView) && (positionForView = (adapterView = (AdapterView) parent).getPositionForView(this)) != -1) {
                adapterView.performItemClick(adapterView.getChildAt(positionForView - adapterView.getFirstVisiblePosition()), positionForView, adapterView.getAdapter().getItemId(positionForView));
            }
        }
    }

    /* renamed from: a0 */
    public final boolean m104056a0() throws NoSuchMethodException, SecurityException {
        AdapterView<?> adapterView;
        int positionForView;
        boolean zOnItemLongClick;
        if (getOpenStatus() != Status.Close) {
            return false;
        }
        ViewParent parent = getParent();
        if (!(parent instanceof AdapterView) || (positionForView = (adapterView = (AdapterView) parent).getPositionForView(this)) == -1) {
            return false;
        }
        long itemIdAtPosition = adapterView.getItemIdAtPosition(positionForView);
        try {
            Method declaredMethod = AbsListView.class.getDeclaredMethod("performLongPress", View.class, Integer.TYPE, Long.TYPE);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(adapterView, this, Integer.valueOf(positionForView), Long.valueOf(itemIdAtPosition))).booleanValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            if (adapterView.getOnItemLongClickListener() != null) {
                zOnItemLongClick = adapterView.getOnItemLongClickListener().onItemLongClick(adapterView, this, positionForView, itemIdAtPosition);
            } else {
                zOnItemLongClick = false;
            }
            if (zOnItemLongClick) {
                adapterView.performHapticFeedback(0);
            }
            return zOnItemLongClick;
        }
    }

    /* renamed from: c0 */
    public void m104058c0(int i11) {
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById != null) {
            this.f96972j.remove(viewFindViewById);
            this.f96973k.remove(viewFindViewById);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f96965c.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: g0 */
    public void m104062g0(int i11, InterfaceC25445g interfaceC25445g) {
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById != null) {
            this.f96973k.remove(viewFindViewById);
            if (this.f96972j.containsKey(viewFindViewById)) {
                this.f96972j.get(viewFindViewById).remove(interfaceC25445g);
            }
        }
    }

    public View getCurrentBottomView() {
        List<View> bottomViews = getBottomViews();
        if (this.f96964b.ordinal() < bottomViews.size()) {
            return bottomViews.get(this.f96964b.ordinal());
        }
        return null;
    }

    public Status getOpenStatus() {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return Status.Close;
        }
        int left = surfaceView.getLeft();
        int top2 = surfaceView.getTop();
        if (left == getPaddingLeft() && top2 == getPaddingTop()) {
            return Status.Close;
        }
        if (left != getPaddingLeft() - this.f96966d && left != getPaddingLeft() + this.f96966d && top2 != getPaddingTop() - this.f96966d && top2 != getPaddingTop() + this.f96966d) {
            return Status.Middle;
        }
        return Status.Open;
    }

    public View getSurfaceView() {
        if (getChildCount() == 0) {
            return null;
        }
        return getChildAt(getChildCount() - 1);
    }

    /* renamed from: j0 */
    public final void m104065j0() {
        Status openStatus = getOpenStatus();
        List<View> bottomViews = getBottomViews();
        if (openStatus == Status.Close) {
            for (View view : bottomViews) {
                if (view != null && view.getVisibility() != 4) {
                    view.setVisibility(4);
                }
            }
            return;
        }
        View currentBottomView = getCurrentBottomView();
        if (currentBottomView != null && currentBottomView.getVisibility() != 0) {
            currentBottomView.setVisibility(0);
        }
    }

    /* renamed from: l */
    public void m104067l(DragEdge dragEdge, int i11) {
        m104071n(dragEdge, findViewById(i11), null);
    }

    /* renamed from: l0 */
    public void m104068l0(DragEdge dragEdge, int i11) {
        m104082v();
        m104067l(dragEdge, i11);
    }

    /* renamed from: m0 */
    public void m104070m0(DragEdge dragEdge, View view) {
        m104082v();
        m104069m(dragEdge, view);
    }

    /* renamed from: o0 */
    public void m104074o0(boolean z11) {
        if (getOpenStatus() == Status.Open) {
            m104084x(z11);
        } else if (getOpenStatus() == Status.Close) {
            m104051V(z11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m104037H()) {
            if (this.f96987y == null) {
                setOnClickListener(new ViewOnClickListenerC25440b());
            }
            if (this.f96988z == null) {
                setOnLongClickListener(new ViewOnLongClickListenerC25441c());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (!m104042M()) {
            return false;
        }
        if (this.f96978p && getOpenStatus() == Status.Open && m104044O(motionEvent)) {
            return true;
        }
        for (InterfaceC25446h interfaceC25446h : this.f96971i) {
            if (interfaceC25446h != null && interfaceC25446h.m104090a(motionEvent)) {
                return false;
            }
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        this.f96965c.processTouchEvent(motionEvent);
                    }
                } else {
                    boolean z11 = this.f96984v;
                    m104081u(motionEvent);
                    if (this.f96984v && (parent = getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    if (!z11 && this.f96984v) {
                        return false;
                    }
                }
            } else {
                this.f96984v = false;
                this.f96965c.processTouchEvent(motionEvent);
            }
        } else {
            this.f96965c.processTouchEvent(motionEvent);
            this.f96984v = false;
            this.f96985w = motionEvent.getRawX();
            this.f96986x = motionEvent.getRawY();
            if (getOpenStatus() == Status.Middle) {
                this.f96984v = true;
            }
        }
        return this.f96984v;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        m104076p0();
        if (this.f96983u != null) {
            for (int i15 = 0; i15 < this.f96983u.size(); i15++) {
                this.f96983u.get(i15).mo104088a(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m104042M()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        this.f96962B.onTouchEvent(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        this.f96965c.processTouchEvent(motionEvent);
                    }
                }
            } else {
                this.f96984v = false;
                this.f96965c.processTouchEvent(motionEvent);
            }
            if (super.onTouchEvent(motionEvent) && !this.f96984v && actionMasked != 0) {
                return false;
            }
            return true;
        }
        this.f96965c.processTouchEvent(motionEvent);
        this.f96985w = motionEvent.getRawX();
        this.f96986x = motionEvent.getRawY();
        m104081u(motionEvent);
        if (this.f96984v) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f96965c.processTouchEvent(motionEvent);
        }
        if (super.onTouchEvent(motionEvent)) {
        }
        return true;
    }

    /* renamed from: p */
    public void m104075p(int i11, InterfaceC25445g interfaceC25445g) {
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById != null) {
            if (!this.f96973k.containsKey(viewFindViewById)) {
                this.f96973k.put(viewFindViewById, Boolean.FALSE);
            }
            if (this.f96972j.get(viewFindViewById) == null) {
                this.f96972j.put(viewFindViewById, new ArrayList<>());
            }
            this.f96972j.get(viewFindViewById).add(interfaceC25445g);
            return;
        }
        throw new IllegalArgumentException("Child does not belong to SwipeListener.");
    }

    /* renamed from: p0 */
    public final void m104076p0() {
        View currentBottomView = getCurrentBottomView();
        if (currentBottomView != null) {
            DragEdge dragEdge = this.f96964b;
            if (dragEdge != DragEdge.Left && dragEdge != DragEdge.Right) {
                this.f96966d = currentBottomView.getMeasuredHeight() - m104035F(getCurrentOffset());
            } else {
                this.f96966d = currentBottomView.getMeasuredWidth() - m104035F(getCurrentOffset());
            }
        }
        ShowMode showMode = this.f96968f;
        if (showMode == ShowMode.PullOut) {
            m104048S();
        } else if (showMode == ShowMode.LayDown) {
            m104047R();
        }
        m104065j0();
    }

    @Deprecated
    public void setDragEdge(DragEdge dragEdge) {
        m104082v();
        if (getChildCount() >= 2) {
            this.f96967e.put(dragEdge, getChildAt(getChildCount() - 2));
        }
        setCurrentDragEdge(dragEdge);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f96987y = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.f96988z = onLongClickListener;
    }

    /* renamed from: t */
    public final void m104080t() {
        View currentBottomView = getCurrentBottomView();
        if (getOpenStatus() == Status.Close) {
            this.f96974l.remove(currentBottomView);
            return;
        }
        View[] viewArr = {getSurfaceView(), currentBottomView};
        for (int i11 = 0; i11 < 2; i11++) {
            View view = viewArr[i11];
            Rect rect = this.f96974l.get(view);
            if (rect == null) {
                rect = new Rect();
                this.f96974l.put(view, rect);
            }
            rect.left = view.getLeft();
            rect.top = view.getTop();
            rect.right = view.getRight();
            rect.bottom = view.getBottom();
        }
    }

    /* renamed from: y */
    public void m104085y(boolean z11, boolean z12) {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return;
        }
        if (z11) {
            this.f96965c.smoothSlideViewTo(getSurfaceView(), getPaddingLeft(), getPaddingTop());
        } else {
            Rect rectM104031B = m104031B(false);
            int left = rectM104031B.left - surfaceView.getLeft();
            int top2 = rectM104031B.top - surfaceView.getTop();
            surfaceView.layout(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
            if (z12) {
                m104032C(rectM104031B.left, rectM104031B.top, rectM104031B.right, rectM104031B.bottom);
                m104033D(rectM104031B.left, rectM104031B.top, left, top2);
            } else {
                m104065j0();
            }
        }
        invalidate();
    }

    /* renamed from: z */
    public final Rect m104086z(DragEdge dragEdge) {
        int measuredWidth;
        int measuredHeight;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        DragEdge dragEdge2 = DragEdge.Right;
        if (dragEdge == dragEdge2) {
            paddingLeft = getMeasuredWidth() - this.f96966d;
        } else if (dragEdge == DragEdge.Bottom) {
            paddingTop = getMeasuredHeight() - this.f96966d;
        }
        if (dragEdge != DragEdge.Left && dragEdge != dragEdge2) {
            measuredWidth = getMeasuredWidth() + paddingLeft;
            measuredHeight = this.f96966d;
        } else {
            measuredWidth = this.f96966d + paddingLeft;
            measuredHeight = getMeasuredHeight();
        }
        return new Rect(paddingLeft, paddingTop, measuredWidth, measuredHeight + paddingTop);
    }

    @Deprecated
    public void setDragEdges(DragEdge... dragEdgeArr) {
        m104082v();
        setDragEdges(Arrays.asList(dragEdgeArr));
    }
}
