package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoteCommentDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: b */
    public TextView f63074b;

    /* renamed from: c */
    public TextView f63075c;

    /* renamed from: d */
    public TextView f63076d;

    /* renamed from: e */
    public InterfaceC17552a f63077e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteCommentDialog$a */
    public interface InterfaceC17552a {
        /* renamed from: a */
        void mo68500a();

        /* renamed from: b */
        void mo68501b();

        void onCancel();
    }

    public CreateNoteCommentDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        m68498b();
    }

    /* renamed from: b */
    private void m68498b() {
        super.setContentView(C8207R.layout.create_note_comment_dialog);
        this.f63074b = (TextView) findViewById(C8207R.id.tvFavourite);
        this.f63075c = (TextView) findViewById(C8207R.id.tvFeedBack);
        this.f63076d = (TextView) findViewById(C8207R.id.tvCancel);
        this.f63074b.setOnClickListener(this);
        this.f63075c.setOnClickListener(this);
        this.f63076d.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m68499c(InterfaceC17552a onDialogItemClickListener) {
        this.f63077e = onDialogItemClickListener;
    }

    public CreateNoteCommentDialog(Context context) {
        super(context, C8207R.style.customer_dialog);
        m68498b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f63074b)) {
            InterfaceC17552a interfaceC17552a = this.f63077e;
            if (interfaceC17552a != null) {
                interfaceC17552a.mo68501b();
            }
            dismiss();
        } else if (v11.equals(this.f63075c)) {
            InterfaceC17552a interfaceC17552a2 = this.f63077e;
            if (interfaceC17552a2 != null) {
                interfaceC17552a2.mo68500a();
            }
            dismiss();
        } else if (v11.equals(this.f63076d)) {
            InterfaceC17552a interfaceC17552a3 = this.f63077e;
            if (interfaceC17552a3 != null) {
                interfaceC17552a3.onCancel();
            }
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }
}
