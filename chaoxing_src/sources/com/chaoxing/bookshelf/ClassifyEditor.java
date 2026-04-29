package com.chaoxing.bookshelf;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClassifyEditor extends AppCompatEditText {

    /* renamed from: a */
    public boolean f20326a;

    /* renamed from: b */
    public Drawable f20327b;

    /* renamed from: c */
    public Drawable f20328c;

    /* renamed from: d */
    public boolean f20329d;

    /* renamed from: e */
    public InterfaceC6576a f20330e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.ClassifyEditor$a */
    public interface InterfaceC6576a {
        /* renamed from: a */
        void m23894a(ClassifyEditor editor);

        /* renamed from: b */
        boolean m23895b(ClassifyEditor editor);
    }

    public ClassifyEditor(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.ClassifyEditor, defStyle, 0);
        typedArrayObtainStyledAttributes.recycle();
        setImeOptions(6);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.ClassifyEditor_editModeDrawable);
        this.f20327b = drawable;
        if (drawable == null) {
            this.f20327b = context.getResources().getDrawable(R.drawable.edit_text);
        }
        this.f20328c = getBackground();
    }

    /* renamed from: b */
    public void m23891b() {
        setFocusable(false);
        setFocusableInTouchMode(false);
    }

    /* renamed from: c */
    public void m23892c() {
        if (this.f20330e.m23895b(this)) {
            setDirty(false);
        }
    }

    /* renamed from: d */
    public final void m23893d() {
        if (this.f20326a) {
            setFocusable(true);
            setFocusableInTouchMode(true);
        }
    }

    @Override // android.view.View
    public boolean isDirty() {
        return this.f20329d;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return this.f20326a;
    }

    @Override // android.widget.TextView
    public void onEditorAction(int actionCode) {
        if (this.f20330e != null && (actionCode == 6 || actionCode == 2 || actionCode == 5 || actionCode == 3 || actionCode == 4)) {
            C6335d.m22919d().mo22907e("ime", "onEditorAction");
            m23892c();
        }
        super.onEditorAction(actionCode);
    }

    public void setDirty(boolean isDirty) {
        this.f20329d = isDirty;
    }

    public void setEditMode(boolean isEditMode) {
        if (isEditMode != this.f20326a) {
            this.f20326a = isEditMode;
            setBackgroundDrawable(isEditMode ? this.f20327b : this.f20328c);
            if (isEditMode) {
                return;
            }
            m23891b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        InterfaceC6576a interfaceC6576a;
        C6335d.m22919d().mo22907e("ime", "onFocusChanged");
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (!focused && this.f20326a && (interfaceC6576a = this.f20330e) != null && interfaceC6576a.m23895b(this)) {
            setDirty(false);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        C6335d.m22919d().mo22907e("ime", "onKeyPreIme");
        if (this.f20330e != null && event.getAction() == 1 && keyCode == 4) {
            if (!isDirty()) {
                this.f20330e.m23894a(this);
            } else {
                setDirty(false);
            }
        }
        return super.onKeyPreIme(keyCode, event);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        C6335d.m22919d().mo22907e("ime", "onTouchEvent");
        if (this.f20326a && event.getAction() == 1) {
            m23893d();
            setDirty(true);
        }
        return super.onTouchEvent(event);
    }

    public void setFinishedCallback(InterfaceC6576a callback) {
        C6335d.m22919d().mo22907e("ime", "setFinishedCallback");
        this.f20330e = callback;
    }

    public ClassifyEditor(Context context, AttributeSet attrs) {
        this(context, attrs, R.attr.buttonStyle);
    }

    public ClassifyEditor(Context context) {
        this(context, null);
    }
}
