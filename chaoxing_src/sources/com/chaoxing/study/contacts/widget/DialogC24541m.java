package com.chaoxing.study.contacts.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC24541m extends Dialog {

    /* renamed from: a */
    public Context f93396a;

    /* renamed from: b */
    public TextView f93397b;

    /* renamed from: c */
    public View f93398c;

    /* renamed from: d */
    public View f93399d;

    /* renamed from: e */
    public EditText f93400e;

    /* renamed from: f */
    public LinearLayout f93401f;

    /* renamed from: g */
    public ImageView f93402g;

    /* renamed from: h */
    public DialogInterface.OnClickListener f93403h;

    /* renamed from: i */
    public DialogInterface.OnClickListener f93404i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.m$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC24541m.this.f93400e.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.m$b */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C6782k.m24737l(s11.toString().trim())) {
                DialogC24541m.this.f93402g.setVisibility(8);
            } else if (DialogC24541m.this.f93402g.getVisibility() == 8) {
                DialogC24541m.this.f93402g.setVisibility(0);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.m$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(DialogC24541m.this.f93399d)) {
                if (DialogC24541m.this.f93403h != null) {
                    DialogC24541m.this.f93403h.onClick(DialogC24541m.this, -1);
                }
                DialogC24541m.this.dismiss();
            } else if (v11.equals(DialogC24541m.this.f93398c)) {
                if (DialogC24541m.this.f93404i != null) {
                    DialogC24541m.this.f93404i.onClick(DialogC24541m.this, -2);
                }
                DialogC24541m.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC24541m(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f93396a = context;
        m100348h();
    }

    /* renamed from: l */
    public DialogC24541m m100352l(int textId, DialogInterface.OnClickListener negativeListener) {
        return m100353m(null, textId, negativeListener);
    }

    /* renamed from: n */
    public DialogC24541m m100354n(String text, DialogInterface.OnClickListener negativeListener) {
        return m100353m(text, 0, negativeListener);
    }

    /* renamed from: o */
    public DialogC24541m m100355o(int textId, DialogInterface.OnClickListener positiveListener) {
        return m100356p(null, textId, positiveListener);
    }

    /* renamed from: q */
    public DialogC24541m m100357q(String text, DialogInterface.OnClickListener positiveListener) {
        return m100356p(text, 0, positiveListener);
    }

    /* renamed from: g */
    public String m100347g() {
        return this.f93400e.getText().toString();
    }

    /* renamed from: h */
    public final void m100348h() {
        super.setContentView(C25727R.layout.persongroup_dialog);
        this.f93397b = (TextView) findViewById(C25727R.id.tvTitle);
        this.f93398c = findViewById(C25727R.id.btnCancel);
        this.f93399d = findViewById(C25727R.id.btnOk);
        this.f93401f = (LinearLayout) findViewById(C25727R.id.vContent);
        this.f93400e = (EditText) findViewById(C25727R.id.etContent);
        this.f93402g = (ImageView) findViewById(C25727R.id.ivDel);
        c cVar = new c();
        this.f93398c.setOnClickListener(cVar);
        this.f93399d.setOnClickListener(cVar);
        this.f93402g.setOnClickListener(new a());
        this.f93400e.addTextChangedListener(new b());
    }

    /* renamed from: i */
    public DialogC24541m m100349i(int textId) {
        this.f93397b.setText(textId);
        this.f93397b.setVisibility(0);
        return this;
    }

    /* renamed from: j */
    public DialogC24541m m100350j(String text) {
        this.f93397b.setText(text);
        this.f93397b.setVisibility(0);
        return this;
    }

    /* renamed from: m */
    public final DialogC24541m m100353m(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f93398c.setVisibility(0);
        if (text != null) {
            ((TextView) this.f93398c).setText(text);
        } else {
            ((TextView) this.f93398c).setText(textId);
        }
        this.f93404i = negativeListener;
        return this;
    }

    /* renamed from: p */
    public final DialogC24541m m100356p(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f93399d.setVisibility(0);
        if (text != null) {
            ((TextView) this.f93399d).setText(text);
        } else {
            ((TextView) this.f93399d).setText(textId);
        }
        this.f93403h = positiveListener;
        return this;
    }

    /* renamed from: k */
    public DialogC24541m m100351k(String hint) {
        if (!C6782k.m24737l(hint)) {
            this.f93400e.setHint(hint);
        }
        this.f93400e.setVisibility(0);
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }

    public DialogC24541m(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f93396a = context;
        m100348h();
    }
}
