package com.chaoxing.core.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CustomerDialog extends BaseDialog {

    /* renamed from: b */
    public Context f21109b;

    /* renamed from: c */
    public TextView f21110c;

    /* renamed from: d */
    public Button f21111d;

    /* renamed from: e */
    public Button f21112e;

    /* renamed from: f */
    public Button f21113f;

    /* renamed from: g */
    public View f21114g;

    /* renamed from: h */
    public View f21115h;

    /* renamed from: i */
    public EditText f21116i;

    /* renamed from: j */
    public LinearLayout f21117j;

    /* renamed from: k */
    public boolean f21118k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f21119l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f21120m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f21121n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.CustomerDialog$a */
    public class RunnableC6794a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ View val$focusView;

        public RunnableC6794a(final Context val$context, final View val$focusView) {
            this.val$context = val$context;
            this.val$focusView = val$focusView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Context context = this.val$context;
            if (context != null && this.val$focusView != null) {
                ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).showSoftInput(this.val$focusView, 2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.CustomerDialog$b */
    public class ViewOnClickListenerC6795b implements View.OnClickListener {
        public ViewOnClickListenerC6795b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(CustomerDialog.this.f21112e)) {
                if (CustomerDialog.this.f21119l != null) {
                    CustomerDialog.this.f21119l.onClick(CustomerDialog.this, -1);
                }
                if (CustomerDialog.this.f21118k) {
                    CustomerDialog.this.dismiss();
                }
            } else if (v11.equals(CustomerDialog.this.f21111d)) {
                if (CustomerDialog.this.f21120m != null) {
                    CustomerDialog.this.f21120m.onClick(CustomerDialog.this, -2);
                }
                CustomerDialog.this.dismiss();
            } else if (v11.equals(CustomerDialog.this.f21113f)) {
                if (CustomerDialog.this.f21121n != null) {
                    CustomerDialog.this.f21121n.onClick(CustomerDialog.this, -3);
                }
                CustomerDialog.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public CustomerDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f21118k = true;
        this.f21109b = context;
        m24855s();
    }

    /* renamed from: G */
    public CustomerDialog m24862G(int textId, DialogInterface.OnClickListener negativeListener) {
        return m24863H(null, textId, negativeListener);
    }

    /* renamed from: I */
    public CustomerDialog m24864I(String text, DialogInterface.OnClickListener negativeListener) {
        return m24863H(text, 0, negativeListener);
    }

    /* renamed from: J */
    public CustomerDialog m24865J(int textId, DialogInterface.OnClickListener negativeListener) {
        return m24877t(null, textId, negativeListener);
    }

    /* renamed from: K */
    public CustomerDialog m24866K(String text, DialogInterface.OnClickListener negativeListener) {
        return m24877t(text, 0, negativeListener);
    }

    /* renamed from: L */
    public CustomerDialog m24867L(int textId, DialogInterface.OnClickListener positiveListener) {
        return m24868M(null, textId, positiveListener);
    }

    /* renamed from: N */
    public CustomerDialog m24869N(String text, DialogInterface.OnClickListener positiveListener) {
        return m24868M(text, 0, positiveListener);
    }

    /* renamed from: O */
    public static void m24844O(Context context, View focusView) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6794a(context, focusView), 200L);
    }

    /* renamed from: s */
    private void m24855s() {
        super.setContentView(C25727R.layout.customer_dialog);
        this.f21110c = (TextView) findViewById(C25727R.id.tvTitle);
        this.f21111d = (Button) findViewById(C25727R.id.btnCancel);
        this.f21112e = (Button) findViewById(C25727R.id.btnOk);
        this.f21113f = (Button) findViewById(C25727R.id.btnNeutral);
        this.f21114g = findViewById(C25727R.id.vDividerLine);
        this.f21115h = findViewById(C25727R.id.vDividerLine1);
        this.f21117j = (LinearLayout) findViewById(C25727R.id.vContent);
        this.f21116i = (EditText) findViewById(C25727R.id.etContent);
        ViewOnClickListenerC6795b viewOnClickListenerC6795b = new ViewOnClickListenerC6795b();
        this.f21111d.setOnClickListener(viewOnClickListenerC6795b);
        this.f21112e.setOnClickListener(viewOnClickListenerC6795b);
        this.f21113f.setOnClickListener(viewOnClickListenerC6795b);
    }

    /* renamed from: H */
    public final CustomerDialog m24863H(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f21111d.setVisibility(0);
        if (this.f21112e.getVisibility() == 0 || this.f21113f.getVisibility() == 0) {
            this.f21114g.setVisibility(0);
        }
        if (text != null) {
            this.f21111d.setText(text);
        } else {
            this.f21111d.setText(textId);
        }
        this.f21120m = negativeListener;
        return this;
    }

    /* renamed from: M */
    public final CustomerDialog m24868M(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f21112e.setVisibility(0);
        if (this.f21111d.getVisibility() == 0 || this.f21113f.getVisibility() == 0) {
            this.f21115h.setVisibility(0);
        }
        if (text != null) {
            this.f21112e.setText(text);
        } else {
            this.f21112e.setText(textId);
        }
        this.f21119l = positiveListener;
        return this;
    }

    /* renamed from: i */
    public void m24870i(View v11) {
        this.f21117j.addView(v11);
    }

    /* renamed from: m */
    public Button m24871m() {
        return this.f21111d;
    }

    /* renamed from: n */
    public Button m24872n() {
        return this.f21112e;
    }

    /* renamed from: o */
    public String m24873o() {
        return this.f21116i.getText().toString();
    }

    /* renamed from: p */
    public EditText m24874p() {
        return this.f21116i;
    }

    /* renamed from: q */
    public Button m24875q() {
        return this.f21111d;
    }

    /* renamed from: r */
    public LinearLayout m24876r() {
        return this.f21117j;
    }

    /* renamed from: t */
    public final CustomerDialog m24877t(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f21113f.setVisibility(0);
        if (this.f21112e.getVisibility() == 0) {
            this.f21115h.setVisibility(0);
        }
        if (this.f21111d.getVisibility() == 0) {
            this.f21114g.setVisibility(0);
        }
        if (text != null) {
            this.f21113f.setText(text);
        } else {
            this.f21113f.setText(textId);
        }
        this.f21121n = neutralListener;
        return this;
    }

    /* renamed from: u */
    public CustomerDialog m24878u(int textId) {
        this.f21110c.setText(textId);
        this.f21110c.setVisibility(0);
        return this;
    }

    /* renamed from: v */
    public CustomerDialog m24879v(String text) {
        this.f21110c.setText(text);
        this.f21110c.setVisibility(0);
        return this;
    }

    /* renamed from: w */
    public CustomerDialog m24880w(String text) {
        this.f21116i.setText(text);
        this.f21116i.setSelection(text.length());
        this.f21116i.setVisibility(0);
        this.f21117j.setVisibility(8);
        return this;
    }

    /* renamed from: y */
    public void m24882y(boolean isbtnOkDismissDialog) {
        this.f21118k = isbtnOkDismissDialog;
    }

    /* renamed from: j */
    private TextView m24852j() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        m24870i(viewInflate);
        return textView;
    }

    /* renamed from: k */
    private TextView m24853k(int textSize, int color) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message_introduce, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setTextColor(color);
        textView.setTextSize(textSize);
        m24870i(viewInflate);
        return textView;
    }

    /* renamed from: l */
    private TextView m24854l() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C6514d.m23592a(this.f21109b, 15.0f), 0, (int) C6514d.m23592a(this.f21109b, 15.0f), 0);
        m24870i(viewInflate);
        return textView;
    }

    /* renamed from: A */
    public CustomerDialog m24856A(CharSequence text) {
        m24852j().setText(text);
        return this;
    }

    /* renamed from: B */
    public CustomerDialog m24857B(CharSequence text, int textSize, int color) {
        m24853k(textSize, color).setText(text);
        return this;
    }

    /* renamed from: C */
    public CustomerDialog m24858C(String text) {
        m24852j().setText(text);
        return this;
    }

    /* renamed from: D */
    public CustomerDialog m24859D(int textId) {
        m24854l().setText(textId);
        return this;
    }

    /* renamed from: E */
    public CustomerDialog m24860E(String text) {
        m24854l().setText(text);
        return this;
    }

    /* renamed from: F */
    public CustomerDialog m24861F(int maxLines) {
        m24852j().setMaxLines(maxLines);
        return this;
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }

    /* renamed from: x */
    public CustomerDialog m24881x(String hint) {
        if (!C6782k.m24737l(hint)) {
            this.f21116i.setHint(hint);
        }
        this.f21116i.setVisibility(0);
        return this;
    }

    /* renamed from: z */
    public CustomerDialog m24883z(int textId) {
        m24852j().setText(textId);
        return this;
    }

    public CustomerDialog(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f21118k = true;
        this.f21109b = context;
        m24855s();
    }
}
