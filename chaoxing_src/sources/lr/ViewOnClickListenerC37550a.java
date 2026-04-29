package lr;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: lr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC37550a implements View.OnClickListener {

    /* renamed from: a */
    public Activity f138498a;

    /* renamed from: b */
    public Dialog f138499b;

    /* renamed from: c */
    public TextView f138500c;

    /* renamed from: d */
    public TextView f138501d;

    /* renamed from: e */
    public TextView f138502e;

    public ViewOnClickListenerC37550a(Activity activity, String str) {
        this.f138498a = activity;
        Dialog dialog = new Dialog(activity);
        this.f138499b = dialog;
        dialog.requestWindowFeature(1);
        this.f138499b.setContentView(C23932R.layout.dialog_hint);
        this.f138499b.setCanceledOnTouchOutside(false);
        this.f138500c = (TextView) this.f138499b.findViewById(C23932R.id.hint_dialog_title);
        TextView textView = (TextView) this.f138499b.findViewById(C23932R.id.hint_dialog_content);
        this.f138501d = textView;
        textView.setText(str);
        TextView textView2 = (TextView) this.f138499b.findViewById(C23932R.id.hint_dialog_cancle);
        this.f138502e = textView2;
        textView2.setOnClickListener(this);
        this.f138499b.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C23932R.id.hint_dialog_cancle) {
            this.f138499b.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
