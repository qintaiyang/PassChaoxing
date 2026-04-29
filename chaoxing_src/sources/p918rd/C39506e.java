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
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import md.InterfaceC37733c;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rd.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39506e implements InterfaceC37733c {

    /* renamed from: a */
    public Context f143313a;

    /* renamed from: b */
    public int f143314b;

    /* renamed from: c */
    public long f143315c;

    /* renamed from: d */
    public C7988k0 f143316d;

    /* renamed from: e */
    public WebView f143317e;

    /* renamed from: h */
    public boolean f143320h;

    /* renamed from: i */
    public boolean f143321i;

    /* renamed from: j */
    public Animator f143322j;

    /* renamed from: k */
    public int f143323k;

    /* renamed from: g */
    public Interpolator f143319g = new LinearInterpolator();

    /* renamed from: f */
    public View.OnTouchListener f143318f = new View.OnTouchListener() { // from class: rd.c
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return C39506e.m160321b(this.f143311a, view, motionEvent);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rd.e$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C39506e.this.f143320h = false;
            C39506e.this.f143321i = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rd.e$b */
    public class b implements Observer<String> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            if (TextUtils.equals(str, C40111a.f146200j)) {
                C39506e.this.f143321i = true;
            }
        }
    }

    /* renamed from: l */
    public void m160331l() {
        this.f143323k = 0;
        m160330k();
    }

    @Override // md.InterfaceC37733c
    @SuppressLint({"BlockedPrivateApi"})
    /* renamed from: a */
    public void mo72776a() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LiveData<String> liveDataM30212E0;
        Field fieldMo63338a;
        if (this.f143317e == null) {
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
                    if (this.f143313a == popupWindow.getContentView().getContext()) {
                        popupWindow.setTouchInterceptor(this.f143318f);
                        this.f143320h = true;
                        popupWindow.setOnDismissListener(new a());
                    }
                }
            }
            if (this.f143320h && (liveDataM30212E0 = this.f143316d.m30212E0()) != null) {
                liveDataM30212E0.observe((FragmentActivity) this.f143313a, new b());
            }
            declaredField.setAccessible(false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public final int m160326g(int i11) {
        if (this.f143317e == null) {
            return 0;
        }
        Rect rect = new Rect();
        this.f143317e.getGlobalVisibleRect(rect);
        int i12 = rect.top;
        int i13 = this.f143314b;
        if (i11 < i12 + i13) {
            return this.f143317e.canScrollVertically(-1) ? -1 : 0;
        }
        if (i11 > rect.bottom - i13) {
            return this.f143317e.canScrollVertically(1) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: h */
    public boolean m160327h() {
        return this.f143320h;
    }

    /* renamed from: i */
    public void m160328i(C7988k0 c7988k0) {
        this.f143316d = c7988k0;
    }

    @RequiresApi(api = 23)
    /* renamed from: j */
    public void m160329j(WebView webView) {
        this.f143317e = webView;
        if (webView != null) {
            Context context = webView.getContext();
            this.f143313a = context;
            this.f143314b = (int) C6514d.m23592a(context, 25.0f);
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: rd.d
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i11, int i12, int i13, int i14) {
                    C39506e.m160322c(this.f143312a, view, i11, i12, i13, i14);
                }
            });
        }
    }

    /* renamed from: k */
    public final void m160330k() {
        Animator animator = this.f143322j;
        if (animator != null && animator.isRunning()) {
            this.f143322j.cancel();
        }
        this.f143322j = null;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m160321b(C39506e c39506e, View view, MotionEvent motionEvent) {
        c39506e.m160325f(motionEvent);
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ void m160322c(C39506e c39506e, View view, int i11, int i12, int i13, int i14) {
        c39506e.getClass();
        c39506e.f143315c = SystemClock.uptimeMillis();
    }

    /* renamed from: f */
    public final void m160325f(MotionEvent motionEvent) {
        int height;
        C6335d.m22919d().mo22907e("EditorDragTouchHelper", "checkMoveEvent:" + motionEvent.getAction());
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (this.f143316d != null && this.f143317e != null && this.f143320h && this.f143321i) {
                int iM160326g = m160326g((int) motionEvent.getRawY());
                if (iM160326g != 0 && iM160326g != (-this.f143323k)) {
                    if (SystemClock.uptimeMillis() - this.f143315c >= 30) {
                        Animator animator = this.f143322j;
                        if (animator == null || !animator.isRunning()) {
                            this.f143315c = SystemClock.uptimeMillis();
                            this.f143323k = iM160326g;
                            float contentHeight = this.f143317e.getContentHeight() * this.f143317e.getScale();
                            C6335d.m22919d().mo22907e("EditorDragTouchHelper", "contentHeight:" + contentHeight);
                            C6335d.m22919d().mo22907e("EditorDragTouchHelper", "height:" + this.f143317e.getHeight());
                            if (iM160326g == 1) {
                                height = (int) (contentHeight - this.f143317e.getHeight());
                            } else {
                                height = 0;
                            }
                            C6335d.m22919d().mo22907e("EditorDragTouchHelper", "toPos:" + height);
                            C6335d.m22919d().mo22907e("EditorDragTouchHelper", "scrolly:" + this.f143317e.getScrollY());
                            WebView webView = this.f143317e;
                            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(webView, "scrollY", webView.getScrollY(), height);
                            this.f143322j = objectAnimatorOfInt;
                            objectAnimatorOfInt.setInterpolator(this.f143319g);
                            long jAbs = (Math.abs(height - this.f143317e.getScrollY()) * 300) / this.f143314b;
                            C6335d.m22919d().mo22907e("EditorDragTouchHelper", "duration:" + jAbs);
                            this.f143322j.setDuration(jAbs).start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m160331l();
                return;
            }
            return;
        }
        C6335d.m22919d().mo22907e("EditorDragTouchHelper", "event:" + motionEvent.getAction());
        m160331l();
    }
}
