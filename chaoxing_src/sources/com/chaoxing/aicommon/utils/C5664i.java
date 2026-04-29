package com.chaoxing.aicommon.utils;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.chaoxing.aivoicecore.C5946R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5664i {

    /* renamed from: b */
    public static b f16833b;

    /* renamed from: a */
    public final Toast f16834a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.i$b */
    public static class b {

        /* renamed from: a */
        @LayoutRes
        public final int f16835a;

        /* renamed from: b */
        public final int f16836b;

        /* renamed from: c */
        public final int f16837c;

        /* renamed from: d */
        public final int f16838d;

        /* renamed from: e */
        public final int f16839e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicommon.utils.i$b$a */
        public static class a {

            /* renamed from: c */
            public int f16842c;

            /* renamed from: a */
            @LayoutRes
            public int f16840a = C5946R.layout.cxai_widget_toast_view;

            /* renamed from: b */
            public int f16841b = 80;

            /* renamed from: d */
            public int f16843d = 160;

            /* renamed from: e */
            public int f16844e = 0;

            /* renamed from: a */
            public a m18875a(int duration) {
                this.f16844e = duration;
                return this;
            }

            /* renamed from: b */
            public a m18876b(int gravity) {
                this.f16841b = gravity;
                return this;
            }

            /* renamed from: c */
            public a m18877c(int toastView) {
                this.f16840a = toastView;
                return this;
            }

            /* renamed from: d */
            public void m18878d() {
                b unused = C5664i.f16833b = new b(this);
            }

            /* renamed from: e */
            public a m18879e(int xOffset) {
                this.f16842c = xOffset;
                return this;
            }

            /* renamed from: f */
            public a m18880f(int yOffset) {
                this.f16843d = yOffset;
                return this;
            }
        }

        public b(a builder) {
            this.f16835a = builder.f16840a;
            this.f16836b = builder.f16841b;
            this.f16837c = builder.f16842c;
            this.f16838d = builder.f16843d;
            this.f16839e = builder.f16844e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.aicommon.utils.i$c */
    public @interface c {
    }

    /* renamed from: j */
    public static C5664i m18856j(Context context, @StringRes int resId) {
        return new C5664i(context).m18871p(resId);
    }

    /* renamed from: k */
    public static C5664i m18857k(Context context, CharSequence text) {
        return new C5664i(context).m18872q(text);
    }

    /* renamed from: l */
    public static b.a m18858l() {
        return new b.a();
    }

    /* renamed from: t */
    public static C5664i m18859t(@NonNull Context context) {
        return new C5664i(context);
    }

    /* renamed from: b */
    public void m18860b() {
        this.f16834a.cancel();
    }

    /* renamed from: c */
    public int m18861c() {
        return this.f16834a.getDuration();
    }

    /* renamed from: d */
    public int m18862d() {
        return this.f16834a.getGravity();
    }

    /* renamed from: e */
    public float m18863e() {
        return this.f16834a.getHorizontalMargin();
    }

    /* renamed from: f */
    public float m18864f() {
        return this.f16834a.getVerticalMargin();
    }

    /* renamed from: g */
    public View m18865g() {
        return this.f16834a.getView();
    }

    /* renamed from: h */
    public int m18866h() {
        return this.f16834a.getXOffset();
    }

    /* renamed from: i */
    public int m18867i() {
        return this.f16834a.getYOffset();
    }

    /* renamed from: m */
    public C5664i m18868m(int duration) {
        this.f16834a.setDuration(duration);
        return this;
    }

    /* renamed from: n */
    public C5664i m18869n(int gravity, int xOffset, int yOffset) {
        this.f16834a.setGravity(gravity, xOffset, yOffset);
        return this;
    }

    /* renamed from: o */
    public C5664i m18870o(float horizontalMargin, float verticalMargin) {
        this.f16834a.setMargin(horizontalMargin, verticalMargin);
        return this;
    }

    /* renamed from: p */
    public C5664i m18871p(@StringRes int resId) {
        View view = this.f16834a.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(resId);
            return this;
        }
        this.f16834a.setText(resId);
        return this;
    }

    /* renamed from: q */
    public C5664i m18872q(CharSequence text) {
        View view = this.f16834a.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(text);
            return this;
        }
        this.f16834a.setText(text);
        return this;
    }

    /* renamed from: r */
    public C5664i m18873r(ToastView view) {
        this.f16834a.setView(view);
        return this;
    }

    /* renamed from: s */
    public void m18874s() {
        this.f16834a.show();
    }

    static {
        m18858l().m18878d();
    }

    public C5664i(Context context) {
        Toast toast;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            toast = Toast.makeText(context, "", f16833b.f16839e);
        } else {
            toast = new Toast(context);
            toast.setView(LayoutInflater.from(context).inflate(f16833b.f16835a, (ViewGroup) null));
        }
        toast.setGravity(f16833b.f16836b, (int) TypedValue.applyDimension(1, r1.f16837c, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, f16833b.f16838d, context.getResources().getDisplayMetrics()));
        toast.setDuration(f16833b.f16839e);
        this.f16834a = toast;
    }
}
