package cn.fly.verify.p055ui.component;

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
import cn.fly.verify.AbstractC3054d;
import cn.fly.verify.C3041aa;
import cn.fly.verify.C3047ag;
import cn.fly.verify.C3067i;
import cn.fly.verify.C3069k;
import cn.fly.verify.C3118v;
import cn.fly.verify.CustomViewClickListener;
import cn.fly.verify.EnumC3072m;
import cn.fly.verify.InterfaceC3068j;
import cn.fly.verify.InterfaceC3121y;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.UiLocationHelper;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.p055ui.AgreementPage;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3104i;
import cn.fly.verify.util.C3107l;
import cn.fly.verify.util.C3109n;
import cn.fly.verify.util.C3110o;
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
    private AbstractC3054d callback;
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
    private InterfaceC3121y listener;
    private View loadingView;
    private Button loginBtn;
    private ImageView logoIv;
    private String operatorName;
    private TextView otherTv;
    private RelativeLayout phoneRl;
    private String privacy;
    private String privacyText;
    private TextView securityPhoneTv;
    private C3047ag settings;
    private TextView sloganTv;
    private SpannableString spannableString;
    protected RelativeLayout titleBarRl;
    private OAuthPageEventCallback.OAuthPageEventWrapper wrapper;

    public OneKeyLoginLayout(Context context, Configuration configuration, String str, InterfaceC3121y interfaceC3121y) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.settings = isPortrait(context) ? C3041aa.m5087a().m5094b(C3067i.m5558a().m5570c()) : C3041aa.m5087a().m5091a(C3067i.m5558a().m5572d());
        initLayout(context, interfaceC3121y);
    }

    private LoginAdapter getAdapter() {
        try {
            String strM5574e = C3067i.m5558a().m5574e();
            Class clsM5576f = C3067i.m5558a().m5576f();
            if (clsM5576f == null) {
                if (TextUtils.isEmpty(strM5574e)) {
                    return null;
                }
                clsM5576f = Class.forName(strM5574e);
            }
            Object objNewInstance = clsM5576f.newInstance();
            if (objNewInstance instanceof LoginAdapter) {
                return (LoginAdapter) objNewInstance;
            }
            return null;
        } catch (Throwable th) {
            C3118v.m5858a(th, "getAdapter");
            return null;
        }
    }

    public OneKeyLoginLayout(Context context, String str, InterfaceC3121y interfaceC3121y) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.settings = isPortrait(context) ? C3041aa.m5087a().m5094b(C3067i.m5558a().m5570c()) : C3041aa.m5087a().m5091a(C3067i.m5558a().m5572d());
        initLayout(context, interfaceC3121y);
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
                    C3118v.m5856a("addCustomTitlebarViews");
                    OneKeyLoginLayout.this.copyCustomTitleBarViews.addAll(OneKeyLoginLayout.this.customTitleBarViews);
                }
                if (OneKeyLoginLayout.this.copyCustomTitleBarViews != null && !OneKeyLoginLayout.this.copyCustomTitleBarViews.isEmpty()) {
                    Collections.reverse(OneKeyLoginLayout.this.copyCustomTitleBarViews);
                    for (View view : OneKeyLoginLayout.this.copyCustomTitleBarViews) {
                        view.setOnClickListener(OneKeyLoginLayout.this);
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            C3118v.m5856a("removeTitleCustomView");
                            viewGroup.removeView(view);
                        }
                        C3118v.m5856a("addTitleView");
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
                    C3118v.m5856a("copyCustomViews");
                    OneKeyLoginLayout.this.copyCustomViews.addAll(OneKeyLoginLayout.this.customViews);
                }
                if (OneKeyLoginLayout.this.copyCustomViews != null && !OneKeyLoginLayout.this.copyCustomViews.isEmpty()) {
                    Collections.reverse(OneKeyLoginLayout.this.copyCustomViews);
                    for (View view : OneKeyLoginLayout.this.copyCustomViews) {
                        view.setOnClickListener(OneKeyLoginLayout.this);
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            C3118v.m5856a("removeCustomView");
                            viewGroup.removeView(view);
                        }
                        C3118v.m5856a("addView");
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
        C3047ag c3047ag = this.settings;
        if (c3047ag != null) {
            if (!c3047ag.m5349bn() || (activity = this.activity) == null) {
                Activity activity2 = this.activity;
                if (activity2 != null) {
                    activity2.getWindow().clearFlags(1024);
                }
            } else {
                activity.getWindow().addFlags(1024);
            }
            this.titleBarRl.setBackgroundColor(this.settings.m5236a());
            this.centerTv.setText(this.settings.m5319b());
            this.centerTv.setTextColor(this.settings.m5362c());
            this.centerTv.setTextSize(this.settings.m5310ax());
            this.centerTv.setTypeface(this.settings.m5348bm() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.leftIv.setImageDrawable(this.settings.m5367d());
            this.leftIv.setScaleType(this.settings.m5320bA());
            C3110o.m5840a(this.context, this.settings.m5246aA(), this.settings.m5247aB(), this.settings.m5248aC(), this.settings.m5311ay(), this.settings.m5312az(), this.leftIv);
            this.titleBarRl.setVisibility(this.settings.m5453x() ? 8 : 0);
            this.titleBarRl.getBackground().mutate().setAlpha(this.settings.m5456y() ? 0 : 255);
            this.leftIv.setVisibility(this.settings.m5459z() ? 8 : 0);
            this.container.setBackground(this.settings.m5167A());
            this.logoIv.setImageDrawable(this.settings.m5372e());
            this.logoIv.setVisibility(this.settings.m5187G() ? 8 : 0);
            this.logoIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C3110o.m5843a(this.context, this.logoIv, this.settings.m5179E(), this.settings.m5270aY(), this.settings.m5182F(), this.settings.m5266aU(), this.settings.m5173C(), this.settings.m5176D(), this.settings.m5271aZ());
            this.securityPhoneTv.setTextColor(this.settings.m5377f());
            this.securityPhoneTv.setTextSize(this.settings.m5382g());
            this.securityPhoneTv.setVisibility(this.settings.m5307au() ? 8 : 0);
            this.securityPhoneTv.setTypeface(this.settings.m5350bo() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            C3110o.m5844a(this.context, this.phoneRl, this.settings.m5188H(), this.settings.m5336ba(), this.settings.m5191I(), this.settings.m5267aV(), this.settings.m5337bb());
            this.otherTv.setText(this.settings.m5402k());
            this.otherTv.setTextColor(this.settings.m5387h());
            this.otherTv.setTextSize(this.settings.m5391i());
            this.otherTv.setTypeface(this.settings.m5351bp() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.otherTv.setVisibility(this.settings.m5398j() ? 4 : 0);
            C3110o.m5844a(this.context, this.otherTv, this.settings.m5276ac(), this.settings.m5338bc(), this.settings.m5278ad(), this.settings.m5268aW(), this.settings.m5339bd());
            this.loginBtn.setBackground(this.settings.m5439u());
            this.loginBtn.setText(this.settings.m5446v());
            this.loginBtn.setAllCaps(false);
            this.loginBtn.setTextColor(this.settings.m5447w());
            this.loginBtn.setTextSize(this.settings.m5218R());
            this.loginBtn.setTypeface(this.settings.m5353br() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.loginBtn.setVisibility(this.settings.m5309aw() ? 8 : 0);
            C3110o.m5843a(this.context, this.loginBtn, this.settings.m5224U(), this.settings.m5341bf(), this.settings.m5226V(), this.settings.m5269aX(), this.settings.m5220S(), this.settings.m5222T(), this.settings.m5342bg());
            if (this.settings.m5220S() == -1 && this.settings.m5224U() == -1 && this.settings.m5341bf() == -1) {
                C3110o.m5841a(this.context, this.loginBtn);
            }
            this.agreeCb.setVisibility(this.settings.m5196J() ? 8 : 0);
            if (this.settings.m5196J()) {
                this.agreeCb.setChecked(true);
            } else {
                this.agreeCb.setChecked(this.settings.m5410m());
            }
            this.agreeCb.setButtonDrawable(this.settings.m5403l());
            this.agreeCb.setScaleX(this.settings.m5333bN());
            this.agreeCb.setScaleY(this.settings.m5334bO());
            C3110o.m5842a(this.context, this.agreeCb, this.settings.m5321bB(), this.settings.m5322bC(), this.settings.m5323bD(), this.settings.m5324bE());
            if (!TextUtils.isEmpty(this.settings.m5418o())) {
                this.cusOriginPrivacy1 = this.settings.m5418o();
                this.cusPrivacy1 = C3107l.m5790a("cus_privacy_pre_1", "cus_privacy_pre_1") + this.settings.m5418o();
            }
            if (!TextUtils.isEmpty(this.settings.m5426q())) {
                this.cusOriginPrivacy2 = this.settings.m5426q();
                this.cusPrivacy2 = C3107l.m5790a("cus_privacy_pre_2", "cus_privacy_pre_2") + this.settings.m5426q();
            }
            if (!TextUtils.isEmpty(this.settings.m5434s())) {
                this.cusOriginPrivacy3 = this.settings.m5434s();
                this.cusPrivacy3 = C3107l.m5790a("cus_privacy_pre_3", "cus_privacy_pre_3") + this.settings.m5434s();
            }
            if (TextUtils.isEmpty(this.settings.m5253aH()) && TextUtils.isEmpty(this.settings.m5254aI()) && TextUtils.isEmpty(this.settings.m5255aJ()) && TextUtils.isEmpty(this.settings.m5257aL()) && TextUtils.isEmpty(this.settings.m5256aK())) {
                str = String.format(C3107l.m5790a("privacy", "privacy"), this.privacy, this.cusPrivacy1, this.cusPrivacy2, this.cusPrivacy3);
            } else {
                this.privacyText = this.settings.m5253aH() + this.privacy;
                if (!TextUtils.isEmpty(this.settings.m5418o())) {
                    this.privacyText += this.settings.m5254aI() + this.settings.m5418o();
                }
                if (!TextUtils.isEmpty(this.settings.m5426q())) {
                    this.privacyText += this.settings.m5255aJ() + this.settings.m5426q();
                }
                if (!TextUtils.isEmpty(this.settings.m5434s())) {
                    this.privacyText += this.settings.m5256aK() + this.settings.m5434s();
                }
                str = this.privacyText + this.settings.m5257aL();
            }
            this.privacyText = str;
            SpannableString clickableSpan = getClickableSpan(this.privacyText, this.privacy, this.cusOriginPrivacy1, this.cusOriginPrivacy2, this.cusOriginPrivacy3, this.settings.m5282af(), this.settings.m5411n(), this.settings.m5209O(), this.settings.m5212P(), this.settings.m5215Q());
            this.spannableString = clickableSpan;
            this.agreementTv.setText(clickableSpan);
            this.agreementTv.setTypeface(this.settings.m5352bq() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.agreementTv.setTextSize(this.settings.m5284ag());
            if (this.settings.m5281ae()) {
                this.agreementTv.setGravity(GravityCompat.START);
            } else {
                this.agreementTv.setGravity(1);
            }
            this.agreementTv.setTextColor(this.settings.m5282af());
            this.agreementTv.setHighlightColor(getResources().getColor(R.color.transparent));
            this.agreementRl.setVisibility(this.settings.m5308av() ? 8 : 0);
            C3110o.m5844a(this.context, this.agreementRl, this.settings.m5197K(), this.settings.m5200L(), this.settings.m5203M(), this.settings.m5206N(), this.settings.m5340be());
            if (this.settings.m5197K() == -1 && this.settings.m5200L() == -1) {
                C3110o.m5847b(this.context, this.agreementRl);
            }
            this.sloganTv.setTextColor(this.settings.m5272aa());
            this.sloganTv.setTextSize(this.settings.m5234Z());
            this.sloganTv.setVisibility(this.settings.m5275ab() ? 8 : 0);
            this.sloganTv.setTypeface(this.settings.m5354bs() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            C3110o.m5844a(this.context, this.sloganTv, this.settings.m5228W(), this.settings.m5343bh(), this.settings.m5230X(), this.settings.m5232Y(), this.settings.m5344bi());
            if (this.settings.m5345bj() != null) {
                SpannableString spannableStringM5345bj = this.settings.m5345bj();
                this.spannableString = spannableStringM5345bj;
                this.agreementTv.setText(spannableStringM5345bj);
            }
        }
    }

    private SpannableString getClickableSpan(String str, String str2, String str3, String str4, String str5, int i9, int i10, int i11, int i12, int i13) {
        SpannableString spannableString = new SpannableString(str);
        try {
            int iIndexOf = str.indexOf(str2);
            C3047ag c3047ag = this.settings;
            final boolean z9 = c3047ag != null && c3047ag.m5355bt();
            spannableString.setSpan(new ForegroundColorSpan(i9), 0, str.length(), 33);
            spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.5
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(z9);
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    OneKeyLoginLayout.this.showAgreement();
                    NBSActionInstrumentation.onClickEventExit();
                }
            }, iIndexOf, str2.length() + iIndexOf, 33);
            spannableString.setSpan(new ForegroundColorSpan(i10), iIndexOf, str2.length() + iIndexOf, 33);
            if (!TextUtils.isEmpty(str3)) {
                int iIndexOf2 = str.indexOf(str3);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.6
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z9);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m5422p(), 1);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement1Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement1Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iIndexOf2, str3.length() + iIndexOf2, 33);
                spannableString.setSpan(new ForegroundColorSpan(i11), iIndexOf2, str3.length() + iIndexOf2, 33);
            }
            if (!TextUtils.isEmpty(str4)) {
                int iLastIndexOf = str.lastIndexOf(str4);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.7
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z9);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m5430r(), 2);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement2Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement2Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iLastIndexOf, str4.length() + iLastIndexOf, 33);
                spannableString.setSpan(new ForegroundColorSpan(i12), iLastIndexOf, str4.length() + iLastIndexOf, 33);
            }
            if (!TextUtils.isEmpty(str5)) {
                int iLastIndexOf2 = str.lastIndexOf(str5);
                spannableString.setSpan(new ClickableSpan() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.8
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(z9);
                    }

                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        OneKeyLoginLayout oneKeyLoginLayout = OneKeyLoginLayout.this;
                        oneKeyLoginLayout.gotoAgreementPage(oneKeyLoginLayout.settings.m5438t(), 3);
                        if (OneKeyLoginLayout.this.wrapper != null && OneKeyLoginLayout.this.wrapper.cusAgreement3Clicked != null) {
                            OneKeyLoginLayout.this.wrapper.cusAgreement3Clicked.handle();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, iLastIndexOf2, str5.length() + iLastIndexOf2, 33);
                spannableString.setSpan(new ForegroundColorSpan(i13), iLastIndexOf2, str5.length() + iLastIndexOf2, 33);
            }
            return spannableString;
        } catch (Throwable th) {
            C3118v.m5858a(th, "getClickableSpan error");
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
        boolean z9;
        String strM5251aF;
        String str;
        String str2;
        int i9;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View viewInflate = layoutInflaterFrom.inflate(ResHelper.getLayoutRes(this.context, "fly_verify_page_one_key_login"), (ViewGroup) null);
        this.bodyRl = (ViewGroup) viewInflate;
        this.container = (ViewGroup) layoutInflaterFrom.inflate(ResHelper.getLayoutRes(this.context, "fly_verify_container"), (ViewGroup) null);
        this.container.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.settings.m5258aM()) {
            z9 = this.context.getApplicationInfo().targetSdkVersion < 35;
            if (this.settings.m5259aN()) {
                layoutParams.width = -1;
                layoutParams.height = ResHelper.dipToPx(this.context, this.settings.m5263aR());
                i9 = 12;
            } else {
                layoutParams.leftMargin = ResHelper.dipToPx(this.context, this.settings.m5260aO());
                layoutParams.topMargin = ResHelper.dipToPx(this.context, this.settings.m5261aP());
                layoutParams.width = ResHelper.dipToPx(this.context, this.settings.m5262aQ());
                layoutParams.height = ResHelper.dipToPx(this.context, this.settings.m5263aR());
                i9 = 13;
            }
            layoutParams.addRule(i9);
            if (this.settings.m5264aS() != null) {
                setBackground(this.settings.m5264aS());
            } else {
                setBackgroundColor(ResHelper.getColorRes(this.context, "fly_verify_background_transparent"));
            }
        } else {
            z9 = true;
        }
        if (this.settings.m5335bP() != null) {
            this.container.setFitsSystemWindows(this.settings.m5335bP().booleanValue());
        } else {
            this.container.setFitsSystemWindows(z9);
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
                this.sloganTv.setText(C3107l.m5790a("hint_service_applier", "hint service applier"));
                C3047ag c3047ag = this.settings;
                if (c3047ag != null) {
                    strM5251aF = c3047ag.m5252aG();
                    this.privacy = strM5251aF;
                } else {
                    str = "agreement_tv";
                    str2 = "agreement tv";
                    strM5251aF = C3107l.m5790a(str, str2);
                    this.privacy = strM5251aF;
                }
            } else {
                if (TextUtils.equals(this.operatorName, "CMCC")) {
                    if (C3107l.m5806h().equals("CMHK")) {
                        this.sloganTv.setText(C3107l.m5790a("hint_service_applier_cmhk", "hint service applier cmhk"));
                        C3047ag c3047ag2 = this.settings;
                        if (c3047ag2 != null) {
                            strM5251aF = c3047ag2.m5250aE();
                        } else {
                            str = "agreement_tv_cmhk";
                            str2 = "agreement tv cmhk";
                            strM5251aF = C3107l.m5790a(str, str2);
                        }
                    } else {
                        this.sloganTv.setText(C3107l.m5790a("hint_service_applier_cmcc", "hint service applier cmcc"));
                        C3047ag c3047ag3 = this.settings;
                        if (c3047ag3 != null) {
                            strM5251aF = c3047ag3.m5249aD();
                        } else {
                            str = "agreement_tv_cmcc";
                            str2 = "agreement tv cmcc";
                            strM5251aF = C3107l.m5790a(str, str2);
                        }
                    }
                } else if (TextUtils.equals(this.operatorName, "CUCC")) {
                    this.sloganTv.setText(C3109n.m5828d(ResHelper.getStringRes(this.context, "service_name")));
                    C3047ag c3047ag4 = this.settings;
                    strM5251aF = c3047ag4 != null ? c3047ag4.m5251aF() : C3109n.m5828d(ResHelper.getStringRes(this.context, "service_and_privacy"));
                }
                this.privacy = strM5251aF;
            }
        }
        this.privacyText = String.format(C3107l.m5790a("privacy", "privacy"), this.privacy, this.cusPrivacy1, this.cusPrivacy2, this.cusPrivacy3);
        this.agreementTv.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString clickableSpan = getClickableSpan(this.privacyText, this.privacy, null, null, null, C3109n.m5826c(ResHelper.getColorRes(this.context, "fly_verify_text_color_common_black")), C3109n.m5826c(ResHelper.getColorRes(this.context, "fly_verify_main_color")), 0, 0, 0);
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
            str = TextUtils.equals(this.operatorName, "CTCC") ? "https://e.189.cn/sdk/agreement/detail.do" : TextUtils.equals(this.operatorName, "CMCC") ? "CMHK".equals(C3107l.m5806h()) ? "https://wap.cmpassport.com/uni-access/hkContactCm.html?language=SC" : !TextUtils.isEmpty(this.jsAgreement) ? this.jsAgreement : "https://wap.cmpassport.com/resources/html/contract.html" : TextUtils.equals(this.operatorName, "CUCC") ? "https://ms.zzx9.cn/html/oauth/protocol2.html" : "";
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
        C3047ag c3047ag = this.settings;
        if (c3047ag == null) {
            Toast.makeText(this.context, ResHelper.getStringRes(this.context, "fly_verify_page_one_key_login_toast_agreement"), 0).show();
            return;
        }
        if (c3047ag.m5346bk() == 0) {
            if (this.settings.m5356bu() != null) {
                this.settings.m5356bu().show();
                return;
            } else if (!TextUtils.isEmpty(this.settings.m5347bl())) {
                Toast.makeText(this.context, this.settings.m5347bl(), 0).show();
                return;
            } else {
                Toast.makeText(this.context, ResHelper.getStringRes(this.context, "fly_verify_page_one_key_login_toast_agreement"), 0).show();
                return;
            }
        }
        if (this.settings.m5346bk() == 1) {
            if (!TextUtils.isEmpty(this.spannableString)) {
                CommonAlertDialog.showProgressDialog(this.activity, this.spannableString, new InterfaceC3068j() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.1
                    @Override // cn.fly.verify.InterfaceC3068j
                    public void onResult(Object obj) {
                        OneKeyLoginLayout.this.login();
                    }
                });
            } else {
                if (TextUtils.isEmpty(this.privacyText)) {
                    return;
                }
                CommonAlertDialog.showProgressDialog(this.activity, this.privacyText, new InterfaceC3068j() { // from class: cn.fly.verify.ui.component.OneKeyLoginLayout.2
                    @Override // cn.fly.verify.InterfaceC3068j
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
        if (C3100e.m5759m() < 17 || !((activity = this.activity) == null || activity.isDestroyed() || this.activity.isFinishing())) {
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
    public void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        OAuthPageEventCallback.CheckboxStatusChangedCallback checkboxStatusChangedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.wrapper;
        if (oAuthPageEventWrapper == null || (checkboxStatusChangedCallback = oAuthPageEventWrapper.checkboxStatusChanged) == null) {
            return;
        }
        checkboxStatusChangedCallback.handle(z9);
    }

    public void resetCheckboxState(boolean z9) {
        CheckBox checkBox = this.agreeCb;
        if (checkBox != null) {
            checkBox.setChecked(z9);
        }
        if (this.settings.m5196J()) {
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

    public OneKeyLoginLayout(Context context, String str, InterfaceC3121y interfaceC3121y, String str2) {
        super(context);
        this.cusOriginPrivacy1 = "";
        this.cusPrivacy1 = "";
        this.cusOriginPrivacy2 = "";
        this.cusPrivacy2 = "";
        this.cusOriginPrivacy3 = "";
        this.cusPrivacy3 = "";
        this.operatorName = str;
        this.fakeNum = str2;
        this.settings = isPortrait(context) ? C3041aa.m5087a().m5094b(C3067i.m5558a().m5570c()) : C3041aa.m5087a().m5091a(C3067i.m5558a().m5572d());
        initLayout(context, interfaceC3121y);
    }

    private void doLogin() {
        showLoading();
        this.listener.customizeLogin();
        C3118v.m5856a("customizeLogin");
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
        C3069k.m5587a().m5600g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoAgreementPage(String str, int i9) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AgreementPage agreementPage = new AgreementPage();
        Intent intent = new Intent();
        intent.putExtra("extra_agreement_url", str);
        if (i9 != -1) {
            intent.putExtra("privacyType", i9);
        }
        agreementPage.show(this.context, intent);
    }

    private void initLayout(Context context, InterfaceC3121y interfaceC3121y) {
        this.context = context.getApplicationContext();
        this.activity = (Activity) context;
        this.listener = interfaceC3121y;
        this.loadingView = C3069k.m5587a().m5599f();
        this.isLoadingViewHidden = C3069k.m5587a().m5602i();
        this.customViews = C3069k.m5587a().m5594b();
        this.customViewClickListener = C3069k.m5587a().m5597d();
        this.customTitleBarViews = C3069k.m5587a().m5596c();
        this.customTitleBarViewClickListener = C3069k.m5587a().m5598e();
        this.wrapper = C3069k.m5587a().m5601h();
        this.callback = interfaceC3121y.getCallback();
        initView();
        customizeUi();
        addCustomViews();
        addCustomTitlebarViews();
        reCreateFromAdapter();
    }

    private boolean isPortrait(Context context) {
        if (C3100e.m5759m() == 26) {
            int i9 = context.getResources().getConfiguration().orientation;
            C3118v.m5856a("configOrientation : " + i9);
            if (i9 != 1) {
                return false;
            }
            return true;
        }
        int i10 = C3110o.f5083a;
        if (i10 == 0 || i10 == 8) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void login() {
        try {
            showPrivacyDialog();
        } catch (Throwable th) {
            C3118v.m5858a(th, "showPrivacyDialog");
            if (this.callback != null) {
                this.callback.mo5111a(new VerifyException(EnumC3072m.C_ONE_KEY_OBTAIN_OPERATOR_ACCESS_TOKEN_ERR.m5629a(), C3107l.m5791a(th)));
            }
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                this.activity = null;
            }
            C3069k.m5587a().m5600g();
        }
    }

    private int pxToDp(int i9) {
        return ResHelper.pxToDip(FlySDK.getContext(), i9);
    }

    private void reCreateFromAdapter() {
        setActivity();
        setAdapterView();
        adapterReCreate();
    }

    private void showPrivacyDialog() {
        if (C3104i.m5777a() == 1) {
            C3104i.m5778b();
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
        int id = view.getId();
        if (id == this.loginBtn.getId()) {
            showHint();
        } else if (id == this.otherTv.getId()) {
            this.listener.doOtherLogin();
        } else if (id != this.leftIv.getId()) {
            if (id == this.bodyRl.getId()) {
                C3047ag c3047ag = this.settings;
                if (c3047ag != null && c3047ag.m5172B()) {
                    this.listener.cancelLogin();
                }
            } else if (id == this.titleBarRl.getId()) {
                C3047ag c3047ag2 = this.settings;
                if (c3047ag2 != null && c3047ag2.m5172B()) {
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
    public void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        super.onLayout(z9, i9, i10, i11, i12);
        try {
            getLocation();
        } catch (Throwable unused) {
        }
    }

    private void addLoadingView() {
    }
}
