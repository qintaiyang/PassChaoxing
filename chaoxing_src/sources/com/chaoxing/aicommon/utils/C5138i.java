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
import com.chaoxing.aivoicecore.C5420R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5138i {

    /* renamed from: b */
    public static b f15106b;

    /* renamed from: a */
    public final Toast f15107a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.i$b */
    public static class b {

        /* renamed from: a */
        @LayoutRes
        public final int f15108a;

        /* renamed from: b */
        public final int f15109b;

        /* renamed from: c */
        public final int f15110c;

        /* renamed from: d */
        public final int f15111d;

        /* renamed from: e */
        public final int f15112e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicommon.utils.i$b$a */
        public static class a {

            /* renamed from: c */
            public int f15115c;

            /* renamed from: a */
            @LayoutRes
            public int f15113a = C5420R.layout.cxai_widget_toast_view;

            /* renamed from: b */
            public int f15114b = 80;

            /* renamed from: d */
            public int f15116d = 160;

            /* renamed from: e */
            public int f15117e = 0;

            /* renamed from: a */
            public a m15615a(int duration) {
                this.f15117e = duration;
                return this;
            }

            /* renamed from: b */
            public a m15616b(int gravity) {
                this.f15114b = gravity;
                return this;
            }

            /* renamed from: c */
            public a m15617c(int toastView) {
                this.f15113a = toastView;
                return this;
            }

            /* renamed from: d */
            public void m15618d() {
                b unused = C5138i.f15106b = new b(this);
            }

            /* renamed from: e */
            public a m15619e(int xOffset) {
                this.f15115c = xOffset;
                return this;
            }

            /* renamed from: f */
            public a m15620f(int yOffset) {
                this.f15116d = yOffset;
                return this;
            }
        }

        public b(a builder) {
            this.f15108a = builder.f15113a;
            this.f15109b = builder.f15114b;
            this.f15110c = builder.f15115c;
            this.f15111d = builder.f15116d;
            this.f15112e = builder.f15117e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.aicommon.utils.i$c */
    public @interface c {
    }

    /* renamed from: j */
    public static C5138i m15596j(Context context, @StringRes int resId) {
        return new C5138i(context).m15611p(resId);
    }

    /* renamed from: k */
    public static C5138i m15597k(Context context, CharSequence text) {
        return new C5138i(context).m15612q(text);
    }

    /* renamed from: l */
    public static b.a m15598l() {
        return new b.a();
    }

    /* renamed from: t */
    public static C5138i m15599t(@NonNull Context context) {
        return new C5138i(context);
    }

    /* renamed from: b */
    public void m15600b() {
        this.f15107a.cancel();
    }

    /* renamed from: c */
    public int m15601c() {
        return this.f15107a.getDuration();
    }

    /* renamed from: d */
    public int m15602d() {
        return this.f15107a.getGravity();
    }

    /* renamed from: e */
    public float m15603e() {
        return this.f15107a.getHorizontalMargin();
    }

    /* renamed from: f */
    public float m15604f() {
        return this.f15107a.getVerticalMargin();
    }

    /* renamed from: g */
    public View m15605g() {
        return this.f15107a.getView();
    }

    /* renamed from: h */
    public int m15606h() {
        return this.f15107a.getXOffset();
    }

    /* renamed from: i */
    public int m15607i() {
        return this.f15107a.getYOffset();
    }

    /* renamed from: m */
    public C5138i m15608m(int duration) {
        this.f15107a.setDuration(duration);
        return this;
    }

    /* renamed from: n */
    public C5138i m15609n(int gravity, int xOffset, int yOffset) {
        this.f15107a.setGravity(gravity, xOffset, yOffset);
        return this;
    }

    /* renamed from: o */
    public C5138i m15610o(float horizontalMargin, float verticalMargin) {
        this.f15107a.setMargin(horizontalMargin, verticalMargin);
        return this;
    }

    /* renamed from: p */
    public C5138i m15611p(@StringRes int resId) {
        View view = this.f15107a.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(resId);
            return this;
        }
        this.f15107a.setText(resId);
        return this;
    }

    /* renamed from: q */
    public C5138i m15612q(CharSequence text) {
        View view = this.f15107a.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(text);
            return this;
        }
        this.f15107a.setText(text);
        return this;
    }

    /* renamed from: r */
    public C5138i m15613r(ToastView view) {
        this.f15107a.setView(view);
        return this;
    }

    /* renamed from: s */
    public void m15614s() {
        this.f15107a.show();
    }

    static {
        m15598l().m15618d();
    }

    public C5138i(Context context) {
        Toast toast;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            toast = Toast.makeText(context, "", f15106b.f15112e);
        } else {
            toast = new Toast(context);
            toast.setView(LayoutInflater.from(context).inflate(f15106b.f15108a, (ViewGroup) null));
        }
        toast.setGravity(f15106b.f15109b, (int) TypedValue.applyDimension(1, r1.f15110c, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, f15106b.f15111d, context.getResources().getDisplayMetrics()));
        toast.setDuration(f15106b.f15112e);
        this.f15107a = toast;
    }
}
