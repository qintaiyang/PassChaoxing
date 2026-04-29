package com.chaoxing.mobile.downloadspecial;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadspecial.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC12073b extends Dialog {

    /* renamed from: a */
    public Context f41570a;

    /* renamed from: b */
    public TextView f41571b;

    /* renamed from: c */
    public Button f41572c;

    /* renamed from: d */
    public Button f41573d;

    /* renamed from: e */
    public Button f41574e;

    /* renamed from: f */
    public View f41575f;

    /* renamed from: g */
    public View f41576g;

    /* renamed from: h */
    public LinearLayout f41577h;

    /* renamed from: i */
    public boolean f41578i;

    /* renamed from: j */
    public DialogInterface.OnClickListener f41579j;

    /* renamed from: k */
    public DialogInterface.OnClickListener f41580k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f41581l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(DialogC12073b.this.f41573d)) {
                if (DialogC12073b.this.f41579j != null) {
                    DialogC12073b.this.f41579j.onClick(DialogC12073b.this, -1);
                    DialogC12073b.this.dismiss();
                }
            } else if (v11.equals(DialogC12073b.this.f41572c)) {
                if (DialogC12073b.this.f41580k != null) {
                    DialogC12073b.this.f41580k.onClick(DialogC12073b.this, -2);
                    DialogC12073b.this.dismiss();
                }
            } else if (v11.equals(DialogC12073b.this.f41574e) && DialogC12073b.this.f41581l != null) {
                DialogC12073b.this.f41581l.onClick(DialogC12073b.this, -3);
                DialogC12073b.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC12073b(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f41578i = true;
        this.f41570a = context;
        m46570j();
    }

    /* renamed from: A */
    public DialogC12073b m46566A(String text, DialogInterface.OnClickListener positiveListener) {
        return m46586z(text, 0, positiveListener);
    }

    /* renamed from: t */
    public DialogC12073b m46580t(int textId, DialogInterface.OnClickListener negativeListener) {
        return m46581u(null, textId, negativeListener);
    }

    /* renamed from: v */
    public DialogC12073b m46582v(String text, DialogInterface.OnClickListener negativeListener) {
        return m46581u(text, 0, negativeListener);
    }

    /* renamed from: w */
    public DialogC12073b m46583w(int textId, DialogInterface.OnClickListener negativeListener) {
        return m46571k(null, textId, negativeListener);
    }

    /* renamed from: x */
    public DialogC12073b m46584x(String text, DialogInterface.OnClickListener negativeListener) {
        return m46571k(text, 0, negativeListener);
    }

    /* renamed from: y */
    public DialogC12073b m46585y(int textId, DialogInterface.OnClickListener positiveListener) {
        return m46586z(null, textId, positiveListener);
    }

    /* renamed from: g */
    public void m46567g(View v11) {
        this.f41577h.addView(v11);
    }

    /* renamed from: j */
    public final void m46570j() {
        super.setContentView(C25727R.layout.customer_dialog);
        this.f41571b = (TextView) findViewById(C25727R.id.tvTitle);
        this.f41572c = (Button) findViewById(C25727R.id.btnCancel);
        this.f41573d = (Button) findViewById(C25727R.id.btnOk);
        this.f41574e = (Button) findViewById(C25727R.id.btnNeutral);
        this.f41575f = findViewById(C25727R.id.vDividerLine);
        this.f41576g = findViewById(C25727R.id.vDividerLine1);
        this.f41577h = (LinearLayout) findViewById(C25727R.id.vContent);
        a aVar = new a();
        this.f41572c.setOnClickListener(aVar);
        this.f41573d.setOnClickListener(aVar);
        this.f41574e.setOnClickListener(aVar);
    }

    /* renamed from: k */
    public final DialogC12073b m46571k(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f41574e.setVisibility(0);
        if (this.f41573d.getVisibility() == 0) {
            this.f41576g.setVisibility(0);
        }
        if (this.f41572c.getVisibility() == 0) {
            this.f41575f.setVisibility(0);
        }
        if (text != null) {
            this.f41574e.setText(text);
        } else {
            this.f41574e.setText(textId);
        }
        this.f41581l = neutralListener;
        return this;
    }

    /* renamed from: l */
    public DialogC12073b m46572l(int textId) {
        this.f41571b.setText(textId);
        this.f41571b.setVisibility(0);
        return this;
    }

    /* renamed from: m */
    public DialogC12073b m46573m(String text) {
        this.f41571b.setText(text);
        this.f41571b.setVisibility(0);
        return this;
    }

    /* renamed from: n */
    public void m46574n(boolean isbtnOkDismissDialog) {
        this.f41578i = isbtnOkDismissDialog;
    }

    /* renamed from: u */
    public final DialogC12073b m46581u(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f41572c.setVisibility(0);
        if (this.f41573d.getVisibility() == 0 || this.f41574e.getVisibility() == 0) {
            this.f41575f.setVisibility(0);
        }
        if (text != null) {
            this.f41572c.setText(text);
        } else {
            this.f41572c.setText(textId);
        }
        this.f41580k = negativeListener;
        return this;
    }

    /* renamed from: z */
    public final DialogC12073b m46586z(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f41573d.setVisibility(0);
        if (this.f41572c.getVisibility() == 0 || this.f41574e.getVisibility() == 0) {
            this.f41576g.setVisibility(0);
        }
        if (text != null) {
            this.f41573d.setText(text);
        } else {
            this.f41573d.setText(textId);
        }
        this.f41579j = positiveListener;
        return this;
    }

    /* renamed from: h */
    public final TextView m46568h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        m46567g(viewInflate);
        return textView;
    }

    /* renamed from: i */
    public final TextView m46569i() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setGravity(3);
        m46567g(viewInflate);
        return textView;
    }

    /* renamed from: o */
    public DialogC12073b m46575o(int textId) {
        m46568h().setText(textId);
        return this;
    }

    /* renamed from: p */
    public DialogC12073b m46576p(String text) {
        m46568h().setText(text);
        return this;
    }

    /* renamed from: q */
    public DialogC12073b m46577q(int textId) {
        m46569i().setText(textId);
        return this;
    }

    /* renamed from: r */
    public DialogC12073b m46578r(SpannableString text) {
        m46569i().setText(text);
        return this;
    }

    /* renamed from: s */
    public DialogC12073b m46579s(String text) {
        m46569i().setText(text);
        return this;
    }

    public DialogC12073b(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f41578i = true;
        this.f41570a = context;
        m46570j();
    }
}
