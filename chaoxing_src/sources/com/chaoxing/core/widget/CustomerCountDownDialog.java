package com.chaoxing.core.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.CountDownTimer;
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
import com.chaoxing.android.log.C6335d;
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
public class CustomerCountDownDialog extends BaseDialog {

    /* renamed from: b */
    public Context f21086b;

    /* renamed from: c */
    public TextView f21087c;

    /* renamed from: d */
    public Button f21088d;

    /* renamed from: e */
    public Button f21089e;

    /* renamed from: f */
    public Button f21090f;

    /* renamed from: g */
    public View f21091g;

    /* renamed from: h */
    public View f21092h;

    /* renamed from: i */
    public EditText f21093i;

    /* renamed from: j */
    public LinearLayout f21094j;

    /* renamed from: k */
    public boolean f21095k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f21096l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f21097m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f21098n;

    /* renamed from: o */
    public CountDownTimer f21099o;

    /* renamed from: p */
    public InterfaceC6793e f21100p;

    /* renamed from: q */
    public int f21101q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.CustomerCountDownDialog$a */
    public class CountDownTimerC6789a extends CountDownTimer {

        /* renamed from: a */
        public final /* synthetic */ String f21102a;

        /* renamed from: b */
        public final /* synthetic */ int f21103b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountDownTimerC6789a(long millisInFuture, long countDownInterval, final String val$text, final int val$textId) {
            super(millisInFuture, countDownInterval);
            this.f21102a = val$text;
            this.f21103b = val$textId;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (CustomerCountDownDialog.this.f21100p != null) {
                CustomerCountDownDialog.this.f21100p.finish();
            }
            CustomerCountDownDialog.this.dismiss();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            C6335d.m22919d().mo22909i("CustomerCountDownDialog", "-----onTick----" + millisUntilFinished);
            long j11 = millisUntilFinished / 1000;
            if (j11 > 0) {
                if (this.f21102a != null) {
                    CustomerCountDownDialog.this.f21089e.setText(this.f21102a + "(" + j11 + "s)");
                    return;
                }
                CustomerCountDownDialog.this.f21089e.setText(((Object) CustomerCountDownDialog.this.getContext().getText(this.f21103b)) + "(" + j11 + "s)");
                return;
            }
            if (this.f21102a != null) {
                CustomerCountDownDialog.this.f21089e.setText(this.f21102a);
            } else {
                CustomerCountDownDialog.this.f21089e.setText(CustomerCountDownDialog.this.getContext().getText(this.f21103b));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.CustomerCountDownDialog$b */
    public class CountDownTimerC6790b extends CountDownTimer {

        /* renamed from: a */
        public final /* synthetic */ String f21105a;

        /* renamed from: b */
        public final /* synthetic */ int f21106b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountDownTimerC6790b(long millisInFuture, long countDownInterval, final String val$text, final int val$textId) {
            super(millisInFuture, countDownInterval);
            this.f21105a = val$text;
            this.f21106b = val$textId;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (CustomerCountDownDialog.this.f21100p != null) {
                CustomerCountDownDialog.this.f21100p.finish();
            }
            CustomerCountDownDialog.this.dismiss();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            C6335d.m22919d().mo22909i("CustomerCountDownDialog", "-----onTick----" + millisUntilFinished);
            long j11 = millisUntilFinished / 1000;
            if (j11 > 0) {
                if (this.f21105a != null) {
                    CustomerCountDownDialog.this.f21088d.setText(this.f21105a + "(" + j11 + "s)");
                    return;
                }
                CustomerCountDownDialog.this.f21088d.setText(((Object) CustomerCountDownDialog.this.getContext().getText(this.f21106b)) + "(" + j11 + "s)");
                return;
            }
            if (this.f21105a != null) {
                CustomerCountDownDialog.this.f21088d.setText(this.f21105a);
            } else {
                CustomerCountDownDialog.this.f21088d.setText(CustomerCountDownDialog.this.getContext().getText(this.f21106b));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.CustomerCountDownDialog$c */
    public class RunnableC6791c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ View val$focusView;

        public RunnableC6791c(final Context val$context, final View val$focusView) {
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
    /* renamed from: com.chaoxing.core.widget.CustomerCountDownDialog$d */
    public class ViewOnClickListenerC6792d implements View.OnClickListener {
        public ViewOnClickListenerC6792d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(CustomerCountDownDialog.this.f21089e)) {
                if (CustomerCountDownDialog.this.f21096l != null) {
                    CustomerCountDownDialog.this.f21096l.onClick(CustomerCountDownDialog.this, -1);
                }
                if (CustomerCountDownDialog.this.f21095k) {
                    CustomerCountDownDialog.this.dismiss();
                }
            } else if (v11.equals(CustomerCountDownDialog.this.f21088d)) {
                if (CustomerCountDownDialog.this.f21097m != null) {
                    CustomerCountDownDialog.this.f21097m.onClick(CustomerCountDownDialog.this, -2);
                }
                CustomerCountDownDialog.this.dismiss();
            } else if (v11.equals(CustomerCountDownDialog.this.f21090f)) {
                if (CustomerCountDownDialog.this.f21098n != null) {
                    CustomerCountDownDialog.this.f21098n.onClick(CustomerCountDownDialog.this, -3);
                }
                CustomerCountDownDialog.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.CustomerCountDownDialog$e */
    public interface InterfaceC6793e {
        void finish();
    }

    public CustomerCountDownDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f21095k = true;
        this.f21086b = context;
        m24811r();
    }

    /* renamed from: F */
    public CustomerCountDownDialog m24817F(int textId, DialogInterface.OnClickListener negativeListener) {
        return m24818G(null, textId, negativeListener);
    }

    /* renamed from: I */
    public CustomerCountDownDialog m24820I(String text, DialogInterface.OnClickListener negativeListener) {
        return m24818G(text, 0, negativeListener);
    }

    /* renamed from: J */
    public CustomerCountDownDialog m24821J(int textId, DialogInterface.OnClickListener negativeListener) {
        return m24836s(null, textId, negativeListener);
    }

    /* renamed from: K */
    public CustomerCountDownDialog m24822K(String text, DialogInterface.OnClickListener negativeListener) {
        return m24836s(text, 0, negativeListener);
    }

    /* renamed from: M */
    public CustomerCountDownDialog m24824M(int textId, DialogInterface.OnClickListener positiveListener) {
        return m24826O(null, textId, positiveListener);
    }

    /* renamed from: Q */
    public CustomerCountDownDialog m24828Q(String text, DialogInterface.OnClickListener positiveListener) {
        return m24826O(text, 0, positiveListener);
    }

    /* renamed from: S */
    public static void m24799S(Context context, View focusView) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6791c(context, focusView), 200L);
    }

    /* renamed from: r */
    private void m24811r() {
        super.setContentView(C25727R.layout.customer_dialog);
        this.f21087c = (TextView) findViewById(C25727R.id.tvTitle);
        this.f21088d = (Button) findViewById(C25727R.id.btnCancel);
        this.f21089e = (Button) findViewById(C25727R.id.btnOk);
        this.f21090f = (Button) findViewById(C25727R.id.btnNeutral);
        this.f21091g = findViewById(C25727R.id.vDividerLine);
        this.f21092h = findViewById(C25727R.id.vDividerLine1);
        this.f21094j = (LinearLayout) findViewById(C25727R.id.vContent);
        this.f21093i = (EditText) findViewById(C25727R.id.etContent);
        ViewOnClickListenerC6792d viewOnClickListenerC6792d = new ViewOnClickListenerC6792d();
        this.f21088d.setOnClickListener(viewOnClickListenerC6792d);
        this.f21089e.setOnClickListener(viewOnClickListenerC6792d);
        this.f21090f.setOnClickListener(viewOnClickListenerC6792d);
    }

    /* renamed from: G */
    public final CustomerCountDownDialog m24818G(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f21088d.setVisibility(0);
        if (this.f21089e.getVisibility() == 0 || this.f21090f.getVisibility() == 0) {
            this.f21091g.setVisibility(0);
        }
        if (text != null) {
            this.f21088d.setText(text);
        } else {
            this.f21088d.setText(textId);
        }
        this.f21097m = negativeListener;
        return this;
    }

    /* renamed from: H */
    public CustomerCountDownDialog m24819H(String text, int textId, DialogInterface.OnClickListener negativeListener, int max, int interval) {
        try {
            this.f21088d.setVisibility(0);
            if (this.f21089e.getVisibility() == 0 || this.f21090f.getVisibility() == 0) {
                this.f21091g.setVisibility(0);
            }
            if (text != null) {
                this.f21088d.setText(text + "(" + max + "s)");
            } else {
                this.f21088d.setText(((Object) getContext().getText(textId)) + "(" + max + "s)");
            }
            this.f21101q = max;
            this.f21099o = new CountDownTimerC6790b((max * 1000) + 600, interval * 1000, text, textId);
            this.f21097m = negativeListener;
        } catch (Exception unused) {
        }
        return this;
    }

    /* renamed from: L */
    public void m24823L(InterfaceC6793e listener) {
        this.f21100p = listener;
    }

    /* renamed from: N */
    public CustomerCountDownDialog m24825N(int textId, DialogInterface.OnClickListener positiveListener, int max, int interval) {
        return max <= 0 ? m24826O(null, textId, positiveListener) : m24827P(null, textId, positiveListener, max, interval);
    }

    /* renamed from: O */
    public final CustomerCountDownDialog m24826O(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f21089e.setVisibility(0);
        if (this.f21088d.getVisibility() == 0 || this.f21090f.getVisibility() == 0) {
            this.f21092h.setVisibility(0);
        }
        if (text != null) {
            this.f21089e.setText(text);
        } else {
            this.f21089e.setText(textId);
        }
        this.f21096l = positiveListener;
        return this;
    }

    /* renamed from: P */
    public final CustomerCountDownDialog m24827P(String text, int textId, DialogInterface.OnClickListener positiveListener, int max, int interval) {
        this.f21089e.setVisibility(0);
        if (this.f21088d.getVisibility() == 0 || this.f21090f.getVisibility() == 0) {
            this.f21092h.setVisibility(0);
        }
        if (text != null) {
            this.f21089e.setText(text + "(" + max + "s)");
        } else {
            this.f21089e.setText(((Object) getContext().getText(textId)) + "(" + max + "s)");
        }
        this.f21101q = max;
        this.f21099o = new CountDownTimerC6789a((max * 1000) + 600, interval * 1000, text, textId);
        this.f21096l = positiveListener;
        return this;
    }

    /* renamed from: R */
    public CustomerCountDownDialog m24829R(String text, DialogInterface.OnClickListener positiveListener, int max, int interval) {
        return max <= 0 ? m24826O(text, 0, positiveListener) : m24827P(text, 0, positiveListener, max, interval);
    }

    /* renamed from: T */
    public void m24830T() {
        CountDownTimer countDownTimer = this.f21099o;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        CountDownTimer countDownTimer = this.f21099o;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f21099o = null;
        }
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        if (isShowing()) {
            super.dismiss();
        }
    }

    /* renamed from: j */
    public void m24831j(View v11) {
        this.f21094j.addView(v11);
    }

    /* renamed from: n */
    public Button m24832n() {
        return this.f21089e;
    }

    /* renamed from: o */
    public String m24833o() {
        return this.f21093i.getText().toString();
    }

    /* renamed from: p */
    public EditText m24834p() {
        return this.f21093i;
    }

    /* renamed from: q */
    public LinearLayout m24835q() {
        return this.f21094j;
    }

    /* renamed from: s */
    public final CustomerCountDownDialog m24836s(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f21090f.setVisibility(0);
        if (this.f21089e.getVisibility() == 0) {
            this.f21092h.setVisibility(0);
        }
        if (this.f21088d.getVisibility() == 0) {
            this.f21091g.setVisibility(0);
        }
        if (text != null) {
            this.f21090f.setText(text);
        } else {
            this.f21090f.setText(textId);
        }
        this.f21098n = neutralListener;
        return this;
    }

    /* renamed from: t */
    public CustomerCountDownDialog m24837t(int textId) {
        this.f21087c.setText(textId);
        this.f21087c.setVisibility(0);
        return this;
    }

    /* renamed from: u */
    public CustomerCountDownDialog m24838u(String text) {
        this.f21087c.setText(text);
        this.f21087c.setVisibility(0);
        return this;
    }

    /* renamed from: v */
    public CustomerCountDownDialog m24839v(String text) {
        this.f21093i.setText(text);
        this.f21093i.setSelection(text.length());
        this.f21093i.setVisibility(0);
        this.f21094j.setVisibility(8);
        return this;
    }

    /* renamed from: x */
    public void m24841x(boolean isbtnOkDismissDialog) {
        this.f21095k = isbtnOkDismissDialog;
    }

    /* renamed from: k */
    private TextView m24808k() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        m24831j(viewInflate);
        return textView;
    }

    /* renamed from: l */
    private TextView m24809l(int textSize, int color) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message_introduce, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setTextColor(color);
        textView.setTextSize(textSize);
        m24831j(viewInflate);
        return textView;
    }

    /* renamed from: m */
    private TextView m24810m() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C6514d.m23592a(this.f21086b, 15.0f), 0, (int) C6514d.m23592a(this.f21086b, 15.0f), 0);
        m24831j(viewInflate);
        return textView;
    }

