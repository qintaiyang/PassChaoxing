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
import androidx.annotation.IdRes;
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
/* renamed from: z3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41853f<T extends View, Z> implements InterfaceC41863p<Z> {

    /* renamed from: f */
    public static final String f151904f = "CustomViewTarget";

    /* renamed from: g */
    @IdRes
    public static final int f151905g = C5400R.id.glide_custom_view_target_tag;

    /* renamed from: a */
    public final b f151906a;

    /* renamed from: b */
    public final T f151907b;

    /* renamed from: c */
    @Nullable
    public View.OnAttachStateChangeListener f151908c;

    /* renamed from: d */
    public boolean f151909d;

    /* renamed from: e */
    public boolean f151910e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.f$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC41853f.this.m169252q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC41853f.this.m169251p();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: z3.f$b */
    public static final class b {

        /* renamed from: e */
        public static final int f151912e = 0;

        /* renamed from: f */
        @Nullable
        @VisibleForTesting
        public static Integer f151913f;

        /* renamed from: a */
        public final View f151914a;

        /* renamed from: b */
        public final List<InterfaceC41862o> f151915b = new ArrayList();

        /* renamed from: c */
        public boolean f151916c;

        /* renamed from: d */
        @Nullable
        public a f151917d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: z3.f$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<b> f151918a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC41853f.f151904f, 2)) {
                    Log.v(AbstractC41853f.f151904f, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f151918a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m169256a();
                return true;
            }

            public a(@NonNull b bVar) {
                this.f151918a = new WeakReference<>(bVar);
            }
        }

        /* renamed from: c */
        public static int m169255c(@NonNull Context context) {
            if (f151913f == null) {
                Display defaultDisplay = ((WindowManager) C3114l.m5082d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f151913f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f151913f.intValue();
        }

        /* renamed from: a */
        public void m169256a() {
            if (this.f151915b.isEmpty()) {
                return;
            }
            int iM169261g = m169261g();
            int iM169260f = m169260f();
            if (m169263i(iM169261g, iM169260f)) {
                m169264j(iM169261g, iM169260f);
                m169257b();
            }
        }

        /* renamed from: b */
        public void m169257b() {
            ViewTreeObserver viewTreeObserver = this.f151914a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f151917d);
            }
            this.f151917d = null;
            this.f151915b.clear();
        }

        /* renamed from: e */
        public final int m169259e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f151916c && this.f151914a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f151914a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC41853f.f151904f, 4)) {
                Log.i(AbstractC41853f.f151904f, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m169255c(this.f151914a.getContext());
        }

        /* renamed from: f */
        public final int m169260f() {
            int paddingTop = this.f151914a.getPaddingTop() + this.f151914a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f151914a.getLayoutParams();
            return m169259e(this.f151914a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m169261g() {
            int paddingLeft = this.f151914a.getPaddingLeft() + this.f151914a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f151914a.getLayoutParams();
            return m169259e(this.f151914a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m169262h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        /* renamed from: j */
        public final void m169264j(int i11, int i12) {
            Iterator it = new ArrayList(this.f151915b).iterator();
            while (it.hasNext()) {
                ((InterfaceC41862o) it.next()).mo5111d(i11, i12);
            }
        }

        /* renamed from: k */
        public void m169265k(@NonNull InterfaceC41862o interfaceC41862o) {
            this.f151915b.remove(interfaceC41862o);
        }

        public b(@NonNull View view) {
            this.f151914a = view;
        }

        /* renamed from: d */
        public void m169258d(@NonNull InterfaceC41862o interfaceC41862o) {
            int iM169261g = m169261g();
            int iM169260f = m169260f();
            if (m169263i(iM169261g, iM169260f)) {
                interfaceC41862o.mo5111d(iM169261g, iM169260f);
                return;
            }
            if (!this.f151915b.contains(interfaceC41862o)) {
                this.f151915b.add(interfaceC41862o);
            }
            if (this.f151917d == null) {
                ViewTreeObserver viewTreeObserver = this.f151914a.getViewTreeObserver();
                a aVar = new a(this);
                this.f151917d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* renamed from: i */
        public final boolean m169263i(int i11, int i12) {
            if (m169262h(i11) && m169262h(i12)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: l */
    public abstract void mo5113l(@Nullable Drawable drawable);

    @Nullable
    /* renamed from: c */
    private Object m169244c() {
        return this.f151907b.getTag(f151905g);
    }

    /* renamed from: j */
    private void m169245j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f151908c;
        if (onAttachStateChangeListener == null || this.f151910e) {
            return;
        }
        this.f151907b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f151910e = true;
    }

    /* renamed from: k */
    private void m169246k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f151908c;
        if (onAttachStateChangeListener == null || !this.f151910e) {
            return;
        }
        this.f151907b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f151910e = false;
    }

    /* renamed from: r */
    private void m169247r(@Nullable Object obj) {
        this.f151907b.setTag(f151905g, obj);
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC41853f<T, Z> m169248a() {
        if (this.f151908c != null) {
            return this;
        }
        this.f151908c = new a();
        m169245j();
        return this;
    }

    @NonNull
    /* renamed from: d */
    public final T m169249d() {
        return this.f151907b;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: f */
    public final void mo17499f(@Nullable Drawable drawable) {
        this.f151906a.m169257b();
        mo5113l(drawable);
        if (this.f151909d) {
            return;
        }
        m169246k();
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: g */
    public final void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
        this.f151906a.m169258d(interfaceC41862o);
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: h */
    public final void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
        this.f151906a.m169265k(interfaceC41862o);
    }

    @NonNull
    /* renamed from: t */
    public final AbstractC41853f<T, Z> m169254t() {
        this.f151906a.f151916c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f151907b;
    }

    public AbstractC41853f(@NonNull T t11) {
        this.f151907b = (T) C3114l.m5082d(t11);
        this.f151906a = new b(t11);
    }

    @Override // p1144z3.InterfaceC41863p
    @Nullable
    /* renamed from: e */
    public final InterfaceC5573e mo17498e() {
        Object objM169244c = m169244c();
        if (objM169244c != null) {
            if (objM169244c instanceof InterfaceC5573e) {
                return (InterfaceC5573e) objM169244c;
            }
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: i */
    public final void mo17502i(@Nullable Drawable drawable) {
        m169245j();
        m169250m(drawable);
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: n */
    public final void mo17503n(@Nullable InterfaceC5573e interfaceC5573e) {
        m169247r(interfaceC5573e);
    }

    /* renamed from: p */
    public final void m169251p() {
        InterfaceC5573e interfaceC5573eMo17498e = mo17498e();
        if (interfaceC5573eMo17498e != null) {
            this.f151909d = true;
            interfaceC5573eMo17498e.clear();
            this.f151909d = false;
        }
    }

    /* renamed from: q */
    public final void m169252q() {
        InterfaceC5573e interfaceC5573eMo17498e = mo17498e();
        if (interfaceC5573eMo17498e != null && interfaceC5573eMo17498e.mo18236e()) {
            interfaceC5573eMo17498e.mo18239h();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
    }

    /* renamed from: m */
    public void m169250m(@Nullable Drawable drawable) {
    }

    @Deprecated
    /* renamed from: s */
    public final AbstractC41853f<T, Z> m169253s(@IdRes int i11) {
        return this;
    }
}
