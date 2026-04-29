package cn.com.chinatelecom.account.sdk.p073b;

import android.R;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.PrivacyAgreementConfig;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import cn.com.chinatelecom.account.sdk.p074ui.C3285e;
import cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.lang.reflect.InvocationTargetException;

/* renamed from: cn.com.chinatelecom.account.sdk.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3270b implements InterfaceC3271c {

    /* renamed from: a */
    private Activity f4511a;

    /* renamed from: b */
    private AuthViewConfig f4512b;

    /* renamed from: h */
    private void m6096h() {
        TextView textView = (TextView) this.f4511a.findViewById(this.f4512b.f4332T);
        PrivacyAgreementConfig privacyAgreementConfig = this.f4512b.f4350af;
        String str = privacyAgreementConfig.privacyText;
        int i11 = privacyAgreementConfig.privacyTextColor;
        int i12 = privacyAgreementConfig.privacyTextSize;
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        if (i11 != 0) {
            textView.setTextColor(i11);
        }
        if (i12 != 0) {
            textView.setTextSize(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM6047a = C3264a.m6044a().m6047a(this.f4512b.f4350af);
        String strM6054b = C3264a.m6044a().m6054b(this.f4512b.f4350af);
        String str2 = this.f4512b.f4350af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM6047a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM6047a);
                spannableStringBuilder2.setSpan(new C3269a(this.f4511a, strM6054b, "", this.f4512b.f4350af.operatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM6047a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C3269a(this.f4511a, strM6054b, "", this.f4512b.f4350af.operatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Activity activity = this.f4511a;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f4512b.f4350af;
                    spannableStringBuilder4.setSpan(new C3269a(activity, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM6047a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM6047a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C3269a(this.f4511a, strM6054b, "", this.f4512b.f4350af.operatorAgreementTitleColor, null), 0, strM6047a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Activity activity2 = this.f4511a;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f4512b.f4350af;
                    spannableStringBuilder6.setSpan(new C3269a(activity2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f4511a.getResources().getColor(R.color.transparent));
    }

    /* renamed from: i */
    private void m6097i() {
        TextView textView = (TextView) this.f4511a.findViewById(this.f4512b.f4332T);
        if (!TextUtils.isEmpty(this.f4512b.f4333U)) {
            textView.setText(this.f4512b.f4333U);
        }
        int i11 = this.f4512b.f4334V;
        if (i11 != 0) {
            textView.setTextColor(i11);
        }
        int i12 = this.f4512b.f4335W;
        if (i12 != 0) {
            textView.setTextSize(i12);
        }
        if (TextUtils.isEmpty(this.f4512b.f4333U)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f4512b;
        if (authViewConfig.f4337Y == 0 && authViewConfig.f4346ab == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4512b.f4333U);
        AuthViewConfig authViewConfig2 = this.f4512b;
        int i13 = authViewConfig2.f4337Y;
        if (i13 != 0 && authViewConfig2.f4336X < i13) {
            C3269a c3269a = new C3269a(this.f4511a, C3264a.m6044a().m6054b(null), "", this.f4512b.f4338Z, null);
            AuthViewConfig authViewConfig3 = this.f4512b;
            spannableStringBuilder.setSpan(c3269a, authViewConfig3.f4336X, authViewConfig3.f4337Y, 33);
        }
        AuthViewConfig authViewConfig4 = this.f4512b;
        int i14 = authViewConfig4.f4346ab;
        if (i14 != 0 && authViewConfig4.f4345aa < i14) {
            Activity activity = this.f4511a;
            AuthViewConfig authViewConfig5 = this.f4512b;
            C3269a c3269a2 = new C3269a(activity, authViewConfig5.f4348ad, authViewConfig5.f4349ae, authViewConfig5.f4347ac, null);
            AuthViewConfig authViewConfig6 = this.f4512b;
            spannableStringBuilder.setSpan(c3269a2, authViewConfig6.f4345aa, authViewConfig6.f4346ab, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f4511a.getResources().getColor(R.color.transparent));
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: a */
    public void mo6098a() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        AuthViewConfig authViewConfig = this.f4512b;
        int i11 = authViewConfig.f4339a;
        if (i11 != 0) {
            C3285e.m6152a(this.f4511a, i11, authViewConfig.f4371b);
        }
        AuthViewConfig authViewConfig2 = this.f4512b;
        int i12 = authViewConfig2.f4372c;
        if (i12 != 0 && authViewConfig2.f4373d != 0) {
            this.f4511a.findViewById(i12).setBackgroundColor(this.f4512b.f4373d);
        }
        AuthViewConfig authViewConfig3 = this.f4512b;
        int i13 = authViewConfig3.f4374e;
        if (i13 != 0 && authViewConfig3.f4375f != 0) {
            ((ImageView) this.f4511a.findViewById(i13)).setImageResource(this.f4512b.f4375f);
        }
        int i14 = this.f4512b.f4376g;
        if (i14 != 0) {
            TextView textView = (TextView) this.f4511a.findViewById(i14);
            if (!TextUtils.isEmpty(this.f4512b.f4377h)) {
                textView.setText(this.f4512b.f4377h);
            }
            int i15 = this.f4512b.f4378i;
            if (i15 != 0) {
                textView.setTextColor(i15);
            }
            int i16 = this.f4512b.f4379j;
            if (i16 != 0) {
                textView.setTextSize(i16);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: b */
    public void mo6100b() {
        int i11 = this.f4512b.f4380k;
        if (i11 == 0) {
            return;
        }
        ImageView imageView = (ImageView) this.f4511a.findViewById(i11);
        if (this.f4512b.f4384o) {
            imageView.setVisibility(8);
        }
        int i12 = this.f4512b.f4381l;
        if (i12 != 0) {
            imageView.setImageResource(i12);
        }
        AuthViewConfig authViewConfig = this.f4512b;
        if (authViewConfig.f4382m != 0 && authViewConfig.f4383n != 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            AuthViewConfig authViewConfig2 = this.f4512b;
            layoutParams.width = authViewConfig2.f4382m;
            layoutParams.height = authViewConfig2.f4383n;
            imageView.setLayoutParams(layoutParams);
        }
        if (this.f4512b.f4385p != 0) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.topMargin = this.f4512b.f4385p;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: c */
    public void mo6101c() {
        int i11 = this.f4512b.f4386q;
        if (i11 == 0) {
            return;
        }
        TextView textView = (TextView) this.f4511a.findViewById(i11);
        int i12 = this.f4512b.f4387r;
        if (i12 != 0) {
            textView.setTextColor(i12);
        }
        int i13 = this.f4512b.f4388s;
        if (i13 != 0) {
            textView.setTextSize(i13);
        }
        if (this.f4512b.f4389t != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f4512b.f4389t;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: d */
    public void mo6102d() {
        int i11 = this.f4512b.f4390u;
        if (i11 == 0) {
            return;
        }
        TextView textView = (TextView) this.f4511a.findViewById(i11);
        if (this.f4512b.f4391v != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f4512b.f4391v;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: e */
    public void mo6103e() {
        int i11 = this.f4512b.f4392w;
        if (i11 != 0) {
            View viewFindViewById = this.f4511a.findViewById(i11);
            int i12 = this.f4512b.f4393x;
            if (i12 != 0) {
                viewFindViewById.setBackgroundColor(i12);
            }
            int i13 = this.f4512b.f4394y;
            if (i13 != 0) {
                viewFindViewById.setBackgroundResource(i13);
            }
            AuthViewConfig authViewConfig = this.f4512b;
            if (authViewConfig.f4395z != 0 && authViewConfig.f4313A != 0) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                AuthViewConfig authViewConfig2 = this.f4512b;
                layoutParams.width = authViewConfig2.f4395z;
                layoutParams.height = authViewConfig2.f4313A;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            if (this.f4512b.f4314B != 0) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams2.topMargin = this.f4512b.f4314B;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        int i14 = this.f4512b.f4315C;
        if (i14 != 0) {
            TextView textView = (TextView) this.f4511a.findViewById(i14);
            if (!TextUtils.isEmpty(this.f4512b.f4316D)) {
                textView.setText(this.f4512b.f4316D);
            }
            int i15 = this.f4512b.f4317E;
            if (i15 != 0) {
                textView.setTextColor(i15);
            }
            int i16 = this.f4512b.f4318F;
            if (i16 != 0) {
                textView.setTextSize(i16);
            }
        }
        int i17 = this.f4512b.f4319G;
        if (i17 != 0) {
            ImageView imageView = (ImageView) this.f4511a.findViewById(i17);
            int i18 = this.f4512b.f4320H;
            if (i18 != 0) {
                imageView.setImageResource(i18);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: f */
    public void mo6104f() {
        int i11 = this.f4512b.f4321I;
        if (i11 == 0) {
            return;
        }
        TextView textView = (TextView) this.f4511a.findViewById(i11);
        if (this.f4512b.f4322J != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f4512b.f4322J;
            textView.setLayoutParams(layoutParams);
        }
        if (!TextUtils.isEmpty(this.f4512b.f4323K)) {
            textView.setText(this.f4512b.f4323K);
        }
        int i12 = this.f4512b.f4324L;
        if (i12 != 0) {
            textView.setTextColor(i12);
        }
        int i13 = this.f4512b.f4325M;
        if (i13 != 0) {
            textView.setTextSize(i13);
        }
        if (this.f4512b.f4326N) {
            textView.setVisibility(8);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: g */
    public void mo6105g() {
        int i11 = this.f4512b.f4327O;
        if (i11 != 0) {
            View viewFindViewById = this.f4511a.findViewById(i11);
            if (this.f4512b.f4328P != 0) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.bottomMargin = this.f4512b.f4328P;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        int i12 = this.f4512b.f4329Q;
        if (i12 != 0) {
            CheckBox checkBox = (CheckBox) this.f4511a.findViewById(i12);
            int i13 = this.f4512b.f4330R;
            if (i13 != 0) {
                checkBox.setButtonDrawable(i13);
            }
            if (this.f4512b.f4331S != 0) {
                checkBox.setChecked(false);
            }
        }
        AuthViewConfig authViewConfig = this.f4512b;
        int i14 = authViewConfig.f4332T;
        if (i14 != 0) {
            if (authViewConfig.f4344aE != null) {
                TextView textView = (TextView) this.f4511a.findViewById(i14);
                textView.setText(this.f4512b.f4344aE);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(this.f4511a.getResources().getColor(R.color.transparent));
                return;
            }
            if (authViewConfig.f4350af != null) {
                m6096h();
            } else {
                m6097i();
            }
        }
    }

    public C3270b(Activity activity, AuthViewConfig authViewConfig) {
        this.f4511a = activity;
        this.f4512b = authViewConfig;
    }

    @Override // cn.com.chinatelecom.account.sdk.p073b.InterfaceC3271c
    /* renamed from: a */
    public void mo6099a(final AuthPageConfig authPageConfig, final InterfaceC3283c interfaceC3283c) {
        AuthViewConfig authViewConfig = this.f4512b;
        int i11 = authViewConfig.f4340aA;
        if (i11 != 0 && authViewConfig.f4341aB != null) {
            this.f4511a.findViewById(i11).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C3272d c3272d = new C3272d(C3270b.this.f4511a, C3270b.this.f4512b, authPageConfig, interfaceC3283c);
                    if (C3270b.this.f4512b.f4341aB != null) {
                        C3270b.this.f4512b.f4341aB.onClick(view, c3272d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        AuthViewConfig authViewConfig2 = this.f4512b;
        if (authViewConfig2.f4342aC == null || authViewConfig2.f4343aD == null) {
            return;
        }
        for (int i12 = 0; i12 < this.f4512b.f4342aC.size(); i12++) {
            this.f4511a.findViewById(this.f4512b.f4342aC.get(i12).intValue()).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C3272d c3272d = new C3272d(C3270b.this.f4511a, C3270b.this.f4512b, authPageConfig, interfaceC3283c);
                    if (C3270b.this.f4512b.f4343aD != null) {
                        C3270b.this.f4512b.f4343aD.onClick(view, c3272d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
    }
}
