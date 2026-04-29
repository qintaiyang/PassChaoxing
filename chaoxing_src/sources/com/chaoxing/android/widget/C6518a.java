package com.chaoxing.android.widget;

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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6518a {

    /* renamed from: d */
    public static b f20042d;

    /* renamed from: a */
    public final Context f20043a;

    /* renamed from: b */
    public final Toast f20044b;

    /* renamed from: c */
    public CharSequence f20045c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.widget.a$b */
    public static class b {

        /* renamed from: a */
        @LayoutRes
        public final int f20046a;

        /* renamed from: b */
        public final int f20047b;

        /* renamed from: c */
        public final int f20048c;

        /* renamed from: d */
        public final int f20049d;

        /* renamed from: e */
        public final int f20050e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.widget.a$b$a */
        public static class a {

            /* renamed from: c */
            public int f20053c;

            /* renamed from: a */
            @LayoutRes
            public int f20051a = C6517R.layout.cx_widget_toast_view;

            /* renamed from: b */
            public int f20052b = 80;

            /* renamed from: d */
            public int f20054d = 160;

            /* renamed from: e */
            public int f20055e = 0;

            /* renamed from: a */
            public a m23624a(int i11) {
                this.f20055e = i11;
                return this;
            }

            /* renamed from: b */
            public a m23625b(int i11) {
                this.f20052b = i11;
                return this;
            }

            /* renamed from: c */
            public a m23626c(int i11) {
                this.f20051a = i11;
                return this;
            }

            /* renamed from: d */
            public void m23627d() {
                b unused = C6518a.f20042d = new b(this);
            }

            /* renamed from: e */
            public a m23628e(int i11) {
                this.f20053c = i11;
                return this;
            }

            /* renamed from: f */
            public a m23629f(int i11) {
                this.f20054d = i11;
                return this;
            }
        }

        public b(a aVar) {
            this.f20046a = aVar.f20051a;
            this.f20047b = aVar.f20052b;
            this.f20048c = aVar.f20053c;
            this.f20049d = aVar.f20054d;
            this.f20050e = aVar.f20055e;
        }
    }

    /* renamed from: j */
    public static C6518a m23605j(Context context, @StringRes int i11) {
        return new C6518a(context).m23620p(i11);
    }

    /* renamed from: k */
    public static C6518a m23606k(Context context, CharSequence charSequence) {
        return new C6518a(context).m23621q(charSequence);
    }

    /* renamed from: l */
    public static b.a m23607l() {
        return new b.a();
    }

    /* renamed from: t */
    public static C6518a m23608t(@NonNull Context context) {
        return new C6518a(context);
    }

    /* renamed from: b */
    public void m23609b() {
        this.f20044b.cancel();
    }

    /* renamed from: c */
    public int m23610c() {
        return this.f20044b.getDuration();
    }

    /* renamed from: d */
    public int m23611d() {
        return this.f20044b.getGravity();
    }

    /* renamed from: e */
    public float m23612e() {
        return this.f20044b.getHorizontalMargin();
    }

    /* renamed from: f */
    public float m23613f() {
        return this.f20044b.getVerticalMargin();
    }

    /* renamed from: g */
    public View m23614g() {
        return this.f20044b.getView();
    }

    /* renamed from: h */
    public int m23615h() {
        return this.f20044b.getXOffset();
    }

    /* renamed from: i */
    public int m23616i() {
        return this.f20044b.getYOffset();
    }

    /* renamed from: m */
    public C6518a m23617m(int i11) {
        this.f20044b.setDuration(i11);
        return this;
    }

    /* renamed from: n */
    public C6518a m23618n(int i11, int i12, int i13) {
        this.f20044b.setGravity(i11, i12, i13);
        return this;
    }

    /* renamed from: o */
    public C6518a m23619o(float f11, float f12) {
        this.f20044b.setMargin(f11, f12);
        return this;
    }

    /* renamed from: p */
    public C6518a m23620p(@StringRes int i11) {
        this.f20045c = this.f20043a.getString(i11);
        View view = this.f20044b.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(i11);
            return this;
        }
        this.f20044b.setText(i11);
        return this;
    }

    /* renamed from: q */
    public C6518a m23621q(CharSequence charSequence) {
        this.f20045c = charSequence;
        View view = this.f20044b.getView();
        if (view instanceof ToastView) {
            ((ToastView) view).setText(charSequence);
            return this;
        }
        this.f20044b.setText(charSequence);
        return this;
    }

    /* renamed from: r */
    public C6518a m23622r(ToastView toastView) {
        this.f20044b.setView(toastView);
        return this;
    }

    /* renamed from: s */
    public void m23623s() {
        CharSequence charSequence = this.f20045c;
        if (charSequence == null || charSequence.toString().trim().isEmpty()) {
            return;
        }
        this.f20044b.show();
    }

    static {
        m23607l().m23627d();
    }

    public C6518a(Context context) {
        Toast toast;
        this.f20043a = context;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            toast = Toast.makeText(context, "", f20042d.f20050e);
        } else {
            toast = new Toast(context);
            toast.setView(LayoutInflater.from(context).inflate(f20042d.f20046a, (ViewGroup) null));
        }
        toast.setGravity(f20042d.f20047b, (int) TypedValue.applyDimension(1, r1.f20048c, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, f20042d.f20049d, context.getResources().getDisplayMetrics()));
        toast.setDuration(f20042d.f20050e);
        this.f20044b = toast;
    }
}
