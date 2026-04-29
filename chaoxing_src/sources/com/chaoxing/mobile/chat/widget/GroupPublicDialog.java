package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.util.C22799v0;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupPublicDialog extends BaseDialog {

    /* renamed from: b */
    public Context f34141b;

    /* renamed from: c */
    public TextView f34142c;

    /* renamed from: d */
    public TextView f34143d;

    /* renamed from: e */
    public TextView f34144e;

    /* renamed from: f */
    public Button f34145f;

    /* renamed from: g */
    public Button f34146g;

    /* renamed from: h */
    public Button f34147h;

    /* renamed from: i */
    public boolean f34148i;

    /* renamed from: j */
    public DialogInterface.OnClickListener f34149j;

    /* renamed from: k */
    public DialogInterface.OnClickListener f34150k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f34151l;

    /* renamed from: m */
    public ChatGroupPublicBean f34152m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.GroupPublicDialog$a */
    public class ViewOnClickListenerC10155a implements View.OnClickListener {
        public ViewOnClickListenerC10155a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(GroupPublicDialog.this.f34146g)) {
                if (GroupPublicDialog.this.f34152m != null) {
                    C22799v0.m91520b(GroupPublicDialog.this.getContext(), GroupPublicDialog.this.f21063a.getString(C8207R.string.pcenter_wechat_group_public), GroupPublicDialog.this.f34152m.getUrl());
                }
                if (GroupPublicDialog.this.f34148i) {
                    GroupPublicDialog.this.dismiss();
                }
            } else if (v11.equals(GroupPublicDialog.this.f34145f)) {
                if (GroupPublicDialog.this.f34150k != null) {
                    GroupPublicDialog.this.f34150k.onClick(GroupPublicDialog.this, -2);
                }
                GroupPublicDialog.this.dismiss();
            } else if (v11.equals(GroupPublicDialog.this.f34147h)) {
                if (GroupPublicDialog.this.f34151l != null) {
                    GroupPublicDialog.this.f34151l.onClick(GroupPublicDialog.this, -3);
                }
                GroupPublicDialog.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public GroupPublicDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f34148i = true;
        this.f34141b = context;
        m38761l();
    }

    /* renamed from: p */
    public GroupPublicDialog m38767p(int textId, DialogInterface.OnClickListener negativeListener) {
        return m38768q(null, textId, negativeListener);
    }

    /* renamed from: r */
    public GroupPublicDialog m38769r(String text, DialogInterface.OnClickListener negativeListener) {
        return m38768q(text, 0, negativeListener);
    }

    /* renamed from: s */
    public GroupPublicDialog m38770s(int textId, DialogInterface.OnClickListener negativeListener) {
        return m38765n(null, textId, negativeListener);
    }

    /* renamed from: t */
    public GroupPublicDialog m38771t(String text, DialogInterface.OnClickListener negativeListener) {
        return m38765n(text, 0, negativeListener);
    }

    /* renamed from: u */
    public GroupPublicDialog m38772u(int textId, DialogInterface.OnClickListener positiveListener) {
        return m38773v(null, textId, positiveListener);
    }

    /* renamed from: w */
    public GroupPublicDialog m38774w(String text, DialogInterface.OnClickListener positiveListener) {
        return m38773v(text, 0, positiveListener);
    }

    /* renamed from: l */
    private void m38761l() {
        super.setContentView(C8207R.layout.dialog_group_public);
        this.f34142c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f34143d = (TextView) findViewById(C8207R.id.tvName);
        this.f34144e = (TextView) findViewById(C8207R.id.tvContent);
        this.f34145f = (Button) findViewById(C8207R.id.btnCancel);
        this.f34146g = (Button) findViewById(C8207R.id.btnOk);
        this.f34147h = (Button) findViewById(C8207R.id.btnNeutral);
        ViewOnClickListenerC10155a viewOnClickListenerC10155a = new ViewOnClickListenerC10155a();
        this.f34145f.setOnClickListener(viewOnClickListenerC10155a);
        this.f34146g.setOnClickListener(viewOnClickListenerC10155a);
        this.f34147h.setOnClickListener(viewOnClickListenerC10155a);
        m38764m();
    }

    /* renamed from: j */
    public Button m38762j() {
        return this.f34146g;
    }

    /* renamed from: k */
    public TextView m38763k() {
        return this.f34144e;
    }

    /* renamed from: m */
    public final void m38764m() {
        ChatGroupPublicBean chatGroupPublicBean = this.f34152m;
        if (chatGroupPublicBean != null) {
            C6784m.m24777m(this.f34142c, chatGroupPublicBean.getTitle());
            C6784m.m24779o(this.f34142c, !C26117w.m106867s(this.f34152m.getTitle()));
            C6784m.m24777m(this.f34144e, this.f34152m.getContent());
            C6784m.m24779o(this.f34144e, !C26117w.m106867s(this.f34152m.getContent()));
            StringBuilder sb2 = new StringBuilder();
            if (!C26117w.m106867s(this.f34152m.getCreateName())) {
                sb2.append(this.f34152m.getCreateName() + " ");
            }
            String strM38273f = C10025l.m38273f(this.f34152m.getUpdateTime());
            if (!C26117w.m106867s(strM38273f)) {
                sb2.append(strM38273f);
            }
            this.f34143d.setText(sb2.toString());
        }
    }

    /* renamed from: n */
    public final GroupPublicDialog m38765n(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f34147h.setVisibility(0);
        if (text != null) {
            this.f34147h.setText(text);
        } else {
            this.f34147h.setText(textId);
        }
        this.f34151l = neutralListener;
        return this;
    }

    /* renamed from: o */
    public void m38766o(boolean isbtnOkDismissDialog) {
        this.f34148i = isbtnOkDismissDialog;
    }

    /* renamed from: q */
    public final GroupPublicDialog m38768q(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        if (text != null) {
            this.f34145f.setText(text);
        } else {
            this.f34145f.setText(textId);
        }
        this.f34150k = negativeListener;
        return this;
    }

    /* renamed from: v */
    public final GroupPublicDialog m38773v(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        if (text != null) {
            this.f34146g.setText(text);
        } else {
            this.f34146g.setText(textId);
        }
        this.f34149j = positiveListener;
        return this;
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }

    public GroupPublicDialog(Context context, ChatGroupPublicBean bean) {
        super(context, C8207R.style.customer_dialog);
        this.f34148i = true;
        this.f34141b = context;
        this.f34152m = bean;
        m38761l();
    }
}
