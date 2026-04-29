package cn.fly.verify.p088ui.component;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.InterfaceC3584j;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonAlertDialog extends Dialog implements View.OnClickListener {
    private static CommonAlertDialog dialog;
    private InterfaceC3584j callback;
    private Context context;
    private String dialogText;
    private SpannableString spannableDialogText;
    private WindowManager windowManager;

    public CommonAlertDialog(Context context) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
    }

    public static void dismissProgressDialog() {
        try {
            CommonAlertDialog commonAlertDialog = dialog;
            if (commonAlertDialog != null && commonAlertDialog.isShowing()) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException | Exception unused) {
        } finally {
            dialog = null;
        }
    }

    public static void showProgressDialog(Context context) {
        showProgressDialog(context, "", (InterfaceC3584j) null);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            dismissProgressDialog();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    public CommonAlertDialog(Context context, int i11) {
        super(context, i11);
        this.context = context;
    }

    private void initView() {
        CharSequence charSequence;
        findViewById(ResHelper.getIdRes(this.context, "fly_verify_alert_dialog_cancel")).setOnClickListener(this);
        findViewById(ResHelper.getIdRes(this.context, "fly_verify_alert_dialog_allow")).setOnClickListener(this);
        TextView textView = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_alert_dialog_text"));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.context.getResources().getColor(R.color.transparent));
        if (!TextUtils.isEmpty(this.dialogText)) {
            charSequence = this.dialogText;
        } else if (TextUtils.isEmpty(this.spannableDialogText)) {
            return;
        } else {
            charSequence = this.spannableDialogText;
        }
        textView.setText(charSequence);
    }

    public static void showProgressDialog(Context context, SpannableString spannableString, InterfaceC3584j interfaceC3584j) {
        dismissProgressDialog();
        CommonAlertDialog commonAlertDialog = new CommonAlertDialog(context, spannableString, interfaceC3584j);
        dialog = commonAlertDialog;
        commonAlertDialog.show();
    }

    public CommonAlertDialog(Context context, SpannableString spannableString, InterfaceC3584j interfaceC3584j) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
        this.spannableDialogText = spannableString;
        this.callback = interfaceC3584j;
    }

    public static void showProgressDialog(Context context, String str, InterfaceC3584j interfaceC3584j) {
        dismissProgressDialog();
        CommonAlertDialog commonAlertDialog = new CommonAlertDialog(context, str, interfaceC3584j);
        dialog = commonAlertDialog;
        commonAlertDialog.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == ResHelper.getIdRes(this.context, "fly_verify_alert_dialog_cancel")) {
            dismissProgressDialog();
        } else if (id2 == ResHelper.getIdRes(this.context, "fly_verify_alert_dialog_allow")) {
            dismissProgressDialog();
            this.callback.onResult(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(getLayoutInflater().inflate(ResHelper.getLayoutRes(this.context, "fly_verify_common_alert_dialog"), (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        initView();
    }

    public CommonAlertDialog(Context context, String str, InterfaceC3584j interfaceC3584j) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
        this.dialogText = str;
        this.callback = interfaceC3584j;
    }

    public static void showProgressDialog(Context context, String str, String str2, InterfaceC3584j interfaceC3584j) {
        dismissProgressDialog();
        CommonAlertDialog commonAlertDialog = new CommonAlertDialog(context, str, str2, interfaceC3584j);
        dialog = commonAlertDialog;
        commonAlertDialog.show();
    }

    public CommonAlertDialog(Context context, String str, String str2, InterfaceC3584j interfaceC3584j) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
        this.dialogText = str2;
        this.callback = interfaceC3584j;
    }
}
