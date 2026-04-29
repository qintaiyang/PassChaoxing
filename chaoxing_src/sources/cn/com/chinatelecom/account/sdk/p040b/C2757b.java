package cn.com.chinatelecom.account.sdk.p040b;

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
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import cn.com.chinatelecom.account.sdk.p041ui.C2772e;
import cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.lang.reflect.InvocationTargetException;

/* renamed from: cn.com.chinatelecom.account.sdk.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2757b implements InterfaceC2758c {

    /* renamed from: a */
    private Activity f2810a;

    /* renamed from: b */
    private AuthViewConfig f2811b;

    /* renamed from: h */
    private void m2805h() {
        TextView textView = (TextView) this.f2810a.findViewById(this.f2811b.f2631T);
        PrivacyAgreementConfig privacyAgreementConfig = this.f2811b.f2649af;
        String str = privacyAgreementConfig.privacyText;
        int i9 = privacyAgreementConfig.privacyTextColor;
        int i10 = privacyAgreementConfig.privacyTextSize;
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        if (i10 != 0) {
            textView.setTextSize(i10);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM2756a = C2751a.m2753a().m2756a(this.f2811b.f2649af);
        String strM2763b = C2751a.m2753a().m2763b(this.f2811b.f2649af);
        String str2 = this.f2811b.f2649af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM2756a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM2756a);
                spannableStringBuilder2.setSpan(new C2756a(this.f2810a, strM2763b, "", this.f2811b.f2649af.operatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM2756a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C2756a(this.f2810a, strM2763b, "", this.f2811b.f2649af.operatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Activity activity = this.f2810a;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f2811b.f2649af;
                    spannableStringBuilder4.setSpan(new C2756a(activity, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM2756a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM2756a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C2756a(this.f2810a, strM2763b, "", this.f2811b.f2649af.operatorAgreementTitleColor, null), 0, strM2756a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Activity activity2 = this.f2810a;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f2811b.f2649af;
                    spannableStringBuilder6.setSpan(new C2756a(activity2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2810a.getResources().getColor(R.color.transparent));
    }

    /* renamed from: i */
    private void m2806i() {
        TextView textView = (TextView) this.f2810a.findViewById(this.f2811b.f2631T);
        if (!TextUtils.isEmpty(this.f2811b.f2632U)) {
            textView.setText(this.f2811b.f2632U);
        }
        int i9 = this.f2811b.f2633V;
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        int i10 = this.f2811b.f2634W;
        if (i10 != 0) {
            textView.setTextSize(i10);
        }
        if (TextUtils.isEmpty(this.f2811b.f2632U)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f2811b;
        if (authViewConfig.f2636Y == 0 && authViewConfig.f2645ab == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2811b.f2632U);
        AuthViewConfig authViewConfig2 = this.f2811b;
        int i11 = authViewConfig2.f2636Y;
        if (i11 != 0 && authViewConfig2.f2635X < i11) {
            C2756a c2756a = new C2756a(this.f2810a, C2751a.m2753a().m2763b(null), "", this.f2811b.f2637Z, null);
            AuthViewConfig authViewConfig3 = this.f2811b;
            spannableStringBuilder.setSpan(c2756a, authViewConfig3.f2635X, authViewConfig3.f2636Y, 33);
        }
        AuthViewConfig authViewConfig4 = this.f2811b;
        int i12 = authViewConfig4.f2645ab;
        if (i12 != 0 && authViewConfig4.f2644aa < i12) {
            Activity activity = this.f2810a;
            AuthViewConfig authViewConfig5 = this.f2811b;
            C2756a c2756a2 = new C2756a(activity, authViewConfig5.f2647ad, authViewConfig5.f2648ae, authViewConfig5.f2646ac, null);
            AuthViewConfig authViewConfig6 = this.f2811b;
            spannableStringBuilder.setSpan(c2756a2, authViewConfig6.f2644aa, authViewConfig6.f2645ab, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2810a.getResources().getColor(R.color.transparent));
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: a */
    public void mo2807a() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        AuthViewConfig authViewConfig = this.f2811b;
        int i9 = authViewConfig.f2638a;
        if (i9 != 0) {
            C2772e.m2861a(this.f2810a, i9, authViewConfig.f2670b);
        }
        AuthViewConfig authViewConfig2 = this.f2811b;
        int i10 = authViewConfig2.f2671c;
        if (i10 != 0 && authViewConfig2.f2672d != 0) {
            this.f2810a.findViewById(i10).setBackgroundColor(this.f2811b.f2672d);
        }
        AuthViewConfig authViewConfig3 = this.f2811b;
        int i11 = authViewConfig3.f2673e;
        if (i11 != 0 && authViewConfig3.f2674f != 0) {
            ((ImageView) this.f2810a.findViewById(i11)).setImageResource(this.f2811b.f2674f);
        }
        int i12 = this.f2811b.f2675g;
        if (i12 != 0) {
            TextView textView = (TextView) this.f2810a.findViewById(i12);
            if (!TextUtils.isEmpty(this.f2811b.f2676h)) {
                textView.setText(this.f2811b.f2676h);
            }
            int i13 = this.f2811b.f2677i;
            if (i13 != 0) {
                textView.setTextColor(i13);
            }
            int i14 = this.f2811b.f2678j;
            if (i14 != 0) {
                textView.setTextSize(i14);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: b */
    public void mo2809b() {
        int i9 = this.f2811b.f2679k;
        if (i9 == 0) {
            return;
        }
        ImageView imageView = (ImageView) this.f2810a.findViewById(i9);
        if (this.f2811b.f2683o) {
            imageView.setVisibility(8);
        }
        int i10 = this.f2811b.f2680l;
        if (i10 != 0) {
            imageView.setImageResource(i10);
        }
        AuthViewConfig authViewConfig = this.f2811b;
        if (authViewConfig.f2681m != 0 && authViewConfig.f2682n != 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            AuthViewConfig authViewConfig2 = this.f2811b;
            layoutParams.width = authViewConfig2.f2681m;
            layoutParams.height = authViewConfig2.f2682n;
            imageView.setLayoutParams(layoutParams);
        }
        if (this.f2811b.f2684p != 0) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.topMargin = this.f2811b.f2684p;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: c */
    public void mo2810c() {
        int i9 = this.f2811b.f2685q;
        if (i9 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2810a.findViewById(i9);
        int i10 = this.f2811b.f2686r;
        if (i10 != 0) {
            textView.setTextColor(i10);
        }
        int i11 = this.f2811b.f2687s;
        if (i11 != 0) {
            textView.setTextSize(i11);
        }
        if (this.f2811b.f2688t != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2811b.f2688t;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: d */
    public void mo2811d() {
        int i9 = this.f2811b.f2689u;
        if (i9 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2810a.findViewById(i9);
        if (this.f2811b.f2690v != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2811b.f2690v;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: e */
    public void mo2812e() {
        int i9 = this.f2811b.f2691w;
        if (i9 != 0) {
            View viewFindViewById = this.f2810a.findViewById(i9);
            int i10 = this.f2811b.f2692x;
            if (i10 != 0) {
                viewFindViewById.setBackgroundColor(i10);
            }
            int i11 = this.f2811b.f2693y;
            if (i11 != 0) {
                viewFindViewById.setBackgroundResource(i11);
            }
            AuthViewConfig authViewConfig = this.f2811b;
            if (authViewConfig.f2694z != 0 && authViewConfig.f2612A != 0) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                AuthViewConfig authViewConfig2 = this.f2811b;
                layoutParams.width = authViewConfig2.f2694z;
                layoutParams.height = authViewConfig2.f2612A;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            if (this.f2811b.f2613B != 0) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams2.topMargin = this.f2811b.f2613B;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        int i12 = this.f2811b.f2614C;
        if (i12 != 0) {
            TextView textView = (TextView) this.f2810a.findViewById(i12);
            if (!TextUtils.isEmpty(this.f2811b.f2615D)) {
                textView.setText(this.f2811b.f2615D);
            }
            int i13 = this.f2811b.f2616E;
            if (i13 != 0) {
                textView.setTextColor(i13);
            }
            int i14 = this.f2811b.f2617F;
            if (i14 != 0) {
                textView.setTextSize(i14);
            }
        }
        int i15 = this.f2811b.f2618G;
        if (i15 != 0) {
            ImageView imageView = (ImageView) this.f2810a.findViewById(i15);
            int i16 = this.f2811b.f2619H;
            if (i16 != 0) {
                imageView.setImageResource(i16);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: f */
    public void mo2813f() {
        int i9 = this.f2811b.f2620I;
        if (i9 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2810a.findViewById(i9);
        if (this.f2811b.f2621J != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2811b.f2621J;
            textView.setLayoutParams(layoutParams);
        }
        if (!TextUtils.isEmpty(this.f2811b.f2622K)) {
            textView.setText(this.f2811b.f2622K);
        }
        int i10 = this.f2811b.f2623L;
        if (i10 != 0) {
            textView.setTextColor(i10);
        }
        int i11 = this.f2811b.f2624M;
        if (i11 != 0) {
            textView.setTextSize(i11);
        }
        if (this.f2811b.f2625N) {
            textView.setVisibility(8);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: g */
    public void mo2814g() {
        int i9 = this.f2811b.f2626O;
        if (i9 != 0) {
            View viewFindViewById = this.f2810a.findViewById(i9);
            if (this.f2811b.f2627P != 0) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.bottomMargin = this.f2811b.f2627P;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        int i10 = this.f2811b.f2628Q;
        if (i10 != 0) {
            CheckBox checkBox = (CheckBox) this.f2810a.findViewById(i10);
            int i11 = this.f2811b.f2629R;
            if (i11 != 0) {
                checkBox.setButtonDrawable(i11);
            }
            if (this.f2811b.f2630S != 0) {
                checkBox.setChecked(false);
            }
        }
        AuthViewConfig authViewConfig = this.f2811b;
        int i12 = authViewConfig.f2631T;
        if (i12 != 0) {
            if (authViewConfig.f2643aE != null) {
                TextView textView = (TextView) this.f2810a.findViewById(i12);
                textView.setText(this.f2811b.f2643aE);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(this.f2810a.getResources().getColor(R.color.transparent));
                return;
            }
            if (authViewConfig.f2649af != null) {
                m2805h();
            } else {
                m2806i();
            }
        }
    }

    public C2757b(Activity activity, AuthViewConfig authViewConfig) {
        this.f2810a = activity;
        this.f2811b = authViewConfig;
    }

    @Override // cn.com.chinatelecom.account.sdk.p040b.InterfaceC2758c
    /* renamed from: a */
    public void mo2808a(final AuthPageConfig authPageConfig, final InterfaceC2770c interfaceC2770c) {
        AuthViewConfig authViewConfig = this.f2811b;
        int i9 = authViewConfig.f2639aA;
        if (i9 != 0 && authViewConfig.f2640aB != null) {
            this.f2810a.findViewById(i9).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C2759d c2759d = new C2759d(C2757b.this.f2810a, C2757b.this.f2811b, authPageConfig, interfaceC2770c);
                    if (C2757b.this.f2811b.f2640aB != null) {
                        C2757b.this.f2811b.f2640aB.onClick(view, c2759d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        AuthViewConfig authViewConfig2 = this.f2811b;
        if (authViewConfig2.f2641aC == null || authViewConfig2.f2642aD == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f2811b.f2641aC.size(); i10++) {
            this.f2810a.findViewById(this.f2811b.f2641aC.get(i10).intValue()).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C2759d c2759d = new C2759d(C2757b.this.f2810a, C2757b.this.f2811b, authPageConfig, interfaceC2770c);
                    if (C2757b.this.f2811b.f2642aD != null) {
                        C2757b.this.f2811b.f2642aD.onClick(view, c2759d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
    }
}
