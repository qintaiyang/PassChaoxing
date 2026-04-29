package com.chaoxing.mobile.note.p238ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.macoli.reflect_helper.C28866c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import md.InterfaceC37733c;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18548p implements InterfaceC37733c {

    /* renamed from: o */
    public static String f67020o = "NoteDragHelper";

    /* renamed from: a */
    public Context f67021a;

    /* renamed from: b */
    public int f67022b;

    /* renamed from: c */
    public long f67023c;

    /* renamed from: d */
    public View f67024d;

    /* renamed from: e */
    public WebView f67025e;

    /* renamed from: f */
    public C7988k0 f67026f;

    /* renamed from: g */
    public int f67027g;

    /* renamed from: h */
    public boolean f67028h;

    /* renamed from: i */
    public boolean f67029i;

    /* renamed from: j */
    public Animator f67030j;

    /* renamed from: m */
    public Handler f67033m = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public int f67034n = 0;

    /* renamed from: l */
    public Interpolator f67032l = new LinearInterpolator();

    /* renamed from: k */
    public View.OnTouchListener f67031k = new View.OnTouchListener() { // from class: com.chaoxing.mobile.note.ui.m
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return C18548p.m72810b(this.f66980a, view, motionEvent);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.p$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$testTimes;

        public a(final int val$testTimes) {
            this.val$testTimes = val$testTimes;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().mo22909i(C18548p.f67020o, "--prepareDragTouch--testTimes==" + this.val$testTimes);
            C18548p.this.m72820j(this.val$testTimes + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m72812d(C18548p c18548p) {
        c18548p.f67028h = false;
        c18548p.f67029i = false;
    }

    /* renamed from: o */
    private void m72817o() {
        this.f67027g = 0;
        m72816n();
    }

    @Override // md.InterfaceC37733c
    /* renamed from: a */
    public void mo72776a() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m72820j(0);
    }

    /* renamed from: h */
    private int m72815h(int i11) {
        if (this.f67025e == null || this.f67024d == null) {
            C6335d.m22919d().mo22909i(f67020o, "--getWebViewScrollDirection--11111");
            return 0;
        }
        this.f67025e.getGlobalVisibleRect(new Rect());
        Rect rect = new Rect();
        this.f67024d.getGlobalVisibleRect(rect);
        int i12 = rect.top;
        int i13 = this.f67022b;
        if (i11 < i12 + i13) {
            C6335d.m22919d().mo22909i(f67020o, "--getWebViewScrollDirection--222222");
            return this.f67024d.canScrollVertically(-1) ? -1 : 0;
        }
        if (i11 > rect.bottom - i13) {
            C6335d.m22919d().mo22909i(f67020o, "--getWebViewScrollDirection--3333333");
            return this.f67024d.canScrollVertically(1) ? 1 : 0;
        }
        C6335d.m22919d().mo22909i(f67020o, "--getWebViewScrollDirection--444444");
        return 0;
    }

    /* renamed from: n */
    private void m72816n() {
        Animator animator = this.f67030j;
        if (animator != null && animator.isRunning()) {
            this.f67030j.cancel();
        }
        this.f67030j = null;
    }

    /* renamed from: g */
    public final ValueAnimator m72818g(final View view, int start, int end) {
        this.f67034n = start;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(start, end);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.note.ui.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C18548p.m72813e(this.f66973a, view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    /* renamed from: j */
    public void m72820j(int testTimes) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LiveData<String> liveDataM30212E0;
        Field fieldM115381b;
        if (this.f67025e == null || this.f67024d == null || this.f67028h) {
            C6335d.m22919d().mo22909i(f67020o, "--prepareDragTouch--111111");
            return;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            List<View> list = (List) declaredField.get(objInvoke);
            Class<?> cls2 = Class.forName("android.widget.PopupWindow$PopupDecorView");
            for (View view : list) {
                if (cls2.isAssignableFrom(view.getClass()) && (fieldM115381b = C28866c.m115381b(cls2, "this$0")) != null) {
                    fieldM115381b.setAccessible(true);
                    PopupWindow popupWindow = (PopupWindow) fieldM115381b.get(view);
                    fieldM115381b.setAccessible(false);
                    C6335d.m22919d().mo22905d("NoteDragHelper", "view:" + view.toString());
                    if (this.f67021a != popupWindow.getContentView().getContext()) {
                        View contentView = popupWindow.getContentView();
                        if (!(contentView instanceof ViewGroup)) {
                            Context context = contentView.getContext();
                            if ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == this.f67021a) {
                            }
                        }
                    }
                    popupWindow.setTouchInterceptor(this.f67031k);
                    this.f67028h = true;
                    popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.chaoxing.mobile.note.ui.n
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            C18548p.m72812d(this.f66997a);
                        }
                    });
                }
            }
            if (this.f67028h && (liveDataM30212E0 = this.f67026f.m30212E0()) != null) {
                liveDataM30212E0.observe((FragmentActivity) this.f67021a, new Observer() { // from class: com.chaoxing.mobile.note.ui.o
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C18548p.m72811c(this.f67009a, (String) obj);
                    }
                });
            }
            declaredField.setAccessible(false);
        } catch (Exception e11) {
            C6335d.m22919d().mo22909i(f67020o, "--prepareDragTouch--e" + e11);
            e11.printStackTrace();
        }
        if (this.f67028h || testTimes >= 5) {
            return;
        }
        this.f67033m.postDelayed(new a(testTimes), 500L);
    }

    /* renamed from: k */
    public void m72821k(C7988k0 helper) {
        this.f67026f = helper;
    }

    /* renamed from: l */
    public void m72822l(View view) {
        this.f67024d = view;
        if (view != null) {
            Context context = view.getContext();
            this.f67021a = context;
            this.f67022b = (int) C6514d.m23592a(context, 25.0f);
        }
    }

    /* renamed from: m */
    public void m72823m(WebView webView) {
        this.f67025e = webView;
        if (webView instanceof NoteDetailWebView) {
            ((NoteDetailWebView) webView).setDragTouchHelper(this);
        } else if (webView instanceof EditorWebView) {
            ((EditorWebView) webView).setDragTouchHelperLisenter(this);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m72810b(C18548p c18548p, View view, MotionEvent motionEvent) {
        c18548p.m72814f(motionEvent);
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ void m72811c(C18548p c18548p, String str) {
        c18548p.getClass();
        if (!TextUtils.equals(str, C40111a.f146200j)) {
            C6335d.m22919d().mo22909i(f67020o, "--prepareDragTouch--22222222");
        } else {
            C6335d.m22919d().mo22909i(f67020o, "--prepareDragTouch--333333");
            c18548p.f67029i = true;
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m72813e(C18548p c18548p, View view, ValueAnimator valueAnimator) {
        c18548p.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i11 = iIntValue - c18548p.f67034n;
        c18548p.f67034n = iIntValue;
        if (!(view instanceof RecyclerView) && !(view instanceof ScrollView)) {
            if (view instanceof ListView) {
                ((ListView) view).scrollListBy(i11);
                return;
            }
            return;
        }
        view.scrollBy(0, i11);
    }

    /* renamed from: f */
    private void m72814f(MotionEvent event) {
        Animator animator;
        int measuredHeight;
        C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--event==" + event.getAction());
        if (event.getAction() != 1 && event.getAction() != 3) {
            if (this.f67026f != null && this.f67025e != null && this.f67028h && this.f67029i) {
                int iM72815h = m72815h((int) event.getRawY());
                C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--direction==" + iM72815h);
                if (iM72815h != 0 && iM72815h != (-this.f67027g)) {
                    if (SystemClock.uptimeMillis() - this.f67023c >= 30 && ((animator = this.f67030j) == null || !animator.isRunning())) {
                        this.f67023c = SystemClock.uptimeMillis();
                        this.f67027g = iM72815h;
                        Rect rect = new Rect();
                        this.f67025e.getLocalVisibleRect(rect);
                        if (iM72815h == 1) {
                            measuredHeight = this.f67025e.getMeasuredHeight() - rect.bottom;
                        } else {
                            measuredHeight = -rect.top;
                        }
                        C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--startPos==0-----toPos==" + measuredHeight);
                        ValueAnimator valueAnimatorM72818g = m72818g(this.f67024d, 0, measuredHeight);
                        this.f67030j = valueAnimatorM72818g;
                        valueAnimatorM72818g.setInterpolator(this.f67032l);
                        this.f67030j.setDuration((long) ((Math.abs(measuredHeight) * 300) / this.f67022b)).start();
                        return;
                    }
                    C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--33333333");
                    return;
                }
                C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--2222222");
                m72817o();
                return;
            }
            C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--111111");
            return;
        }
        WebView webView = this.f67025e;
        if (webView instanceof NoteDetailWebView) {
            ((NoteDetailWebView) webView).m74391h();
        }
        C6335d.m22919d().mo22909i(f67020o, "--checkMoveEvent--000000");
        m72817o();
    }

    /* renamed from: i */
    public boolean m72819i() {
        C6335d.m22919d().mo22909i(f67020o, "--isHasSelectRange--isPopShow==" + this.f67028h);
        return this.f67028h;
    }
}
