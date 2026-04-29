package v20;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v20.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40621e extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Activity f148163a;

    /* renamed from: b */
    public View f148164b;

    /* renamed from: c */
    public TextView f148165c;

    /* renamed from: d */
    public TextView f148166d;

    /* renamed from: e */
    public TextView f148167e;

    public DialogC40621e(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148163a = (Activity) context;
    }

    public DialogC40621e(Context context, int i11) {
        super(context, i11);
        this.f148163a = (Activity) context;
        View viewInflate = View.inflate(context, C30454R.layout.dialog_qrcode_error, null);
        this.f148164b = viewInflate;
        m165277b(viewInflate);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: a */
    public void m165276a(int i11, String str) {
        this.f148166d.setVisibility(0);
        this.f148166d.setText(str);
        if (i11 == 1) {
            this.f148165c.setText(Html.fromHtml(String.format(this.f148163a.getString(C30454R.string.check_ap_status).toString(), this.f148163a.getString(C30454R.string.window_dialog_tip_click))));
            return;
        }
        if (i11 == 2) {
            this.f148165c.setText(Html.fromHtml(String.format(this.f148163a.getString(C30454R.string.qrcode_need_more_info).toString(), this.f148163a.getString(C30454R.string.window_dialog_tip_click))));
        } else if (i11 == 3) {
            this.f148165c.setText(Html.fromHtml(this.f148163a.getString(C30454R.string.check_ap_is_open)));
            this.f148166d.setVisibility(8);
        }
    }

    /* renamed from: b */
    public final void m165277b(View view) {
        this.f148165c = (TextView) view.findViewById(C30454R.id.tv_hint);
        this.f148166d = (TextView) view.findViewById(C30454R.id.tv_url);
        TextView textView = (TextView) view.findViewById(C30454R.id.dialog_ok);
        this.f148167e = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C30454R.id.dialog_ok) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148164b, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
