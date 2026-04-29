package v20;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v20.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC40624h extends DialogC40617a implements View.OnClickListener {

    /* renamed from: c */
    public Context f148193c;

    /* renamed from: d */
    public View f148194d;

    /* renamed from: e */
    public TextView f148195e;

    /* renamed from: f */
    public TextView f148196f;

    public ViewOnClickListenerC40624h(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148193c = context;
    }

    public ViewOnClickListenerC40624h(Context context, int i11) {
        super(context, i11);
        this.f148193c = context;
        View viewInflate = View.inflate(context, C30454R.layout.dialog_iknow_popup, null);
        this.f148194d = viewInflate;
        m165294e(viewInflate);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: e */
    private void m165294e(View view) {
        this.f148195e = (TextView) view.findViewById(C30454R.id.textview_msg);
        TextView textView = (TextView) view.findViewById(C30454R.id.textview_iknow);
        this.f148196f = textView;
        textView.setOnClickListener(this);
    }

    /* renamed from: d */
    public void m165295d(View.OnClickListener onClickListener) {
        this.f148196f.setOnClickListener(onClickListener);
    }

    /* renamed from: f */
    public void m165296f(String str) {
        this.f148195e.setText(str);
    }

    /* renamed from: g */
    public void m165297g(int i11) {
        this.f148196f.setText(i11);
    }

    /* renamed from: h */
    public void m165298h(int i11) {
        this.f148195e.setText(this.f148193c.getText(i11));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C30454R.id.textview_iknow) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148194d, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // v20.DialogC40617a, android.app.Dialog
    public void show() {
        super.show();
    }
}
