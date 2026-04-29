package com.chaoxing.study.contacts.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactVerifyPwdDialog extends BaseDialog {

    /* renamed from: b */
    public Activity f93116b;

    /* renamed from: c */
    public ContactVerifyPwdInputView f93117c;

    /* renamed from: d */
    public GridView f93118d;

    /* renamed from: e */
    public C24531c f93119e;

    /* renamed from: f */
    public LinearLayout f93120f;

    /* renamed from: g */
    public InterfaceC24511b f93121g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.ContactVerifyPwdDialog$a */
    public class C24510a implements AdapterView.OnItemClickListener {
        public C24510a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String string = parent.getItemAtPosition(position).toString();
            if (!"".equals(string)) {
                if ("del".equals(string)) {
                    ContactVerifyPwdDialog.this.f93117c.m100219c();
                } else {
                    if (ContactVerifyPwdDialog.this.f93117c.getInputText().length() >= 6) {
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                    ContactVerifyPwdDialog.this.f93117c.m100217a(string);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ContactVerifyPwdDialog$b */
    public interface InterfaceC24511b {
        void onClick();
    }

    public ContactVerifyPwdDialog(Activity activity) {
        super(activity, C24133R.style.customer_dialog);
        this.f93116b = activity;
        m100215h();
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m100211d(ContactVerifyPwdDialog contactVerifyPwdDialog, View view, MotionEvent motionEvent) {
        contactVerifyPwdDialog.f93120f.setVisibility(0);
        return false;
    }

    /* renamed from: f */
    public void m100213f() {
        this.f93117c.m100218b();
    }

    /* renamed from: g */
    public String m100214g() {
        return this.f93117c.getInputText();
    }

    /* renamed from: h */
    public final void m100215h() {
        View viewInflate = LayoutInflater.from(this.f93116b).inflate(C24133R.layout.popup_verify_pwd_contact, (ViewGroup) null);
        this.f93117c = (ContactVerifyPwdInputView) viewInflate.findViewById(C24133R.id.contact_view_input);
        this.f93118d = (GridView) viewInflate.findViewById(C24133R.id.gv_keyboard);
        this.f93120f = (LinearLayout) viewInflate.findViewById(C24133R.id.ll_gridView);
        C24531c c24531c = new C24531c();
        this.f93119e = c24531c;
        this.f93118d.setAdapter((ListAdapter) c24531c);
        this.f93118d.setOnItemClickListener(new C24510a());
        this.f93117c.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.study.contacts.widget.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ContactVerifyPwdDialog.m100211d(this.f93360a, view, motionEvent);
            }
        });
        viewInflate.findViewById(C24133R.id.btnCancel).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactVerifyPwdDialog.m100209b(this.f93361a, view);
            }
        });
        viewInflate.findViewById(C24133R.id.btnOk).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactVerifyPwdDialog.m100210c(this.f93362a, view);
            }
        });
        setContentView(viewInflate);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
    }

    /* renamed from: i */
    public void m100216i(InterfaceC24511b clickListener) {
        this.f93121g = clickListener;
    }

    /* renamed from: b */
    public static /* synthetic */ void m100209b(ContactVerifyPwdDialog contactVerifyPwdDialog, View view) {
        contactVerifyPwdDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        contactVerifyPwdDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m100210c(ContactVerifyPwdDialog contactVerifyPwdDialog, View view) {
        contactVerifyPwdDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC24511b interfaceC24511b = contactVerifyPwdDialog.f93121g;
        if (interfaceC24511b != null) {
            interfaceC24511b.onClick();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }
}
