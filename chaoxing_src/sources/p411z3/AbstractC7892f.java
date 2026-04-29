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
import androidx.annotation.IdRes;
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
/* renamed from: z3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7892f<T extends View, Z> implements InterfaceC7902p<Z> {

    /* renamed from: f */
    public static final String f24630f = "CustomViewTarget";

    /* renamed from: g */
    @IdRes
    public static final int f24631g = C4874R.id.glide_custom_view_target_tag;

    /* renamed from: a */
    public final b f24632a;

    /* renamed from: b */
    public final T f24633b;

    /* renamed from: c */
    @Nullable
    public View.OnAttachStateChangeListener f24634c;

    /* renamed from: d */
    public boolean f24635d;

    /* renamed from: e */
    public boolean f24636e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.f$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC7892f.this.m26066q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC7892f.this.m26065p();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: z3.f$b */
    public static final class b {

        /* renamed from: e */
        public static final int f24638e = 0;

        /* renamed from: f */
        @Nullable
        @VisibleForTesting
        public static Integer f24639f;

        /* renamed from: a */
        public final View f24640a;

        /* renamed from: b */
        public final List<InterfaceC7901o> f24641b = new ArrayList();

        /* renamed from: c */
        public boolean f24642c;

        /* renamed from: d */
        @Nullable
        public a f24643d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: z3.f$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference<b> f24644a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC7892f.f24630f, 2)) {
                    Log.v(AbstractC7892f.f24630f, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f24644a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.m26070a();
                return true;
            }

            public a(@NonNull b bVar) {
                this.f24644a = new WeakReference<>(bVar);
            }
        }

        /* renamed from: c */
        public static int m26069c(@NonNull Context context) {
            if (f24639f == null) {
                Display defaultDisplay = ((WindowManager) C2669l.m2151d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f24639f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f24639f.intValue();
        }

        /* renamed from: a */
        public void m26070a() {
            if (this.f24641b.isEmpty()) {
                return;
            }
            int iM26075g = m26075g();
            int iM26074f = m26074f();
            if (m26077i(iM26075g, iM26074f)) {
                m26078j(iM26075g, iM26074f);
                m26071b();
            }
        }

        /* renamed from: b */
        public void m26071b() {
            ViewTreeObserver viewTreeObserver = this.f24640a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f24643d);
            }
            this.f24643d = null;
            this.f24641b.clear();
        }

        /* renamed from: e */
        public final int m26073e(int i9, int i10, int i11) {
            int i12 = i10 - i11;
            if (i12 > 0) {
                return i12;
            }
            if (this.f24642c && this.f24640a.isLayoutRequested()) {
                return 0;
            }
            int i13 = i9 - i11;
            if (i13 > 0) {
                return i13;
            }
            if (this.f24640a.isLayoutRequested() || i10 != -2) {
                return 0;
            }
            if (Log.isLoggable(AbstractC7892f.f24630f, 4)) {
                Log.i(AbstractC7892f.f24630f, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m26069c(this.f24640a.getContext());
        }

        /* renamed from: f */
        public final int m26074f() {
            int paddingTop = this.f24640a.getPaddingTop() + this.f24640a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f24640a.getLayoutParams();
            return m26073e(this.f24640a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m26075g() {
            int paddingLeft = this.f24640a.getPaddingLeft() + this.f24640a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f24640a.getLayoutParams();
            return m26073e(this.f24640a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m26076h(int i9) {
            return i9 > 0 || i9 == Integer.MIN_VALUE;
        }

        /* renamed from: j */
        public final void m26078j(int i9, int i10) {
            Iterator it = new ArrayList(this.f24641b).iterator();
            while (it.hasNext()) {
                ((InterfaceC7901o) it.next()).mo2180d(i9, i10);
            }
        }

        /* renamed from: k */
        public void m26079k(@NonNull InterfaceC7901o interfaceC7901o) {
            this.f24641b.remove(interfaceC7901o);
        }

        public b(@NonNull View view) {
            this.f24640a = view;
        }

        /* renamed from: d */
        public void m26072d(@NonNull InterfaceC7901o interfaceC7901o) {
            int iM26075g = m26075g();
            int iM26074f = m26074f();
            if (m26077i(iM26075g, iM26074f)) {
                interfaceC7901o.mo2180d(iM26075g, iM26074f);
                return;
            }
            if (!this.f24641b.contains(interfaceC7901o)) {
                this.f24641b.add(interfaceC7901o);
            }
            if (this.f24643d == null) {
                ViewTreeObserver viewTreeObserver = this.f24640a.getViewTreeObserver();
                a aVar = new a(this);
                this.f24643d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* renamed from: i */
        public final boolean m26077i(int i9, int i10) {
            if (m26076h(i9) && m26076h(i10)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: l */
    public abstract void mo2182l(@Nullable Drawable drawable);

    @Nullable
    /* renamed from: c */
    private Object m26058c() {
        return this.f24633b.getTag(f24631g);
    }

    /* renamed from: j */
    private void m26059j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f24634c;
        if (onAttachStateChangeListener == null || this.f24636e) {
            return;
        }
        this.f24633b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f24636e = true;
    }

    /* renamed from: k */
    private void m26060k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f24634c;
        if (onAttachStateChangeListener == null || !this.f24636e) {
            return;
        }
        this.f24633b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f24636e = false;
    }

    /* renamed from: r */
    private void m26061r(@Nullable Object obj) {
        this.f24633b.setTag(f24631g, obj);
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC7892f<T, Z> m26062a() {
        if (this.f24634c != null) {
            return this;
        }
        this.f24634c = new a();
        m26059j();
        return this;
    }

    @NonNull
    /* renamed from: d */
    public final T m26063d() {
        return this.f24633b;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: f */
    public final void mo14229f(@Nullable Drawable drawable) {
        this.f24632a.m26071b();
        mo2182l(drawable);
        if (this.f24635d) {
            return;
        }
        m26060k();
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: g */
    public final void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
        this.f24632a.m26072d(interfaceC7901o);
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: h */
    public final void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
        this.f24632a.m26079k(interfaceC7901o);
    }

    @NonNull
    /* renamed from: t */
    public final AbstractC7892f<T, Z> m26068t() {
        this.f24632a.f24642c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f24633b;
    }

    public AbstractC7892f(@NonNull T t9) {
        this.f24633b = (T) C2669l.m2151d(t9);
        this.f24632a = new b(t9);
    }

    @Override // p411z3.InterfaceC7902p
    @Nullable
    /* renamed from: e */
    public final InterfaceC5047e mo14228e() {
        Object objM26058c = m26058c();
        if (objM26058c != null) {
            if (objM26058c instanceof InterfaceC5047e) {
                return (InterfaceC5047e) objM26058c;
            }
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: i */
    public final void mo14232i(@Nullable Drawable drawable) {
        m26059j();
        m26064m(drawable);
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: n */
    public final void mo14233n(@Nullable InterfaceC5047e interfaceC5047e) {
        m26061r(interfaceC5047e);
    }

    /* renamed from: p */
    public final void m26065p() {
        InterfaceC5047e interfaceC5047eMo14228e = mo14228e();
        if (interfaceC5047eMo14228e != null) {
            this.f24635d = true;
            interfaceC5047eMo14228e.clear();
            this.f24635d = false;
        }
    }

    /* renamed from: q */
    public final void m26066q() {
        InterfaceC5047e interfaceC5047eMo14228e = mo14228e();
        if (interfaceC5047eMo14228e != null && interfaceC5047eMo14228e.mo14966e()) {
            interfaceC5047eMo14228e.mo14969h();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
    }

    /* renamed from: m */
    public void m26064m(@Nullable Drawable drawable) {
    }

    @Deprecated
    /* renamed from: s */
    public final AbstractC7892f<T, Z> m26067s(@IdRes int i9) {
        return this;
    }
}
