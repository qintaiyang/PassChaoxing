package com.chaoxing.aicommon.utils;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5141l {

    /* renamed from: a */
    public static final int f15119a = 100;

    /* renamed from: b */
    public static final int f15120b = 200;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.l$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final int f15121a;

        /* renamed from: b */
        public boolean f15122b;

        /* renamed from: c */
        public Rect f15123c = new Rect();

        /* renamed from: d */
        public final /* synthetic */ Activity f15124d;

        /* renamed from: e */
        public final /* synthetic */ View f15125e;

        /* renamed from: f */
        public final /* synthetic */ d f15126f;

        public a(final Activity val$activity, final View val$activityRoot, final d val$listener) {
            this.f15124d = val$activity;
            this.f15125e = val$activityRoot;
            this.f15126f = val$listener;
            this.f15121a = (int) C5133d.m15540a(val$activity, 100.0f);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f15125e.getWindowVisibleDisplayFrame(this.f15123c);
            int height = this.f15125e.getRootView().getHeight() - this.f15123c.height();
            boolean z9 = height > this.f15121a;
            if (z9 == this.f15122b) {
                return;
            }
            this.f15122b = z9;
            if (this.f15126f.m15641Y0(this.f15124d, z9, height)) {
                this.f15125e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.l$b */
    public class b extends C5143n {

        /* renamed from: b */
        public final /* synthetic */ View f15127b;

        /* renamed from: c */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f15128c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity targetActivity, final View val$activityRoot, final ViewTreeObserver.OnGlobalLayoutListener val$layoutListener) {
            super(targetActivity);
            this.f15127b = val$activityRoot;
            this.f15128c = val$layoutListener;
        }

        @Override // com.chaoxing.aicommon.utils.C5143n
        /* renamed from: b */
        public void mo15640b(Activity targetActivity) {
            this.f15127b.getViewTreeObserver().removeOnGlobalLayoutListener(this.f15128c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicommon.utils.l$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$view;

        public c(final View val$view) {
            this.val$view = val$view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ((InputMethodManager) this.val$view.getContext().getApplicationContext().getSystemService("input_method")).showSoftInput(this.val$view, 1);
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.l$d */
    public interface d {
        /* renamed from: Y0 */
        boolean m15641Y0(Activity activity, boolean isVisible, int heightDiff);
    }

    /* renamed from: a */
    public static boolean m15633a(View view) {
        if (view == null) {
            return false;
        }
        return ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: b */
    public static boolean m15634b(Activity activity) {
        if (activity == null) {
            return false;
        }
        int iM15540a = (int) C5133d.m15540a(activity, 100.0f);
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height() > iM15540a;
    }

    /* renamed from: c */
    public static int m15635c(Activity activity) {
        if (activity == null || !m15634b(activity)) {
            return 0;
        }
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height();
    }

    /* renamed from: e */
    public static void m15637e(View view) {
        m15638f(view, 0);
    }

    /* renamed from: d */
    public static void m15636d(final Activity activity, final d listener) {
        View childAt;
        if (activity == null || listener == null || (childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0)) == null) {
            return;
        }
        a aVar = new a(activity, childAt, listener);
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        activity.getApplication().registerActivityLifecycleCallbacks(new b(activity, childAt, aVar));
    }

    /* renamed from: f */
    public static void m15638f(final View view, final int delayMillis) {
        if (view != null && view.requestFocus()) {
            if (delayMillis > 0) {
                view.postDelayed(new c(view), delayMillis);
            } else {
                ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).showSoftInput(view, 1);
            }
        }
    }

    /* renamed from: g */
    public static void m15639g(View view, boolean delay) {
        m15638f(view, delay ? 200 : 0);
    }
}
