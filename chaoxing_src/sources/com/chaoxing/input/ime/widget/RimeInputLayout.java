package com.chaoxing.input.ime.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.C7636j;
import p682jd.C35136b;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RimeInputLayout extends LinearLayout {

    /* renamed from: m */
    public static final int f24678m = 387;

    /* renamed from: n */
    public static final int f24679n = 20;

    /* renamed from: o */
    public static final String f24680o = "keyboard_height";

    /* renamed from: a */
    public int f24681a;

    /* renamed from: b */
    public int f24682b;

    /* renamed from: c */
    public int f24683c;

    /* renamed from: d */
    public int f24684d;

    /* renamed from: e */
    public int f24685e;

    /* renamed from: f */
    public int f24686f;

    /* renamed from: g */
    public View f24687g;

    /* renamed from: h */
    public View f24688h;

    /* renamed from: i */
    public boolean f24689i;

    /* renamed from: j */
    public boolean f24690j;

    /* renamed from: k */
    public boolean f24691k;

    /* renamed from: l */
    public InterfaceC7635a f24692l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.widget.RimeInputLayout$a */
    public interface InterfaceC7635a {
        /* renamed from: a */
        void m28742a(boolean z11);
    }

    public RimeInputLayout(Context context) {
        super(context);
        this.f24682b = Integer.MIN_VALUE;
        this.f24690j = false;
        this.f24691k = false;
        m28735d(null);
    }

    /* renamed from: c */
    public final int m28734c(int i11) {
        return C35136b.m139316c(f24680o, i11);
    }

    /* renamed from: e */
    public boolean m28736e() {
        View view = this.f24688h;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: f */
    public boolean m28737f() {
        return this.f24690j;
    }

    /* renamed from: g */
    public final void m28738g() {
        C35136b.m139321h(f24680o, this.f24684d);
    }

    /* renamed from: i */
    public void m28740i() {
        View view = this.f24687g;
        if (view == null) {
            return;
        }
        view.requestFocus();
        this.f24687g.requestFocusFromTouch();
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f24687g, 1);
        }
    }

    /* renamed from: j */
    public final void m28741j() {
        if (this.f24688h == null) {
            return;
        }
        if (this.f24684d == 0) {
            this.f24684d = m28734c(this.f24683c);
        }
        ViewGroup.LayoutParams layoutParams = this.f24688h.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.f24684d;
            this.f24688h.setLayoutParams(layoutParams);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (!this.f24689i) {
            super.onMeasure(i11, i12);
            return;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size > this.f24682b && C7636j.m28743l().m28755o()) {
            this.f24682b = size;
        }
        int i13 = this.f24682b - size;
        if (i13 > this.f24681a) {
            if (this.f24684d != i13) {
                this.f24684d = i13;
                m28738g();
            }
            this.f24690j = true;
            View view = this.f24688h;
            if (view != null && view.getVisibility() == 0) {
                this.f24688h.setVisibility(8);
            }
        } else {
            this.f24690j = false;
            if (this.f24691k) {
                this.f24691k = false;
                View view2 = this.f24688h;
                if (view2 != null && view2.getVisibility() == 8) {
                    m28741j();
                    this.f24688h.setVisibility(0);
                    forceLayout();
                }
            }
        }
        super.onMeasure(i11, i12);
    }

    public void setDefaultKeyboardHeight(int i11) {
        if (this.f24683c != i11) {
            this.f24683c = i11;
        }
    }

    public void setEnableCustomKeyboard(boolean z11) {
        this.f24689i = z11;
    }

    public void setMinKeyboardHeight(int i11) {
        if (this.f24681a != i11) {
            this.f24681a = i11;
        }
    }

    public void setOnKeyboardChangeListener(InterfaceC7635a interfaceC7635a) {
        this.f24692l = interfaceC7635a;
    }

    /* renamed from: a */
    public void m28732a() {
        if (m28736e()) {
            this.f24688h.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m28733b() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    /* renamed from: d */
    public final void m28735d(AttributeSet attributeSet) {
        int iM139326a = C35137c.m139326a(getContext(), 387.0f);
        int iM139326a2 = C35137c.m139326a(getContext(), 20.0f);
        this.f24685e = -1;
        this.f24686f = -1;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C7611R.styleable.RimeInputLayout);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C7611R.styleable.RimeInputLayout_ril_default_keyboard_height, iM139326a);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C7611R.styleable.RimeInputLayout_ril_min_keyboard_height, iM139326a2);
        this.f24685e = typedArrayObtainStyledAttributes.getResourceId(C7611R.styleable.RimeInputLayout_ril_input_pane, this.f24685e);
        this.f24686f = typedArrayObtainStyledAttributes.getResourceId(C7611R.styleable.RimeInputLayout_ril_input_pane, this.f24686f);
        typedArrayObtainStyledAttributes.recycle();
        setDefaultKeyboardHeight(dimensionPixelOffset);
        setMinKeyboardHeight(dimensionPixelOffset2);
        if (this.f24681a == 0) {
            this.f24681a = 300;
        }
    }

    /* renamed from: h */
    public void m28739h() {
        if (m28737f()) {
            this.f24691k = true;
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 2);
                return;
            }
            return;
        }
        m28741j();
        this.f24688h.setVisibility(0);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f24685e;
        if (i11 != -1) {
            this.f24687g = findViewById(i11);
        }
        int i12 = this.f24686f;
        if (i12 != -1) {
            this.f24688h = findViewById(i12);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i13 > 0 && (i11 > i13 || i11 < i13)) {
            this.f24681a = 300;
            this.f24682b = Integer.MIN_VALUE;
        } else if (this.f24689i) {
            C7636j.m28743l().m28761u(this, this.f24690j);
            InterfaceC7635a interfaceC7635a = this.f24692l;
            if (interfaceC7635a != null) {
                interfaceC7635a.m28742a(this.f24690j);
            }
        }
    }

    public RimeInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24682b = Integer.MIN_VALUE;
        this.f24690j = false;
        this.f24691k = false;
        m28735d(attributeSet);
    }

    public RimeInputLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24682b = Integer.MIN_VALUE;
        this.f24690j = false;
        this.f24691k = false;
        setOrientation(1);
        m28735d(attributeSet);
    }
}
