package p918rd;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.WebView;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.libhtmleditor.p215ui.C8019u1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import md.InterfaceC37733c;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rd.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39510i implements InterfaceC37733c {

    /* renamed from: a */
    public Context f143330a;

    /* renamed from: b */
    public int f143331b;

    /* renamed from: c */
    public long f143332c;

    /* renamed from: d */
    public C8019u1 f143333d;

    /* renamed from: e */
    public WebView f143334e;

    /* renamed from: h */
    public boolean f143337h;

    /* renamed from: i */
    public boolean f143338i;

    /* renamed from: j */
    public Animator f143339j;

    /* renamed from: k */
    public int f143340k;

    /* renamed from: g */
    public Interpolator f143336g = new LinearInterpolator();

    /* renamed from: f */
    public View.OnTouchListener f143335f = new View.OnTouchListener() { // from class: rd.g
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return C39510i.m160333b(this.f143328a, view, motionEvent);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rd.i$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C39510i.this.f143337h = false;
            C39510i.this.f143338i = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rd.i$b */
    public class b implements Observer<String> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            if (TextUtils.equals(str, C40111a.f146200j)) {
                C39510i.this.f143338i = true;
            }
        }
    }

    /* renamed from: l */
    private void m160340l() {
        this.f143340k = 0;
        m160339k();
    }

    /* renamed from: g */
    private int m160338g(int i11) {
        if (this.f143334e == null) {
            return 0;
        }
        Rect rect = new Rect();
        this.f143334e.getGlobalVisibleRect(rect);
        int i12 = rect.top;
        int i13 = this.f143331b;
        if (i11 < i12 + i13) {
            return this.f143334e.canScrollVertically(-1) ? -1 : 0;
        }
        if (i11 > rect.bottom - i13) {
            return this.f143334e.canScrollVertically(1) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: k */
    private void m160339k() {
        Animator animator = this.f143339j;
        if (animator != null && animator.isRunning()) {
            this.f143339j.cancel();
        }
        this.f143339j = null;
    }

    @Override // md.InterfaceC37733c
    @SuppressLint({"BlockedPrivateApi"})
    /* renamed from: a */
    public void mo72776a() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LiveData<String> liveDataM30567h1;
        Field fieldMo63338a;
        if (this.f143334e == null) {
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
                if (cls2.isAssignableFrom(view.getClass()) && (fieldMo63338a = C40307a.m163724r().mo63338a(cls2, "this$0")) != null) {
                    fieldMo63338a.setAccessible(true);
                    PopupWindow popupWindow = (PopupWindow) fieldMo63338a.get(view);
                    fieldMo63338a.setAccessible(false);
                    C6335d.m22919d().mo22905d("NoteDragHelper", "view:" + view.toString());
                    if (this.f143330a == popupWindow.getContentView().getContext()) {
                        popupWindow.setTouchInterceptor(this.f143335f);
                        this.f143337h = true;
                        popupWindow.setOnDismissListener(new a());
                    }
                }
            }
            if (this.f143337h && (liveDataM30567h1 = this.f143333d.m30567h1()) != null) {
                liveDataM30567h1.observe((FragmentActivity) this.f143330a, new b());
            }
            declaredField.setAccessible(false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public boolean m160341h() {
        return this.f143337h;
    }

    /* renamed from: i */
    public void m160342i(C8019u1 c8019u1) {
        this.f143333d = c8019u1;
    }

    @RequiresApi(api = 23)
    /* renamed from: j */
    public void m160343j(WebView webView) {
        this.f143334e = webView;
        if (webView != null) {
            Context context = webView.getContext();
            this.f143330a = context;
            this.f143331b = (int) C6514d.m23592a(context, 100.0f);
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: rd.h
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i11, int i12, int i13, int i14) {
                    C39510i.m160334c(this.f143329a, view, i11, i12, i13, i14);
                }
            });
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m160333b(C39510i c39510i, View view, MotionEvent motionEvent) {
        c39510i.m160337f(motionEvent);
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ void m160334c(C39510i c39510i, View view, int i11, int i12, int i13, int i14) {
        c39510i.getClass();
        c39510i.f143332c = SystemClock.uptimeMillis();
    }

    /* renamed from: f */
    private void m160337f(MotionEvent motionEvent) {
        int contentHeight;
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (this.f143333d != null && this.f143334e != null && this.f143337h && this.f143338i) {
                int iM160338g = m160338g((int) motionEvent.getRawY());
                if (iM160338g != 0 && iM160338g != (-this.f143340k)) {
                    if (SystemClock.uptimeMillis() - this.f143332c >= 30) {
                        Animator animator = this.f143339j;
                        if (animator == null || !animator.isRunning()) {
                            this.f143332c = SystemClock.uptimeMillis();
                            this.f143340k = iM160338g;
                            if (iM160338g == 1) {
                                contentHeight = (int) ((this.f143334e.getContentHeight() * this.f143334e.getScale()) - this.f143334e.getHeight());
                            } else {
                                contentHeight = 0;
                            }
                            WebView webView = this.f143334e;
                            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(webView, "scrollY", webView.getScrollY(), contentHeight);
                            this.f143339j = objectAnimatorOfInt;
                            objectAnimatorOfInt.setInterpolator(this.f143336g);
                            this.f143339j.setDuration((Math.abs(contentHeight - this.f143334e.getScrollY()) * 200) / this.f143331b).start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m160340l();
                return;
            }
            return;
        }
        m160340l();
    }
}
