package p1144z3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.C5400R;
import com.bumptech.glide.request.InterfaceC5573e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: z3.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41865r<T extends View, Z> extends AbstractC41849b<Z> {

    /* renamed from: g */
    public static final String f151941g = "ViewTarget";

    /* renamed from: h */
    public static boolean f151942h;

    /* renamed from: i */
    public static int f151943i = C5400R.id.glide_custom_view_target_tag;

    /* renamed from: b */
    public final T f151944b;

    /* renamed from: c */
    public final b f151945c;

    /* renamed from: d */
    @Nullable
    public View.OnAttachStateChangeListener f151946d;

    /* renamed from: e */
    public boolean f151947e;

    /* renamed from: f */
    public boolean f151948f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.r$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC41865r.this.m169283p();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC41865r.this.m169282m();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: z3.r$b */
    public static final class b {

        /* renamed from: e */
        public static final int f151950e = 0;

        /* renamed from: f */
        @Nullable
        @VisibleForTesting
        public static Integer f151951f;

        /* renamed from: a */
        public final View f151952a;

        /* renamed from: b */
        public final List<InterfaceC41862o> f151953b = new ArrayList();

        /* renamed from: c */
        public boolean f151954c;

        /* renamed from: d */
        @Nullable
        public a f151955d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: z3.r$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<b> f151956a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC41865r.f151941g, 2)) {
                    Log.v(AbstractC41865r.f151941g, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f151956a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m169287a();
                return true;
            }

            public a(@NonNull b bVar) {
                this.f151956a = new WeakReference<>(bVar);
            }
        }

        /* renamed from: c */
        public static int m169286c(@NonNull Context context) {
            if (f151951f == null) {
                Display defaultDisplay = ((WindowManager) C3114l.m5082d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f151951f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f151951f.intValue();
        }

        /* renamed from: a */
        public void m169287a() {
            if (this.f151953b.isEmpty()) {
                return;
            }
            int iM169292g = m169292g();
            int iM169291f = m169291f();
            if (m169294i(iM169292g, iM169291f)) {
                m169295j(iM169292g, iM169291f);
                m169288b();
            }
        }

        /* renamed from: b */
        public void m169288b() {
            ViewTreeObserver viewTreeObserver = this.f151952a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f151955d);
            }
            this.f151955d = null;
            this.f151953b.clear();
        }

        /* renamed from: e */
        public final int m169290e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f151954c && this.f151952a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f151952a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC41865r.f151941g, 4)) {
                Log.i(AbstractC41865r.f151941g, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m169286c(this.f151952a.getContext());
        }

        /* renamed from: f */
        public final int m169291f() {
            int paddingTop = this.f151952a.getPaddingTop() + this.f151952a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f151952a.getLayoutParams();
            return m169290e(this.f151952a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m169292g() {
            int paddingLeft = this.f151952a.getPaddingLeft() + this.f151952a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f151952a.getLayoutParams();
            return m169290e(this.f151952a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m169293h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        /* renamed from: j */
        public final void m169295j(int i11, int i12) {
            Iterator it = new ArrayList(this.f151953b).iterator();
            while (it.hasNext()) {
                ((InterfaceC41862o) it.next()).mo5111d(i11, i12);
            }
        }

        /* renamed from: k */
        public void m169296k(@NonNull InterfaceC41862o interfaceC41862o) {
            this.f151953b.remove(interfaceC41862o);
        }

        public b(@NonNull View view) {
            this.f151952a = view;
        }

        /* renamed from: d */
        public void m169289d(@NonNull InterfaceC41862o interfaceC41862o) {
            int iM169292g = m169292g();
            int iM169291f = m169291f();
            if (m169294i(iM169292g, iM169291f)) {
                interfaceC41862o.mo5111d(iM169292g, iM169291f);
                return;
            }
            if (!this.f151953b.contains(interfaceC41862o)) {
                this.f151953b.add(interfaceC41862o);
            }
            if (this.f151955d == null) {
                ViewTreeObserver viewTreeObserver = this.f151952a.getViewTreeObserver();
                a aVar = new a(this);
                this.f151955d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* renamed from: i */
        public final boolean m169294i(int i11, int i12) {
            if (m169293h(i11) && m169293h(i12)) {
                return true;
            }
            return false;
        }
    }

    public AbstractC41865r(@NonNull T t11) {
        this.f151944b = (T) C3114l.m5082d(t11);
        this.f151945c = new b(t11);
    }

    /* renamed from: q */
    public final void m169284q(@Nullable Object obj) {
        f151942h = true;
        this.f151944b.setTag(f151943i, obj);
    }

    @Deprecated
    /* renamed from: r */
    public static void m169277r(int i11) {
        if (f151942h) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        f151943i = i11;
    }

    @NonNull
    /* renamed from: d */
    public final AbstractC41865r<T, Z> m169278d() {
        if (this.f151946d != null) {
            return this;
        }
        this.f151946d = new a();
        m169280k();
        return this;
    }

    @Override // p1144z3.InterfaceC41863p
    @CallSuper
    /* renamed from: g */
    public void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
        this.f151945c.m169289d(interfaceC41862o);
    }

    @NonNull
    public T getView() {
        return this.f151944b;
    }

    @Override // p1144z3.InterfaceC41863p
    @CallSuper
    /* renamed from: h */
    public void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
        this.f151945c.m169296k(interfaceC41862o);
    }

    @Nullable
    /* renamed from: j */
    public final Object m169279j() {
        return this.f151944b.getTag(f151943i);
    }

    /* renamed from: k */
    public final void m169280k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f151946d;
        if (onAttachStateChangeListener == null || this.f151948f) {
            return;
        }
        this.f151944b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f151948f = true;
    }

    /* renamed from: l */
    public final void m169281l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f151946d;
        if (onAttachStateChangeListener == null || !this.f151948f) {
            return;
        }
        this.f151944b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f151948f = false;
    }

    @NonNull
    /* renamed from: s */
    public final AbstractC41865r<T, Z> m169285s() {
        this.f151945c.f151954c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f151944b;
    }

    @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    @Nullable
    /* renamed from: e */
    public InterfaceC5573e mo17498e() {
        Object objM169279j = m169279j();
        if (objM169279j != null) {
            if (objM169279j instanceof InterfaceC5573e) {
                return (InterfaceC5573e) objM169279j;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    @CallSuper
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
        super.mo17499f(drawable);
        this.f151945c.m169288b();
        if (!this.f151947e) {
            m169281l();
        }
    }

    @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    @CallSuper
    /* renamed from: i */
    public void mo17502i(@Nullable Drawable drawable) {
        super.mo17502i(drawable);
        m169280k();
    }

    /* renamed from: m */
    public void m169282m() {
        InterfaceC5573e interfaceC5573eMo17498e = mo17498e();
        if (interfaceC5573eMo17498e != null) {
            this.f151947e = true;
            interfaceC5573eMo17498e.clear();
            this.f151947e = false;
        }
    }

    @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    /* renamed from: n */
    public void mo17503n(@Nullable InterfaceC5573e interfaceC5573e) {
        m169284q(interfaceC5573e);
    }

    /* renamed from: p */
    public void m169283p() {
        InterfaceC5573e interfaceC5573eMo17498e = mo17498e();
        if (interfaceC5573eMo17498e != null && interfaceC5573eMo17498e.mo18236e()) {
            interfaceC5573eMo17498e.mo18239h();
        }
    }

    @Deprecated
    public AbstractC41865r(@NonNull T t11, boolean z11) {
        this(t11);
        if (z11) {
            m169285s();
        }
    }
}
