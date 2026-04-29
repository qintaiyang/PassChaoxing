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
public class C5667l {

    /* renamed from: a */
    public static final int f16846a = 100;

    /* renamed from: b */
    public static final int f16847b = 200;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.l$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final int f16848a;

        /* renamed from: b */
        public boolean f16849b;

        /* renamed from: c */
        public Rect f16850c = new Rect();

        /* renamed from: d */
        public final /* synthetic */ Activity f16851d;

        /* renamed from: e */
        public final /* synthetic */ View f16852e;

        /* renamed from: f */
        public final /* synthetic */ d f16853f;

        public a(final Activity val$activity, final View val$activityRoot, final d val$listener) {
            this.f16851d = val$activity;
            this.f16852e = val$activityRoot;
            this.f16853f = val$listener;
            this.f16848a = (int) C5659d.m18810a(val$activity, 100.0f);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f16852e.getWindowVisibleDisplayFrame(this.f16850c);
            int height = this.f16852e.getRootView().getHeight() - this.f16850c.height();
            boolean z11 = height > this.f16848a;
            if (z11 == this.f16849b) {
                return;
            }
            this.f16849b = z11;
            if (this.f16853f.m18901Y0(this.f16851d, z11, height)) {
                this.f16852e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.l$b */
    public class b extends C5669n {

        /* renamed from: b */
        public final /* synthetic */ View f16854b;

        /* renamed from: c */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f16855c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity targetActivity, final View val$activityRoot, final ViewTreeObserver.OnGlobalLayoutListener val$layoutListener) {
            super(targetActivity);
            this.f16854b = val$activityRoot;
            this.f16855c = val$layoutListener;
        }

        @Override // com.chaoxing.aicommon.utils.C5669n
        /* renamed from: b */
        public void mo18900b(Activity targetActivity) {
            this.f16854b.getViewTreeObserver().removeOnGlobalLayoutListener(this.f16855c);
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
        boolean m18901Y0(Activity activity, boolean isVisible, int heightDiff);
    }

    /* renamed from: a */
    public static boolean m18893a(View view) {
        if (view == null) {
            return false;
        }
        return ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: b */
    public static boolean m18894b(Activity activity) {
        if (activity == null) {
            return false;
        }
        int iM18810a = (int) C5659d.m18810a(activity, 100.0f);
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height() > iM18810a;
    }

    /* renamed from: c */
    public static int m18895c(Activity activity) {
        if (activity == null || !m18894b(activity)) {
            return 0;
        }
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height();
    }

    /* renamed from: e */
    public static void m18897e(View view) {
        m18898f(view, 0);
    }

    /* renamed from: d */
    public static void m18896d(final Activity activity, final d listener) {
        View childAt;
        if (activity == null || listener == null || (childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0)) == null) {
            return;
        }
        a aVar = new a(activity, childAt, listener);
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        activity.getApplication().registerActivityLifecycleCallbacks(new b(activity, childAt, aVar));
    }

    /* renamed from: f */
    public static void m18898f(final View view, final int delayMillis) {
        if (view != null && view.requestFocus()) {
            if (delayMillis > 0) {
                view.postDelayed(new c(view), delayMillis);
            } else {
                ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).showSoftInput(view, 1);
            }
        }
    }

    /* renamed from: g */
    public static void m18899g(View view, boolean delay) {
        m18898f(view, delay ? 200 : 0);
    }
}
