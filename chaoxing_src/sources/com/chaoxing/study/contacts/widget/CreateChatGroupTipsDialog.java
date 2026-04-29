package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CreateChatGroupTipsDialog extends BaseDialog {

    /* renamed from: b */
    public Context f93137b;

    /* renamed from: c */
    public ImageView f93138c;

    /* renamed from: d */
    public TextView f93139d;

    /* renamed from: e */
    public TextView f93140e;

    /* renamed from: f */
    public InterfaceC24518a f93141f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.CreateChatGroupTipsDialog$a */
    public interface InterfaceC24518a {
        /* renamed from: a */
        void mo99434a();

        /* renamed from: b */
        void mo99435b();
    }

    public CreateChatGroupTipsDialog(@NonNull Context context) {
        super(context, C24133R.style.customer_dialog);
        this.f93137b = context;
        m100231e();
    }

    /* renamed from: e */
    private void m100231e() {
        setContentView(C24133R.layout.create_chatgroup_tips);
        this.f93138c = (ImageView) findViewById(C24133R.id.imTips);
        this.f93139d = (TextView) findViewById(C24133R.id.btnCancel);
        this.f93140e = (TextView) findViewById(C24133R.id.btnOk);
        this.f93138c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.widget.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateChatGroupTipsDialog.m100229c(this.f93393a, view);
            }
        });
        this.f93139d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.widget.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateChatGroupTipsDialog.m100230d(this.f93394a, view);
            }
        });
        this.f93140e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.widget.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateChatGroupTipsDialog.m100228b(this.f93395a, view);
            }
        });
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
    }

    /* renamed from: f */
    public void m100232f(InterfaceC24518a clickListener) {
        this.f93141f = clickListener;
    }

    /* renamed from: b */
    public static /* synthetic */ void m100228b(CreateChatGroupTipsDialog createChatGroupTipsDialog, View view) {
        createChatGroupTipsDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC24518a interfaceC24518a = createChatGroupTipsDialog.f93141f;
        if (interfaceC24518a != null) {
            interfaceC24518a.mo99435b();
        }
        createChatGroupTipsDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m100229c(CreateChatGroupTipsDialog createChatGroupTipsDialog, View view) {
        createChatGroupTipsDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC24518a interfaceC24518a = createChatGroupTipsDialog.f93141f;
        if (interfaceC24518a != null) {
            interfaceC24518a.mo99434a();
        }
        createChatGroupTipsDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m100230d(CreateChatGroupTipsDialog createChatGroupTipsDialog, View view) {
        createChatGroupTipsDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        createChatGroupTipsDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }
}
