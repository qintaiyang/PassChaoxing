package com.chaoxing.library.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.library.C8096R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AutoClearEditText extends AppCompatEditText {

    /* renamed from: a */
    public Drawable f26571a;

    /* renamed from: b */
    public View.OnFocusChangeListener f26572b;

    /* renamed from: c */
    public View.OnFocusChangeListener f26573c;

    /* renamed from: d */
    public TextWatcher f26574d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.AutoClearEditText$a */
    public class ViewOnFocusChangeListenerC8169a implements View.OnFocusChangeListener {
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (hasFocus) {
                AutoClearEditText autoClearEditText = AutoClearEditText.this;
                autoClearEditText.setClearIconVisible(autoClearEditText.getText().length() > 0);
            } else {
                AutoClearEditText.this.setClearIconVisible(false);
            }
            if (AutoClearEditText.this.f26572b != null) {
                AutoClearEditText.this.f26572b.onFocusChange(v11, hasFocus);
            }
        }

        public ViewOnFocusChangeListenerC8169a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.AutoClearEditText$b */
    public class C8170b implements TextWatcher {
        public C8170b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            AutoClearEditText.this.setClearIconVisible(s11.length() > 0);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    public AutoClearEditText(Context context) {
        super(context);
        this.f26573c = new ViewOnFocusChangeListenerC8169a();
        this.f26574d = new C8170b();
        m31334c();
    }

    public void setClearDrawable(Drawable drawable) {
        this.f26571a = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f26571a.getIntrinsicHeight());
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener listener) {
        if (listener == this.f26573c) {
            super.setOnFocusChangeListener(listener);
        } else {
            this.f26572b = listener;
        }
    }

    /* renamed from: c */
    private void m31334c() {
        setClearDrawable(getResources().getDrawable(C8096R.mipmap.cl_ic_edit_text_clear));
        setClearIconVisible(false);
        setOnFocusChangeListener(this.f26573c);
        addTextChangedListener(this.f26574d);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (getCompoundDrawables()[2] != null && this.f26571a != null && event.getAction() == 1 && event.getX() > (getWidth() - getPaddingRight()) - this.f26571a.getIntrinsicWidth() && event.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        return super.onTouchEvent(event);
    }

    public void setClearIconVisible(boolean isVisible) {
        Drawable drawable;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable2 = compoundDrawables[0];
        Drawable drawable3 = compoundDrawables[1];
        if (isVisible) {
            drawable = this.f26571a;
        } else {
            drawable = null;
        }
        setCompoundDrawables(drawable2, drawable3, drawable, compoundDrawables[3]);
    }

    public AutoClearEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f26573c = new ViewOnFocusChangeListenerC8169a();
        this.f26574d = new C8170b();
        m31334c();
    }

    public AutoClearEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f26573c = new ViewOnFocusChangeListenerC8169a();
        this.f26574d = new C8170b();
        m31334c();
    }
}
