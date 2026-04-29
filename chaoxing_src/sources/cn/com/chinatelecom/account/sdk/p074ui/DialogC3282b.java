package cn.com.chinatelecom.account.sdk.p074ui;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.PrivacyAgreementConfig;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import cn.com.chinatelecom.account.sdk.p072a.C3267d;
import cn.com.chinatelecom.account.sdk.p073b.C3269a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DialogC3282b extends Dialog {

    /* renamed from: a */
    private a f4566a;

    /* renamed from: b */
    private Context f4567b;

    /* renamed from: c */
    private AuthPageConfig f4568c;

    /* renamed from: d */
    private AuthViewConfig f4569d;

    /* renamed from: e */
    private TextView f4570e;

    /* renamed from: f */
    private View f4571f;

    /* renamed from: g */
    private View f4572g;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.b$a */
    public interface a {
        /* renamed from: a */
        void mo6138a();
    }

    /* renamed from: a */
    private void m6140a() {
        this.f4570e = (TextView) findViewById(this.f4568c.m5894l());
        this.f4571f = findViewById(this.f4568c.m5895m());
        this.f4572g = findViewById(this.f4568c.m5896n());
        AuthViewConfig authViewConfig = this.f4569d;
        if (authViewConfig == null || authViewConfig.f4355ak == 0) {
            m6141b();
        }
        this.f4571f.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DialogC3282b.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.f4572g.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (DialogC3282b.this.f4566a != null) {
                    DialogC3282b.this.f4566a.mo6138a();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    /* renamed from: b */
    private void m6141b() {
        try {
            CharSequence text = this.f4570e.getText();
            if (text.length() >= 18) {
                String str = (String) this.f4570e.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                spannableStringBuilder.setSpan(new C3269a(this.f4567b, C3264a.m6044a().m6054b(null), "", 0, str), 5, 18, 33);
                this.f4570e.setText(spannableStringBuilder);
                this.f4570e.setMovementMethod(LinkMovementMethod.getInstance());
                this.f4570e.setHighlightColor(this.f4567b.getResources().getColor(R.color.transparent));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m6142c() {
        int i11 = this.f4569d.f4351ag;
        if (i11 != 0) {
            findViewById(i11).setBackgroundResource(this.f4569d.f4352ah);
            int i12 = this.f4569d.f4353ai;
            if (i12 != 0) {
                View view = this.f4571f;
                if ((view instanceof TextView) && (this.f4572g instanceof TextView)) {
                    ((TextView) view).setTextColor(i12);
                    ((TextView) this.f4572g).setTextColor(this.f4569d.f4353ai);
                }
            }
            int i13 = this.f4569d.f4354aj;
            if (i13 != 0) {
                View view2 = this.f4571f;
                if ((view2 instanceof TextView) && (this.f4572g instanceof TextView)) {
                    ((TextView) view2).setTextSize(i13);
                    ((TextView) this.f4572g).setTextSize(this.f4569d.f4354aj);
                }
            }
        }
        AuthViewConfig authViewConfig = this.f4569d;
        if (authViewConfig.f4355ak != 0) {
            if (authViewConfig.f4350af != null) {
                m6143d();
            } else {
                m6144e();
            }
        }
    }

    /* renamed from: d */
    private void m6143d() {
        TextView textView = (TextView) findViewById(this.f4569d.f4355ak);
        PrivacyAgreementConfig privacyAgreementConfig = this.f4569d.f4350af;
        String str = privacyAgreementConfig.dialogPrivacyText;
        int i11 = privacyAgreementConfig.dialogPrivacyTextColor;
        int i12 = privacyAgreementConfig.dialogPrivacyTextSize;
        if (i11 != 0) {
            textView.setTextColor(i11);
        }
        if (i12 != 0) {
            textView.setTextSize(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM6047a = C3264a.m6044a().m6047a(this.f4569d.f4350af);
        String strM6054b = C3264a.m6044a().m6054b(this.f4569d.f4350af);
        String str2 = this.f4569d.f4350af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM6047a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM6047a);
                spannableStringBuilder2.setSpan(new C3269a(this.f4567b, strM6054b, "", this.f4569d.f4350af.dialogOperatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM6047a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C3269a(this.f4567b, strM6054b, "", this.f4569d.f4350af.dialogOperatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Context context = this.f4567b;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f4569d.f4350af;
                    spannableStringBuilder4.setSpan(new C3269a(context, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM6047a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM6047a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C3269a(this.f4567b, strM6054b, "", this.f4569d.f4350af.dialogOperatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Context context2 = this.f4567b;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f4569d.f4350af;
                    spannableStringBuilder6.setSpan(new C3269a(context2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f4567b.getResources().getColor(R.color.transparent));
    }

    /* renamed from: e */
    private void m6144e() {
        TextView textView = (TextView) findViewById(this.f4569d.f4355ak);
        if (!TextUtils.isEmpty(this.f4569d.f4356al)) {
            textView.setText(this.f4569d.f4356al);
        }
        int i11 = this.f4569d.f4357am;
        if (i11 != 0) {
            textView.setTextColor(i11);
        }
        int i12 = this.f4569d.f4358an;
        if (i12 != 0) {
            textView.setTextSize(i12);
        }
        if (TextUtils.isEmpty(this.f4569d.f4356al)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f4569d;
        if (authViewConfig.f4360ap == 0 && authViewConfig.f4363as == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4569d.f4356al);
        AuthViewConfig authViewConfig2 = this.f4569d;
        int i13 = authViewConfig2.f4360ap;
        if (i13 != 0 && authViewConfig2.f4359ao < i13) {
            C3269a c3269a = new C3269a(this.f4567b, C3264a.m6044a().m6054b(null), "", this.f4569d.f4361aq, "");
            AuthViewConfig authViewConfig3 = this.f4569d;
            spannableStringBuilder.setSpan(c3269a, authViewConfig3.f4359ao, authViewConfig3.f4360ap, 33);
        }
        AuthViewConfig authViewConfig4 = this.f4569d;
        int i14 = authViewConfig4.f4363as;
        if (i14 != 0 && authViewConfig4.f4362ar < i14) {
            Context context = this.f4567b;
            AuthViewConfig authViewConfig5 = this.f4569d;
            C3269a c3269a2 = new C3269a(context, authViewConfig5.f4365au, authViewConfig5.f4366av, authViewConfig5.f4364at, "");
            AuthViewConfig authViewConfig6 = this.f4569d;
            spannableStringBuilder.setSpan(c3269a2, authViewConfig6.f4362ar, authViewConfig6.f4363as, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f4567b.getResources().getColor(R.color.transparent));
    }

    public DialogC3282b(Context context, int i11) {
        super(context, i11);
        this.f4567b = context;
    }

    /* renamed from: a */
    public void m6145a(a aVar) {
        this.f4566a = aVar;
        show();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM6072b = C3267d.m6067a().m6072b();
        this.f4568c = authPageConfigM6072b;
        if (authPageConfigM6072b == null) {
            dismiss();
            return;
        }
        this.f4569d = C3267d.m6067a().m6074c();
        setContentView(this.f4568c.m5893k());
        setCanceledOnTouchOutside(false);
        m6140a();
        if (this.f4569d != null) {
            m6142c();
        }
    }
}
