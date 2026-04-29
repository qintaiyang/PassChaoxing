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
/* renamed from: v20.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40625i extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Activity f148197a;

    /* renamed from: b */
    public View f148198b;

    /* renamed from: c */
    public TextView f148199c;

    /* renamed from: d */
    public TextView f148200d;

    public DialogC40625i(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148197a = (Activity) context;
    }

    public DialogC40625i(Context context, int i11) {
        super(context, i11);
        this.f148197a = (Activity) context;
        View viewInflate = View.inflate(context, C30454R.layout.dialog_wifi_info, null);
        this.f148198b = viewInflate;
        m165299a(viewInflate);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: a */
    public final void m165299a(View view) {
        this.f148199c = (TextView) view.findViewById(C30454R.id.tv_wifi_info);
        TextView textView = (TextView) view.findViewById(C30454R.id.dialog_ok);
        this.f148200d = textView;
        textView.setOnClickListener(this);
    }

    /* renamed from: b */
    public void m165300b(String str, String str2) {
        this.f148199c.setText(Html.fromHtml(String.format(this.f148197a.getString(C30454R.string.connect_failed_info).toString(), this.f148197a.getString(C30454R.string.window_dialog_tip_click)) + "<br><br>" + String.format(this.f148197a.getString(C30454R.string.wifi_name).toString(), str) + "<br>" + String.format(this.f148197a.getString(C30454R.string.wifi_pwd).toString(), str2)));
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
        setContentView(this.f148198b, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
