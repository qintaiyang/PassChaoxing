package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import eg.C32813c;
import java.util.Map;
import p010a9.InterfaceC0113c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PwdEnterConfirmDialog extends CustomerDialog {

    /* renamed from: o */
    public final TextView f38803o;

    /* renamed from: p */
    public final ImageView f38804p;

    /* renamed from: q */
    public final View f38805q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.PwdEnterConfirmDialog$a */
    public class ViewOnClickListenerC11399a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f38806a;

        public ViewOnClickListenerC11399a(final EditText val$editText) {
            this.f38806a = val$editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f38806a.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.PwdEnterConfirmDialog$b */
    public class DialogInterfaceOnClickListenerC11400b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0113c f38808a;

        public DialogInterfaceOnClickListenerC11400b(final InterfaceC0113c val$callback) {
            this.f38808a = val$callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            InterfaceC0113c interfaceC0113c = this.f38808a;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.PwdEnterConfirmDialog$c */
    public class DialogInterfaceOnClickListenerC11401c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f38810a;

        /* renamed from: b */
        public final /* synthetic */ Context f38811b;

        /* renamed from: c */
        public final /* synthetic */ CheckBox f38812c;

        /* renamed from: d */
        public final /* synthetic */ String f38813d;

        /* renamed from: e */
        public final /* synthetic */ String f38814e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0113c f38815f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.view.PwdEnterConfirmDialog$c$a */
        public class a implements Observer<C32518b<TData<Map<String, Object>>>> {

            /* renamed from: a */
            public final /* synthetic */ DialogInterface f38817a;

            public a(final DialogInterface val$dialog) {
                this.f38817a = val$dialog;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(C32518b<TData<Map<String, Object>>> tDataApiResponse) {
                if (tDataApiResponse.m132375f()) {
                    return;
                }
                if (!tDataApiResponse.m132376g()) {
                    PwdEnterConfirmDialog.this.m43792T(null);
                    return;
                }
                TData<Map<String, Object>> tData = tDataApiResponse.f125855c;
                if (tData == null) {
                    PwdEnterConfirmDialog.this.m43792T(null);
                    return;
                }
                if (tData.getResult() != 1) {
                    PwdEnterConfirmDialog.this.m43792T(tData.getErrorMsg());
                    return;
                }
                PwdEnterConfirmDialog.this.f38803o.setVisibility(8);
                PwdEnterConfirmDialog.this.f38804p.setVisibility(4);
                PwdEnterConfirmDialog.this.f38805q.setBackgroundResource(C8207R.drawable.enter_course_pwd_edit_bg);
                InterfaceC0113c interfaceC0113c = DialogInterfaceOnClickListenerC11401c.this.f38815f;
                if (interfaceC0113c != null) {
                    interfaceC0113c.onSuccess(Boolean.TRUE);
                }
                this.f38817a.dismiss();
            }
        }

        public DialogInterfaceOnClickListenerC11401c(final EditText val$editText, final Context val$context, final CheckBox val$cb, final String val$uuid, final String val$qrcode, final InterfaceC0113c val$callback) {
            this.f38810a = val$editText;
            this.f38811b = val$context;
            this.f38812c = val$cb;
            this.f38813d = val$uuid;
            this.f38814e = val$qrcode;
            this.f38815f = val$callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            try {
                String strValueOf = String.valueOf(this.f38810a.getText());
                if (TextUtils.isEmpty(strValueOf)) {
                    PwdEnterConfirmDialog.this.m43792T(this.f38811b.getString(C8207R.string.course_online_enter_pwd_title_pwd_empty_err));
                    return;
                }
                boolean zIsChecked = this.f38812c.isChecked();
                C32813c.m133414d(this.f38811b, this.f38813d, strValueOf, this.f38814e, zIsChecked ? 1 : 0, new a(dialogInterface));
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22955z("PwdEnterConfirmDialog", e11);
            }
        }
    }

    /* renamed from: T */
    public final void m43792T(String err) {
        this.f38804p.setVisibility(0);
        this.f38803o.setVisibility(0);
        this.f38805q.setBackgroundResource(C8207R.drawable.enter_course_pwd_edit_bg_err);
        TextView textView = this.f38803o;
        if (TextUtils.isEmpty(err)) {
            err = this.f21063a.getString(C8207R.string.course_online_enter_pwd_title_pwd_err);
        }
        textView.setText(err);
    }

    public PwdEnterConfirmDialog(@NonNull Context context, String uuid, String qrcode, InterfaceC0113c<Boolean> callback) {
        super(context);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_enter_course_pwd_edit, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.editTextPanel);
        this.f38805q = viewFindViewById;
        EditText editText = (EditText) viewInflate.findViewById(C8207R.id.editPwd);
        editText.setHint(context.getString(C8207R.string.course_online_enter_pwd_edit_hint));
        editText.setInputType(2);
        viewFindViewById.setBackgroundResource(C8207R.drawable.enter_course_pwd_edit_bg);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.img_clear);
        this.f38804p = imageView;
        imageView.setVisibility(4);
        imageView.setOnClickListener(new ViewOnClickListenerC11399a(editText));
        m24870i(viewInflate);
        TextView textView = new TextView(context);
        this.f38803o = textView;
        textView.setText(context.getString(C8207R.string.course_online_enter_pwd_title_pwd_err));
        textView.setTextColor(Color.parseColor("#FF3B30"));
        textView.setTextSize(14.0f);
        int iM23592a = (int) C6514d.m23592a(context, 10.0f);
        textView.setPadding(iM23592a, iM23592a, iM23592a, 0);
        textView.setGravity(8388627);
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C8207R.layout.layout_checkbox_textview, (ViewGroup) null);
        ((TextView) linearLayout.findViewById(C8207R.id.tvTips)).setText(context.getString(C8207R.string.course_online_enter_pwd_cb_title));
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(C8207R.id.f26735cb);
        m24870i(textView);
        linearLayout.setGravity(8388627);
        linearLayout.setPadding(iM23592a, iM23592a, iM23592a, 0);
        m24870i(linearLayout);
        m24879v(context.getString(C8207R.string.course_online_enter_pwd_title));
        m24864I(context.getString(C8207R.string.course_online_enter_pwd_cancel), new DialogInterfaceOnClickListenerC11400b(callback));
        m24882y(false);
        m24869N(context.getString(C8207R.string.course_online_enter_pwd_confirm), new DialogInterfaceOnClickListenerC11401c(editText, context, checkBox, uuid, qrcode, callback));
    }
}
