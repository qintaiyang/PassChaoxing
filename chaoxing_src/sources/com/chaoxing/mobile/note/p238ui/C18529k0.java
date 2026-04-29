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
import com.chaoxing.libhtmleditor.p215ui.C8019u1;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.mobile.note.widget.NewNoteDetailWebView;
import com.macoli.reflect_helper.C28866c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import md.InterfaceC37733c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18529k0 implements InterfaceC37733c {

    /* renamed from: o */
    public static String f66945o = "NewNoteDragHelper";

    /* renamed from: a */
    public Context f66946a;

    /* renamed from: b */
    public int f66947b;

    /* renamed from: c */
    public long f66948c;

    /* renamed from: d */
    public View f66949d;

    /* renamed from: e */
    public WebView f66950e;

    /* renamed from: f */
    public C8019u1 f66951f;

    /* renamed from: g */
    public int f66952g;

    /* renamed from: h */
    public boolean f66953h;

    /* renamed from: i */
    public boolean f66954i;

    /* renamed from: j */
    public Animator f66955j;

    /* renamed from: m */
    public Handler f66958m = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public int f66959n = 0;

    /* renamed from: l */
    public Interpolator f66957l = new LinearInterpolator();

    /* renamed from: k */
    public View.OnTouchListener f66956k = new View.OnTouchListener() { // from class: com.chaoxing.mobile.note.ui.g0
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return C18529k0.m72768c(this.f66784a, view, motionEvent);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.k0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$testTimes;

        public a(final int val$testTimes) {
            this.val$testTimes = val$testTimes;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18529k0.this.m72778j(this.val$testTimes + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m72769d(C18529k0 c18529k0) {
        c18529k0.f66953h = false;
        c18529k0.f66954i = false;
    }

    /* renamed from: o */
    private void m72775o() {
        this.f66952g = 0;
        m72774n();
    }

    @Override // md.InterfaceC37733c
    /* renamed from: a */
    public void mo72776a() {
        m72778j(0);
    }

    /* renamed from: g */
    private ValueAnimator m72772g(final View view, int start, int end) {
        this.f66959n = start;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(start, end);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.note.ui.h0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C18529k0.m72770e(this.f66865a, view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    /* renamed from: h */
    private int m72773h(int i11) {
        if (this.f66950e == null || this.f66949d == null) {
            C6335d.m22919d().mo22909i(f66945o, "--getWebViewScrollDirection--11111");
            return 0;
        }
        this.f66950e.getGlobalVisibleRect(new Rect());
        Rect rect = new Rect();
        this.f66949d.getGlobalVisibleRect(rect);
        int i12 = rect.top;
        int i13 = this.f66947b;
        if (i11 < i12 + i13) {
            C6335d.m22919d().mo22909i(f66945o, "--getWebViewScrollDirection--222222");
            return this.f66949d.canScrollVertically(-1) ? -1 : 0;
        }
        if (i11 > rect.bottom - i13) {
            C6335d.m22919d().mo22909i(f66945o, "--getWebViewScrollDirection--3333333");
            return this.f66949d.canScrollVertically(1) ? 1 : 0;
        }
        C6335d.m22919d().mo22909i(f66945o, "--getWebViewScrollDirection--444444");
        return 0;
    }

    /* renamed from: n */
    private void m72774n() {
        Animator animator = this.f66955j;
        if (animator != null && animator.isRunning()) {
            this.f66955j.cancel();
        }
        this.f66955j = null;
    }

    /* renamed from: i */
    public boolean m72777i() {
        return this.f66953h;
    }

    /* renamed from: j */
    public void m72778j(int testTimes) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LiveData<String> liveDataM30539a1;
        Field fieldM115381b;
        if (this.f66950e == null || this.f66949d == null || this.f66953h) {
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
                    if (this.f66946a != popupWindow.getContentView().getContext()) {
                        View contentView = popupWindow.getContentView();
                        if (!(contentView instanceof ViewGroup)) {
                            Context context = contentView.getContext();
                            if ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == this.f66946a) {
                            }
                        }
                    }
                    popupWindow.setTouchInterceptor(this.f66956k);
                    this.f66953h = true;
                    popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.chaoxing.mobile.note.ui.i0
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            C18529k0.m72769d(this.f66882a);
                        }
                    });
                }
            }
            if (this.f66953h && (liveDataM30539a1 = this.f66951f.m30539a1()) != null) {
                liveDataM30539a1.observe((FragmentActivity) this.f66946a, new Observer() { // from class: com.chaoxing.mobile.note.ui.j0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C18529k0.m72767b(this.f66893a, (String) obj);
                    }
                });
            }
            declaredField.setAccessible(false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (this.f66953h || testTimes >= 5) {
            return;
        }
        this.f66958m.postDelayed(new a(testTimes), 500L);
    }

    /* renamed from: k */
    public void m72779k(C8019u1 helper) {
        this.f66951f = helper;
    }

    /* renamed from: l */
    public void m72780l(View view) {
        this.f66949d = view;
        if (view != null) {
            Context context = view.getContext();
            this.f66946a = context;
            this.f66947b = (int) C6514d.m23592a(context, 100.0f);
        }
    }

    /* renamed from: m */
    public void m72781m(WebView webView) {
        this.f66950e = webView;
        if (webView instanceof NewNoteDetailWebView) {
            ((NewNoteDetailWebView) webView).setDragTouchHelper(this);
        } else if (webView instanceof EditorWebView) {
            ((EditorWebView) webView).setDragTouchHelperLisenter(this);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m72767b(C18529k0 c18529k0, String str) {
        c18529k0.getClass();
        if (!TextUtils.equals(str, "\"0\"")) {
            return;
        }
        c18529k0.f66954i = true;
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m72768c(C18529k0 c18529k0, View view, MotionEvent motionEvent) {
        c18529k0.m72771f(motionEvent);
        return false;
    }

    /* renamed from: e */
    public static /* synthetic */ void m72770e(C18529k0 c18529k0, View view, ValueAnimator valueAnimator) {
        c18529k0.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i11 = iIntValue - c18529k0.f66959n;
        c18529k0.f66959n = iIntValue;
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
    private void m72771f(MotionEvent event) {
        Animator animator;
        int measuredHeight;
        C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--event==" + event.getAction());
        if (event.getAction() != 1 && event.getAction() != 3) {
            if (this.f66951f != null && this.f66950e != null && this.f66953h && this.f66954i) {
                int iM72773h = m72773h((int) event.getRawY());
                C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--direction==" + iM72773h);
                if (iM72773h != 0 && iM72773h != (-this.f66952g)) {
                    if (SystemClock.uptimeMillis() - this.f66948c >= 30 && ((animator = this.f66955j) == null || !animator.isRunning())) {
                        this.f66948c = SystemClock.uptimeMillis();
                        this.f66952g = iM72773h;
                        Rect rect = new Rect();
                        this.f66950e.getLocalVisibleRect(rect);
                        if (iM72773h == 1) {
                            measuredHeight = this.f66950e.getMeasuredHeight() - rect.bottom;
                        } else {
                            measuredHeight = -rect.top;
                        }
                        C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--startPos==0-----toPos==" + measuredHeight);
                        ValueAnimator valueAnimatorM72772g = m72772g(this.f66949d, 0, measuredHeight);
                        this.f66955j = valueAnimatorM72772g;
                        valueAnimatorM72772g.setInterpolator(this.f66957l);
                        this.f66955j.setDuration((long) ((Math.abs(measuredHeight) * 200) / this.f66947b)).start();
                        return;
                    }
                    C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--33333333");
                    return;
                }
                C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--2222222");
                m72775o();
                return;
            }
            C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--111111");
            return;
        }
        WebView webView = this.f66950e;
        if (webView instanceof NewNoteDetailWebView) {
            ((NewNoteDetailWebView) webView).m74224i();
        }
        C6335d.m22919d().mo22909i(f66945o, "--checkMoveEvent--000000");
        m72775o();
    }
}
