package com.chaoxing.library.helper;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8116q;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.helper.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8162a {

    /* renamed from: a */
    public static final int f26545a = 100;

    /* renamed from: b */
    public static final int f26546b = 200;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.helper.a$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final int f26547a;

        /* renamed from: b */
        public boolean f26548b;

        /* renamed from: c */
        public Rect f26549c = new Rect();

        /* renamed from: d */
        public final /* synthetic */ Activity f26550d;

        /* renamed from: e */
        public final /* synthetic */ View f26551e;

        /* renamed from: f */
        public final /* synthetic */ d f26552f;

        public a(final Activity val$activity, final View val$activityRoot, final d val$listener) {
            this.f26550d = val$activity;
            this.f26551e = val$activityRoot;
            this.f26552f = val$listener;
            this.f26547a = (int) C6514d.m23592a(val$activity, 100.0f);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f26551e.getWindowVisibleDisplayFrame(this.f26549c);
            int height = this.f26551e.getRootView().getHeight() - this.f26549c.height();
            boolean z11 = height > this.f26547a;
            if (z11 == this.f26548b) {
                return;
            }
            this.f26548b = z11;
            if (this.f26552f.mo31060Y0(this.f26550d, z11, height)) {
                this.f26551e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.helper.a$b */
    public class b extends C8116q {

        /* renamed from: b */
        public final /* synthetic */ View f26553b;

        /* renamed from: c */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f26554c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity targetActivity, final View val$activityRoot, final ViewTreeObserver.OnGlobalLayoutListener val$layoutListener) {
            super(targetActivity);
            this.f26553b = val$activityRoot;
            this.f26554c = val$layoutListener;
        }

        @Override // com.chaoxing.library.app.C8116q
        /* renamed from: b */
        public void mo31067b(Activity targetActivity) {
            this.f26553b.getViewTreeObserver().removeOnGlobalLayoutListener(this.f26554c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.helper.a$c */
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
    /* renamed from: com.chaoxing.library.helper.a$d */
    public interface d {
        /* renamed from: Y0 */
        boolean mo31060Y0(Activity activity, boolean isVisible, int heightDiff);
    }

    /* renamed from: a */
    public static boolean m31301a(View view) {
        if (view == null) {
            return false;
        }
        return ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: b */
    public static boolean m31302b(Activity activity) {
        if (activity == null) {
            return false;
        }
        int iM23592a = (int) C6514d.m23592a(activity, 100.0f);
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height() > iM23592a;
    }

    /* renamed from: c */
    public static int m31303c(Activity activity) {
        if (activity == null || !m31302b(activity)) {
            return 0;
        }
        View childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        return childAt.getRootView().getHeight() - rect.height();
    }

    /* renamed from: e */
    public static void m31305e(View view) {
        m31306f(view, 0);
    }

    /* renamed from: d */
    public static void m31304d(final Activity activity, final d listener) {
        View childAt;
        if (activity == null || listener == null || (childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0)) == null) {
            return;
        }
        a aVar = new a(activity, childAt, listener);
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        activity.getApplication().registerActivityLifecycleCallbacks(new b(activity, childAt, aVar));
    }

    /* renamed from: f */
    public static void m31306f(final View view, final int delayMillis) {
        if (view != null && view.requestFocus()) {
            if (delayMillis > 0) {
                view.postDelayed(new c(view), delayMillis);
            } else {
                ((InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")).showSoftInput(view, 1);
            }
        }
    }

    /* renamed from: g */
    public static void m31307g(View view, boolean delay) {
        m31306f(view, delay ? 200 : 0);
    }
}
