package cn.com.chinatelecom.account.sdk.p026ui;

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
import cn.com.chinatelecom.account.sdk.p024a.C2668a;
import cn.com.chinatelecom.account.sdk.p024a.C2671d;
import cn.com.chinatelecom.account.sdk.p025b.C2673a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DialogC2686b extends Dialog {

    /* renamed from: a */
    private a f2623a;

    /* renamed from: b */
    private Context f2624b;

    /* renamed from: c */
    private AuthPageConfig f2625c;

    /* renamed from: d */
    private AuthViewConfig f2626d;

    /* renamed from: e */
    private TextView f2627e;

    /* renamed from: f */
    private View f2628f;

    /* renamed from: g */
    private View f2629g;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.b$a */
    public interface a {
        /* renamed from: a */
        void mo2542a();
    }

    /* renamed from: a */
    private void m2544a() {
        this.f2627e = (TextView) findViewById(this.f2625c.m2298l());
        this.f2628f = findViewById(this.f2625c.m2299m());
        this.f2629g = findViewById(this.f2625c.m2300n());
        AuthViewConfig authViewConfig = this.f2626d;
        if (authViewConfig == null || authViewConfig.f2412ak == 0) {
            m2545b();
        }
        this.f2628f.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DialogC2686b.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.f2629g.setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (DialogC2686b.this.f2623a != null) {
                    DialogC2686b.this.f2623a.mo2542a();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    /* renamed from: b */
    private void m2545b() {
        try {
            CharSequence text = this.f2627e.getText();
            if (text.length() >= 18) {
                String str = (String) this.f2627e.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                spannableStringBuilder.setSpan(new C2673a(this.f2624b, C2668a.m2448a().m2458b(null), "", 0, str), 5, 18, 33);
                this.f2627e.setText(spannableStringBuilder);
                this.f2627e.setMovementMethod(LinkMovementMethod.getInstance());
                this.f2627e.setHighlightColor(this.f2624b.getResources().getColor(R.color.transparent));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m2546c() {
        int i2 = this.f2626d.f2408ag;
        if (i2 != 0) {
            findViewById(i2).setBackgroundResource(this.f2626d.f2409ah);
            int i3 = this.f2626d.f2410ai;
            if (i3 != 0) {
                View view = this.f2628f;
                if ((view instanceof TextView) && (this.f2629g instanceof TextView)) {
                    ((TextView) view).setTextColor(i3);
                    ((TextView) this.f2629g).setTextColor(this.f2626d.f2410ai);
                }
            }
            int i4 = this.f2626d.f2411aj;
            if (i4 != 0) {
                View view2 = this.f2628f;
                if ((view2 instanceof TextView) && (this.f2629g instanceof TextView)) {
                    ((TextView) view2).setTextSize(i4);
                    ((TextView) this.f2629g).setTextSize(this.f2626d.f2411aj);
                }
            }
        }
        AuthViewConfig authViewConfig = this.f2626d;
        if (authViewConfig.f2412ak != 0) {
            if (authViewConfig.f2407af != null) {
                m2547d();
            } else {
                m2548e();
            }
        }
    }

    /* renamed from: d */
    private void m2547d() {
        TextView textView = (TextView) findViewById(this.f2626d.f2412ak);
        PrivacyAgreementConfig privacyAgreementConfig = this.f2626d.f2407af;
        String str = privacyAgreementConfig.dialogPrivacyText;
        int i2 = privacyAgreementConfig.dialogPrivacyTextColor;
        int i3 = privacyAgreementConfig.dialogPrivacyTextSize;
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        if (i3 != 0) {
            textView.setTextSize(i3);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM2451a = C2668a.m2448a().m2451a(this.f2626d.f2407af);
        String strM2458b = C2668a.m2448a().m2458b(this.f2626d.f2407af);
        String str2 = this.f2626d.f2407af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM2451a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM2451a);
                spannableStringBuilder2.setSpan(new C2673a(this.f2624b, strM2458b, "", this.f2626d.f2407af.dialogOperatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM2451a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C2673a(this.f2624b, strM2458b, "", this.f2626d.f2407af.dialogOperatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Context context = this.f2624b;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f2626d.f2407af;
                    spannableStringBuilder4.setSpan(new C2673a(context, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM2451a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM2451a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C2673a(this.f2624b, strM2458b, "", this.f2626d.f2407af.dialogOperatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Context context2 = this.f2624b;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f2626d.f2407af;
                    spannableStringBuilder6.setSpan(new C2673a(context2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.dialogCustomAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2624b.getResources().getColor(R.color.transparent));
    }

    /* renamed from: e */
    private void m2548e() {
        TextView textView = (TextView) findViewById(this.f2626d.f2412ak);
        if (!TextUtils.isEmpty(this.f2626d.f2413al)) {
            textView.setText(this.f2626d.f2413al);
        }
        int i2 = this.f2626d.f2414am;
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        int i3 = this.f2626d.f2415an;
        if (i3 != 0) {
            textView.setTextSize(i3);
        }
        if (TextUtils.isEmpty(this.f2626d.f2413al)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f2626d;
        if (authViewConfig.f2417ap == 0 && authViewConfig.f2420as == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2626d.f2413al);
        AuthViewConfig authViewConfig2 = this.f2626d;
        int i4 = authViewConfig2.f2417ap;
        if (i4 != 0 && authViewConfig2.f2416ao < i4) {
            C2673a c2673a = new C2673a(this.f2624b, C2668a.m2448a().m2458b(null), "", this.f2626d.f2418aq, "");
            AuthViewConfig authViewConfig3 = this.f2626d;
            spannableStringBuilder.setSpan(c2673a, authViewConfig3.f2416ao, authViewConfig3.f2417ap, 33);
        }
        AuthViewConfig authViewConfig4 = this.f2626d;
        int i5 = authViewConfig4.f2420as;
        if (i5 != 0 && authViewConfig4.f2419ar < i5) {
            Context context = this.f2624b;
            AuthViewConfig authViewConfig5 = this.f2626d;
            C2673a c2673a2 = new C2673a(context, authViewConfig5.f2422au, authViewConfig5.f2423av, authViewConfig5.f2421at, "");
            AuthViewConfig authViewConfig6 = this.f2626d;
            spannableStringBuilder.setSpan(c2673a2, authViewConfig6.f2419ar, authViewConfig6.f2420as, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2624b.getResources().getColor(R.color.transparent));
    }

    public DialogC2686b(Context context, int i2) {
        super(context, i2);
        this.f2624b = context;
    }

    /* renamed from: a */
    public void m2549a(a aVar) {
        this.f2623a = aVar;
        show();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM2476b = C2671d.m2471a().m2476b();
        this.f2625c = authPageConfigM2476b;
        if (authPageConfigM2476b == null) {
            dismiss();
            return;
        }
        this.f2626d = C2671d.m2471a().m2478c();
        setContentView(this.f2625c.m2297k());
        setCanceledOnTouchOutside(false);
        m2544a();
        if (this.f2626d != null) {
            m2546c();
        }
    }
}
