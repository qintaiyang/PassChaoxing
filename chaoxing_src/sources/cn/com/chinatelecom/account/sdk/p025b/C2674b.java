package cn.com.chinatelecom.account.sdk.p025b;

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
import cn.com.chinatelecom.account.sdk.p024a.C2668a;
import cn.com.chinatelecom.account.sdk.p026ui.C2689e;
import cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.lang.reflect.InvocationTargetException;

/* renamed from: cn.com.chinatelecom.account.sdk.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2674b implements InterfaceC2675c {

    /* renamed from: a */
    private Activity f2568a;

    /* renamed from: b */
    private AuthViewConfig f2569b;

    /* renamed from: h */
    private void m2500h() {
        TextView textView = (TextView) this.f2568a.findViewById(this.f2569b.f2389T);
        PrivacyAgreementConfig privacyAgreementConfig = this.f2569b.f2407af;
        String str = privacyAgreementConfig.privacyText;
        int i2 = privacyAgreementConfig.privacyTextColor;
        int i3 = privacyAgreementConfig.privacyTextSize;
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        if (i3 != 0) {
            textView.setTextSize(i3);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM2451a = C2668a.m2448a().m2451a(this.f2569b.f2407af);
        String strM2458b = C2668a.m2448a().m2458b(this.f2569b.f2407af);
        String str2 = this.f2569b.f2407af.customAgreementTitle;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!TextUtils.isEmpty(strM2451a) && str.contains("$OAT")) {
            if (TextUtils.isEmpty(str2) || !str.contains("$CAT")) {
                int iIndexOf = str.indexOf("$OAT");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strM2451a);
                spannableStringBuilder2.setSpan(new C2673a(this.f2568a, strM2458b, "", this.f2569b.f2407af.operatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                spannableStringBuilder.replace(iIndexOf, iIndexOf + 4, (CharSequence) spannableStringBuilder2);
            } else {
                int iIndexOf2 = str.indexOf("$OAT");
                int iIndexOf3 = str.indexOf("$CAT");
                if (iIndexOf2 < iIndexOf3) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strM2451a);
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new C2673a(this.f2568a, strM2458b, "", this.f2569b.f2407af.operatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                    String strReplace = str2.replace("《", "").replace("》", "");
                    Activity activity = this.f2568a;
                    PrivacyAgreementConfig privacyAgreementConfig2 = this.f2569b.f2407af;
                    spannableStringBuilder4.setSpan(new C2673a(activity, privacyAgreementConfig2.customAgreementLink, strReplace, privacyAgreementConfig2.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf2, iIndexOf2 + 4, (CharSequence) spannableStringBuilder3);
                    int length = iIndexOf3 + strM2451a.length();
                    spannableStringBuilder.replace(length - 4, length, (CharSequence) spannableStringBuilder4);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(strM2451a);
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str2);
                    spannableStringBuilder5.setSpan(new C2673a(this.f2568a, strM2458b, "", this.f2569b.f2407af.operatorAgreementTitleColor, null), 0, strM2451a.length(), 33);
                    String strReplace2 = str2.replace("《", "").replace("》", "");
                    Activity activity2 = this.f2568a;
                    PrivacyAgreementConfig privacyAgreementConfig3 = this.f2569b.f2407af;
                    spannableStringBuilder6.setSpan(new C2673a(activity2, privacyAgreementConfig3.customAgreementLink, strReplace2, privacyAgreementConfig3.customAgreementTitleColor, null), 0, str2.length(), 33);
                    spannableStringBuilder.replace(iIndexOf3, iIndexOf3 + 4, (CharSequence) spannableStringBuilder6);
                    int length2 = iIndexOf2 + str2.length();
                    spannableStringBuilder.replace(length2 - 4, length2, (CharSequence) spannableStringBuilder5);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2568a.getResources().getColor(R.color.transparent));
    }

    /* renamed from: i */
    private void m2501i() {
        TextView textView = (TextView) this.f2568a.findViewById(this.f2569b.f2389T);
        if (!TextUtils.isEmpty(this.f2569b.f2390U)) {
            textView.setText(this.f2569b.f2390U);
        }
        int i2 = this.f2569b.f2391V;
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        int i3 = this.f2569b.f2392W;
        if (i3 != 0) {
            textView.setTextSize(i3);
        }
        if (TextUtils.isEmpty(this.f2569b.f2390U)) {
            return;
        }
        AuthViewConfig authViewConfig = this.f2569b;
        if (authViewConfig.f2394Y == 0 && authViewConfig.f2403ab == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2569b.f2390U);
        AuthViewConfig authViewConfig2 = this.f2569b;
        int i4 = authViewConfig2.f2394Y;
        if (i4 != 0 && authViewConfig2.f2393X < i4) {
            C2673a c2673a = new C2673a(this.f2568a, C2668a.m2448a().m2458b(null), "", this.f2569b.f2395Z, null);
            AuthViewConfig authViewConfig3 = this.f2569b;
            spannableStringBuilder.setSpan(c2673a, authViewConfig3.f2393X, authViewConfig3.f2394Y, 33);
        }
        AuthViewConfig authViewConfig4 = this.f2569b;
        int i5 = authViewConfig4.f2403ab;
        if (i5 != 0 && authViewConfig4.f2402aa < i5) {
            Activity activity = this.f2568a;
            AuthViewConfig authViewConfig5 = this.f2569b;
            C2673a c2673a2 = new C2673a(activity, authViewConfig5.f2405ad, authViewConfig5.f2406ae, authViewConfig5.f2404ac, null);
            AuthViewConfig authViewConfig6 = this.f2569b;
            spannableStringBuilder.setSpan(c2673a2, authViewConfig6.f2402aa, authViewConfig6.f2403ab, 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(this.f2568a.getResources().getColor(R.color.transparent));
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: a */
    public void mo2502a() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        AuthViewConfig authViewConfig = this.f2569b;
        int i2 = authViewConfig.f2396a;
        if (i2 != 0) {
            C2689e.m2556a(this.f2568a, i2, authViewConfig.f2428b);
        }
        AuthViewConfig authViewConfig2 = this.f2569b;
        int i3 = authViewConfig2.f2429c;
        if (i3 != 0 && authViewConfig2.f2430d != 0) {
            this.f2568a.findViewById(i3).setBackgroundColor(this.f2569b.f2430d);
        }
        AuthViewConfig authViewConfig3 = this.f2569b;
        int i4 = authViewConfig3.f2431e;
        if (i4 != 0 && authViewConfig3.f2432f != 0) {
            ((ImageView) this.f2568a.findViewById(i4)).setImageResource(this.f2569b.f2432f);
        }
        int i5 = this.f2569b.f2433g;
        if (i5 != 0) {
            TextView textView = (TextView) this.f2568a.findViewById(i5);
            if (!TextUtils.isEmpty(this.f2569b.f2434h)) {
                textView.setText(this.f2569b.f2434h);
            }
            int i6 = this.f2569b.f2435i;
            if (i6 != 0) {
                textView.setTextColor(i6);
            }
            int i7 = this.f2569b.f2436j;
            if (i7 != 0) {
                textView.setTextSize(i7);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: b */
    public void mo2504b() {
        int i2 = this.f2569b.f2437k;
        if (i2 == 0) {
            return;
        }
        ImageView imageView = (ImageView) this.f2568a.findViewById(i2);
        if (this.f2569b.f2441o) {
            imageView.setVisibility(8);
        }
        int i3 = this.f2569b.f2438l;
        if (i3 != 0) {
            imageView.setImageResource(i3);
        }
        AuthViewConfig authViewConfig = this.f2569b;
        if (authViewConfig.f2439m != 0 && authViewConfig.f2440n != 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            AuthViewConfig authViewConfig2 = this.f2569b;
            layoutParams.width = authViewConfig2.f2439m;
            layoutParams.height = authViewConfig2.f2440n;
            imageView.setLayoutParams(layoutParams);
        }
        if (this.f2569b.f2442p != 0) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.topMargin = this.f2569b.f2442p;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: c */
    public void mo2505c() {
        int i2 = this.f2569b.f2443q;
        if (i2 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2568a.findViewById(i2);
        int i3 = this.f2569b.f2444r;
        if (i3 != 0) {
            textView.setTextColor(i3);
        }
        int i4 = this.f2569b.f2445s;
        if (i4 != 0) {
            textView.setTextSize(i4);
        }
        if (this.f2569b.f2446t != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2569b.f2446t;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: d */
    public void mo2506d() {
        int i2 = this.f2569b.f2447u;
        if (i2 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2568a.findViewById(i2);
        if (this.f2569b.f2448v != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2569b.f2448v;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: e */
    public void mo2507e() {
        int i2 = this.f2569b.f2449w;
        if (i2 != 0) {
            View viewFindViewById = this.f2568a.findViewById(i2);
            int i3 = this.f2569b.f2450x;
            if (i3 != 0) {
                viewFindViewById.setBackgroundColor(i3);
            }
            int i4 = this.f2569b.f2451y;
            if (i4 != 0) {
                viewFindViewById.setBackgroundResource(i4);
            }
            AuthViewConfig authViewConfig = this.f2569b;
            if (authViewConfig.f2452z != 0 && authViewConfig.f2370A != 0) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                AuthViewConfig authViewConfig2 = this.f2569b;
                layoutParams.width = authViewConfig2.f2452z;
                layoutParams.height = authViewConfig2.f2370A;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            if (this.f2569b.f2371B != 0) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams2.topMargin = this.f2569b.f2371B;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        int i5 = this.f2569b.f2372C;
        if (i5 != 0) {
            TextView textView = (TextView) this.f2568a.findViewById(i5);
            if (!TextUtils.isEmpty(this.f2569b.f2373D)) {
                textView.setText(this.f2569b.f2373D);
            }
            int i6 = this.f2569b.f2374E;
            if (i6 != 0) {
                textView.setTextColor(i6);
            }
            int i7 = this.f2569b.f2375F;
            if (i7 != 0) {
                textView.setTextSize(i7);
            }
        }
        int i8 = this.f2569b.f2376G;
        if (i8 != 0) {
            ImageView imageView = (ImageView) this.f2568a.findViewById(i8);
            int i9 = this.f2569b.f2377H;
            if (i9 != 0) {
                imageView.setImageResource(i9);
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: f */
    public void mo2508f() {
        int i2 = this.f2569b.f2378I;
        if (i2 == 0) {
            return;
        }
        TextView textView = (TextView) this.f2568a.findViewById(i2);
        if (this.f2569b.f2379J != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = this.f2569b.f2379J;
            textView.setLayoutParams(layoutParams);
        }
        if (!TextUtils.isEmpty(this.f2569b.f2380K)) {
            textView.setText(this.f2569b.f2380K);
        }
        int i3 = this.f2569b.f2381L;
        if (i3 != 0) {
            textView.setTextColor(i3);
        }
        int i4 = this.f2569b.f2382M;
        if (i4 != 0) {
            textView.setTextSize(i4);
        }
        if (this.f2569b.f2383N) {
            textView.setVisibility(8);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: g */
    public void mo2509g() {
        int i2 = this.f2569b.f2384O;
        if (i2 != 0) {
            View viewFindViewById = this.f2568a.findViewById(i2);
            if (this.f2569b.f2385P != 0) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.bottomMargin = this.f2569b.f2385P;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        int i3 = this.f2569b.f2386Q;
        if (i3 != 0) {
            CheckBox checkBox = (CheckBox) this.f2568a.findViewById(i3);
            int i4 = this.f2569b.f2387R;
            if (i4 != 0) {
                checkBox.setButtonDrawable(i4);
            }
            if (this.f2569b.f2388S != 0) {
                checkBox.setChecked(false);
            }
        }
        AuthViewConfig authViewConfig = this.f2569b;
        int i5 = authViewConfig.f2389T;
        if (i5 != 0) {
            if (authViewConfig.f2401aE != null) {
                TextView textView = (TextView) this.f2568a.findViewById(i5);
                textView.setText(this.f2569b.f2401aE);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(this.f2568a.getResources().getColor(R.color.transparent));
                return;
            }
            if (authViewConfig.f2407af != null) {
                m2500h();
            } else {
                m2501i();
            }
        }
    }

    public C2674b(Activity activity, AuthViewConfig authViewConfig) {
        this.f2568a = activity;
        this.f2569b = authViewConfig;
    }

    @Override // cn.com.chinatelecom.account.sdk.p025b.InterfaceC2675c
    /* renamed from: a */
    public void mo2503a(final AuthPageConfig authPageConfig, final InterfaceC2687c interfaceC2687c) {
        AuthViewConfig authViewConfig = this.f2569b;
        int i2 = authViewConfig.f2397aA;
        if (i2 != 0 && authViewConfig.f2398aB != null) {
            this.f2568a.findViewById(i2).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C2676d c2676d = new C2676d(C2674b.this.f2568a, C2674b.this.f2569b, authPageConfig, interfaceC2687c);
                    if (C2674b.this.f2569b.f2398aB != null) {
                        C2674b.this.f2569b.f2398aB.onClick(view, c2676d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        AuthViewConfig authViewConfig2 = this.f2569b;
        if (authViewConfig2.f2399aC == null || authViewConfig2.f2400aD == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f2569b.f2399aC.size(); i3++) {
            this.f2568a.findViewById(this.f2569b.f2399aC.get(i3).intValue()).setOnClickListener(new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.b.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C2676d c2676d = new C2676d(C2674b.this.f2568a, C2674b.this.f2569b, authPageConfig, interfaceC2687c);
                    if (C2674b.this.f2569b.f2400aD != null) {
                        C2674b.this.f2569b.f2400aD.onClick(view, c2676d);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
    }
}
