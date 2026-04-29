package p411z3;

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
import com.bumptech.glide.C4874R;
import com.bumptech.glide.request.InterfaceC5047e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: z3.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7904r<T extends View, Z> extends AbstractC7888b<Z> {

    /* renamed from: g */
    public static final String f24667g = "ViewTarget";

    /* renamed from: h */
    public static boolean f24668h;

    /* renamed from: i */
    public static int f24669i = C4874R.id.glide_custom_view_target_tag;

    /* renamed from: b */
    public final T f24670b;

    /* renamed from: c */
    public final b f24671c;

    /* renamed from: d */
    @Nullable
    public View.OnAttachStateChangeListener f24672d;

    /* renamed from: e */
    public boolean f24673e;

    /* renamed from: f */
    public boolean f24674f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.r$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC7904r.this.m26099p();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC7904r.this.m26098m();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: z3.r$b */
    public static final class b {

        /* renamed from: e */
        public static final int f24676e = 0;

        /* renamed from: f */
        @Nullable
        @VisibleForTesting
        public static Integer f24677f;

        /* renamed from: a */
        public final View f24678a;

        /* renamed from: b */
        public final List<InterfaceC7901o> f24679b = new ArrayList();

        /* renamed from: c */
        public boolean f24680c;

        /* renamed from: d */
        @Nullable
        public a f24681d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: z3.r$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<b> f24682a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC7904r.f24667g, 2)) {
                    Log.v(AbstractC7904r.f24667g, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f24682a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m26103a();
                return true;
            }

            public a(@NonNull b bVar) {
                this.f24682a = new WeakReference<>(bVar);
            }
        }

        /* renamed from: c */
        public static int m26102c(@NonNull Context context) {
            if (f24677f == null) {
                Display defaultDisplay = ((WindowManager) C2669l.m2151d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f24677f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f24677f.intValue();
        }

        /* renamed from: a */
        public void m26103a() {
            if (this.f24679b.isEmpty()) {
                return;
            }
            int iM26108g = m26108g();
            int iM26107f = m26107f();
            if (m26110i(iM26108g, iM26107f)) {
                m26111j(iM26108g, iM26107f);
                m26104b();
            }
        }

        /* renamed from: b */
        public void m26104b() {
            ViewTreeObserver viewTreeObserver = this.f24678a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f24681d);
            }
            this.f24681d = null;
            this.f24679b.clear();
        }

        /* renamed from: e */
        public final int m26106e(int i9, int i10, int i11) {
            int i12 = i10 - i11;
            if (i12 > 0) {
                return i12;
            }
            if (this.f24680c && this.f24678a.isLayoutRequested()) {
                return 0;
            }
            int i13 = i9 - i11;
            if (i13 > 0) {
                return i13;
            }
            if (this.f24678a.isLayoutRequested() || i10 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC7904r.f24667g, 4)) {
                Log.i(AbstractC7904r.f24667g, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m26102c(this.f24678a.getContext());
        }

        /* renamed from: f */
        public final int m26107f() {
            int paddingTop = this.f24678a.getPaddingTop() + this.f24678a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f24678a.getLayoutParams();
            return m26106e(this.f24678a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m26108g() {
            int paddingLeft = this.f24678a.getPaddingLeft() + this.f24678a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f24678a.getLayoutParams();
            return m26106e(this.f24678a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m26109h(int i9) {
            return i9 > 0 || i9 == Integer.MIN_VALUE;
        }

        /* renamed from: j */
        public final void m26111j(int i9, int i10) {
            Iterator it = new ArrayList(this.f24679b).iterator();
            while (it.hasNext()) {
                ((InterfaceC7901o) it.next()).mo2180d(i9, i10);
            }
        }

        /* renamed from: k */
        public void m26112k(@NonNull InterfaceC7901o interfaceC7901o) {
            this.f24679b.remove(interfaceC7901o);
        }

        public b(@NonNull View view) {
            this.f24678a = view;
        }

        /* renamed from: d */
        public void m26105d(@NonNull InterfaceC7901o interfaceC7901o) {
            int iM26108g = m26108g();
            int iM26107f = m26107f();
            if (m26110i(iM26108g, iM26107f)) {
                interfaceC7901o.mo2180d(iM26108g, iM26107f);
                return;
            }
            if (!this.f24679b.contains(interfaceC7901o)) {
                this.f24679b.add(interfaceC7901o);
            }
            if (this.f24681d == null) {
                ViewTreeObserver viewTreeObserver = this.f24678a.getViewTreeObserver();
                a aVar = new a(this);
                this.f24681d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* renamed from: i */
        public final boolean m26110i(int i9, int i10) {
            if (m26109h(i9) && m26109h(i10)) {
                return true;
            }
            return false;
        }
    }

    public AbstractC7904r(@NonNull T t9) {
        this.f24670b = (T) C2669l.m2151d(t9);
        this.f24671c = new b(t9);
    }

    /* renamed from: q */
    public final void m26100q(@Nullable Object obj) {
        f24668h = true;
        this.f24670b.setTag(f24669i, obj);
    }

    @Deprecated
    /* renamed from: r */
    public static void m26093r(int i9) {
        if (f24668h) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        f24669i = i9;
    }

    @NonNull
    /* renamed from: d */
    public final AbstractC7904r<T, Z> m26094d() {
        if (this.f24672d != null) {
            return this;
        }
        this.f24672d = new a();
        m26096k();
        return this;
    }

    @Override // p411z3.InterfaceC7902p
    @CallSuper
    /* renamed from: g */
    public void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
        this.f24671c.m26105d(interfaceC7901o);
    }

    @NonNull
    public T getView() {
        return this.f24670b;
    }

    @Override // p411z3.InterfaceC7902p
    @CallSuper
    /* renamed from: h */
    public void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
        this.f24671c.m26112k(interfaceC7901o);
    }

    @Nullable
    /* renamed from: j */
    public final Object m26095j() {
        return this.f24670b.getTag(f24669i);
    }

    /* renamed from: k */
    public final void m26096k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f24672d;
        if (onAttachStateChangeListener == null || this.f24674f) {
            return;
        }
        this.f24670b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f24674f = true;
    }

    /* renamed from: l */
    public final void m26097l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f24672d;
        if (onAttachStateChangeListener == null || !this.f24674f) {
            return;
        }
        this.f24670b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f24674f = false;
    }

    @NonNull
    /* renamed from: s */
    public final AbstractC7904r<T, Z> m26101s() {
        this.f24671c.f24680c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f24670b;
    }

    @Override // p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    @Nullable
    /* renamed from: e */
    public InterfaceC5047e mo14228e() {
        Object objM26095j = m26095j();
        if (objM26095j != null) {
            if (objM26095j instanceof InterfaceC5047e) {
                return (InterfaceC5047e) objM26095j;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    @CallSuper
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
        super.mo14229f(drawable);
        this.f24671c.m26104b();
        if (!this.f24673e) {
            m26097l();
        }
    }

    @Override // p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    @CallSuper
    /* renamed from: i */
    public void mo14232i(@Nullable Drawable drawable) {
        super.mo14232i(drawable);
        m26096k();
    }

    /* renamed from: m */
    public void m26098m() {
        InterfaceC5047e interfaceC5047eMo14228e = mo14228e();
        if (interfaceC5047eMo14228e != null) {
            this.f24673e = true;
            interfaceC5047eMo14228e.clear();
            this.f24673e = false;
        }
    }

    @Override // p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    /* renamed from: n */
    public void mo14233n(@Nullable InterfaceC5047e interfaceC5047e) {
        m26100q(interfaceC5047e);
    }

    /* renamed from: p */
    public void m26099p() {
        InterfaceC5047e interfaceC5047eMo14228e = mo14228e();
        if (interfaceC5047eMo14228e != null && interfaceC5047eMo14228e.mo14966e()) {
            interfaceC5047eMo14228e.mo14969h();
        }
    }

    @Deprecated
    public AbstractC7904r(@NonNull T t9, boolean z9) {
        this(t9);
        if (z9) {
            m26101s();
        }
    }
}