    /* renamed from: A */
    public CustomerCountDownDialog m24812A(CharSequence text, int textSize, int color) {
        m24809l(textSize, color).setText(text);
        return this;
    }

    /* renamed from: B */
    public CustomerCountDownDialog m24813B(String text) {
        m24808k().setText(text);
        return this;
    }

    /* renamed from: C */
    public CustomerCountDownDialog m24814C(int textId) {
        m24810m().setText(textId);
        return this;
    }

    /* renamed from: D */
    public CustomerCountDownDialog m24815D(String text) {
        m24810m().setText(text);
        return this;
    }

    /* renamed from: E */
    public CustomerCountDownDialog m24816E(int maxLines) {
        m24808k().setMaxLines(maxLines);
        return this;
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
        CountDownTimer countDownTimer = this.f21099o;
        if (countDownTimer != null && this.f21101q > 0) {
            countDownTimer.start();
        }
    }

    /* renamed from: w */
    public CustomerCountDownDialog m24840w(String hint) {
        if (!C6782k.m24737l(hint)) {
            this.f21093i.setHint(hint);
        }
        this.f21093i.setVisibility(0);
        return this;
    }

    /* renamed from: y */
    public CustomerCountDownDialog m24842y(int textId) {
        m24808k().setText(textId);
        return this;
    }

    /* renamed from: z */
    public CustomerCountDownDialog m24843z(CharSequence text) {
        m24808k().setText(text);
        return this;
    }

    public CustomerCountDownDialog(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f21095k = true;
        this.f21086b = context;
        m24811r();
    }
}
