package com.chaoxing.mobile.live;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveChatFooterEditText;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16682q {

    /* renamed from: a */
    public Context f59456a;

    /* renamed from: b */
    public LiveChatFooterEditText f59457b;

    /* renamed from: c */
    public LiveChatBaseHeader.InterfaceC16445a f59458c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.q$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C16682q.this.f59458c != null) {
                C16682q.this.f59458c.mo63565d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.q$b */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C16682q.this.f59458c != null) {
                C16682q.this.f59458c.mo63568g(s11);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.q$c */
    public class c implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId != 4 || C16682q.this.f59458c == null) {
                return true;
            }
            C16682q.this.f59458c.mo63566e(C16682q.this.f59457b.getText());
            return true;
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.q$d */
    public class d implements View.OnLongClickListener {
        public d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (C16682q.this.f59458c != null) {
                C16682q.this.f59458c.mo63565d();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.q$e */
    public class e implements LiveChatFooterEditText.InterfaceC16447a {
        public e() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatFooterEditText.InterfaceC16447a
        /* renamed from: a */
        public void mo63578a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.q$f */
    public class f implements InputFilter {

        /* renamed from: a */
        public int f59464a;

        public f(int max) {
            this.f59464a = max;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            int length = this.f59464a - (dest.length() - (dend - dstart));
            if (length <= 0) {
                C6518a.m23606k(C16682q.this.f59456a, "您的评论不能超过100个字符").m23623s();
                return "";
            }
            if (length >= end - start) {
                return null;
            }
            int i11 = length + start;
            return (Character.isHighSurrogate(source.charAt(i11 + (-1))) && (i11 = i11 + (-1)) == start) ? "" : source.subSequence(start, i11);
        }
    }

    /* renamed from: d */
    public LiveChatFooterEditText m64755d() {
        return this.f59457b;
    }

    /* renamed from: e */
    public CharSequence m64756e() {
        return this.f59457b.getText();
    }

    /* renamed from: f */
    public final void m64757f() {
        this.f59457b.setFilters(new InputFilter[]{new f(100)});
        this.f59457b.setInputType(131072);
        this.f59457b.setSingleLine(false);
        this.f59457b.setOnClickListener(new a());
        this.f59457b.addTextChangedListener(new b());
        this.f59457b.setOnEditorActionListener(new c());
        this.f59457b.setOnLongClickListener(new d());
        this.f59457b.setOnKeyboardListener(new e());
    }

    /* renamed from: g */
    public C16682q m64758g() {
        this.f59457b.requestFocus();
        return this;
    }

    /* renamed from: h */
    public C16682q m64759h(int resId) {
        this.f59457b.setBackgroundResource(resId);
        return this;
    }

    /* renamed from: i */
    public C16682q m64760i(boolean isEnable) {
        this.f59457b.setEnabled(isEnable);
        return this;
    }

    /* renamed from: j */
    public C16682q m64761j(boolean isFocusable) {
        this.f59457b.setFocusable(isFocusable);
        return this;
    }

    /* renamed from: k */
    public C16682q m64762k(boolean focusableInTouchMode) {
        this.f59457b.setFocusableInTouchMode(focusableInTouchMode);
        return this;
    }

    /* renamed from: l */
    public C16682q m64763l(int resId) {
        this.f59457b.setText(resId);
        return this;
    }

    /* renamed from: m */
    public C16682q m64764m(CharSequence cs2) {
        this.f59457b.setText(cs2);
        return this;
    }

    /* renamed from: n */
    public C16682q m64765n(int resId) {
        this.f59457b.setHint(resId);
        return this;
    }

    /* renamed from: o */
    public C16682q m64766o(CharSequence cs2) {
        this.f59457b.setHint(cs2);
        return this;
    }

    /* renamed from: p */
    public void m64767p(LiveChatBaseHeader.InterfaceC16445a onLiveChatHeaderListener) {
        this.f59458c = onLiveChatHeaderListener;
    }

    public C16682q(Context context, LiveChatFooterEditText editText) {
        this.f59456a = context;
        this.f59457b = editText;
        m64757f();
    }
}
