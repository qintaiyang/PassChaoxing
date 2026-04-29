package com.chaoxing.input;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.input.C7615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CInputEditText extends AppCompatEditText implements InterfaceC7614c {

    /* renamed from: b */
    public static final int f24562b = 20;

    /* renamed from: c */
    public static final int f24563c = 16908333;

    /* renamed from: d */
    public static final int f24564d = 16908319;

    /* renamed from: e */
    public static final int f24565e = 16908320;

    /* renamed from: f */
    public static final int f24566f = 16908321;

    /* renamed from: g */
    public static final int f24567g = 16908322;

    /* renamed from: a */
    public C7615d f24568a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.CInputEditText$a */
    public class C7610a implements C7615d.a {
        public C7610a() {
        }

        @Override // com.chaoxing.input.C7615d.a
        /* renamed from: a */
        public boolean mo28646a() {
            CInputEditText.this.onKeyDown(67, new KeyEvent(0, 67));
            return true;
        }
    }

    public CInputEditText(Context context) {
        this(context, null);
    }

    public CInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.chaoxing.input.InterfaceC7614c
    /* renamed from: a */
    public void mo28645a(Context context) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    @Override // com.chaoxing.input.InterfaceC7614c
    public InputConnection getInputConnection() {
        return this.f24568a;
    }

    public CInputEditText(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C7615d c7615d = new C7615d(super.onCreateInputConnection(editorInfo), false);
        this.f24568a = c7615d;
        c7615d.m28649a(new C7610a());
        return this.f24568a;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public boolean requestFocus(int i11, Rect rect) {
        return super.requestFocus(i11, rect);
    }
}
