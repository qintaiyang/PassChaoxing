package cn.fly.verify.p088ui.component;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LoginAdapter {
    private Activity activity;
    private Button btnLogin;
    private CheckBox cbAgreement;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private ImageView ivLeftClose;
    private ImageView ivLogo;
    private View.OnClickListener listener;
    private String operator;
    private RelativeLayout rlAgreement;
    private RelativeLayout rlPhone;
    private RelativeLayout rlTitle;
    private TextView tvAgreement;
    private TextView tvCenterText;
    private TextView tvSecurityPhone;
    private TextView tvSlogan;
    private TextView tvSwitchAcc;
    private ViewGroup vgBody;
    private ViewGroup vgContainer;

    public Activity getActivity() {
        return this.activity;
    }

    public CheckBox getAgreementCheckbox() {
        return this.cbAgreement;
    }

    public RelativeLayout getAgreementLayout() {
        return this.rlAgreement;
    }

    public TextView getAgreementText() {
        return this.tvAgreement;
    }

    public ViewGroup getBodyView() {
        return this.vgBody;
    }

    public TextView getCenterText() {
        return this.tvCenterText;
    }

    public ViewGroup getContainerView() {
        return this.vgContainer;
    }

    public ImageView getLeftCloseImage() {
        return this.ivLeftClose;
    }

    public Button getLoginBtn() {
        return this.btnLogin;
    }

    public ImageView getLogoImage() {
        return this.ivLogo;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getOperatorName() {
        return this.operator;
    }

    public RelativeLayout getPhoneLayout() {
        return this.rlPhone;
    }

    public TextView getSecurityPhoneText() {
        return this.tvSecurityPhone;
    }

    public TextView getSloganText() {
        return this.tvSlogan;
    }

    public TextView getSwitchAccText() {
        return this.tvSwitchAcc;
    }

    public RelativeLayout getTitlelayout() {
        return this.rlTitle;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void setAgreementCheckbox(CheckBox checkBox) {
        this.cbAgreement = checkBox;
    }

    public void setAgreementLayout(RelativeLayout relativeLayout) {
        this.rlAgreement = relativeLayout;
    }

    public void setAgreementText(TextView textView) {
        this.tvAgreement = textView;
    }

    public void setBodyView(ViewGroup viewGroup) {
        this.vgBody = viewGroup;
    }

    public void setCenterText(TextView textView) {
        this.tvCenterText = textView;
    }

    public void setContainerView(ViewGroup viewGroup) {
        this.vgContainer = viewGroup;
    }

    public void setLeftCloseImage(ImageView imageView) {
        this.ivLeftClose = imageView;
    }

    public void setLoginBtn(Button button) {
        this.btnLogin = button;
    }

    public void setLogoImage(ImageView imageView) {
        this.ivLogo = imageView;
    }

    public void setOnCheckChangedListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.checkedChangeListener = onCheckedChangeListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setOperatorName(String str) {
        this.operator = str;
    }

    public void setPhoneLayout(RelativeLayout relativeLayout) {
        this.rlPhone = relativeLayout;
    }

    public void setSecurityPhoneText(TextView textView) {
        this.tvSecurityPhone = textView;
    }

    public void setSloganText(TextView textView) {
        this.tvSlogan = textView;
    }

    public void setSwitchAccText(TextView textView) {
        this.tvSwitchAcc = textView;
    }

    public void setTitleLayout(RelativeLayout relativeLayout) {
        this.rlTitle = relativeLayout;
    }

    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (compoundButton.getId() == this.cbAgreement.getId() && (onCheckedChangeListener = this.checkedChangeListener) != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z11);
        }
    }

    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if ((this.listener != null && id2 == this.btnLogin.getId()) || id2 == this.tvSwitchAcc.getId() || id2 == this.ivLeftClose.getId() || id2 == this.cbAgreement.getId()) {
            this.listener.onClick(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }
}
