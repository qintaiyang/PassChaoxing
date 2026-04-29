package com.chaoxing.lib_calculator;

import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import com.alibaba.android.arouter.utils.C3734b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.lib_calculator.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7656i {

    /* renamed from: a */
    public KeyboardView f24814a;

    /* renamed from: b */
    public EditText f24815b;

    /* renamed from: c */
    public String f24816c;

    /* renamed from: e */
    public boolean f24818e;

    /* renamed from: d */
    public List<String> f24817d = new ArrayList();

    /* renamed from: f */
    public KeyboardView.OnKeyboardActionListener f24819f = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.i$a */
    public class a implements KeyboardView.OnKeyboardActionListener {
        public a() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onKey(int i11, int[] iArr) {
            Editable text = C7656i.this.f24815b.getText();
            int selectionStart = C7656i.this.f24815b.getSelectionStart();
            if (i11 == -5) {
                if (text == null || text.length() <= 0 || selectionStart <= 0) {
                    return;
                }
                text.delete(selectionStart - 1, selectionStart);
                return;
            }
            if (i11 == -3) {
                C7656i.this.f24815b.setVisibility(8);
                C7656i.this.f24814a.setVisibility(8);
                return;
            }
            if (i11 == 61) {
                C7656i.this.m28953p();
                return;
            }
            if (i11 == 999) {
                C7656i.this.m28950m();
                return;
            }
            if (i11 != 1000) {
                if (i11 == 45 || i11 == 43 || i11 == 47 || i11 == 42) {
                    C7656i.this.f24817d.clear();
                }
                String string = Character.toString((char) i11);
                if (C7656i.this.m28951n(string) || C7649b.m28833u(C7656i.this.f24816c, string)) {
                    return;
                }
                if (C7649b.m28831s(string) && C7649b.m28825m(C7656i.this.f24815b.getText().toString())) {
                    text.clear();
                    text.insert(C7656i.this.m28948k(), C7649b.m28814b());
                    C7656i.this.m28954q(string);
                    text.insert(C7656i.this.m28948k(), string);
                    C7656i.this.f24817d.add(string);
                    C7656i.this.f24816c = string;
                    return;
                }
                if (!C7649b.m28825m(C7656i.this.f24815b.getText().toString())) {
                    C7656i.this.m28954q(string);
                    text.insert(C7656i.this.m28948k(), string);
                    C7656i.this.f24817d.add(string);
                    C7656i.this.f24816c = string;
                    return;
                }
                text.clear();
                text.insert(C7656i.this.m28948k(), C7649b.m28814b());
                C7656i.this.m28954q(string);
                text.insert(C7656i.this.m28948k(), string);
                C7656i.this.f24817d.add(string);
                C7656i.this.f24816c = string;
            }
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onPress(int i11) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onRelease(int i11) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onText(CharSequence charSequence) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeDown() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeLeft() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeRight() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeUp() {
        }
    }

    /* renamed from: p */
    public final void m28953p() {
        this.f24818e = true;
        if (!TextUtils.isEmpty(this.f24815b.getText().toString())) {
            this.f24816c = "";
        }
        try {
            String strM28816d = C7649b.m28816d(this.f24815b.getText().toString());
            this.f24815b.setText(strM28816d);
            if (TextUtils.isEmpty(strM28816d)) {
                return;
            }
            this.f24817d.clear();
            for (char c11 : strM28816d.toCharArray()) {
                this.f24817d.add(String.valueOf(c11));
            }
        } catch (Exception e11) {
            Toast.makeText(this.f24815b.getContext().getApplicationContext(), "输入表达式错误:" + e11.getLocalizedMessage(), 0).show();
            m28950m();
        }
    }

    /* renamed from: k */
    public final int m28948k() {
        int selectionStart = this.f24815b.getSelectionStart();
        return selectionStart == 0 ? this.f24815b.getText().length() : selectionStart;
    }

    /* renamed from: l */
    public void m28949l() {
        this.f24814a.setVisibility(8);
        this.f24815b.setVisibility(8);
    }

    /* renamed from: m */
    public final void m28950m() {
        this.f24816c = "";
        this.f24817d.clear();
        this.f24815b.getEditableText().clear();
        String string = Character.toString('0');
        this.f24815b.getEditableText().insert(m28948k(), string);
        this.f24817d.add(string);
    }

    /* renamed from: n */
    public final boolean m28951n(String str) {
        Iterator<String> it = this.f24817d.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (C7649b.m28824l(it.next())) {
                i11++;
            }
        }
        return i11 > 0 && str.equalsIgnoreCase(C3734b.f7400h);
    }

    /* renamed from: o */
    public void m28952o() {
        int visibility = this.f24814a.getVisibility();
        if (visibility == 8 || visibility == 4) {
            this.f24814a.setVisibility(0);
            this.f24815b.setVisibility(0);
        }
        m28950m();
    }

    /* renamed from: q */
    public final void m28954q(String str) {
        if (C7649b.m28834v(this.f24816c, str)) {
            this.f24815b.getEditableText().delete(m28948k() - 1, m28948k());
        }
    }

    public C7656i(KeyboardView keyboardView, EditText editText) {
        Keyboard keyboard = new Keyboard(editText.getContext(), C7647R.xml.lib_cal_keyboard);
        this.f24814a = keyboardView;
        this.f24815b = editText;
        keyboardView.setOnKeyboardActionListener(this.f24819f);
        this.f24814a.setKeyboard(keyboard);
        this.f24815b.setEnabled(false);
        this.f24814a.setEnabled(true);
        this.f24814a.setPreviewEnabled(false);
    }
}
