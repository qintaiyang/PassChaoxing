package com.chad.library.adapter.base.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class SimpleClickListener implements RecyclerView.OnItemTouchListener {

    /* renamed from: g */
    public static String f16775g = "SimpleClickListener";

    /* renamed from: a */
    public GestureDetectorCompat f16776a;

    /* renamed from: b */
    public RecyclerView f16777b;

    /* renamed from: c */
    public BaseQuickAdapter f16778c;

    /* renamed from: d */
    public boolean f16779d = false;

    /* renamed from: e */
    public boolean f16780e = false;

    /* renamed from: f */
    public View f16781f = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.listener.SimpleClickListener$a */
    public class GestureDetectorOnGestureListenerC5642a implements GestureDetector.OnGestureListener {

        /* renamed from: a */
        public RecyclerView f16782a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chad.library.adapter.base.listener.SimpleClickListener$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ View val$pressedView;

            public a(View view) {
                this.val$pressedView = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                View view = this.val$pressedView;
                if (view != null) {
                    view.setPressed(false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return false;
        }

        public GestureDetectorOnGestureListenerC5642a(RecyclerView recyclerView) {
            this.f16782a = recyclerView;
        }

        /* renamed from: a */
        public final void m18719a(View view) {
            if (view != null) {
                view.postDelayed(new a(view), 50L);
            }
            SimpleClickListener.this.f16779d = false;
            SimpleClickListener.this.f16781f = null;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            SimpleClickListener.this.f16779d = true;
            SimpleClickListener.this.f16781f = this.f16782a.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (this.f16782a.getScrollState() == 0 && SimpleClickListener.this.f16779d && SimpleClickListener.this.f16781f != null) {
                SimpleClickListener.this.f16781f.performHapticFeedback(0);
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.f16782a.getChildViewHolder(SimpleClickListener.this.f16781f);
                if (SimpleClickListener.this.m18716i(baseViewHolder.getLayoutPosition())) {
                    return;
                }
                HashSet<Integer> hashSetM18686r = baseViewHolder.m18686r();
                Set<Integer> setM18687s = baseViewHolder.m18687s();
                if (hashSetM18686r != null && hashSetM18686r.size() > 0) {
                    for (Integer num : hashSetM18686r) {
                        View viewFindViewById = SimpleClickListener.this.f16781f.findViewById(num.intValue());
                        if (SimpleClickListener.this.m18715h(viewFindViewById, motionEvent) && viewFindViewById.isEnabled()) {
                            if (setM18687s == null || !setM18687s.contains(num)) {
                                SimpleClickListener.this.m18718o(motionEvent, viewFindViewById);
                                SimpleClickListener simpleClickListener = SimpleClickListener.this;
                                simpleClickListener.mo18701l(simpleClickListener.f16778c, viewFindViewById, baseViewHolder.getLayoutPosition() - SimpleClickListener.this.f16778c.m18604k0());
                                viewFindViewById.setPressed(true);
                                SimpleClickListener.this.f16780e = true;
                                return;
                            }
                            return;
                        }
                    }
                }
                SimpleClickListener simpleClickListener2 = SimpleClickListener.this;
                simpleClickListener2.mo18703n(simpleClickListener2.f16778c, simpleClickListener2.f16781f, baseViewHolder.getLayoutPosition() - SimpleClickListener.this.f16778c.m18604k0());
                SimpleClickListener simpleClickListener3 = SimpleClickListener.this;
                simpleClickListener3.m18718o(motionEvent, simpleClickListener3.f16781f);
                SimpleClickListener.this.f16781f.setPressed(true);
                if (hashSetM18686r != null) {
                    Iterator<Integer> it = hashSetM18686r.iterator();
                    while (it.hasNext()) {
                        View viewFindViewById2 = SimpleClickListener.this.f16781f.findViewById(it.next().intValue());
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setPressed(false);
                        }
                    }
                }
                SimpleClickListener.this.f16780e = true;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            if (!SimpleClickListener.this.f16779d || SimpleClickListener.this.f16781f == null) {
                return;
            }
            SimpleClickListener.this.f16780e = true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SimpleClickListener.this.f16779d && SimpleClickListener.this.f16781f != null) {
                if (this.f16782a.getScrollState() != 0) {
                    return false;
                }
                View view = SimpleClickListener.this.f16781f;
                BaseViewHolder baseViewHolder = (BaseViewHolder) this.f16782a.getChildViewHolder(view);
                if (SimpleClickListener.this.m18716i(baseViewHolder.getLayoutPosition())) {
                    return false;
                }
                HashSet<Integer> hashSetM18683o = baseViewHolder.m18683o();
                Set<Integer> setM18687s = baseViewHolder.m18687s();
                if (hashSetM18683o == null || hashSetM18683o.size() <= 0) {
                    SimpleClickListener.this.m18718o(motionEvent, view);
                    SimpleClickListener.this.f16781f.setPressed(true);
                    if (hashSetM18683o != null && hashSetM18683o.size() > 0) {
                        Iterator<Integer> it = hashSetM18683o.iterator();
                        while (it.hasNext()) {
                            View viewFindViewById = view.findViewById(it.next().intValue());
                            if (viewFindViewById != null) {
                                viewFindViewById.setPressed(false);
                            }
                        }
                    }
                    SimpleClickListener simpleClickListener = SimpleClickListener.this;
                    simpleClickListener.mo18702m(simpleClickListener.f16778c, view, baseViewHolder.getLayoutPosition() - SimpleClickListener.this.f16778c.m18604k0());
                } else {
                    for (Integer num : hashSetM18683o) {
                        View viewFindViewById2 = view.findViewById(num.intValue());
                        if (viewFindViewById2 != null) {
                            if (SimpleClickListener.this.m18715h(viewFindViewById2, motionEvent) && viewFindViewById2.isEnabled()) {
                                if (setM18687s != null && setM18687s.contains(num)) {
                                    return false;
                                }
                                SimpleClickListener.this.m18718o(motionEvent, viewFindViewById2);
                                viewFindViewById2.setPressed(true);
                                SimpleClickListener simpleClickListener2 = SimpleClickListener.this;
                                simpleClickListener2.mo18700k(simpleClickListener2.f16778c, viewFindViewById2, baseViewHolder.getLayoutPosition() - SimpleClickListener.this.f16778c.m18604k0());
                                m18719a(viewFindViewById2);
                                return true;
                            }
                            viewFindViewById2.setPressed(false);
                        }
                    }
                    SimpleClickListener.this.m18718o(motionEvent, view);
                    SimpleClickListener.this.f16781f.setPressed(true);
                    Iterator<Integer> it2 = hashSetM18683o.iterator();
                    while (it2.hasNext()) {
                        View viewFindViewById3 = view.findViewById(it2.next().intValue());
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setPressed(false);
                        }
                    }
                    SimpleClickListener simpleClickListener3 = SimpleClickListener.this;
                    simpleClickListener3.mo18702m(simpleClickListener3.f16778c, view, baseViewHolder.getLayoutPosition() - SimpleClickListener.this.f16778c.m18604k0());
                }
                m18719a(view);
            }
            return true;
        }
    }

    /* renamed from: h */
    public boolean m18715h(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null && view.isShown()) {
            view.getLocationOnScreen(iArr);
            int i11 = iArr[0];
            int i12 = iArr[1];
            if (motionEvent.getRawX() >= i11 && motionEvent.getRawX() <= i11 + view.getWidth() && motionEvent.getRawY() >= i12 && motionEvent.getRawY() <= i12 + view.getHeight()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public abstract void mo18700k(BaseQuickAdapter baseQuickAdapter, View view, int i11);

    /* renamed from: l */
    public abstract void mo18701l(BaseQuickAdapter baseQuickAdapter, View view, int i11);

    /* renamed from: m */
    public abstract void mo18702m(BaseQuickAdapter baseQuickAdapter, View view, int i11);

    /* renamed from: n */
    public abstract void mo18703n(BaseQuickAdapter baseQuickAdapter, View view, int i11);

    /* renamed from: i */
    public final boolean m18716i(int i11) {
        if (this.f16778c == null) {
            RecyclerView recyclerView = this.f16777b;
            if (recyclerView == null) {
                return false;
            }
            this.f16778c = (BaseQuickAdapter) recyclerView.getAdapter();
        }
        int itemViewType = this.f16778c.getItemViewType(i11);
        return itemViewType == 1365 || itemViewType == 273 || itemViewType == 819 || itemViewType == 546;
    }

    /* renamed from: j */
    public final boolean m18717j(int i11) {
        return i11 == 1365 || i11 == 273 || i11 == 819 || i11 == 546;
    }

    /* renamed from: o */
    public final void m18718o(MotionEvent motionEvent, View view) {
        if (view == null || view.getBackground() == null) {
            return;
        }
        view.getBackground().setHotspot(motionEvent.getRawX(), motionEvent.getY() - view.getY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView2 = this.f16777b;
        if (recyclerView2 == null || recyclerView2 != recyclerView) {
            this.f16777b = recyclerView;
            this.f16778c = (BaseQuickAdapter) recyclerView.getAdapter();
            this.f16776a = new GestureDetectorCompat(this.f16777b.getContext(), new GestureDetectorOnGestureListenerC5642a(this.f16777b));
        }
        if (!this.f16776a.onTouchEvent(motionEvent) && motionEvent.getActionMasked() == 1 && this.f16780e) {
            View view = this.f16781f;
            if (view != null && ((baseViewHolder = (BaseViewHolder) this.f16777b.getChildViewHolder(view)) == null || !m18717j(baseViewHolder.getItemViewType()))) {
                this.f16781f.setPressed(false);
            }
            this.f16780e = false;
            this.f16779d = false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f16776a.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z11) {
    }
}
