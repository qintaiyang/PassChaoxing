package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import com.prolificinteractive.materialcalendarview.C29897i;
import java.util.Iterator;
import java.util.List;
import p1139yz.InterfaceC41792e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* renamed from: com.prolificinteractive.materialcalendarview.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29895g extends AppCompatCheckedTextView {

    /* renamed from: a */
    public CalendarDay f113326a;

    /* renamed from: b */
    public int f113327b;

    /* renamed from: c */
    public final int f113328c;

    /* renamed from: d */
    public Drawable f113329d;

    /* renamed from: e */
    public Drawable f113330e;

    /* renamed from: f */
    public Drawable f113331f;

    /* renamed from: g */
    public InterfaceC41792e f113332g;

    /* renamed from: h */
    public InterfaceC41792e f113333h;

    /* renamed from: i */
    public boolean f113334i;

    /* renamed from: j */
    public boolean f113335j;

    /* renamed from: k */
    public boolean f113336k;

    /* renamed from: l */
    public int f113337l;

    /* renamed from: m */
    public final Rect f113338m;

    /* renamed from: n */
    public final Rect f113339n;

    /* renamed from: c */
    public static Drawable m120961c(int i11, int i12, Rect rect) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.setExitFadeDuration(i12);
        stateListDrawable.addState(new int[]{16842912}, m120962d(i11));
        stateListDrawable.addState(new int[]{16842919}, m120963e(i11, rect));
        stateListDrawable.addState(new int[0], m120962d(0));
        return stateListDrawable;
    }

    /* renamed from: d */
    public static Drawable m120962d(int i11) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    @NonNull
    /* renamed from: f */
    public String m120966f() {
        InterfaceC41792e interfaceC41792e = this.f113333h;
        return interfaceC41792e == null ? this.f113332g.mo169064a(this.f113326a) : interfaceC41792e.mo169064a(this.f113326a);
    }

    /* renamed from: g */
    public CalendarDay m120967g() {
        return this.f113326a;
    }

    @NonNull
    /* renamed from: h */
    public String m120968h() {
        return this.f113332g.mo169064a(this.f113326a);
    }

    /* renamed from: i */
    public final void m120969i() {
        Drawable drawable = this.f113330e;
        if (drawable != null) {
            setBackgroundDrawable(drawable);
            return;
        }
        Drawable drawableM120961c = m120961c(this.f113327b, this.f113328c, this.f113339n);
        this.f113331f = drawableM120961c;
        setBackgroundDrawable(drawableM120961c);
    }

    /* renamed from: j */
    public void m120970j(Drawable drawable) {
        if (drawable == null) {
            this.f113329d = null;
        } else {
            this.f113329d = drawable.getConstantState().newDrawable(getResources());
        }
        invalidate();
    }

    /* renamed from: k */
    public void m120971k(CalendarDay calendarDay) {
        this.f113326a = calendarDay;
        setText(m120968h());
    }

    /* renamed from: l */
    public void m120972l(InterfaceC41792e interfaceC41792e) {
        InterfaceC41792e interfaceC41792e2 = this.f113333h;
        if (interfaceC41792e2 == this.f113332g) {
            interfaceC41792e2 = interfaceC41792e;
        }
        this.f113333h = interfaceC41792e2;
        if (interfaceC41792e == null) {
            interfaceC41792e = InterfaceC41792e.f151583b;
        }
        this.f113332g = interfaceC41792e;
        CharSequence text = getText();
        Object[] spans = text instanceof Spanned ? ((Spanned) text).getSpans(0, text.length(), Object.class) : null;
        SpannableString spannableString = new SpannableString(m120968h());
        if (spans != null) {
            for (Object obj : spans) {
                spannableString.setSpan(obj, 0, spannableString.length(), 33);
            }
        }
        setText(spannableString);
    }

    /* renamed from: m */
    public void m120973m(InterfaceC41792e interfaceC41792e) {
        if (interfaceC41792e == null) {
            interfaceC41792e = this.f113332g;
        }
        this.f113333h = interfaceC41792e;
        setContentDescription(m120966f());
    }

    /* renamed from: n */
    public final void m120974n() {
        boolean z11 = this.f113335j && this.f113334i && !this.f113336k;
        super.setEnabled(this.f113334i && !this.f113336k);
        boolean zM120828T = MaterialCalendarView.m120828T(this.f113337l);
        boolean z12 = MaterialCalendarView.m120829U(this.f113337l) || zM120828T;
        boolean zM120827S = MaterialCalendarView.m120827S(this.f113337l);
        boolean z13 = this.f113335j;
        if (!z13 && zM120828T) {
            z11 = true;
        }
        boolean z14 = this.f113334i;
        if (!z14 && z12) {
            z11 |= z13;
        }
        if (this.f113336k && zM120827S) {
            z11 |= z13 && z14;
        }
        if (!z13 && z11) {
            setTextColor(getTextColors().getColorForState(new int[]{-16842910}, -7829368));
        }
        setVisibility(z11 ? 0 : 4);
    }

    /* renamed from: o */
    public void m120975o(int i11) {
        this.f113327b = i11;
        m120969i();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        Drawable drawable = this.f113329d;
        if (drawable != null) {
            drawable.setBounds(this.f113338m);
            this.f113329d.setState(getDrawableState());
            this.f113329d.draw(canvas);
        }
        this.f113331f.setBounds(this.f113339n);
        super.onDraw(canvas);
    }

    /* renamed from: p */
    public void m120976p(Drawable drawable) {
        if (drawable == null) {
            this.f113330e = null;
        } else {
            this.f113330e = drawable.getConstantState().newDrawable(getResources());
        }
        m120969i();
    }

    /* renamed from: q */
    public void m120977q(int i11, boolean z11, boolean z12) {
        this.f113337l = i11;
        this.f113335j = z12;
        this.f113334i = z11;
        m120974n();
    }

    public C29895g(Context context, CalendarDay calendarDay) {
        super(context);
        this.f113327b = -7829368;
        this.f113329d = null;
        InterfaceC41792e interfaceC41792e = InterfaceC41792e.f151583b;
        this.f113332g = interfaceC41792e;
        this.f113333h = interfaceC41792e;
        this.f113334i = true;
        this.f113335j = true;
        this.f113336k = false;
        this.f113337l = 4;
        this.f113338m = new Rect();
        this.f113339n = new Rect();
        this.f113328c = getResources().getInteger(android.R.integer.config_shortAnimTime);
        m120975o(this.f113327b);
        setGravity(17);
        setTextAlignment(4);
        m120971k(calendarDay);
    }

    @TargetApi(21)
    /* renamed from: e */
    public static Drawable m120963e(int i11, Rect rect) {
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(i11), null, m120962d(-1));
        int i12 = Build.VERSION.SDK_INT;
        if (i12 == 21) {
            rippleDrawable.setBounds(rect);
        }
        if (i12 == 22) {
            int i13 = (rect.left + rect.right) / 2;
            rippleDrawable.setHotspotBounds(i13, rect.top, i13, rect.bottom);
        }
        return rippleDrawable;
    }

    /* renamed from: a */
    public void m120964a(C29897i c29897i) {
        this.f113336k = c29897i.m120980c();
        m120974n();
        m120970j(c29897i.m120981d());
        m120976p(c29897i.m120982e());
        List<C29897i.a> listM120983f = c29897i.m120983f();
        if (!listM120983f.isEmpty()) {
            String strM120968h = m120968h();
            SpannableString spannableString = new SpannableString(m120968h());
            Iterator<C29897i.a> it = listM120983f.iterator();
            while (it.hasNext()) {
                spannableString.setSpan(it.next().f113345a, 0, strM120968h.length(), 33);
            }
            setText(spannableString);
            return;
        }
        setText(m120968h());
    }

    /* renamed from: b */
    public final void m120965b(int i11, int i12) {
        int i13;
        int iMin = Math.min(i12, i11);
        int iAbs = Math.abs(i12 - i11) / 2;
        if (Build.VERSION.SDK_INT == 21) {
            i13 = iAbs / 2;
        } else {
            i13 = iAbs;
        }
        if (i11 >= i12) {
            this.f113338m.set(iAbs, 0, iMin + iAbs, i12);
            this.f113339n.set(i13, 0, iMin + i13, i12);
        } else {
            this.f113338m.set(0, iAbs, i11, iMin + iAbs);
            this.f113339n.set(0, i13, i11, iMin + i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m120965b(i13 - i11, i14 - i12);
        m120969i();
    }
}
