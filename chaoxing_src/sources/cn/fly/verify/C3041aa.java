package cn.fly.verify;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.fly.FlySDK;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.util.C3109n;
import com.cmic.gen.sdk.view.GenAuthThemeConfig;

/* renamed from: cn.fly.verify.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3041aa {

    /* renamed from: aH */
    private static C3041aa f4506aH;

    /* renamed from: a */
    public static final int f4498a = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_common_bg");

    /* renamed from: b */
    public static final int f4533b = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_black");

    /* renamed from: c */
    public static final int f4534c = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_page_one_key_login_close");

    /* renamed from: d */
    public static final int f4535d = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_page_one_key_login_logo");

    /* renamed from: e */
    public static final int f4536e = C3109n.m5821a("fly_verify_text_size_m");

    /* renamed from: f */
    public static final int f4537f = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: g */
    public static final int f4538g = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_blue");

    /* renamed from: h */
    public static final int f4539h = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: i */
    public static final int f4540i = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_main_color");

    /* renamed from: j */
    public static final int f4541j = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_shape_rectangle");

    /* renamed from: k */
    public static final int f4542k = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_login");

    /* renamed from: l */
    public static final int f4543l = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_white");

    /* renamed from: m */
    public static final int f4544m = ResHelper.getBitmapRes(FlySDK.getContext(), "customized_checkbox_selector");

    /* renamed from: n */
    public static final int f4545n = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_other_login");

    /* renamed from: o */
    public static final int f4546o = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_1");

    /* renamed from: p */
    public static final int f4547p = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_2");

    /* renamed from: q */
    public static final int f4548q = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_3");

    /* renamed from: r */
    public static final int f4549r = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_background");

    /* renamed from: s */
    public static final int f4550s = C3109n.m5821a("fly_verify_logo_width");

    /* renamed from: t */
    public static final int f4551t = C3109n.m5821a("fly_verify_logo_height");

    /* renamed from: u */
    public static final int f4552u = C3109n.m5821a("fly_verify_logo_offset_y");

    /* renamed from: v */
    public static final int f4553v = C3109n.m5821a("fly_verify_number_field_offset_y");

    /* renamed from: w */
    public static final int f4554w = C3109n.m5821a("fly_verify_switch_acc_offset_y");

    /* renamed from: x */
    public static final int f4555x = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_other_login");

    /* renamed from: y */
    public static final int f4556y = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_toast_agreement");

    /* renamed from: z */
    public static final int f4557z = C3109n.m5821a("fly_verify_agreement_offset_y");

    /* renamed from: A */
    public static final int f4472A = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv_cmcc");

    /* renamed from: B */
    public static final int f4473B = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv_cmhk");

    /* renamed from: C */
    public static final int f4474C = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv");

    /* renamed from: D */
    public static final int f4475D = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_service_and_privacy");

    /* renamed from: E */
    public static final int f4476E = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_privacy_part1");

    /* renamed from: F */
    public static final int f4477F = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_1");

    /* renamed from: G */
    public static final int f4478G = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_2");

    /* renamed from: H */
    public static final int f4479H = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_3");

    /* renamed from: I */
    public static final int f4480I = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_privacy_part2");

    /* renamed from: J */
    public static final int f4481J = C3109n.m5821a("fly_verify_text_size_s");

    /* renamed from: K */
    public static final int f4482K = C3109n.m5821a("fly_verify_text_size_xs");

    /* renamed from: L */
    public static final int f4483L = C3109n.m5821a("fly_verify_login_btn_height");

    /* renamed from: M */
    public static final int f4484M = C3109n.m5821a("fly_verify_login_btn_offset_y");

    /* renamed from: N */
    public static final int f4485N = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: O */
    public static final int f4486O = C3109n.m5821a("fly_verify_height_title_bar");

    /* renamed from: P */
    public static final int f4487P = C3109n.m5821a("fly_verify_height_title_bar");

    /* renamed from: Q */
    public static final int f4488Q = C3109n.m5821a("fly_verify_logo_land_offset_y");

    /* renamed from: R */
    public static final int f4489R = C3109n.m5821a("fly_verify_number_field_land_offset_y");

    /* renamed from: S */
    public static final int f4490S = C3109n.m5821a("fly_verify_switch_acc_land_offset_y");

    /* renamed from: T */
    public static final int f4491T = C3109n.m5821a("fly_verify_agreement_land_offset_y");

    /* renamed from: U */
    public static final int f4492U = C3109n.m5821a("fly_verify_login_btn_land_width");

    /* renamed from: V */
    public static final int f4493V = C3109n.m5821a("fly_verify_login_btn_land_offset_y");

    /* renamed from: W */
    public static final int f4494W = C3109n.m5821a("fly_verify_slogan_land_offset_bottom_y");

    /* renamed from: X */
    public static final int f4495X = C3109n.m5821a("fly_verify_logo_dialog_offset_y");

    /* renamed from: Y */
    public static final int f4496Y = C3109n.m5821a("fly_verify_number_field_dialog_offset_y");

    /* renamed from: Z */
    public static final int f4497Z = C3109n.m5821a("fly_verify_switch_acc_dialog_offset_y");

    /* renamed from: aa */
    public static final int f4507aa = C3109n.m5821a("fly_verify_agreement_dialog_offset_y");

    /* renamed from: ab */
    public static final int f4508ab = C3109n.m5821a("fly_verify_login_btn_dialog_offset_y");

    /* renamed from: ac */
    public static final int f4509ac = C3109n.m5821a("fly_verify_logo_dialog_offset_x");

    /* renamed from: ad */
    public static final int f4510ad = C3109n.m5821a("fly_verify_number_field_dialog_offset_x");

    /* renamed from: ae */
    public static final int f4511ae = C3109n.m5821a("fly_verify_switch_acc_dialog_offset_x");

    /* renamed from: af */
    public static final int f4512af = C3109n.m5821a("fly_verify_logo_align_bottom_dialog_offset_y");

    /* renamed from: ag */
    public static final int f4513ag = C3109n.m5821a("fly_verify_number_align_bottom_field_dialog_offset_y");

    /* renamed from: ah */
    public static final int f4514ah = C3109n.m5821a("fly_verify_switch_acc_align_bottom_dialog_offset_y");

    /* renamed from: ai */
    public static final int f4515ai = C3109n.m5821a("fly_verify_login_btn_align_bottom_dialog_offset_y");

    /* renamed from: aj */
    public static final int f4516aj = C3109n.m5821a("fly_verify_agreement_align_bottom_dialog_offset_y");

    /* renamed from: ak */
    public static final int f4517ak = C3109n.m5821a("fly_verify_agreement_align_bottom_dialog_offset_x");

    /* renamed from: al */
    public static final int f4518al = C3109n.m5821a("fly_verify_logo_land_dialog_offset_x");

    /* renamed from: am */
    public static final int f4519am = C3109n.m5821a("fly_verify_logo_land_dialog_offset_y");

    /* renamed from: an */
    public static final int f4520an = C3109n.m5821a("fly_verify_number_land_field_dialog_offset_x");

    /* renamed from: ao */
    public static final int f4521ao = C3109n.m5821a("fly_verify_number_land_field_dialog_offset_y");

    /* renamed from: ap */
    public static final int f4522ap = C3109n.m5821a("fly_verify_switch_acc_land_dialog_offset_x");

    /* renamed from: aq */
    public static final int f4523aq = C3109n.m5821a("fly_verify_switch_acc_land_dialog_offset_y");

    /* renamed from: ar */
    public static final int f4524ar = C3109n.m5821a("fly_verify_agreement_land_dialog_offset_y");

    /* renamed from: as */
    public static final int f4525as = C3109n.m5821a("fly_verify_login_btn_land_dialog_offset_y");

    /* renamed from: at */
    public static final int f4526at = C3109n.m5821a("fly_verify_logo_align_bottom_land_dialog_offset_y");

    /* renamed from: au */
    public static final int f4527au = C3109n.m5821a("fly_verify_number_align_bottom_field_land_dialog_offset_y");

    /* renamed from: av */
    public static final int f4528av = C3109n.m5821a("fly_verify_switch_acc_align_bottom_land_dialog_offset_y");

    /* renamed from: aw */
    public static final int f4529aw = C3109n.m5821a("fly_verify_login_btn_align_bottom_land_dialog_offset_y");

    /* renamed from: ax */
    public static final int f4530ax = C3109n.m5821a("fly_verify_agreement_align_bottom_land_dialog_offset_y");

    /* renamed from: ay */
    public static final int f4531ay = C3109n.m5821a("fly_verify_agreement_align_bottom_land_dialog_offset_x");

    /* renamed from: az */
    public static final int f4532az = C3109n.m5821a("fly_verify_slogan_align_bottom_land_dialog_offset_x");

    /* renamed from: aA */
    public static final int f4499aA = C3109n.m5821a("fly_verify_slogan_align_bottom_land_dialog_offset_y");

    /* renamed from: aB */
    public static final int f4500aB = C3109n.m5821a("fly_verify_dialog_width");

    /* renamed from: aC */
    public static final int f4501aC = C3109n.m5821a("fly_verify_dialog_height");

    /* renamed from: aD */
    public static final int f4502aD = C3109n.m5821a("fly_verify_dialog_offset_x");

    /* renamed from: aE */
    public static final int f4503aE = C3109n.m5821a("fly_verify_dialog_offset_y");

    /* renamed from: aF */
    public static final int f4504aF = C3109n.m5821a("fly_verify_land_dialog_height");

    /* renamed from: aG */
    public static final int f4505aG = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_dialog_background");

    /* renamed from: a */
    public static C3041aa m5087a() {
        if (f4506aH == null) {
            synchronized (C3041aa.class) {
                try {
                    if (f4506aH == null) {
                        f4506aH = new C3041aa();
                    }
                } finally {
                }
            }
        }
        return f4506aH;
    }

    /* renamed from: b */
    public AuthPageConfig m5093b() {
        AuthPageConfig.Builder authActivityViewIds = new AuthPageConfig.Builder().setAuthActivityLayoutId(ResHelper.getLayoutRes(FlySDK.getContext(), "fly_verify_page_one_key_login_ctcc")).setAuthActivityViewIds(ResHelper.getIdRes(FlySDK.getContext(), "ct_account_nav_goback"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_desensphone"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_brand_view"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_btn"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_loading"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_text"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_other_login_way"), ResHelper.getIdRes(FlySDK.getContext(), "ct_auth_privacy_checkbox"), ResHelper.getIdRes(FlySDK.getContext(), "ct_auth_privacy_text"));
        UiSettings uiSettingsM5570c = C3067i.m5558a().m5570c();
        LandUiSettings landUiSettingsM5572d = C3067i.m5558a().m5572d();
        if (uiSettingsM5570c == null && landUiSettingsM5572d == null) {
            return authActivityViewIds.build();
        }
        if (uiSettingsM5570c != null) {
            if (uiSettingsM5570c.hasFinishActivityAnim()) {
                authActivityViewIds.setFinishActivityTransition(uiSettingsM5570c.getFinishInAnim(), uiSettingsM5570c.getFinishOutAnim());
                return authActivityViewIds.build();
            }
            if (uiSettingsM5570c.isTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM5570c.isRightTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_right_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_left_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM5570c.isBottomTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM5570c.isZoomAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_out"));
                return authActivityViewIds.build();
            }
            if (!uiSettingsM5570c.isFadeAnim()) {
                return authActivityViewIds.build();
            }
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM5572d.hasFinishActivityAnim()) {
            authActivityViewIds.setFinishActivityTransition(landUiSettingsM5572d.getFinishInAnim(), landUiSettingsM5572d.getFinishOutAnim());
            return authActivityViewIds.build();
        }
        if (landUiSettingsM5572d.isTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM5572d.isRightTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_right_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_left_out"));
            return null;
        }
        if (landUiSettingsM5572d.isBottomTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM5572d.isZoomAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_out"));
            return authActivityViewIds.build();
        }
        if (!landUiSettingsM5572d.isFadeAnim()) {
            return authActivityViewIds.build();
        }
        authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_out"));
        return authActivityViewIds.build();
    }

    /* renamed from: d */
    private C3047ag m5089d() {
        C3047ag c3047agM5244a = new C3047ag().m5238a(C3109n.m5826c(f4498a)).m5244a("");
        int i9 = f4533b;
        C3047ag c3047agM5314b = c3047agM5244a.m5314b(C3109n.m5826c(i9));
        int i10 = f4534c;
        C3047ag c3047agM5376e = c3047agM5314b.m5239a(C3109n.m5831e(i10)).m5371d(true).m5366c(false).m5376e(false);
        int i11 = f4481J;
        C3047ag c3047agM5207N = c3047agM5376e.m5207N(C3109n.m5824b(i11));
        int i12 = f4486O;
        C3047ag c3047agM5210O = c3047agM5207N.m5210O(C3109n.m5824b(i12));
        int i13 = f4487P;
        C3047ag c3047agM5318b = c3047agM5210O.m5213P(C3109n.m5824b(i13)).m5216Q(-1).m5219R(-1).m5221S(-1).m5374e(C3109n.m5831e(f4549r)).m5381f(false).m5315b(C3109n.m5834h(f4535d)).m5386g(false).m5392i(C3109n.m5824b(f4550s)).m5395j(C3109n.m5824b(f4551t)).m5399k(-1).m5404l(C3109n.m5824b(f4552u)).m5274ab(-1).m5231X(-1).m5458z(false).m5363c(C3109n.m5826c(i9)).m5368d(C3109n.m5824b(f4536e)).m5407m(-1).m5412n(C3109n.m5824b(f4553v)).m5437t(false).m5277ac(-1).m5233Y(-1).m5169A(false).m5373e(C3109n.m5826c(f4538g)).m5378f(C3109n.m5824b(i11)).m5245a(false).m5183F(-1).m5185G(C3109n.m5824b(f4554w)).m5317b(C3109n.m5828d(f4555x)).m5279ad(-1).m5235Z(-1).m5171B(false).m5369d(C3109n.m5831e(f4541j)).m5393i(C3109n.m5828d(f4542k)).m5388h(C3109n.m5826c(f4543l)).m5443v(C3109n.m5824b(i11)).m5448w(-1).m5451x(C3109n.m5824b(f4483L)).m5454y(-1).m5457z(C3109n.m5824b(f4484M)).m5445v(false).m5280ae(-1).m5273aa(-1).m5178D(false).m5318b(false);
        int i14 = f4540i;
        C3047ag c3047agM5397j = c3047agM5318b.m5383g(C3109n.m5826c(i14)).m5364c(C3109n.m5831e(f4544m)).m5390h(false).m5237a(1.0f).m5313b(1.0f).m5415o(-1).m5419p(-1).m5423q(C3109n.m5824b(f4557z)).m5427r(-1).m5189H(C3109n.m5826c(i9)).m5397j(false);
        int i15 = f4482K;
        C3047ag c3047agM5432s = c3047agM5397j.m5192I(C3109n.m5824b(i15)).m5442u(false).m5175C(false).m5396j(C3109n.m5828d(f4472A)).m5400k(C3109n.m5828d(f4473B)).m5405l(C3109n.m5828d(f4475D)).m5408m(C3109n.m5828d(f4474C)).m5413n(C3109n.m5828d(f4476E)).m5416o(C3109n.m5828d(f4477F)).m5420p(C3109n.m5828d(f4478G)).m5424q(C3109n.m5828d(f4479H)).m5428r(C3109n.m5828d(f4480I)).m5394i(false).m5180E(C3109n.m5826c(f4485N)).m5177D(C3109n.m5824b(i15)).m5168A(-1).m5170B(-1).m5174C(30).m5283af(-1).m5181E(false).m5431s(C3109n.m5826c(i14)).m5435t(C3109n.m5826c(i14)).m5440u(C3109n.m5826c(i14)).m5450w(false).m5452x(false).m5401k(false).m5409m(false).m5406l(false).m5414n(false).m5417o(false).m5285ag(0).m5432s(C3109n.m5828d(f4556y));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        return c3047agM5432s.m5241a(scaleType).m5316b(scaleType).m5384g(C3109n.m5831e(i10)).m5211O(false).m5217Q(false).m5294al(C3109n.m5824b(i12)).m5296am(C3109n.m5824b(i13)).m5301ao(C3109n.m5826c(i9)).m5298an(C3109n.m5824b(i11)).m5214P(false);
    }

    /* renamed from: e */
    private C3047ag m5090e() {
        C3047ag c3047agM5244a = new C3047ag().m5238a(C3109n.m5826c(f4498a)).m5244a("");
        int i9 = f4533b;
        C3047ag c3047agM5314b = c3047agM5244a.m5314b(C3109n.m5826c(i9));
        int i10 = f4534c;
        C3047ag c3047agM5366c = c3047agM5314b.m5239a(C3109n.m5831e(i10)).m5371d(true).m5366c(false);
        int i11 = f4481J;
        C3047ag c3047agM5376e = c3047agM5366c.m5207N(C3109n.m5824b(i11)).m5376e(false);
        int i12 = f4486O;
        C3047ag c3047agM5210O = c3047agM5376e.m5210O(C3109n.m5824b(i12));
        int i13 = f4487P;
        C3047ag c3047agM5318b = c3047agM5210O.m5213P(C3109n.m5824b(i13)).m5216Q(-1).m5219R(-1).m5221S(-1).m5374e(C3109n.m5831e(f4549r)).m5381f(false).m5315b(C3109n.m5834h(f4535d)).m5386g(false).m5392i(C3109n.m5824b(f4550s)).m5395j(C3109n.m5824b(f4551t)).m5399k(-1).m5404l(C3109n.m5824b(f4488Q)).m5274ab(-1).m5231X(-1).m5458z(false).m5363c(C3109n.m5826c(i9)).m5368d(C3109n.m5824b(f4536e)).m5407m(-1).m5412n(C3109n.m5824b(f4489R)).m5277ac(-1).m5233Y(-1).m5437t(false).m5169A(false).m5373e(C3109n.m5826c(f4538g)).m5378f(C3109n.m5824b(i11)).m5245a(false).m5183F(-1).m5185G(C3109n.m5824b(f4490S)).m5317b(C3109n.m5828d(f4555x)).m5279ad(-1).m5235Z(-1).m5171B(false).m5369d(C3109n.m5831e(f4541j)).m5393i(C3109n.m5828d(f4542k)).m5388h(C3109n.m5826c(f4543l)).m5443v(C3109n.m5824b(i11)).m5448w(C3109n.m5824b(f4492U)).m5451x(C3109n.m5824b(f4483L)).m5454y(-1).m5457z(C3109n.m5824b(f4493V)).m5280ae(-1).m5273aa(-1).m5178D(false).m5445v(false).m5318b(false);
        int i14 = f4540i;
        C3047ag c3047agM5442u = c3047agM5318b.m5383g(C3109n.m5826c(i14)).m5364c(C3109n.m5831e(f4544m)).m5390h(false).m5237a(1.0f).m5313b(1.0f).m5415o(-1).m5419p(-1).m5423q(C3109n.m5824b(f4491T)).m5427r(-1).m5189H(C3109n.m5826c(i9)).m5397j(false).m5175C(false).m5442u(false);
        int i15 = f4482K;
        C3047ag c3047agM5432s = c3047agM5442u.m5192I(C3109n.m5824b(i15)).m5396j(C3109n.m5828d(f4472A)).m5400k(C3109n.m5828d(f4473B)).m5405l(C3109n.m5828d(f4475D)).m5408m(C3109n.m5828d(f4474C)).m5413n(C3109n.m5828d(f4476E)).m5416o(C3109n.m5828d(f4477F)).m5420p(C3109n.m5828d(f4478G)).m5424q(C3109n.m5828d(f4479H)).m5428r(C3109n.m5828d(f4480I)).m5394i(false).m5180E(C3109n.m5826c(f4485N)).m5177D(C3109n.m5824b(i15)).m5168A(-1).m5170B(-1).m5174C(C3109n.m5824b(f4494W)).m5283af(-1).m5181E(false).m5394i(false).m5431s(C3109n.m5826c(i14)).m5435t(C3109n.m5826c(i14)).m5440u(C3109n.m5826c(i14)).m5401k(false).m5409m(false).m5406l(false).m5414n(false).m5417o(false).m5450w(false).m5452x(false).m5285ag(0).m5432s(C3109n.m5828d(f4556y));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        return c3047agM5432s.m5241a(scaleType).m5316b(scaleType).m5384g(C3109n.m5831e(i10)).m5211O(false).m5217Q(false).m5294al(C3109n.m5824b(i12)).m5296am(C3109n.m5824b(i13)).m5301ao(C3109n.m5826c(i9)).m5298an(C3109n.m5824b(i11)).m5214P(false);
    }

    /* renamed from: a */
    public C3047ag m5091a(LandUiSettings landUiSettings) {
        C3047ag c3047agM5090e = m5090e();
        if (landUiSettings != null) {
            C3047ag c3047agM5244a = c3047agM5090e.m5243a(landUiSettings.getNeedFitsSystemWindow()).m5238a(C3109n.m5825b(landUiSettings.getNavColorId(), f4498a)).m5244a(C3109n.m5823a(landUiSettings.getNavTextId(), landUiSettings.getNavText(), -1));
            int navTextColorId = landUiSettings.getNavTextColorId();
            int i9 = f4533b;
            C3047ag c3047agM5314b = c3047agM5244a.m5314b(C3109n.m5825b(navTextColorId, i9));
            int navCloseImgId = landUiSettings.getNavCloseImgId();
            Drawable navCloseImg = landUiSettings.getNavCloseImg();
            int i10 = f4534c;
            C3047ag c3047agM5241a = c3047agM5314b.m5239a(C3109n.m5822a(navCloseImgId, navCloseImg, i10)).m5371d(landUiSettings.isNavTransparent()).m5366c(landUiSettings.isNavHidden()).m5376e(landUiSettings.isNavCloseImgHidden()).m5241a(landUiSettings.getNavCloseImgScaleType());
            int navTextSize = landUiSettings.getNavTextSize();
            int i11 = f4481J;
            C3047ag c3047agM5207N = c3047agM5241a.m5207N(C3109n.m5820a(navTextSize, i11));
            int navCloseImgWidth = landUiSettings.getNavCloseImgWidth();
            int i12 = f4486O;
            C3047ag c3047agM5210O = c3047agM5207N.m5210O(C3109n.m5820a(navCloseImgWidth, i12));
            int navCloseImgHeight = landUiSettings.getNavCloseImgHeight();
            int i13 = f4487P;
            C3047ag c3047agM5318b = c3047agM5210O.m5213P(C3109n.m5820a(navCloseImgHeight, i13)).m5216Q(C3109n.m5820a(landUiSettings.getNavCloseImgOffsetX(), -1)).m5219R(C3109n.m5820a(landUiSettings.getNavCloseImgOffsetRightX(), -1)).m5221S(C3109n.m5820a(landUiSettings.getNavCloseImgOffsetY(), -1)).m5374e(C3109n.m5822a(landUiSettings.getBackgroundImgId(), landUiSettings.getBackgroundImg(), f4549r)).m5381f(landUiSettings.isBackgroundClickClose()).m5315b(C3109n.m5822a(landUiSettings.getLogoImgId(), landUiSettings.getLogoImg(), C3109n.m5835i(f4535d))).m5386g(landUiSettings.isLogoHidden()).m5392i(C3109n.m5820a(landUiSettings.getLogoWidth(), f4550s)).m5395j(C3109n.m5820a(landUiSettings.getLogoHeight(), f4551t)).m5399k(C3109n.m5820a(landUiSettings.getLogoOffsetX(), -1)).m5404l(C3109n.m5820a(landUiSettings.getLogoOffsetY(), f4488Q)).m5231X(C3109n.m5820a(landUiSettings.getLogoOffsetBottomY(), -1)).m5274ab(C3109n.m5820a(landUiSettings.getLogoOffsetRightX(), -1)).m5458z(landUiSettings.isLogoAlignParentRight()).m5363c(C3109n.m5825b(landUiSettings.getNumberColorId(), i9)).m5368d(C3109n.m5820a(landUiSettings.getNumberSizeId(), f4536e)).m5407m(C3109n.m5820a(landUiSettings.getNumberOffsetX(), -1)).m5412n(C3109n.m5820a(landUiSettings.getNumberOffsetY(), f4489R)).m5437t(landUiSettings.isNumberHidden()).m5233Y(C3109n.m5820a(landUiSettings.getNumberOffsetBottomY(), -1)).m5277ac(C3109n.m5820a(landUiSettings.getNumberOffsetRightX(), -1)).m5169A(landUiSettings.isNumberAlignParentRight()).m5373e(C3109n.m5825b(landUiSettings.getSwitchAccColorId(), f4538g)).m5378f(C3109n.m5820a(landUiSettings.getSwitchAccTextSize(), i11)).m5245a(landUiSettings.isSwitchAccHidden()).m5183F(C3109n.m5820a(landUiSettings.getSwitchAccOffsetX(), -1)).m5185G(C3109n.m5820a(landUiSettings.getSwitchAccOffsetY(), f4490S)).m5317b(C3109n.m5823a(landUiSettings.getSwitchAccText(), landUiSettings.getSwitchAccTextString(), f4555x)).m5235Z(C3109n.m5820a(landUiSettings.getSwitchAccOffsetBottomY(), -1)).m5279ad(C3109n.m5820a(landUiSettings.getSwitchAccOffsetRightX(), -1)).m5171B(landUiSettings.isSwitchAccAlignParentRight()).m5369d(C3109n.m5822a(landUiSettings.getLoginBtnImgId(), landUiSettings.getLoginBtnImg(), f4541j)).m5393i(C3109n.m5823a(landUiSettings.getLoginBtnTextId(), landUiSettings.getLoginBtnText(), f4542k)).m5388h(C3109n.m5825b(landUiSettings.getLoginBtnTextColorId(), f4543l)).m5443v(C3109n.m5820a(landUiSettings.getLoginBtnTextSize(), i11)).m5448w(C3109n.m5820a(landUiSettings.getLoginBtnWidth(), f4492U)).m5451x(C3109n.m5820a(landUiSettings.getLoginBtnHeight(), f4483L)).m5454y(C3109n.m5820a(landUiSettings.getLoginBtnOffsetX(), -1)).m5457z(C3109n.m5820a(landUiSettings.getLoginBtnOffsetY(), f4493V)).m5445v(landUiSettings.isLoginBtnHidden()).m5273aa(C3109n.m5820a(landUiSettings.getLoginBtnOffsetBottomY(), -1)).m5280ae(C3109n.m5820a(landUiSettings.getLoginBtnOffsetRightX(), -1)).m5178D(landUiSettings.isLoginBtnAlignParentRight()).m5318b(landUiSettings.getCheckboxDefaultState());
            int agreementColorId = landUiSettings.getAgreementColorId();
            int i14 = f4540i;
            C3047ag c3047agM5427r = c3047agM5318b.m5383g(C3109n.m5825b(agreementColorId, i14)).m5364c(C3109n.m5822a(landUiSettings.getCheckboxImgId(), landUiSettings.getCheckboxImg(), f4544m)).m5390h(landUiSettings.isCheckboxHidden()).m5286ah(C3109n.m5820a(landUiSettings.getCheckboxOffsetX(), -1)).m5288ai(C3109n.m5820a(landUiSettings.getCheckboxOffsetRightX(), -1)).m5290aj(C3109n.m5820a(landUiSettings.getCheckboxOffsetY(), -1)).m5292ak(C3109n.m5820a(landUiSettings.getCheckboxOffsetBottomY(), -1)).m5237a(landUiSettings.getCheckboxScaleX()).m5313b(landUiSettings.getCheckboxScaleY()).m5189H(C3109n.m5825b(landUiSettings.getAgreementBaseTextColorId(), i9)).m5397j(landUiSettings.isAgreementGravityLeft()).m5415o(C3109n.m5820a(landUiSettings.getAgreementOffsetX(), -1)).m5419p(C3109n.m5820a(landUiSettings.getAgreementOffsetRightX(), -1)).m5423q(C3109n.m5820a(landUiSettings.getAgreementOffsetY(), f4491T)).m5427r(C3109n.m5820a(landUiSettings.getAgreementOffsetBottomY(), -1));
            int agreementTextSize = landUiSettings.getAgreementTextSize();
            int i15 = f4482K;
            c3047agM5427r.m5192I(C3109n.m5820a(agreementTextSize, i15)).m5442u(landUiSettings.isAgreementHidden()).m5396j(C3109n.m5823a(landUiSettings.getAgreementCmccText(), landUiSettings.getAgreementCmccTextString(), f4472A)).m5400k(C3109n.m5823a(landUiSettings.getAgreementCMHKText(), landUiSettings.getAgreementCMHKTextString(), f4473B)).m5405l(C3109n.m5823a(landUiSettings.getAgreementCuccText(), landUiSettings.getAgreementCuccTextString(), f4475D)).m5408m(C3109n.m5823a(landUiSettings.getAgreementCtccText(), landUiSettings.getAgreementCtccTextString(), f4474C)).m5413n(C3109n.m5823a(landUiSettings.getAgreementTextStart(), landUiSettings.getAgreementTextStartString(), f4476E)).m5416o(C3109n.m5823a(landUiSettings.getAgreementTextAnd1(), landUiSettings.getAgreementTextAndString1(), f4477F)).m5420p(C3109n.m5823a(landUiSettings.getAgreementTextAnd2(), landUiSettings.getAgreementTextAndString2(), f4478G)).m5424q(C3109n.m5823a(landUiSettings.getAgreementTextAnd3(), landUiSettings.getAgreementTextAndString3(), f4479H)).m5428r(C3109n.m5823a(landUiSettings.getAgreementTextEnd(), landUiSettings.getAgreementTextEndString(), f4480I)).m5175C(landUiSettings.isAgreementAlignParentRight()).m5394i(landUiSettings.isSloganHidden()).m5180E(C3109n.m5825b(landUiSettings.getSloganTextColor(), f4485N)).m5177D(C3109n.m5820a(landUiSettings.getSloganTextSize(), i15)).m5168A(C3109n.m5820a(landUiSettings.getSloganOffsetX(), -1)).m5170B(C3109n.m5820a(landUiSettings.getSloganOffsetY(), -1)).m5283af(C3109n.m5820a(landUiSettings.getSloganOffsetRightX(), -1)).m5181E(landUiSettings.isSloganAlignParentRight()).m5429r(landUiSettings.isImmersiveTheme()).m5433s(landUiSettings.isImmersiveStatusTextColorBlack()).m5450w(landUiSettings.isDialogTheme()).m5452x(landUiSettings.isDialogAlignBottom()).m5401k(landUiSettings.isTranslateAnim()).m5409m(landUiSettings.isRightTranslateAnim()).m5406l(landUiSettings.isBottomTranslateAnim()).m5414n(landUiSettings.isZoomAnim()).m5417o(landUiSettings.isFadeAnim()).m5285ag(landUiSettings.getAgreementUncheckHintType()).m5432s(C3109n.m5823a(landUiSettings.getAgreementUncheckHintTextId(), landUiSettings.getAgreementUncheckHintText(), f4556y)).m5184F(landUiSettings.isNavTextBold()).m5190H(landUiSettings.isNumberBold()).m5193I(landUiSettings.isSwitchAccTextBold()).m5199K(landUiSettings.isLoginBtnTextBold()).m5195J(landUiSettings.isAgreementTextBold()).m5202L(landUiSettings.isSloganTextBold()).m5205M(landUiSettings.isAgreementTextWithUnderLine()).m5186G(landUiSettings.isFullScreen()).m5208N(landUiSettings.isVirtualButtonTransparent()).m5436t(C3109n.m5823a(landUiSettings.getAgreementPageTitle(), landUiSettings.getAgreementPageTitleString(), -1)).m5441u(C3109n.m5823a(landUiSettings.getCusAgreementPageOneTitle(), landUiSettings.getCusAgreementPageOneTitleString(), -1)).m5444v(C3109n.m5823a(landUiSettings.getCusAgreementPageTwoTitle(), landUiSettings.getCusAgreementPageTwoTitleString(), -1)).m5449w(C3109n.m5823a(landUiSettings.getCusAgreementPageThreeTitle(), landUiSettings.getCusAgreementPageThreeTitleString(), -1)).m5384g(C3109n.m5822a(landUiSettings.getAgreementPageCloseImgId(), landUiSettings.getAgreementPageCloseImg(), i10)).m5294al(C3109n.m5820a(landUiSettings.getAgreementPageCloseImgWidth(), i12)).m5296am(C3109n.m5820a(landUiSettings.getAgreementPageCloseImgHeight(), i13)).m5211O(landUiSettings.isAgreementPageCloseImgHidden()).m5316b(landUiSettings.getAgreementPageCloseImgScaleType()).m5217Q(landUiSettings.isAgreementPageTitleHidden()).m5301ao(C3109n.m5825b(landUiSettings.getAgreementPageTitleTextColor(), i9)).m5298an(C3109n.m5820a(landUiSettings.getAgreementPageTitleTextSize(), i11)).m5214P(landUiSettings.isAgreementPageTitleTextBold());
            c3047agM5090e.m5174C(C3109n.m5820a(landUiSettings.getSloganOffsetY(), -1) <= 0 ? C3109n.m5820a(landUiSettings.getSloganOffsetBottomY(), f4494W) : C3109n.m5820a(landUiSettings.getSloganOffsetBottomY(), -1));
            if ((landUiSettings.getCusAgreementNameId1() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName1())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl1())) {
                c3047agM5090e.m5365c(C3109n.m5823a(landUiSettings.getCusAgreementNameId1(), landUiSettings.getCusAgreementName1(), f4546o)).m5370d(landUiSettings.getCusAgreementUrl1());
                c3047agM5090e.m5431s(C3109n.m5825b(landUiSettings.isCusAgreementColor1Seted() ? landUiSettings.getCusAgreementColor1() : landUiSettings.getAgreementColorId(), i14));
            }
            if ((landUiSettings.getCusAgreementNameId2() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName2())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl2())) {
                c3047agM5090e.m5375e(C3109n.m5823a(landUiSettings.getCusAgreementNameId2(), landUiSettings.getCusAgreementName2(), f4547p)).m5380f(landUiSettings.getCusAgreementUrl2());
                c3047agM5090e.m5435t(C3109n.m5825b(landUiSettings.isCusAgreementColor2Seted() ? landUiSettings.getCusAgreementColor2() : landUiSettings.getAgreementColorId(), i14));
            }
            if ((landUiSettings.getCusAgreementNameId3() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName3())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl3())) {
                c3047agM5090e.m5385g(C3109n.m5823a(landUiSettings.getCusAgreementNameId3(), landUiSettings.getCusAgreementName3(), f4548q)).m5389h(landUiSettings.getCusAgreementUrl3());
                c3047agM5090e.m5440u(C3109n.m5825b(landUiSettings.isCusAgreementColor3Seted() ? landUiSettings.getCusAgreementColor3() : landUiSettings.getAgreementColorId(), i14));
            }
            if (landUiSettings.getAgreementText() != null) {
                c3047agM5090e.m5240a(landUiSettings.getAgreementText());
            }
            if (landUiSettings.getAgreementUncheckToast() != null) {
                c3047agM5090e.m5242a(landUiSettings.getAgreementUncheckToast());
            }
            if (landUiSettings.hasStartActivityAnim()) {
                c3047agM5090e.m5421p(true).m5194J(C3109n.m5830e(landUiSettings.getStartInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m5198K(C3109n.m5830e(landUiSettings.getStartOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (landUiSettings.hasFinishActivityAnim()) {
                c3047agM5090e.m5425q(true).m5201L(C3109n.m5830e(landUiSettings.getFinishInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m5204M(C3109n.m5830e(landUiSettings.getFinishOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (landUiSettings.isDialogTheme()) {
                c3047agM5090e.m5227V(C3109n.m5820a(landUiSettings.getDialogWidth(), f4500aB)).m5229W(C3109n.m5820a(landUiSettings.getDialogHeight(), f4501aC)).m5223T(C3109n.m5820a(landUiSettings.getDialogOffsetX(), f4502aD)).m5225U(C3109n.m5820a(landUiSettings.getDialogOffsetY(), f4503aE)).m5379f(C3109n.m5822a(landUiSettings.getDialogMaskBackground(), landUiSettings.getDialogBackgroundDrawable(), f4505aG)).m5455y(landUiSettings.isDialogBackgroundClickClose()).m5399k(C3109n.m5820a(landUiSettings.getLogoOffsetX(), f4518al)).m5404l(C3109n.m5820a(landUiSettings.getLogoOffsetY(), f4519am)).m5407m(C3109n.m5820a(landUiSettings.getNumberOffsetX(), f4520an)).m5412n(C3109n.m5820a(landUiSettings.getNumberOffsetY(), f4521ao)).m5183F(C3109n.m5820a(landUiSettings.getSwitchAccOffsetX(), f4522ap)).m5185G(C3109n.m5820a(landUiSettings.getSwitchAccOffsetY(), f4523aq)).m5457z(C3109n.m5820a(landUiSettings.getLoginBtnOffsetY(), f4525as)).m5423q(C3109n.m5820a(landUiSettings.getAgreementOffsetY(), f4524ar)).m5415o(C3109n.m5820a(landUiSettings.getAgreementOffsetX(), -1)).m5419p(C3109n.m5820a(landUiSettings.getAgreementOffsetRightX(), -1));
                if (landUiSettings.isDialogAlignBottom()) {
                    c3047agM5090e.m5229W(C3109n.m5820a(landUiSettings.getDialogHeight(), f4504aF)).m5399k(C3109n.m5820a(landUiSettings.getLogoOffsetX(), f4509ac)).m5404l(C3109n.m5820a(landUiSettings.getLogoOffsetY(), f4526at)).m5407m(C3109n.m5820a(landUiSettings.getNumberOffsetX(), f4510ad)).m5412n(C3109n.m5820a(landUiSettings.getNumberOffsetY(), f4527au)).m5183F(C3109n.m5820a(landUiSettings.getSwitchAccOffsetX(), f4511ae)).m5185G(C3109n.m5820a(landUiSettings.getSwitchAccOffsetY(), f4528av)).m5457z(C3109n.m5820a(landUiSettings.getLoginBtnOffsetY(), f4529aw)).m5423q(C3109n.m5820a(landUiSettings.getAgreementOffsetY(), f4530ax)).m5415o(C3109n.m5820a(landUiSettings.getAgreementOffsetY(), f4531ay)).m5168A(C3109n.m5820a(landUiSettings.getSloganOffsetX(), f4532az)).m5170B(C3109n.m5820a(landUiSettings.getSloganOffsetY(), f4499aA)).m5174C(C3109n.m5820a(landUiSettings.getSloganOffsetBottomY(), -1));
                }
            }
        }
        return c3047agM5090e;
    }

    /* renamed from: b */
    public C3047ag m5094b(UiSettings uiSettings) {
        C3047ag c3047agM5089d = m5089d();
        if (uiSettings != null) {
            C3047ag c3047agM5244a = c3047agM5089d.m5243a(uiSettings.getNeedFitsSystemWindow()).m5238a(C3109n.m5825b(uiSettings.getNavColorId(), f4498a)).m5244a(C3109n.m5823a(uiSettings.getNavTextId(), uiSettings.getNavText(), -1));
            int navTextColorId = uiSettings.getNavTextColorId();
            int i9 = f4533b;
            C3047ag c3047agM5314b = c3047agM5244a.m5314b(C3109n.m5825b(navTextColorId, i9));
            int navCloseImgId = uiSettings.getNavCloseImgId();
            Drawable navCloseImg = uiSettings.getNavCloseImg();
            int i10 = f4534c;
            C3047ag c3047agM5241a = c3047agM5314b.m5239a(C3109n.m5822a(navCloseImgId, navCloseImg, i10)).m5371d(uiSettings.isNavTransparent()).m5366c(uiSettings.isNavHidden()).m5376e(uiSettings.isNavCloseImgHidden()).m5241a(uiSettings.getNavCloseImgScaleType());
            int navTextSize = uiSettings.getNavTextSize();
            int i11 = f4481J;
            C3047ag c3047agM5207N = c3047agM5241a.m5207N(C3109n.m5820a(navTextSize, i11));
            int navCloseImgWidth = uiSettings.getNavCloseImgWidth();
            int i12 = f4486O;
            C3047ag c3047agM5210O = c3047agM5207N.m5210O(C3109n.m5820a(navCloseImgWidth, i12));
            int navCloseImgHeight = uiSettings.getNavCloseImgHeight();
            int i13 = f4487P;
            C3047ag c3047agM5318b = c3047agM5210O.m5213P(C3109n.m5820a(navCloseImgHeight, i13)).m5216Q(C3109n.m5820a(uiSettings.getNavCloseImgOffsetX(), -1)).m5219R(C3109n.m5820a(uiSettings.getNavCloseImgOffsetRightX(), -1)).m5221S(C3109n.m5820a(uiSettings.getNavCloseImgOffsetY(), -1)).m5374e(C3109n.m5822a(uiSettings.getBackgroundImgId(), uiSettings.getBackgroundImg(), f4549r)).m5381f(uiSettings.isBackgroundClickClose()).m5315b(C3109n.m5822a(uiSettings.getLogoImgId(), uiSettings.getLogoImg(), C3109n.m5835i(f4535d))).m5386g(uiSettings.isLogoHidden()).m5392i(C3109n.m5820a(uiSettings.getLogoWidth(), f4550s)).m5395j(C3109n.m5820a(uiSettings.getLogoHeight(), f4551t)).m5399k(C3109n.m5820a(uiSettings.getLogoOffsetX(), -1)).m5404l(C3109n.m5820a(uiSettings.getLogoOffsetY(), f4552u)).m5231X(C3109n.m5820a(uiSettings.getLogoOffsetBottomY(), -1)).m5274ab(C3109n.m5820a(uiSettings.getLogoOffsetRightX(), -1)).m5458z(uiSettings.isLogoAlignParentRight()).m5363c(C3109n.m5825b(uiSettings.getNumberColorId(), i9)).m5368d(C3109n.m5820a(uiSettings.getNumberSizeId(), f4536e)).m5407m(C3109n.m5820a(uiSettings.getNumberOffsetX(), -1)).m5412n(C3109n.m5820a(uiSettings.getNumberOffsetY(), f4553v)).m5437t(uiSettings.isNumberHidden()).m5233Y(C3109n.m5820a(uiSettings.getNumberOffsetBottomY(), -1)).m5277ac(C3109n.m5820a(uiSettings.getNumberOffsetRightX(), -1)).m5169A(uiSettings.isNumberAlignParentRight()).m5373e(C3109n.m5825b(uiSettings.getSwitchAccColorId(), f4538g)).m5378f(C3109n.m5820a(uiSettings.getSwitchAccTextSize(), i11)).m5245a(uiSettings.isSwitchAccHidden()).m5183F(C3109n.m5820a(uiSettings.getSwitchAccOffsetX(), -1)).m5185G(C3109n.m5820a(uiSettings.getSwitchAccOffsetY(), f4554w)).m5317b(C3109n.m5823a(uiSettings.getSwitchAccText(), uiSettings.getSwitchAccTextString(), f4555x)).m5235Z(C3109n.m5820a(uiSettings.getSwitchAccOffsetBottomY(), -1)).m5279ad(C3109n.m5820a(uiSettings.getSwitchAccOffsetRightX(), -1)).m5171B(uiSettings.isSwitchAccAlignParentRight()).m5369d(C3109n.m5822a(uiSettings.getLoginBtnImgId(), uiSettings.getLoginBtnImg(), f4541j)).m5393i(C3109n.m5823a(uiSettings.getLoginBtnTextId(), uiSettings.getLoginBtnText(), f4542k)).m5388h(C3109n.m5825b(uiSettings.getLoginBtnTextColorId(), f4543l)).m5443v(C3109n.m5820a(uiSettings.getLoginBtnTextSize(), i11)).m5448w(C3109n.m5820a(uiSettings.getLoginBtnWidth(), -1)).m5451x(C3109n.m5820a(uiSettings.getLoginBtnHeight(), f4483L)).m5454y(C3109n.m5820a(uiSettings.getLoginBtnOffsetX(), -1)).m5457z(C3109n.m5820a(uiSettings.getLoginBtnOffsetY(), f4484M)).m5445v(uiSettings.isLoginBtnHidden()).m5273aa(C3109n.m5820a(uiSettings.getLoginBtnOffsetBottomY(), -1)).m5280ae(C3109n.m5820a(uiSettings.getLoginBtnOffsetRightX(), -1)).m5178D(uiSettings.isLoginBtnAlignParentRight()).m5318b(uiSettings.getCheckboxDefaultState());
            int agreementColorId = uiSettings.getAgreementColorId();
            int i14 = f4540i;
            C3047ag c3047agM5427r = c3047agM5318b.m5383g(C3109n.m5825b(agreementColorId, i14)).m5364c(C3109n.m5822a(uiSettings.getCheckboxImgId(), uiSettings.getCheckboxImg(), f4544m)).m5390h(uiSettings.isCheckboxHidden()).m5286ah(C3109n.m5820a(uiSettings.getCheckboxOffsetX(), -1)).m5288ai(C3109n.m5820a(uiSettings.getCheckboxOffsetRightX(), -1)).m5290aj(C3109n.m5820a(uiSettings.getCheckboxOffsetY(), -1)).m5292ak(C3109n.m5820a(uiSettings.getCheckboxOffsetBottomY(), -1)).m5237a(uiSettings.getCheckboxScaleX()).m5313b(uiSettings.getCheckboxScaleY()).m5189H(C3109n.m5825b(uiSettings.getAgreementBaseTextColorId(), i9)).m5397j(uiSettings.isAgreementGravityLeft()).m5415o(C3109n.m5820a(uiSettings.getAgreementOffsetX(), -1)).m5419p(C3109n.m5820a(uiSettings.getAgreementOffsetRightX(), -1)).m5423q(C3109n.m5820a(uiSettings.getAgreementOffsetY(), f4557z)).m5427r(C3109n.m5820a(uiSettings.getAgreementOffsetBottomY(), -1));
            int agreementTextSize = uiSettings.getAgreementTextSize();
            int i15 = f4482K;
            c3047agM5427r.m5192I(C3109n.m5820a(agreementTextSize, i15)).m5442u(uiSettings.isAgreementHidden()).m5396j(C3109n.m5823a(uiSettings.getAgreementCmccText(), uiSettings.getAgreementCmccTextString(), f4472A)).m5400k(C3109n.m5823a(uiSettings.getAgreementCMHKText(), uiSettings.getAgreementCMHKTextString(), f4473B)).m5405l(C3109n.m5823a(uiSettings.getAgreementCuccText(), uiSettings.getAgreementCuccTextString(), f4475D)).m5408m(C3109n.m5823a(uiSettings.getAgreementCtccText(), uiSettings.getAgreementCtccTextString(), f4474C)).m5413n(C3109n.m5823a(uiSettings.getAgreementTextStart(), uiSettings.getAgreementTextStartString(), f4476E)).m5416o(C3109n.m5823a(uiSettings.getAgreementTextAnd1(), uiSettings.getAgreementTextAndString1(), f4477F)).m5420p(C3109n.m5823a(uiSettings.getAgreementTextAnd2(), uiSettings.getAgreementTextAndString2(), f4478G)).m5424q(C3109n.m5823a(uiSettings.getAgreementTextAnd3(), uiSettings.getAgreementTextAndString3(), f4479H)).m5428r(C3109n.m5823a(uiSettings.getAgreementTextEnd(), uiSettings.getAgreementTextEndString(), f4480I)).m5175C(uiSettings.isAgreementAlignParentRight()).m5394i(uiSettings.isSloganHidden()).m5180E(C3109n.m5825b(uiSettings.getSloganTextColor(), f4485N)).m5177D(C3109n.m5820a(uiSettings.getSloganTextSize(), i15)).m5168A(C3109n.m5820a(uiSettings.getSloganOffsetX(), -1)).m5170B(C3109n.m5820a(uiSettings.getSloganOffsetY(), -1)).m5283af(C3109n.m5820a(uiSettings.getSloganOffsetRightX(), -1)).m5181E(uiSettings.isSloganAlignParentRight()).m5429r(uiSettings.isImmersiveTheme()).m5433s(uiSettings.isImmersiveStatusTextColorBlack()).m5450w(uiSettings.isDialogTheme()).m5452x(uiSettings.isDialogAlignBottom()).m5401k(uiSettings.isTranslateAnim()).m5409m(uiSettings.isRightTranslateAnim()).m5406l(uiSettings.isBottomTranslateAnim()).m5414n(uiSettings.isZoomAnim()).m5417o(uiSettings.isFadeAnim()).m5285ag(uiSettings.getAgreementUncheckHintType()).m5432s(C3109n.m5823a(uiSettings.getAgreementUncheckHintTextId(), uiSettings.getAgreementUncheckHintText(), f4556y)).m5184F(uiSettings.isNavTextBold()).m5190H(uiSettings.isNumberBold()).m5193I(uiSettings.isSwitchAccTextBold()).m5199K(uiSettings.isLoginBtnTextBold()).m5195J(uiSettings.isAgreementTextBold()).m5202L(uiSettings.isSloganTextBold()).m5205M(uiSettings.isAgreementTextWithUnderLine()).m5186G(uiSettings.isFullScreen()).m5208N(uiSettings.isVirtualButtonTransparent()).m5436t(C3109n.m5823a(uiSettings.getAgreementPageTitle(), uiSettings.getAgreementPageTitleString(), -1)).m5441u(C3109n.m5823a(uiSettings.getCusAgreementPageOneTitle(), uiSettings.getCusAgreementPageOneTitleString(), -1)).m5444v(C3109n.m5823a(uiSettings.getCusAgreementPageTwoTitle(), uiSettings.getCusAgreementPageTwoTitleString(), -1)).m5449w(C3109n.m5823a(uiSettings.getCusAgreementPageThreeTitle(), uiSettings.getCusAgreementPageThreeTitleString(), -1)).m5384g(C3109n.m5822a(uiSettings.getAgreementPageCloseImgId(), uiSettings.getAgreementPageCloseImg(), i10)).m5294al(C3109n.m5820a(uiSettings.getAgreementPageCloseImgWidth(), i12)).m5296am(C3109n.m5820a(uiSettings.getAgreementPageCloseImgHeight(), i13)).m5211O(uiSettings.isAgreementPageCloseImgHidden()).m5316b(uiSettings.getAgreementPageCloseImgScaleType()).m5217Q(uiSettings.isAgreementPageTitleHidden()).m5301ao(C3109n.m5825b(uiSettings.getAgreementPageTitleTextColor(), i9)).m5298an(C3109n.m5820a(uiSettings.getAgreementPageTitleTextSize(), i11)).m5214P(uiSettings.isAgreementPageTitleTextBold());
            c3047agM5089d.m5174C(C3109n.m5820a(uiSettings.getSloganOffsetY(), -1) <= 0 ? C3109n.m5820a(uiSettings.getSloganOffsetBottomY(), 30) : C3109n.m5820a(uiSettings.getSloganOffsetBottomY(), -1));
            if ((uiSettings.getCusAgreementNameId1() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName1())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl1())) {
                c3047agM5089d.m5365c(C3109n.m5823a(uiSettings.getCusAgreementNameId1(), uiSettings.getCusAgreementName1(), f4546o)).m5370d(uiSettings.getCusAgreementUrl1());
                c3047agM5089d.m5431s(C3109n.m5825b(uiSettings.isCusAgreementColor1Seted() ? uiSettings.getCusAgreementColor1() : uiSettings.getAgreementColorId(), i14));
            }
            if ((uiSettings.getCusAgreementNameId2() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName2())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl2())) {
                c3047agM5089d.m5375e(C3109n.m5823a(uiSettings.getCusAgreementNameId2(), uiSettings.getCusAgreementName2(), f4547p)).m5380f(uiSettings.getCusAgreementUrl2());
                c3047agM5089d.m5435t(C3109n.m5825b(uiSettings.isCusAgreementColor2Seted() ? uiSettings.getCusAgreementColor2() : uiSettings.getAgreementColorId(), i14));
            }
            if ((uiSettings.getCusAgreementNameId3() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName3())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl3())) {
                c3047agM5089d.m5385g(C3109n.m5823a(uiSettings.getCusAgreementNameId3(), uiSettings.getCusAgreementName3(), f4548q)).m5389h(uiSettings.getCusAgreementUrl3());
                c3047agM5089d.m5440u(C3109n.m5825b(uiSettings.isCusAgreementColor3Seted() ? uiSettings.getCusAgreementColor3() : uiSettings.getAgreementColorId(), i14));
            }
            if (uiSettings.getAgreementText() != null) {
                c3047agM5089d.m5240a(uiSettings.getAgreementText());
            }
            if (uiSettings.getAgreementUncheckToast() != null) {
                c3047agM5089d.m5242a(uiSettings.getAgreementUncheckToast());
            }
            if (uiSettings.hasStartActivityAnim()) {
                c3047agM5089d.m5421p(true).m5194J(C3109n.m5830e(uiSettings.getStartInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m5198K(C3109n.m5830e(uiSettings.getStartOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (uiSettings.hasFinishActivityAnim()) {
                c3047agM5089d.m5425q(true).m5201L(C3109n.m5830e(uiSettings.getFinishInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m5204M(C3109n.m5830e(uiSettings.getFinishOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (uiSettings.isDialogTheme()) {
                c3047agM5089d.m5227V(C3109n.m5820a(uiSettings.getDialogWidth(), f4500aB)).m5229W(C3109n.m5820a(uiSettings.getDialogHeight(), f4501aC)).m5223T(C3109n.m5820a(uiSettings.getDialogOffsetX(), f4502aD)).m5225U(C3109n.m5820a(uiSettings.getDialogOffsetY(), f4503aE)).m5379f(C3109n.m5822a(uiSettings.getDialogMaskBackground(), uiSettings.getDialogBackgroundDrawable(), f4505aG)).m5455y(uiSettings.isDialogBackgroundClickClose()).m5404l(C3109n.m5820a(uiSettings.getLogoOffsetY(), f4495X)).m5412n(C3109n.m5820a(uiSettings.getNumberOffsetY(), f4496Y)).m5185G(C3109n.m5820a(uiSettings.getSwitchAccOffsetY(), f4497Z)).m5457z(C3109n.m5820a(uiSettings.getLoginBtnOffsetY(), f4508ab)).m5423q(C3109n.m5820a(uiSettings.getAgreementOffsetY(), f4507aa));
                if (uiSettings.isDialogAlignBottom()) {
                    c3047agM5089d.m5399k(C3109n.m5820a(uiSettings.getLogoOffsetX(), f4509ac)).m5404l(C3109n.m5820a(uiSettings.getLogoOffsetY(), f4512af)).m5407m(C3109n.m5820a(uiSettings.getNumberOffsetX(), f4510ad)).m5412n(C3109n.m5820a(uiSettings.getNumberOffsetY(), f4513ag)).m5183F(C3109n.m5820a(uiSettings.getSwitchAccOffsetX(), f4511ae)).m5185G(C3109n.m5820a(uiSettings.getSwitchAccOffsetY(), f4514ah)).m5457z(C3109n.m5820a(uiSettings.getLoginBtnOffsetY(), f4515ai)).m5423q(C3109n.m5820a(uiSettings.getAgreementOffsetY(), f4516aj));
                }
            }
        }
        return c3047agM5089d;
    }

    private C3041aa() {
    }

    /* renamed from: c */
    private GenAuthThemeConfig.Builder m5088c() {
        double dPxToDip = ResHelper.pxToDip(FlySDK.getContext(), ResHelper.getScreenHeight(FlySDK.getContext()));
        int i9 = (int) (0.35d * dPxToDip);
        GenAuthThemeConfig.Builder builder = new GenAuthThemeConfig.Builder();
        int i10 = f4533b;
        GenAuthThemeConfig.Builder clauseColor = builder.setNavTextColor(C3109n.m5826c(i10)).setNumberColor(C3109n.m5826c(i10)).setNumberSize(C3109n.m5824b(f4536e), false).setLogBtnImgPath(C3109n.m5833g(f4541j)).setLogBtnText(C3109n.m5828d(f4542k)).setLogBtnTextColor(C3109n.m5826c(f4543l)).setPrivacyState(true).setClauseColor(C3109n.m5826c(f4539h), C3109n.m5826c(f4540i));
        int i11 = f4544m;
        return clauseColor.setUncheckedImgPath(C3109n.m5833g(i11)).setCheckedImgPath(C3109n.m5833g(i11)).setNumFieldOffsetY((int) (0.2d * dPxToDip)).setLogBtnOffsetY(i9).setPrivacyOffsetY((int) (dPxToDip * 0.43d));
    }

    /* renamed from: a */
    public GenAuthThemeConfig m5092a(UiSettings uiSettings) {
        GenAuthThemeConfig.Builder builderM5088c = m5088c();
        if (uiSettings != null) {
            int navTextColorId = uiSettings.getNavTextColorId();
            int i9 = f4533b;
            GenAuthThemeConfig.Builder clauseColor = builderM5088c.setNavTextColor(C3109n.m5825b(navTextColorId, i9)).setNumberColor(C3109n.m5825b(uiSettings.getNumberColorId(), i9)).setNumberSize(C3109n.m5820a(uiSettings.getNumberSizeId(), f4536e), false).setLogBtnImgPath(C3109n.m5829d(uiSettings.getLoginBtnImgId(), f4541j)).setLogBtnText(C3109n.m5827c(uiSettings.getLoginBtnTextId(), f4542k)).setLogBtnTextColor(C3109n.m5825b(uiSettings.getLoginBtnTextColorId(), f4543l)).setPrivacyState(uiSettings.getCheckboxDefaultState()).setClauseColor(C3109n.m5826c(f4539h), C3109n.m5825b(uiSettings.getAgreementColorId(), f4540i));
            int checkboxImgId = uiSettings.getCheckboxImgId();
            int i10 = f4544m;
            clauseColor.setUncheckedImgPath(C3109n.m5829d(checkboxImgId, i10)).setCheckedImgPath(C3109n.m5829d(uiSettings.getCheckboxImgId(), i10));
            if (uiSettings.getCusAgreementNameId1() > 0) {
                TextUtils.isEmpty(uiSettings.getCusAgreementUrl1());
            }
            if (uiSettings.getCusAgreementNameId2() > 0) {
                TextUtils.isEmpty(uiSettings.getCusAgreementUrl2());
            }
        }
        return builderM5088c.build();
    }
}
