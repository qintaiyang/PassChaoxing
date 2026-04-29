package com.chaoxing.mobile.group.p230ui;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.ui.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC15911o2 extends Dialog {

    /* renamed from: a */
    public Context f56435a;

    /* renamed from: b */
    public View f56436b;

    /* renamed from: c */
    public TextView f56437c;

    /* renamed from: d */
    public TextView f56438d;

    /* renamed from: e */
    public TextView f56439e;

    /* renamed from: f */
    public TextView f56440f;

    public DialogC15911o2(@NonNull Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f56435a = context;
        setContentView(C8207R.layout.dialog_pop_list);
        this.f56436b = findViewById(C8207R.id.rootView);
        this.f56437c = (TextView) findViewById(C8207R.id.tv_90);
        this.f56438d = (TextView) findViewById(C8207R.id.tv_180);
        this.f56439e = (TextView) findViewById(C8207R.id.tv_365);
        TextView textView = (TextView) findViewById(C8207R.id.tv_cancel);
        this.f56440f = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC15911o2.m61415a(this.f56432a, view);
            }
        });
        getWindow().setLayout(-1, -1);
    }

    /* renamed from: b */
    public DialogC15911o2 m61416b(View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f56438d, onClickListener);
        return this;
    }

    /* renamed from: c */
    public DialogC15911o2 m61417c(View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f56439e, onClickListener);
        return this;
    }

    /* renamed from: d */
    public DialogC15911o2 m61418d(View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f56437c, onClickListener);
        return this;
    }

    /* renamed from: e */
    public void m61419e(int type) {
        this.f56437c.setTextColor(this.f56435a.getResources().getColor(type == 0 ? C8207R.color.blue_0099ff : C8207R.color.color_333333));
        this.f56438d.setTextColor(this.f56435a.getResources().getColor(type == 1 ? C8207R.color.blue_0099ff : C8207R.color.color_333333));
        this.f56439e.setTextColor(this.f56435a.getResources().getColor(type == 2 ? C8207R.color.blue_0099ff : C8207R.color.color_333333));
        super.show();
    }

    /* renamed from: a */
    public static /* synthetic */ void m61415a(DialogC15911o2 dialogC15911o2, View view) {
        dialogC15911o2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC15911o2.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }
}
