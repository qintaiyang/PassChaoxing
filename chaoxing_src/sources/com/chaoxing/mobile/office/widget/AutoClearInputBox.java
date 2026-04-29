package com.chaoxing.mobile.office.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AutoClearInputBox extends AppCompatEditText implements View.OnFocusChangeListener, TextWatcher {

    /* renamed from: a */
    public Drawable f74039a;

    /* renamed from: b */
    public boolean f74040b;

    /* renamed from: c */
    public boolean f74041c;

    /* renamed from: d */
    public boolean f74042d;

    /* renamed from: e */
    public InterfaceC20162a f74043e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.AutoClearInputBox$a */
    public interface InterfaceC20162a {
        /* renamed from: a */
        void m79646a(CharSequence charSequence);
    }

    public AutoClearInputBox(Context context) {
        this(context, null);
        m79642b();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v11, boolean hasFocus) {
        this.f74040b = hasFocus;
        if (!hasFocus || getText() == null) {
            setClearIconVisible(false);
        } else {
            setClearIconVisible(getText().length() > 0);
        }
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int count, int after) {
        if (this.f74040b) {
            setClearIconVisible(s11.length() > 0);
            InterfaceC20162a interfaceC20162a = this.f74043e;
            if (interfaceC20162a != null) {
                interfaceC20162a.m79646a(s11);
            }
        }
    }

    public void setClearDrawable(Drawable drawable) {
        this.f74039a = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f74039a.getIntrinsicHeight());
    }

    public void setClearIconVisible(boolean visible) {
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], (this.f74042d || !visible) ? null : this.f74039a, getCompoundDrawables()[3]);
    }

    public void setInputFilters(int length) {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(length)});
    }

    public void setOnEditorTextChangedListener(InterfaceC20162a onEditorTextChangedListener) {
        this.f74043e = onEditorTextChangedListener;
    }

    public void setViewMode(boolean viewer) {
        this.f74042d = viewer;
    }

    public AutoClearInputBox(Context context, AttributeSet attrs) {
        this(context, attrs, R.attr.editTextStyle);
        m79642b();
    }

    /* renamed from: b */
    private void m79642b() {
        Drawable drawable = getCompoundDrawables()[2];
        this.f74039a = drawable;
        if (drawable == null) {
            this.f74039a = getResources().getDrawable(C8207R.drawable.edit_clear_icon);
        }
        Drawable drawable2 = this.f74039a;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f74039a.getIntrinsicHeight());
        setClearIconVisible(false);
        setOnFocusChangeListener(this);
        addTextChangedListener(this);
        m79643c();
    }

    /* renamed from: c */
    public final void m79643c() {
        setSingleLine();
    }

    /* renamed from: d */
    public void m79644d() {
        setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    /* renamed from: e */
    public void m79645e(boolean singleLine) {
        setSingleLine(singleLine);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (changed && this.f74041c && getText() != null) {
            String string = getText().toString();
            if (!TextUtils.isEmpty(string)) {
                setSelection(string.length());
            }
            this.f74041c = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 1 && getCompoundDrawables()[2] != null && event.getX() > getWidth() - getTotalPaddingRight() && event.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        return super.onTouchEvent(event);
    }

    public AutoClearInputBox(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f74041c = true;
        m79642b();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }
}
