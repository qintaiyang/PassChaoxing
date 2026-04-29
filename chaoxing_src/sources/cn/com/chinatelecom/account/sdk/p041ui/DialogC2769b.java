package cn.com.chinatelecom.account.sdk.p041ui;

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
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import cn.com.chinatelecom.account.sdk.p039a.C2754d;
import cn.com.chinatelecom.account.sdk.p040b.C2756a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DialogC2769b extends Dialog {

    /* renamed from: a */
    private a f2865a;

    /* renamed from: b */
    private Context f2866b;

    /* renamed from: c */
    private AuthPageConfig f2867c;

    /* renamed from: d */
    private AuthViewConfig f2868d;

    /* renamed from: e */
    private TextView f2869e;

    /* renamed from: f */
    private View f2870f;

    /* renamed from: g */
    private View f2871g;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.b$a */
    public interface a {
        /* renamed from: a */
        void mo2847a();
    }

    /* renamed from: a */
    private void m2849a() {
        this.f2869e = (TextView) findViewById(this.f2867c.m2603l());
        this.f2870f = findViewById(this.f2867c.m2604m());
        this.f2871g = findViewById(this.f2867c.m2605n());
        AuthViewConfig authViewConfig = this.f2868d;
        if (authViewConfig == null || authViewConfig.f2654ak == 0) {
            m2850b();
        }
        this.f2870f.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DialogC2769b.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.f2871g.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (DialogC2769b.this.f2865a != null) {
                    DialogC2769b.this.f2865a.mo2847a();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    /* renamed from: b */
    private void m2850b() {
        try {
            CharSequence text = this.f2869e.getText();
            if (text.length() >= 18) {
                String str = (String) this.f2869e.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                spannableStringBuilder.setSpan(new C2756a(this.f2866b, C2751a.m2753a().m2763b(null), "", 0, str), 5, 18, 33);
                this.f2869e.setText(spannableStringBuilder);
                this.f2869e.setMovementMethod(LinkMovementMethod.getInstance());
                this.f2869e.setHighlightColor(this.f2866b.getResources().getColor(R.color.transparent));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m2851c() {
        int i9 = this.f2868d.f2650ag;
        if (i9 != 0) {
            findViewById(i9).setBackgroundResource(this.f2868d.f2651ah);
            int i10 = this.f2868d.f2652ai;
            if (i10 != 0) {
                View view = this.f2870f;
                if ((view instanceof TextView) && (this.f2871g instanceof TextView)) {
                    ((TextView) view).setTextColor(i10);
                    ((TextView) this.f2871g).setTextColor(this.f2868d.f2652ai);
                }
            }
            int i11 = this.f2868d.f2653aj;
            if (i11 != 0) {
                View view2 = this.f2870f;
                if ((view2 instanceof TextView) && (this.f2871g instanceof TextView)) {
                    ((TextView) view2).setTextSize(i11);
                    ((TextView) this.f2871g).setTextSize(this.f2868d.f2653aj);
                }
            }
        }
        AuthViewConfig authViewConfig = this.f2868d;
        if (authViewConfig.f2654ak != 0) {
            if (authViewConfig.f2649af != null) {
                m2852d();
            } else {
                m2853e();
            }
        }
    }

    /* renamed from: d */
    private void m2852d() {
        TextView textView = (TextView) findViewById(this.f2868d.f2654ak);
        PrivacyAgreementConfig privacyAgreementConfig = this.f2868d.f2649af;
        String str = privacyAgreementConfig.dialogPrivacyText;
        int i9 = privacyAgreementConfig.dialogPrivacyTextColor;
        int i10 = privacyAgreementConfig.dialogPrivacyTextSize;
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        if (i10 != 0) {
            textView.setTextSize(i10);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM2756a = C2751a.m2753a().m2756a(this.f2868d.f2649af);
        String strM2763b = C2751a.m2753a().m2763b(this.f2868d.f2649af);
        String str2 = this.f2868d.f2649af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM2756a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM2756a);
                spannableStringBuilder2.setSpan(new C2756a(this.f2866b, strM2763b, "", this.f2868d.f2649af.dialogOperatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM2756a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C2756a(this.f2866b, strM2763b, "", this.f2868d.f2649af.dialogOperatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Context context = this.f2866b;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f2868d.f2649af;
                    spannableStringBuilder4.setSpan(new C2756a(context, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM2756a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM2756a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C2756a(this.f2866b, strM2763b, "", this.f2868d.f2649af.dialogOperatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Context context2 = this.f2866b;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f2868d.f2649af;
                    spannableStringBuilder6.setSpan(new C2756a(context2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2866b.getResources().getColor(R.color.transparent));
    }

    /* renamed from: e */
    private void m2853e() {
        TextView textView = (TextView) findViewById(this.f2868d.f2654ak);
        if (!TextUtils.isEmpty(this.f2868d.f2655al)) {
            textView.setText(this.f2868d.f2655al);
        }
        int i9 = this.f2868d.f2656am;
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        int i10 = this.f2868d.f2657an;
        if (i10 != 0) {
            textView.setTextSize(i10);
        }
        if (TextUtils.isEmpty(this.f2868d.f2655al)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f2868d;
        if (authViewConfig.f2659ap == 0 && authViewConfig.f2662as == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2868d.f2655al);
        AuthViewConfig authViewConfig2 = this.f2868d;
        int i11 = authViewConfig2.f2659ap;
        if (i11 != 0 && authViewConfig2.f2658ao < i11) {
            C2756a c2756a = new C2756a(this.f2866b, C2751a.m2753a().m2763b(null), "", this.f2868d.f2660aq, "");
            AuthViewConfig authViewConfig3 = this.f2868d;
            spannableStringBuilder.setSpan(c2756a, authViewConfig3.f2658ao, authViewConfig3.f2659ap, 33);
        }
        AuthViewConfig authViewConfig4 = this.f2868d;
        int i12 = authViewConfig4.f2662as;
        if (i12 != 0 && authViewConfig4.f2661ar < i12) {
            Context context = this.f2866b;
            AuthViewConfig authViewConfig5 = this.f2868d;
            C2756a c2756a2 = new C2756a(context, authViewConfig5.f2664au, authViewConfig5.f2665av, authViewConfig5.f2663at, "");
            AuthViewConfig authViewConfig6 = this.f2868d;
            spannableStringBuilder.setSpan(c2756a2, authViewConfig6.f2661ar, authViewConfig6.f2662as, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2866b.getResources().getColor(R.color.transparent));
    }

    public DialogC2769b(Context context, int i9) {
        super(context, i9);
        this.f2866b = context;
    }

    /* renamed from: a */
    public void m2854a(a aVar) {
        this.f2865a = aVar;
        show();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM2781b = C2754d.m2776a().m2781b();
        this.f2867c = authPageConfigM2781b;
        if (authPageConfigM2781b == null) {
            dismiss();
            return;
        }
        this.f2868d = C2754d.m2776a().m2783c();
        setContentView(this.f2867c.m2602k());
        setCanceledOnTouchOutside(false);
        m2849a();
        if (this.f2868d != null) {
            m2851c();
        }
    }
}
