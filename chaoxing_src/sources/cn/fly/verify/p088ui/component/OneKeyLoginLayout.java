package cn.fly.verify.p088ui.component;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.fly.FlySDK;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.AbstractC3570d;
import cn.fly.verify.C3557aa;
import cn.fly.verify.C3563ag;
import cn.fly.verify.C3583i;
import cn.fly.verify.C3585k;
import cn.fly.verify.C3634v;
import cn.fly.verify.CustomViewClickListener;
import cn.fly.verify.EnumC3588m;
import cn.fly.verify.InterfaceC3584j;
import cn.fly.verify.InterfaceC3637y;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.UiLocationHelper;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.p088ui.AgreementPage;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3620i;
import cn.fly.verify.util.C3623l;
import cn.fly.verify.util.C3625n;
import cn.fly.verify.util.C3626o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class OneKeyLoginLayout extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static final String TAG = "OneKeyLoginLayout";
    private Activity activity;
    private LoginAdapter adapter;
    private CheckBox agreeCb;
    private RelativeLayout agreementRl;
    private TextView agreementTv;
    private ViewGroup bodyRl;
    private AbstractC3570d callback;
    protected TextView centerTv;
    private ViewGroup container;
    private Context context;
    private List<View> copyCustomTitleBarViews;
    private List<View> copyCustomViews;
    private String cusOriginPrivacy1;
    private String cusOriginPrivacy2;
    private String cusOriginPrivacy3;
    private String cusPrivacy1;
    private String cusPrivacy2;
    private String cusPrivacy3;
    private CustomViewClickListener customTitleBarViewClickListener;
    private List<View> customTitleBarViews;
    private CustomViewClickListener customViewClickListener;
    private List<View> customViews;
    private String fakeNum;
    private boolean isLoadingViewHidden;
    private String jsAgreement;
    protected ImageView leftIv;
    private InterfaceC3637y listener;
    private View loadingView;
    private Button loginBtn;
    private ImageView logoIv;
    private String operatorName;
    private TextView otherTv;
    private RelativeLayout phoneRl;
    private String privacy;
    private String privacyText;
    private TextView securityPhoneTv;
    private C3563ag settings;
    private TextView sloganTv;
    private SpannableString spannableString;
    protected RelativeLayout titleBarRl;
    private OAuthPageEventCallback.OAuthPageEventWrapper wrapper;

    public OneKeyLoginLayout(Context context, Configuration configuration, String str, InterfaceC3637y interfaceC3637y) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.settings = isPortrait(context) ? C3557aa.m8378a().m8385b(C3583i.m8849a().m8861c()) : C3557aa.m8378a().m8382a(C3583i.m8849a().m8863d());
        initLayout(context, interfaceC3637y);
    }

    private LoginAdapter getAdapter() {
        try {
            String strM8865e = C3583i.m8849a().m8865e();
            Class clsM8867f = C3583i.m8849a().m8867f();
            if (clsM8867f == null) {
                if (TextUtils.isEmpty(strM8865e)) {
                    return null;
                }
                clsM8867f = Class.forName(strM8865e);
            }
            Object objNewInstance = clsM8867f.newInstance();
            if (objNewInstance instanceof LoginAdapter) {
                return (LoginAdapter) objNewInstance;
            }
            return null;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "getAdapter");
            return null;
        }
    }

    public OneKeyLoginLayout(Context context, String str, InterfaceC3637y interfaceC3637y) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.settings = isPortrait(context) ? C3557aa.m8378a().m8385b(C3583i.m8849a().m8861c()) : C3557aa.m8378a().m8382a(C3583i.m8849a().m8863d());
        initLayout(context, interfaceC3637y);
    }

    private void adapterReCreate() {
        this.adapter.onCreate();
    }

    private void addCustomTitlebarViews() {
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.4
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                OneKeyLoginLayout.this.copyCustomTitleBarViews = new ArrayList();
                if (OneKeyLoginLayout.this.customTitleBarViews != null && !OneKeyLoginLayout.this.customTitleBarViews.isEmpty()) {
                    C3634v.m9147a("addCustomTitlebarViews");
                    OneKeyLoginLayout.this.copyCustomTitleBarViews.addAll(OneKeyLoginLayout.this.customTitleBarViews);
                }
                if (OneKeyLoginLayout.this.copyCustomTitleBarViews != null && !OneKeyLoginLayout.this.copyCustomTitleBarViews.isEmpty()) {
                    Collections.reverse(OneKeyLoginLayout.this.copyCustomTitleBarViews);
                    for (View view : OneKeyLoginLayout.this.copyCustomTitleBarViews) {
                        view.setOnClickListener(OneKeyLoginLayout.this);
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            C3634v.m9147a("removeTitleCustomView");
                            viewGroup.removeView(view);
                        }
                        C3634v.m9147a("addTitleView");
                        OneKeyLoginLayout.this.titleBarRl.addView(view, 0);
                    }
                }
                return false;
            }
        });
    }

    private void addCustomViews() {
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                OneKeyLoginLayout.this.copyCustomViews = new ArrayList();
                if (OneKeyLoginLayout.this.customViews != null && !OneKeyLoginLayout.this.customViews.isEmpty()) {
                    C3634v.m9147a("copyCustomViews");
                    OneKeyLoginLayout.this.copyCustomViews.addAll(OneKeyLoginLayout.this.customViews);
                }
                if (OneKeyLoginLayout.this.copyCustomViews != null && !OneKeyLoginLayout.this.copyCustomViews.isEmpty()) {
                    Collections.reverse(OneKeyLoginLayout.this.copyCustomViews);
                    for (View view : OneKeyLoginLayout.this.copyCustomViews) {
                        view.setOnClickListener(OneKeyLoginLayout.this);
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            C3634v.m9147a("removeCustomView");
                            viewGroup.removeView(view);
                        }
                        C3634v.m9147a("addView");
                        OneKeyLoginLayout.this.bodyRl.addView(view, 0);
                    }
                }
                return false;
            }
        });
    }

    private void customizeUi() {
        String str;
        Activity activity;
        C3563ag c3563ag = this.settings;
        if (c3563ag != null) {
            if (!c3563ag.m8640bn() || (activity = this.activity) == null) {
                Activity activity2 = this.activity;
                if (activity2 != null) {
                    activity2.getWindow().clearFlags(1024);
                }
            } else {
                activity.getWindow().addFlags(1024);
            }
            this.titleBarRl.setBackgroundColor(this.settings.m8527a());
            this.centerTv.setText(this.settings.m8610b());
            this.centerTv.setTextColor(this.settings.m8653c());
            this.centerTv.setTextSize(this.settings.m8601ax());
            this.centerTv.setTypeface(this.settings.m8639bm() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.leftIv.setImageDrawable(this.settings.m8658d());
            this.leftIv.setScaleType(this.settings.m8611bA());
            C3626o.m9131a(this.context, this.settings.m8537aA(), this.settings.m8538aB(), this.settings.m8539aC(), this.settings.m8602ay(), this.settings.m8603az(), this.leftIv);
            this.titleBarRl.setVisibility(this.settings.m8744x() ? 8 : 0);
            this.titleBarRl.getBackground().mutate().setAlpha(this.settings.m8747y() ? 0 : 255);
            this.leftIv.setVisibility(this.settings.m8750z() ? 8 : 0);
            this.container.setBackground(this.settings.m8458A());
            this.logoIv.setImageDrawable(this.settings.m8663e());
            this.logoIv.setVisibility(this.settings.m8478G() ? 8 : 0);
            this.logoIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C3626o.m9134a(this.context, this.logoIv, this.settings.m8470E(), this.settings.m8561aY(), this.settings.m8473F(), this.settings.m8557aU(), this.settings.m8464C(), this.settings.m8467D(), this.settings.m8562aZ());
            this.securityPhoneTv.setTextColor(this.settings.m8668f());
            this.securityPhoneTv.setTextSize(this.settings.m8673g());
            this.securityPhoneTv.setVisibility(this.settings.m8598au() ? 8 : 0);
            this.securityPhoneTv.setTypeface(this.settings.m8641bo() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            C3626o.m9135a(this.context, this.phoneRl, this.settings.m8479H(), this.settings.m8627ba(), this.settings.m8482I(), this.settings.m8558aV(), this.settings.m8628bb());
            this.otherTv.setText(this.settings.m8693k());
            this.otherTv.setTextColor(this.settings.m8678h());
            this.otherTv.setTextSize(this.settings.m8682i());
            this.otherTv.setTypeface(this.settings.m8642bp() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.otherTv.setVisibility(this.settings.m8689j() ? 4 : 0);
            C3626o.m9135a(this.context, this.otherTv, this.settings.m8567ac(), this.settings.m8629bc(), this.settings.m8569ad(), this.settings.m8559aW(), this.settings.m8630bd());
            this.loginBtn.setBackground(this.settings.m8730u());
            this.loginBtn.setText(this.settings.m8737v());
            this.loginBtn.setAllCaps(false);
            this.loginBtn.setTextColor(this.settings.m8738w());
            this.loginBtn.setTextSize(this.settings.m8509R());
            this.loginBtn.setTypeface(this.settings.m8644br() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.loginBtn.setVisibility(this.settings.m8600aw() ? 8 : 0);
            C3626o.m9134a(this.context, this.loginBtn, this.settings.m8515U(), this.settings.m8632bf(), this.settings.m8517V(), this.settings.m8560aX(), this.settings.m8511S(), this.settings.m8513T(), this.settings.m8633bg());
            if (this.settings.m8511S() == -1 && this.settings.m8515U() == -1 && this.settings.m8632bf() == -1) {
                C3626o.m9132a(this.context, this.loginBtn);
            }
            this.agreeCb.setVisibility(this.settings.m8487J() ? 8 : 0);
            if (this.settings.m8487J()) {
                this.agreeCb.setChecked(true);
            } else {
                this.agreeCb.setChecked(this.settings.m8701m());
            }
            this.agreeCb.setButtonDrawable(this.settings.m8694l());
            this.agreeCb.setScaleX(this.settings.m8624bN());
            this.agreeCb.setScaleY(this.settings.m8625bO());
            C3626o.m9133a(this.context, this.agreeCb, this.settings.m8612bB(), this.settings.m8613bC(), this.settings.m8614bD(), this.settings.m8615bE());
            if (!TextUtils.isEmpty(this.settings.m8709o())) {
                this.cusOriginPrivacy1 = this.settings.m8709o();
                this.cusPrivacy1 = C3623l.m9081a("cus_privacy_pre_1", "cus_privacy_pre_1") + this.settings.m8709o();
            }
            if (!TextUtils.isEmpty(this.settings.m8717q())) {
                this.cusOriginPrivacy2 = this.settings.m8717q();
                this.cusPrivacy2 = C3623l.m9081a("cus_privacy_pre_2", "cus_privacy_pre_2") + this.settings.m8717q();
            }
            if (!TextUtils.isEmpty(this.settings.m8725s())) {
                this.cusOriginPrivacy3 = this.settings.m8725s();
                this.cusPrivacy3 = C3623l.m9081a("cus_privacy_pre_3", "cus_privacy_pre_3") + this.settings.m8725s();
            }
            if (TextUtils.isEmpty(this.settings.m8544aH()) && TextUtils.isEmpty(this.settings.m8545aI()) && TextUtils.isEmpty(this.settings.m8546aJ()) && TextUtils.isEmpty(this.settings.m8548aL()) && TextUtils.isEmpty(this.settings.m8547aK())) {
                str = String.format(C3623l.m9081a("privacy", "privacy"), this.privacy, this.cusPrivacy1, this.cusPrivacy2, this.cusPrivacy3);
            } else {
                this.privacyText = this.settings.m8544aH() + this.privacy;
                if (!TextUtils.isEmpty(this.settings.m8709o())) {
                    this.privacyText += this.settings.m8545aI() + this.settings.m8709o();
                }
                if (!TextUtils.isEmpty(this.settings.m8717q())) {
                    this.privacyText += this.settings.m8546aJ() + this.settings.m8717q();
                }
                if (!TextUtils.isEmpty(this.settings.m8725s())) {
                    this.privacyText += this.settings.m8547aK() + this.settings.m8725s();
                }
                str = this.privacyText + this.settings.m8548aL();
            }
            this.privacyText = str;
            SpannableString clickableSpan = getClickableSpan(this.privacyText, this.privacy, this.cusOriginPrivacy1, this.cusOriginPrivacy2, this.cusOriginPrivacy3, this.settings.m8573af(), this.settings.m8702n(), this.settings.m8500O(), this.settings.m8503P(), this.settings.m8506Q());
            this.spannableString = clickableSpan;
            this.agreementTv.setText(clickableSpan);
            this.agreementTv.setTypeface(this.settings.m8643bq() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.agreementTv.setTextSize(this.settings.m8575ag());
            if (this.settings.m8572ae()) {
                this.agreementTv.setGravity(GravityCompat.START);
            } else {
                this.agreementTv.setGravity(1);
            }
            this.agreementTv.setTextColor(this.settings.m8573af());
            this.agreementTv.setHighlightColor(getResources().getColor(R.color.transparent));
            this.agreementRl.setVisibility(this.settings.m8599av() ? 8 : 0);
            C3626o.m9135a(this.context, this.agreementRl, this.settings.m8488K(), this.settings.m8491L(), this.settings.m8494M(), this.settings.m8497N(), this.settings.m8631be());
            if (this.settings.m8488K() == -1 && this.settings.m8491L() == -1) {
                C3626o.m9138b(this.context, this.agreementRl);
            }
            this.sloganTv.setTextColor(this.settings.m8563aa());
            this.sloganTv.setTextSize(this.settings.m8525Z());
            this.sloganTv.setVisibility(this.settings.m8566ab() ? 8 : 0);
            this.sloganTv.setTypeface(this.settings.m8645bs() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            C3626o.m9135a(this.context, this.sloganTv, this.settings.m8519W(), this.settings.m8634bh(), this.settings.m8521X(), this.settings.m8523Y(), this.settings.m8635bi());
            if (this.settings.m8636bj() != null) {
                SpannableString spannableStringM8636bj = this.settings.m8636bj();
                this.spannableString = spannableStringM8636bj;
                this.agreementTv.setText(spannableStringM8636bj);
            }
        }
    }

    private SpannableString getClickableSpan(String str, String str2, String str3, String str4, String str5, int i11, int i12, int i13, int i14, int i15) {
        SpannableString spannableString = new SpannableString(str);
        try {
            int iIndexOf = str.indexOf(str2);
            C3563ag c3563ag = this.settings;
            final boolean z11 = c3563ag != null && c3563ag.m8646bt();
            spannableString.setSpan(new ForegroundColorSpan(i11), 0, str.length(), 33);
            spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.5
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(z11);
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    OneKeyLoginLayout.this.showAgreement();
                    NBSActionInstrumentation.onClickEventExit();
                }
            }, iIndexOf, str2.length() + iIndexOf, 33);
            spannableString.setSpan(new ForegroundColorSpan(i12), iIndexOf, str2.length() + iIndexOf, 33);
            if (!TextUtils.isEmpty(str3)) {
                int iIndexOf2 = str.indexOf(str3);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.6
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z11);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m8713p(), 1);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement1Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement1Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iIndexOf2, str3.length() + iIndexOf2, 33);
                spannableString.setSpan(new ForegroundColorSpan(i13), iIndexOf2, str3.length() + iIndexOf2, 33);
            }
            if (!TextUtils.isEmpty(str4)) {
                int iLastIndexOf = str.lastIndexOf(str4);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.7
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z11);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m8721r(), 2);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement2Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement2Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iLastIndexOf, str4.length() + iLastIndexOf, 33);
                spannableString.setSpan(new ForegroundColorSpan(i14), iLastIndexOf, str4.length() + iLastIndexOf, 33);
            }
            if (!TextUtils.isEmpty(str5)) {
                int iLastIndexOf2 = str.lastIndexOf(str5);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.8
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z11);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m8729t(), 3);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement3Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement3Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iLastIndexOf2, str5.length() + iLastIndexOf2, 33);
                spannableString.setSpan(new ForegroundColorSpan(i15), iLastIndexOf2, str5.length() + iLastIndexOf2, 33);
            }
            return spannableString;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "getClickableSpan error");
            return spannableString;
        }
    }

    private ArrayList<Integer> getViewLocation(View view) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
            arrayList.add(Integer.valueOf(pxToDp(iArr[0])));
            arrayList.add(Integer.valueOf(pxToDp(iArr[1])));
            arrayList.add(Integer.valueOf(pxToDp(view.getWidth())));
            arrayList.add(Integer.valueOf(pxToDp(view.getHeight())));
        }
        return arrayList;
    }

    private void initView() {
        boolean z11;
        String strM8542aF;
        String str;
        String str2;
        int i11;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View viewInflate = layoutInflaterFrom.inflate(ResHelper.getLayoutRes(this.context, "fly_verify_page_one_key_login"), (ViewGroup) null);
        this.bodyRl = (ViewGroup) viewInflate;
        this.container = (ViewGroup) layoutInflaterFrom.inflate(ResHelper.getLayoutRes(this.context, "fly_verify_container"), (ViewGroup) null);
        this.container.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.settings.m8549aM()) {
            z11 = this.context.getApplicationInfo().targetSdkVersion < 35;
            if (this.settings.m8550aN()) {
                layoutParams.width = -1;
                layoutParams.height = ResHelper.dipToPx(this.context, this.settings.m8554aR());
                i11 = 12;
            } else {
                layoutParams.leftMargin = ResHelper.dipToPx(this.context, this.settings.m8551aO());
                layoutParams.topMargin = ResHelper.dipToPx(this.context, this.settings.m8552aP());
                layoutParams.width = ResHelper.dipToPx(this.context, this.settings.m8553aQ());
                layoutParams.height = ResHelper.dipToPx(this.context, this.settings.m8554aR());
                i11 = 13;
            }
            layoutParams.addRule(i11);
            if (this.settings.m8555aS() != null) {
                setBackground(this.settings.m8555aS());
            } else {
                setBackgroundColor(ResHelper.getColorRes(this.context, "fly_verify_background_transparent"));
            }
        } else {
            z11 = true;
        }
        if (this.settings.m8626bP() != null) {
            this.container.setFitsSystemWindows(this.settings.m8626bP().booleanValue());
        } else {
            this.container.setFitsSystemWindows(z11);
        }
        addView(this.container, layoutParams);
        this.logoIv = (ImageView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_one_key_login_logo_iv"));
        this.loginBtn = (Button) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_login_login_btn"));
        this.securityPhoneTv = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_one_key_login_phone"));
        this.agreeCb = (CheckBox) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_one_key_login_checkbox"));
        this.phoneRl = (RelativeLayout) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_one_key_login_phone_ll"));
        this.otherTv = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_one_key_login_other_tv"));
        this.agreementRl = (RelativeLayout) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_login_agreement_container"));
        this.sloganTv = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_login_slogan"));
        this.titleBarRl = (RelativeLayout) findViewById(ResHelper.getIdRes(this.context, "fly_verify_title_bar_container"));
        this.leftIv = (ImageView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_title_bar_left"));
        this.centerTv = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_title_bar_center"));
        this.agreementTv = (TextView) findViewById(ResHelper.getIdRes(this.context, "fly_verify_page_login_use_this_number"));
        this.bodyRl.setOnClickListener(this);
        this.leftIv.setOnClickListener(this);
        this.loginBtn.setOnClickListener(this);
        this.otherTv.setOnClickListener(this);
        this.titleBarRl.setOnClickListener(this);
        this.agreeCb.setOnCheckedChangeListener(this);
        if (!TextUtils.isEmpty(this.operatorName)) {
            if (TextUtils.equals(this.operatorName, "CTCC")) {
                this.sloganTv.setText(C3623l.m9081a("hint_service_applier", "hint service applier"));
                C3563ag c3563ag = this.settings;
                if (c3563ag != null) {
                    strM8542aF = c3563ag.m8543aG();
                    this.privacy = strM8542aF;
                } else {
                    str = "agreement_tv";
                    str2 = "agreement tv";
                    strM8542aF = C3623l.m9081a(str, str2);
                    this.privacy = strM8542aF;
                }
            } else {
                if (TextUtils.equals(this.operatorName, "CMCC")) {
                    if (C3623l.m9097h().equals("CMHK")) {
                        this.sloganTv.setText(C3623l.m9081a("hint_service_applier_cmhk", "hint service applier cmhk"));
                        C3563ag c3563ag2 = this.settings;
                        if (c3563ag2 != null) {
                            strM8542aF = c3563ag2.m8541aE();
                        } else {
                            str = "agreement_tv_cmhk";
                            str2 = "agreement tv cmhk";
                            strM8542aF = C3623l.m9081a(str, str2);
                        }
                    } else {
                        this.sloganTv.setText(C3623l.m9081a("hint_service_applier_cmcc", "hint service applier cmcc"));
                        C3563ag c3563ag3 = this.settings;
                        if (c3563ag3 != null) {
                            strM8542aF = c3563ag3.m8540aD();
                        } else {
                            str = "agreement_tv_cmcc";
                            str2 = "agreement tv cmcc";
                            strM8542aF = C3623l.m9081a(str, str2);
                        }
                    }
                } else if (TextUtils.equals(this.operatorName, "CUCC")) {
                    this.sloganTv.setText(C3625n.m9119d(ResHelper.getStringRes(this.context, "service_name")));
                    C3563ag c3563ag4 = this.settings;
                    strM8542aF = c3563ag4 != null ? c3563ag4.m8542aF() : C3625n.m9119d(ResHelper.getStringRes(this.context, "service_and_privacy"));
                }
                this.privacy = strM8542aF;
            }
        }
        this.privacyText = String.format(C3623l.m9081a("privacy", "privacy"), this.privacy, this.cusPrivacy1, this.cusPrivacy2, this.cusPrivacy3);
        this.agreementTv.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString clickableSpan = getClickableSpan(this.privacyText, this.privacy, null, null, null, C3625n.m9117c(ResHelper.getColorRes(this.context, "fly_verify_text_color_common_black")), C3625n.m9117c(ResHelper.getColorRes(this.context, "fly_verify_main_color")), 0, 0, 0);
        this.spannableString = clickableSpan;
        this.agreementTv.setText(clickableSpan);
        this.bodyRl.getBackground().mutate().setAlpha(0);
        String fakeNumber = this.listener.getFakeNumber();
        this.fakeNum = fakeNumber;
        if (TextUtils.isEmpty(fakeNumber)) {
            return;
        }
        this.phoneRl.setVisibility(0);
        this.securityPhoneTv.setText(this.fakeNum);
    }

    private void setActivity() {
        if (this.adapter == null) {
            LoginAdapter adapter = getAdapter();
            this.adapter = adapter;
            if (adapter == null) {
                this.adapter = new LoginAdapter();
            }
        }
        this.adapter.setActivity(this.activity);
    }

    private void setAdapterView() {
        this.adapter.setBodyView(this.bodyRl);
        this.adapter.setContainerView(this.container);
        this.adapter.setTitleLayout(this.titleBarRl);
        this.adapter.setLogoImage(this.logoIv);
        this.adapter.setLoginBtn(this.loginBtn);
        this.adapter.setSecurityPhoneText(this.securityPhoneTv);
        this.adapter.setAgreementCheckbox(this.agreeCb);
        this.adapter.setPhoneLayout(this.phoneRl);
        this.adapter.setSwitchAccText(this.otherTv);
        this.adapter.setAgreementLayout(this.agreementRl);
        this.adapter.setSloganText(this.sloganTv);
        this.adapter.setLeftCloseImage(this.leftIv);
        this.adapter.setCenterText(this.centerTv);
        this.adapter.setAgreementText(this.agreementTv);
        if (!TextUtils.isEmpty(this.operatorName)) {
            this.adapter.setOperatorName(this.operatorName);
        }
        this.adapter.setOnClickListener(this);
        this.adapter.setOnCheckChangedListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showAgreement() {
        String str;
        OAuthPageEventCallback.AgreementClickedCallback agreementClickedCallback;
        if (!TextUtils.isEmpty(this.operatorName)) {
            str = TextUtils.equals(this.operatorName, "CTCC") ? "https://e.189.cn/sdk/agreement/detail.do" : TextUtils.equals(this.operatorName, "CMCC") ? "CMHK".equals(C3623l.m9097h()) ? "https://wap.cmpassport.com/uni-access/hkContactCm.html?language=SC" : !TextUtils.isEmpty(this.jsAgreement) ? this.jsAgreement : "https://wap.cmpassport.com/resources/html/contract.html" : TextUtils.equals(this.operatorName, "CUCC") ? "https://ms.zzx9.cn/html/oauth/protocol2.html" : "";
        }
        gotoAgreementPage(str, 0);
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.wrapper;
        if (oAuthPageEventWrapper == null || (agreementClickedCallback = oAuthPageEventWrapper.agreementClicked) == null) {
            return;
        }
        agreementClickedCallback.handle();
    }

    private void showHint() {
        if (this.agreeCb.isChecked()) {
            login();
            return;
        }
        C3563ag c3563ag = this.settings;
        if (c3563ag == null) {
            Toast.makeText(this.context, ResHelper.getStringRes(this.context, "fly_verify_page_one_key_login_toast_agreement"), 0).show();
            return;
        }
        if (c3563ag.m8637bk() == 0) {
            if (this.settings.m8647bu() != null) {
                this.settings.m8647bu().show();
                return;
            } else if (!TextUtils.isEmpty(this.settings.m8638bl())) {
                Toast.makeText(this.context, this.settings.m8638bl(), 0).show();
                return;
            } else {
                Toast.makeText(this.context, ResHelper.getStringRes(this.context, "fly_verify_page_one_key_login_toast_agreement"), 0).show();
                return;
            }
        }
        if (this.settings.m8637bk() == 1) {
            if (!TextUtils.isEmpty(this.spannableString)) {
                CommonAlertDialog.showProgressDialog(this.activity, this.spannableString, new InterfaceC3584j() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.1
                    @Override // cn.fly.verify.InterfaceC3584j
                    public void onResult(Object obj) {
                        OneKeyLoginLayout.this.login();
                    }
                });
            } else {
                if (TextUtils.isEmpty(this.privacyText)) {
                    return;
                }
                CommonAlertDialog.showProgressDialog(this.activity, this.privacyText, new InterfaceC3584j() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.2
                    @Override // cn.fly.verify.InterfaceC3584j
                    public void onResult(Object obj) {
                        OneKeyLoginLayout.this.login();
                    }
                });
            }
        }
    }

    private void showLoading() {
        Activity activity;
        if (this.isLoadingViewHidden) {
            return;
        }
        View view = this.loadingView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.loadingView);
            }
            this.loadingView.bringToFront();
            this.loadingView.setVisibility(0);
            addView(this.loadingView);
            return;
        }
        if (C3616e.m9050m() < 17 || !((activity = this.activity) == null || activity.isDestroyed() || this.activity.isFinishing())) {
            CommonProgressDialog.showProgressDialog(this.activity);
        }
    }

    public boolean getCheckboxState() {
        CheckBox checkBox = this.agreeCb;
        return checkBox == null || checkBox.isChecked();
    }

    public void getLocation() {
        HashMap<String, List<Integer>> map = new HashMap<>();
        map.put("container", getViewLocation(this.container));
        map.put("titleBar", getViewLocation(this.titleBarRl));
        map.put("logo", getViewLocation(this.logoIv));
        map.put("closeImg", getViewLocation(this.leftIv));
        map.put("titleText", getViewLocation(this.centerTv));
        map.put("loginBtn", getViewLocation(this.loginBtn));
        map.put("phoneNum", getViewLocation(this.phoneRl));
        map.put("argeementCheckbox", getViewLocation(this.agreeCb));
        map.put("agreementContainer", getViewLocation(this.agreementRl));
        map.put("agreementText", getViewLocation(this.agreementTv));
        map.put("slogan", getViewLocation(this.sloganTv));
        map.put("switchAcc", getViewLocation(this.otherTv));
        UiLocationHelper.getInstance().setViewLocations(map);
    }

    public LoginAdapter getLoginAdapter() {
        return this.adapter;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        OAuthPageEventCallback.CheckboxStatusChangedCallback checkboxStatusChangedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.wrapper;
        if (oAuthPageEventWrapper == null || (checkboxStatusChangedCallback = oAuthPageEventWrapper.checkboxStatusChanged) == null) {
            return;
        }
        checkboxStatusChangedCallback.handle(z11);
    }

    public void resetCheckboxState(boolean z11) {
        CheckBox checkBox = this.agreeCb;
        if (checkBox != null) {
            checkBox.setChecked(z11);
        }
        if (this.settings.m8487J()) {
            this.agreeCb.setChecked(true);
        }
    }

    public void setFakeNum(String str) {
        this.fakeNum = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.phoneRl.setVisibility(0);
        this.securityPhoneTv.setText(str);
    }

    public void setJsAgreement(String str) {
        this.jsAgreement = str;
    }

    public OneKeyLoginLayout(Context context, String str, InterfaceC3637y interfaceC3637y, String str2) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.fakeNum = str2;
        this.settings = isPortrait(context) ? C3557aa.m8378a().m8385b(C3583i.m8849a().m8861c()) : C3557aa.m8378a().m8382a(C3583i.m8849a().m8863d());
        initLayout(context, interfaceC3637y);
    }

    private void doLogin() {
        showLoading();
        this.listener.customizeLogin();
        C3634v.m9147a("customizeLogin");
    }

    private void finishOauthPage() {
        try {
            CtAuth.getInstance().finishAuthActivity();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        Activity activity = this.activity;
        if (activity != null) {
            activity.finish();
            this.activity = null;
        }
        C3585k.m8878a().m8891g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoAgreementPage(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AgreementPage agreementPage = new AgreementPage();
        Intent intent = new Intent();
        intent.putExtra("extra_agreement_url", str);
        if (i11 != -1) {
            intent.putExtra("privacyType", i11);
        }
        agreementPage.show(this.context, intent);
    }

    private void initLayout(Context context, InterfaceC3637y interfaceC3637y) {
        this.context = context.getApplicationContext();
        this.activity = (Activity) context;
        this.listener = interfaceC3637y;
        this.loadingView = C3585k.m8878a().m8890f();
        this.isLoadingViewHidden = C3585k.m8878a().m8893i();
        this.customViews = C3585k.m8878a().m8885b();
        this.customViewClickListener = C3585k.m8878a().m8888d();
        this.customTitleBarViews = C3585k.m8878a().m8887c();
        this.customTitleBarViewClickListener = C3585k.m8878a().m8889e();
        this.wrapper = C3585k.m8878a().m8892h();
        this.callback = interfaceC3637y.getCallback();
        initView();
        customizeUi();
        addCustomViews();
        addCustomTitlebarViews();
        reCreateFromAdapter();
    }

    private boolean isPortrait(Context context) {
        if (C3616e.m9050m() == 26) {
            int i11 = context.getResources().getConfiguration().orientation;
            C3634v.m9147a("configOrientation : " + i11);
            if (i11 != 1) {
                return false;
            }
            return true;
        }
        int i12 = C3626o.f6790a;
        if (i12 == 0 || i12 == 8) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void login() {
        try {
            showPrivacyDialog();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "showPrivacyDialog");
            if (this.callback != null) {
                this.callback.mo8402a(new VerifyException(EnumC3588m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_TOKEN_ERR.m8920a(), C3623l.m9082a(th2)));
            }
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                this.activity = null;
            }
            C3585k.m8878a().m8891g();
        }
    }

    private int pxToDp(int i11) {
        return ResHelper.pxToDip(FlySDK.getContext(), i11);
    }

    private void reCreateFromAdapter() {
        setActivity();
        setAdapterView();
        adapterReCreate();
    }

    private void showPrivacyDialog() {
        if (C3620i.m9068a() == 1) {
            C3620i.m9069b();
        }
        doLogin();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        List<View> list;
        CustomViewClickListener customViewClickListener;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == this.loginBtn.getId()) {
            showHint();
        } else if (id2 == this.otherTv.getId()) {
            this.listener.doOtherLogin();
        } else if (id2 != this.leftIv.getId()) {
            if (id2 == this.bodyRl.getId()) {
                C3563ag c3563ag = this.settings;
                if (c3563ag != null && c3563ag.m8463B()) {
                    this.listener.cancelLogin();
                }
            } else if (id2 == this.titleBarRl.getId()) {
                C3563ag c3563ag2 = this.settings;
                if (c3563ag2 != null && c3563ag2.m8463B()) {
                }
            } else {
                List<View> list2 = this.customViews;
                if (list2 == null || !list2.contains(view) ? !((list = this.customTitleBarViews) == null || !list.contains(view) || (customViewClickListener = this.customTitleBarViewClickListener) == null) : (customViewClickListener = this.customViewClickListener) != null) {
                    customViewClickListener.onClick(view);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        try {
            getLocation();
        } catch (Throwable unused) {
        }
    }

    private void addLoadingView() {
    }
}
