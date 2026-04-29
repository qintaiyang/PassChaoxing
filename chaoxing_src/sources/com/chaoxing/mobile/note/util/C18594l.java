package com.chaoxing.mobile.note.util;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chaoxing.mobile.note.widget.NoteDetailStickyNavLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18594l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.l$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ScrollView val$scrollView;

        public a(final ScrollView val$scrollView) {
            this.val$scrollView = val$scrollView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$scrollView.fullScroll(130);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.l$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ AbsListView val$absListView;

        public b(final AbsListView val$absListView) {
            this.val$absListView = val$absListView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$absListView.setSelection(((ListAdapter) r0.getAdapter()).getCount() - 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.l$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RecyclerView val$recyclerView;

        public c(final RecyclerView val$recyclerView) {
            this.val$recyclerView = val$recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$recyclerView.smoothScrollToPosition(r0.getAdapter().getItemCount() - 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static boolean m73156d(AbsListView absListView) {
        if (absListView != null && absListView.getAdapter() != null && absListView.getChildCount() > 0 && absListView.getLastVisiblePosition() == ((ListAdapter) absListView.getAdapter()).getCount() - 1) {
            View childAt = absListView.getChildAt(absListView.getChildCount() - 1);
            NoteDetailStickyNavLayout noteDetailStickyNavLayoutM73155c = m73155c(absListView);
            if (noteDetailStickyNavLayoutM73155c != null) {
                int[] iArr = new int[2];
                childAt.getLocationOnScreen(iArr);
                int measuredHeight = iArr[1] + childAt.getMeasuredHeight();
                noteDetailStickyNavLayoutM73155c.getLocationOnScreen(iArr);
                return measuredHeight + absListView.getPaddingBottom() <= iArr[1] + noteDetailStickyNavLayoutM73155c.getMeasuredHeight();
            }
            if (childAt.getBottom() <= absListView.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m73157e(AbsListView absListView) {
        if (absListView != null) {
            int top2 = absListView.getChildCount() > 0 ? absListView.getChildAt(0).getTop() - absListView.getPaddingTop() : 0;
            if (absListView.getFirstVisiblePosition() == 0 && top2 == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m73158f(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && layoutManager.getItemCount() != 0) {
            if (layoutManager instanceof LinearLayoutManager) {
                View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                if (childAt2 != null && childAt2.getMeasuredHeight() >= recyclerView.getMeasuredHeight()) {
                    return !ViewCompat.canScrollVertically(recyclerView, 1);
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
                    NoteDetailStickyNavLayout noteDetailStickyNavLayoutM73155c = m73155c(recyclerView);
                    if (noteDetailStickyNavLayoutM73155c == null || (childAt = linearLayoutManager.getChildAt(linearLayoutManager.findLastCompletelyVisibleItemPosition())) == null) {
                        return true;
                    }
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    int measuredHeight = iArr[1] + childAt.getMeasuredHeight();
                    noteDetailStickyNavLayoutM73155c.getLocationOnScreen(iArr);
                    return measuredHeight <= iArr[1] + noteDetailStickyNavLayoutM73155c.getMeasuredHeight();
                }
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
                int itemCount = staggeredGridLayoutManager.getItemCount() - 1;
                for (int i11 : iArrFindLastCompletelyVisibleItemPositions) {
                    if (i11 == itemCount) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m73159g(RecyclerView recyclerView) {
        int top2;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null || layoutManager.getItemCount() == 0) {
                return true;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (recyclerView.getChildCount() > 0) {
                    View childAt = recyclerView.getChildAt(0);
                    if (childAt != null && childAt.getMeasuredHeight() >= recyclerView.getMeasuredHeight()) {
                        return !ViewCompat.canScrollVertically(recyclerView, -1);
                    }
                    View childAt2 = recyclerView.getChildAt(0);
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt2.getLayoutParams();
                    top2 = ((childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - m73153a(layoutParams)) - recyclerView.getPaddingTop();
                } else {
                    top2 = 0;
                }
                if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() < 1 && top2 == 0) {
                    return true;
                }
            } else if ((layoutManager instanceof StaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) layoutManager).findFirstCompletelyVisibleItemPositions(null)[0] < 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m73161i(ScrollView scrollView) {
        return scrollView != null && ((scrollView.getScrollY() + scrollView.getMeasuredHeight()) - scrollView.getPaddingTop()) - scrollView.getPaddingBottom() == scrollView.getChildAt(0).getMeasuredHeight();
    }

    /* renamed from: a */
    public static int m73153a(RecyclerView.LayoutParams layoutParams) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("mDecorInsets");
            declaredField.setAccessible(true);
            return ((Rect) declaredField.get(layoutParams)).top;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: b */
    public static int m73154b(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: h */
    public static boolean m73160h(View view) {
        return view != null && view.getScrollY() == 0;
    }

    /* renamed from: k */
    public static boolean m73163k(WebView webView) {
        return webView != null && ((float) webView.getContentHeight()) * webView.getScale() == ((float) (webView.getScrollY() + webView.getMeasuredHeight()));
    }

    /* renamed from: l */
    public static void m73164l(final AbsListView absListView) {
        if (absListView == null || absListView.getAdapter() == null || ((ListAdapter) absListView.getAdapter()).getCount() <= 0) {
            return;
        }
        absListView.post(new b(absListView));
    }

    /* renamed from: m */
    public static void m73165m(final ScrollView scrollView) {
        if (scrollView != null) {
            scrollView.post(new a(scrollView));
        }
    }

    /* renamed from: n */
    public static void m73166n(final RecyclerView recyclerView) {
        if (recyclerView == null || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() <= 0) {
            return;
        }
        recyclerView.post(new c(recyclerView));
    }

    /* renamed from: c */
    public static NoteDetailStickyNavLayout m73155c(View view) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof NoteDetailStickyNavLayout) {
                return (NoteDetailStickyNavLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m73162j(NoteDetailStickyNavLayout stickyNavLayout) {
        if (m73160h(stickyNavLayout) && stickyNavLayout.m74376e()) {
            return true;
        }
        return false;
    }
}
