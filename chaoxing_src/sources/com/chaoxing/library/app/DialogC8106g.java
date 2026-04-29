package com.chaoxing.library.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.C8096R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC8106g extends Dialog {

    /* renamed from: a */
    public Context f26368a;

    /* renamed from: b */
    public TextView f26369b;

    /* renamed from: c */
    public Button f26370c;

    /* renamed from: d */
    public Button f26371d;

    /* renamed from: e */
    public Button f26372e;

    /* renamed from: f */
    public View f26373f;

    /* renamed from: g */
    public View f26374g;

    /* renamed from: h */
    public EditText f26375h;

    /* renamed from: i */
    public LinearLayout f26376i;

    /* renamed from: j */
    public boolean f26377j;

    /* renamed from: k */
    public DialogInterface.OnClickListener f26378k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f26379l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f26380m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.g$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC8106g.m31006N(DialogC8106g.this.f26368a, DialogC8106g.this.f26375h);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.g$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(DialogC8106g.this.f26371d)) {
                if (DialogC8106g.this.f26378k != null) {
                    DialogC8106g.this.f26378k.onClick(DialogC8106g.this, -1);
                }
                if (DialogC8106g.this.f26377j) {
                    DialogC8106g.this.dismiss();
                }
            } else if (v11.equals(DialogC8106g.this.f26370c)) {
                if (DialogC8106g.this.f26379l != null) {
                    DialogC8106g.this.f26379l.onClick(DialogC8106g.this, -2);
                }
                DialogC8106g.this.dismiss();
            } else if (v11.equals(DialogC8106g.this.f26372e)) {
                if (DialogC8106g.this.f26380m != null) {
                    DialogC8106g.this.f26380m.onClick(DialogC8106g.this, -3);
                }
                DialogC8106g.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC8106g(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f26377j = true;
        this.f26368a = context;
        m31037r();
    }

    /* renamed from: F */
    public DialogC8106g m31021F(int textId, DialogInterface.OnClickListener negativeListener) {
        return m31022G(null, textId, negativeListener);
    }

    /* renamed from: H */
    public DialogC8106g m31023H(String text, DialogInterface.OnClickListener negativeListener) {
        return m31022G(text, 0, negativeListener);
    }

    /* renamed from: I */
    public DialogC8106g m31024I(int textId, DialogInterface.OnClickListener negativeListener) {
        return m31038s(null, textId, negativeListener);
    }

    /* renamed from: J */
    public DialogC8106g m31025J(String text, DialogInterface.OnClickListener negativeListener) {
        return m31038s(text, 0, negativeListener);
    }

    /* renamed from: K */
    public DialogC8106g m31026K(int textId, DialogInterface.OnClickListener positiveListener) {
        return m31027L(null, textId, positiveListener);
    }

    /* renamed from: M */
    public DialogC8106g m31028M(String text, DialogInterface.OnClickListener positiveListener) {
        return m31027L(text, 0, positiveListener);
    }

    /* renamed from: N */
    public static void m31006N(Context context, View focusView) {
        if (context == null || focusView == null) {
            return;
        }
        ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).showSoftInput(focusView, 2);
    }

    /* renamed from: G */
    public final DialogC8106g m31022G(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f26370c.setVisibility(0);
        if (this.f26371d.getVisibility() == 0 || this.f26372e.getVisibility() == 0) {
            this.f26373f.setVisibility(0);
        }
        if (text != null) {
            this.f26370c.setText(text);
        } else {
            this.f26370c.setText(textId);
        }
        this.f26379l = negativeListener;
        return this;
    }

    /* renamed from: L */
    public final DialogC8106g m31027L(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f26371d.setVisibility(0);
        if (this.f26370c.getVisibility() == 0 || this.f26372e.getVisibility() == 0) {
            this.f26374g.setVisibility(0);
        }
        if (text != null) {
            this.f26371d.setText(text);
        } else {
            this.f26371d.setText(textId);
        }
        this.f26378k = positiveListener;
        return this;
    }

    /* renamed from: j */
    public void m31029j(View v11) {
        this.f26376i.addView(v11);
    }

    /* renamed from: n */
    public Button m31033n() {
        return this.f26371d;
    }

    /* renamed from: o */
    public String m31034o() {
        return this.f26375h.getText().toString();
    }

    /* renamed from: p */
    public EditText m31035p() {
        return this.f26375h;
    }

    /* renamed from: q */
    public LinearLayout m31036q() {
        return this.f26376i;
    }

    /* renamed from: r */
    public final void m31037r() {
        super.setContentView(C8096R.layout.cl_customer_dialog);
        this.f26369b = (TextView) findViewById(C8096R.id.tvTitle);
        this.f26370c = (Button) findViewById(C8096R.id.btnCancel);
        this.f26371d = (Button) findViewById(C8096R.id.btnOk);
        this.f26372e = (Button) findViewById(C8096R.id.btnNeutral);
        this.f26373f = findViewById(C8096R.id.vDividerLine);
        this.f26374g = findViewById(C8096R.id.vDividerLine1);
        this.f26376i = (LinearLayout) findViewById(C8096R.id.vContent);
        this.f26375h = (EditText) findViewById(C8096R.id.etContent);
        b bVar = new b();
        this.f26370c.setOnClickListener(bVar);
        this.f26371d.setOnClickListener(bVar);
        this.f26372e.setOnClickListener(bVar);
    }

    /* renamed from: s */
    public final DialogC8106g m31038s(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f26372e.setVisibility(0);
        if (this.f26371d.getVisibility() == 0) {
            this.f26374g.setVisibility(0);
        }
        if (this.f26370c.getVisibility() == 0) {
            this.f26373f.setVisibility(0);
        }
        if (text != null) {
            this.f26372e.setText(text);
        } else {
            this.f26372e.setText(textId);
        }
        this.f26380m = neutralListener;
        return this;
    }

    /* renamed from: t */
    public DialogC8106g m31039t(int textId) {
        this.f26369b.setText(textId);
        this.f26369b.setVisibility(0);
        return this;
    }

    /* renamed from: u */
    public DialogC8106g m31040u(String text) {
        this.f26369b.setText(text);
        this.f26369b.setVisibility(0);
        return this;
    }

    /* renamed from: v */
    public DialogC8106g m31041v(String text) {
        this.f26375h.setText(text);
        this.f26375h.setSelection(text.length());
        this.f26375h.requestFocus();
        this.f26375h.setVisibility(0);
        this.f26376i.setVisibility(8);
        new Handler().postDelayed(new a(), 100L);
        return this;
    }

    /* renamed from: x */
    public void m31043x(boolean isbtnOkDismissDialog) {
        this.f26377j = isbtnOkDismissDialog;
    }

    /* renamed from: A */
    public DialogC8106g m31016A(CharSequence text, int textSize, int color) {
        m31031l(textSize, color).setText(text);
        return this;
    }

    /* renamed from: B */
    public DialogC8106g m31017B(String text) {
        m31030k().setText(text);
        return this;
    }

    /* renamed from: C */
    public DialogC8106g m31018C(int textId) {
        m31032m().setText(textId);
        return this;
    }

    /* renamed from: D */
    public DialogC8106g m31019D(String text) {
        m31032m().setText(text);
        return this;
    }

    /* renamed from: E */
    public DialogC8106g m31020E(int maxLines) {
        m31030k().setMaxLines(maxLines);
        return this;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    /* renamed from: k */
    public final TextView m31030k() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8096R.layout.cl_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8096R.id.tvMessage);
        m31029j(viewInflate);
        return textView;
    }

    /* renamed from: l */
    public final TextView m31031l(int textSize, int color) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8096R.layout.cl_customer_dialog_message_introduce, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8096R.id.tvMessage);
        textView.setTextColor(color);
        textView.setTextSize(textSize);
        m31029j(viewInflate);
        return textView;
    }

    /* renamed from: m */
    public final TextView m31032m() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8096R.layout.cl_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8096R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C6514d.m23592a(this.f26368a, 15.0f), 0, (int) C6514d.m23592a(this.f26368a, 15.0f), 0);
        m31029j(viewInflate);
        return textView;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    /* renamed from: w */
    public DialogC8106g m31042w(String hint) {
        if (!C33960f.m137129e(hint)) {
            this.f26375h.setHint(hint);
        }
        this.f26375h.setVisibility(0);
        return this;
    }

    /* renamed from: y */
    public DialogC8106g m31044y(int textId) {
        m31030k().setText(textId);
        return this;
    }

    /* renamed from: z */
    public DialogC8106g m31045z(CharSequence text) {
        m31030k().setText(text);
        return this;
    }

    public DialogC8106g(Context context) {
        super(context, C8096R.style.cl_AppTheme_Dialog);
        this.f26377j = true;
        this.f26368a = context;
        m31037r();
    }
}
