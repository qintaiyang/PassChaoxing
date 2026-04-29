package cn.fly.verify;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.fly.FlySDK;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.util.C3625n;
import com.cmic.gen.sdk.view.GenAuthThemeConfig;

/* renamed from: cn.fly.verify.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3557aa {

    /* renamed from: aH */
    private static C3557aa f6213aH;

    /* renamed from: a */
    public static final int f6205a = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_common_bg");

    /* renamed from: b */
    public static final int f6240b = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_black");

    /* renamed from: c */
    public static final int f6241c = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_page_one_key_login_close");

    /* renamed from: d */
    public static final int f6242d = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_page_one_key_login_logo");

    /* renamed from: e */
    public static final int f6243e = C3625n.m9112a("fly_verify_text_size_m");

    /* renamed from: f */
    public static final int f6244f = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: g */
    public static final int f6245g = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_blue");

    /* renamed from: h */
    public static final int f6246h = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: i */
    public static final int f6247i = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_main_color");

    /* renamed from: j */
    public static final int f6248j = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_shape_rectangle");

    /* renamed from: k */
    public static final int f6249k = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_login");

    /* renamed from: l */
    public static final int f6250l = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_white");

    /* renamed from: m */
    public static final int f6251m = ResHelper.getBitmapRes(FlySDK.getContext(), "customized_checkbox_selector");

    /* renamed from: n */
    public static final int f6252n = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_other_login");

    /* renamed from: o */
    public static final int f6253o = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_1");

    /* renamed from: p */
    public static final int f6254p = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_2");

    /* renamed from: q */
    public static final int f6255q = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_customize_3");

    /* renamed from: r */
    public static final int f6256r = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_background");

    /* renamed from: s */
    public static final int f6257s = C3625n.m9112a("fly_verify_logo_width");

    /* renamed from: t */
    public static final int f6258t = C3625n.m9112a("fly_verify_logo_height");

    /* renamed from: u */
    public static final int f6259u = C3625n.m9112a("fly_verify_logo_offset_y");

    /* renamed from: v */
    public static final int f6260v = C3625n.m9112a("fly_verify_number_field_offset_y");

    /* renamed from: w */
    public static final int f6261w = C3625n.m9112a("fly_verify_switch_acc_offset_y");

    /* renamed from: x */
    public static final int f6262x = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_other_login");

    /* renamed from: y */
    public static final int f6263y = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_toast_agreement");

    /* renamed from: z */
    public static final int f6264z = C3625n.m9112a("fly_verify_agreement_offset_y");

    /* renamed from: A */
    public static final int f6179A = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv_cmcc");

    /* renamed from: B */
    public static final int f6180B = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv_cmhk");

    /* renamed from: C */
    public static final int f6181C = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_agreement_tv");

    /* renamed from: D */
    public static final int f6182D = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_service_and_privacy");

    /* renamed from: E */
    public static final int f6183E = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_privacy_part1");

    /* renamed from: F */
    public static final int f6184F = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_1");

    /* renamed from: G */
    public static final int f6185G = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_2");

    /* renamed from: H */
    public static final int f6186H = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_cus_privacy_pre_3");

    /* renamed from: I */
    public static final int f6187I = ResHelper.getStringRes(FlySDK.getContext(), "fly_verify_page_one_key_login_privacy_part2");

    /* renamed from: J */
    public static final int f6188J = C3625n.m9112a("fly_verify_text_size_s");

    /* renamed from: K */
    public static final int f6189K = C3625n.m9112a("fly_verify_text_size_xs");

    /* renamed from: L */
    public static final int f6190L = C3625n.m9112a("fly_verify_login_btn_height");

    /* renamed from: M */
    public static final int f6191M = C3625n.m9112a("fly_verify_login_btn_offset_y");

    /* renamed from: N */
    public static final int f6192N = ResHelper.getColorRes(FlySDK.getContext(), "fly_verify_text_color_common_gray");

    /* renamed from: O */
    public static final int f6193O = C3625n.m9112a("fly_verify_height_title_bar");

    /* renamed from: P */
    public static final int f6194P = C3625n.m9112a("fly_verify_height_title_bar");

    /* renamed from: Q */
    public static final int f6195Q = C3625n.m9112a("fly_verify_logo_land_offset_y");

    /* renamed from: R */
    public static final int f6196R = C3625n.m9112a("fly_verify_number_field_land_offset_y");

    /* renamed from: S */
    public static final int f6197S = C3625n.m9112a("fly_verify_switch_acc_land_offset_y");

    /* renamed from: T */
    public static final int f6198T = C3625n.m9112a("fly_verify_agreement_land_offset_y");

    /* renamed from: U */
    public static final int f6199U = C3625n.m9112a("fly_verify_login_btn_land_width");

    /* renamed from: V */
    public static final int f6200V = C3625n.m9112a("fly_verify_login_btn_land_offset_y");

    /* renamed from: W */
    public static final int f6201W = C3625n.m9112a("fly_verify_slogan_land_offset_bottom_y");

    /* renamed from: X */
    public static final int f6202X = C3625n.m9112a("fly_verify_logo_dialog_offset_y");

    /* renamed from: Y */
    public static final int f6203Y = C3625n.m9112a("fly_verify_number_field_dialog_offset_y");

    /* renamed from: Z */
    public static final int f6204Z = C3625n.m9112a("fly_verify_switch_acc_dialog_offset_y");

    /* renamed from: aa */
    public static final int f6214aa = C3625n.m9112a("fly_verify_agreement_dialog_offset_y");

    /* renamed from: ab */
    public static final int f6215ab = C3625n.m9112a("fly_verify_login_btn_dialog_offset_y");

    /* renamed from: ac */
    public static final int f6216ac = C3625n.m9112a("fly_verify_logo_dialog_offset_x");

    /* renamed from: ad */
    public static final int f6217ad = C3625n.m9112a("fly_verify_number_field_dialog_offset_x");

    /* renamed from: ae */
    public static final int f6218ae = C3625n.m9112a("fly_verify_switch_acc_dialog_offset_x");

    /* renamed from: af */
    public static final int f6219af = C3625n.m9112a("fly_verify_logo_align_bottom_dialog_offset_y");

    /* renamed from: ag */
    public static final int f6220ag = C3625n.m9112a("fly_verify_number_align_bottom_field_dialog_offset_y");

    /* renamed from: ah */
    public static final int f6221ah = C3625n.m9112a("fly_verify_switch_acc_align_bottom_dialog_offset_y");

    /* renamed from: ai */
    public static final int f6222ai = C3625n.m9112a("fly_verify_login_btn_align_bottom_dialog_offset_y");

    /* renamed from: aj */
    public static final int f6223aj = C3625n.m9112a("fly_verify_agreement_align_bottom_dialog_offset_y");

    /* renamed from: ak */
    public static final int f6224ak = C3625n.m9112a("fly_verify_agreement_align_bottom_dialog_offset_x");

    /* renamed from: al */
    public static final int f6225al = C3625n.m9112a("fly_verify_logo_land_dialog_offset_x");

    /* renamed from: am */
    public static final int f6226am = C3625n.m9112a("fly_verify_logo_land_dialog_offset_y");

    /* renamed from: an */
    public static final int f6227an = C3625n.m9112a("fly_verify_number_land_field_dialog_offset_x");

    /* renamed from: ao */
    public static final int f6228ao = C3625n.m9112a("fly_verify_number_land_field_dialog_offset_y");

    /* renamed from: ap */
    public static final int f6229ap = C3625n.m9112a("fly_verify_switch_acc_land_dialog_offset_x");

    /* renamed from: aq */
    public static final int f6230aq = C3625n.m9112a("fly_verify_switch_acc_land_dialog_offset_y");

    /* renamed from: ar */
    public static final int f6231ar = C3625n.m9112a("fly_verify_agreement_land_dialog_offset_y");

    /* renamed from: as */
    public static final int f6232as = C3625n.m9112a("fly_verify_login_btn_land_dialog_offset_y");

    /* renamed from: at */
    public static final int f6233at = C3625n.m9112a("fly_verify_logo_align_bottom_land_dialog_offset_y");

    /* renamed from: au */
    public static final int f6234au = C3625n.m9112a("fly_verify_number_align_bottom_field_land_dialog_offset_y");

    /* renamed from: av */
    public static final int f6235av = C3625n.m9112a("fly_verify_switch_acc_align_bottom_land_dialog_offset_y");

    /* renamed from: aw */
    public static final int f6236aw = C3625n.m9112a("fly_verify_login_btn_align_bottom_land_dialog_offset_y");

    /* renamed from: ax */
    public static final int f6237ax = C3625n.m9112a("fly_verify_agreement_align_bottom_land_dialog_offset_y");

    /* renamed from: ay */
    public static final int f6238ay = C3625n.m9112a("fly_verify_agreement_align_bottom_land_dialog_offset_x");

    /* renamed from: az */
    public static final int f6239az = C3625n.m9112a("fly_verify_slogan_align_bottom_land_dialog_offset_x");

    /* renamed from: aA */
    public static final int f6206aA = C3625n.m9112a("fly_verify_slogan_align_bottom_land_dialog_offset_y");

    /* renamed from: aB */
    public static final int f6207aB = C3625n.m9112a("fly_verify_dialog_width");

    /* renamed from: aC */
    public static final int f6208aC = C3625n.m9112a("fly_verify_dialog_height");

    /* renamed from: aD */
    public static final int f6209aD = C3625n.m9112a("fly_verify_dialog_offset_x");

    /* renamed from: aE */
    public static final int f6210aE = C3625n.m9112a("fly_verify_dialog_offset_y");

    /* renamed from: aF */
    public static final int f6211aF = C3625n.m9112a("fly_verify_land_dialog_height");

    /* renamed from: aG */
    public static final int f6212aG = ResHelper.getBitmapRes(FlySDK.getContext(), "fly_verify_dialog_background");

    /* renamed from: a */
    public static C3557aa m8378a() {
        if (f6213aH == null) {
            synchronized (C3557aa.class) {
                try {
                    if (f6213aH == null) {
                        f6213aH = new C3557aa();
                    }
                } finally {
                }
            }
        }
        return f6213aH;
    }

    /* renamed from: b */
    public AuthPageConfig m8384b() {
        AuthPageConfig.Builder authActivityViewIds = new AuthPageConfig.Builder().setAuthActivityLayoutId(ResHelper.getLayoutRes(FlySDK.getContext(), "fly_verify_page_one_key_login_ctcc")).setAuthActivityViewIds(ResHelper.getIdRes(FlySDK.getContext(), "ct_account_nav_goback"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_desensphone"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_brand_view"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_btn"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_loading"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_login_text"), ResHelper.getIdRes(FlySDK.getContext(), "ct_account_other_login_way"), ResHelper.getIdRes(FlySDK.getContext(), "ct_auth_privacy_checkbox"), ResHelper.getIdRes(FlySDK.getContext(), "ct_auth_privacy_text"));
        UiSettings uiSettingsM8861c = C3583i.m8849a().m8861c();
        LandUiSettings landUiSettingsM8863d = C3583i.m8849a().m8863d();
        if (uiSettingsM8861c == null && landUiSettingsM8863d == null) {
            return authActivityViewIds.build();
        }
        if (uiSettingsM8861c != null) {
            if (uiSettingsM8861c.hasFinishActivityAnim()) {
                authActivityViewIds.setFinishActivityTransition(uiSettingsM8861c.getFinishInAnim(), uiSettingsM8861c.getFinishOutAnim());
                return authActivityViewIds.build();
            }
            if (uiSettingsM8861c.isTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM8861c.isRightTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_right_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_left_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM8861c.isBottomTranslateAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_out"));
                return authActivityViewIds.build();
            }
            if (uiSettingsM8861c.isZoomAnim()) {
                authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_out"));
                return authActivityViewIds.build();
            }
            if (!uiSettingsM8861c.isFadeAnim()) {
                return authActivityViewIds.build();
            }
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM8863d.hasFinishActivityAnim()) {
            authActivityViewIds.setFinishActivityTransition(landUiSettingsM8863d.getFinishInAnim(), landUiSettingsM8863d.getFinishOutAnim());
            return authActivityViewIds.build();
        }
        if (landUiSettingsM8863d.isTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM8863d.isRightTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_right_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_left_out"));
            return null;
        }
        if (landUiSettingsM8863d.isBottomTranslateAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_bottom_out"));
            return authActivityViewIds.build();
        }
        if (landUiSettingsM8863d.isZoomAnim()) {
            authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_zoom_out"));
            return authActivityViewIds.build();
        }
        if (!landUiSettingsM8863d.isFadeAnim()) {
            return authActivityViewIds.build();
        }
        authActivityViewIds.setFinishActivityTransition(ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_in"), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_fade_out"));
        return authActivityViewIds.build();
    }

    /* renamed from: d */
    private C3563ag m8380d() {
        C3563ag c3563agM8535a = new C3563ag().m8529a(C3625n.m9117c(f6205a)).m8535a("");
        int i11 = f6240b;
        C3563ag c3563agM8605b = c3563agM8535a.m8605b(C3625n.m9117c(i11));
        int i12 = f6241c;
        C3563ag c3563agM8667e = c3563agM8605b.m8530a(C3625n.m9122e(i12)).m8662d(true).m8657c(false).m8667e(false);
        int i13 = f6188J;
        C3563ag c3563agM8498N = c3563agM8667e.m8498N(C3625n.m9115b(i13));
        int i14 = f6193O;
        C3563ag c3563agM8501O = c3563agM8498N.m8501O(C3625n.m9115b(i14));
        int i15 = f6194P;
        C3563ag c3563agM8609b = c3563agM8501O.m8504P(C3625n.m9115b(i15)).m8507Q(-1).m8510R(-1).m8512S(-1).m8665e(C3625n.m9122e(f6256r)).m8672f(false).m8606b(C3625n.m9125h(f6242d)).m8677g(false).m8683i(C3625n.m9115b(f6257s)).m8686j(C3625n.m9115b(f6258t)).m8690k(-1).m8695l(C3625n.m9115b(f6259u)).m8565ab(-1).m8522X(-1).m8749z(false).m8654c(C3625n.m9117c(i11)).m8659d(C3625n.m9115b(f6243e)).m8698m(-1).m8703n(C3625n.m9115b(f6260v)).m8728t(false).m8568ac(-1).m8524Y(-1).m8460A(false).m8664e(C3625n.m9117c(f6245g)).m8669f(C3625n.m9115b(i13)).m8536a(false).m8474F(-1).m8476G(C3625n.m9115b(f6261w)).m8608b(C3625n.m9119d(f6262x)).m8570ad(-1).m8526Z(-1).m8462B(false).m8660d(C3625n.m9122e(f6248j)).m8684i(C3625n.m9119d(f6249k)).m8679h(C3625n.m9117c(f6250l)).m8734v(C3625n.m9115b(i13)).m8739w(-1).m8742x(C3625n.m9115b(f6190L)).m8745y(-1).m8748z(C3625n.m9115b(f6191M)).m8736v(false).m8571ae(-1).m8564aa(-1).m8469D(false).m8609b(false);
        int i16 = f6247i;
        C3563ag c3563agM8688j = c3563agM8609b.m8674g(C3625n.m9117c(i16)).m8655c(C3625n.m9122e(f6251m)).m8681h(false).m8528a(1.0f).m8604b(1.0f).m8706o(-1).m8710p(-1).m8714q(C3625n.m9115b(f6264z)).m8718r(-1).m8480H(C3625n.m9117c(i11)).m8688j(false);
        int i17 = f6189K;
        C3563ag c3563agM8723s = c3563agM8688j.m8483I(C3625n.m9115b(i17)).m8733u(false).m8466C(false).m8687j(C3625n.m9119d(f6179A)).m8691k(C3625n.m9119d(f6180B)).m8696l(C3625n.m9119d(f6182D)).m8699m(C3625n.m9119d(f6181C)).m8704n(C3625n.m9119d(f6183E)).m8707o(C3625n.m9119d(f6184F)).m8711p(C3625n.m9119d(f6185G)).m8715q(C3625n.m9119d(f6186H)).m8719r(C3625n.m9119d(f6187I)).m8685i(false).m8471E(C3625n.m9117c(f6192N)).m8468D(C3625n.m9115b(i17)).m8459A(-1).m8461B(-1).m8465C(30).m8574af(-1).m8472E(false).m8722s(C3625n.m9117c(i16)).m8726t(C3625n.m9117c(i16)).m8731u(C3625n.m9117c(i16)).m8741w(false).m8743x(false).m8692k(false).m8700m(false).m8697l(false).m8705n(false).m8708o(false).m8576ag(0).m8723s(C3625n.m9119d(f6263y));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        return c3563agM8723s.m8532a(scaleType).m8607b(scaleType).m8675g(C3625n.m9122e(i12)).m8502O(false).m8508Q(false).m8585al(C3625n.m9115b(i14)).m8587am(C3625n.m9115b(i15)).m8592ao(C3625n.m9117c(i11)).m8589an(C3625n.m9115b(i13)).m8505P(false);
    }

    /* renamed from: e */
    private C3563ag m8381e() {
        C3563ag c3563agM8535a = new C3563ag().m8529a(C3625n.m9117c(f6205a)).m8535a("");
        int i11 = f6240b;
        C3563ag c3563agM8605b = c3563agM8535a.m8605b(C3625n.m9117c(i11));
        int i12 = f6241c;
        C3563ag c3563agM8657c = c3563agM8605b.m8530a(C3625n.m9122e(i12)).m8662d(true).m8657c(false);
        int i13 = f6188J;
        C3563ag c3563agM8667e = c3563agM8657c.m8498N(C3625n.m9115b(i13)).m8667e(false);
        int i14 = f6193O;
        C3563ag c3563agM8501O = c3563agM8667e.m8501O(C3625n.m9115b(i14));
        int i15 = f6194P;
        C3563ag c3563agM8609b = c3563agM8501O.m8504P(C3625n.m9115b(i15)).m8507Q(-1).m8510R(-1).m8512S(-1).m8665e(C3625n.m9122e(f6256r)).m8672f(false).m8606b(C3625n.m9125h(f6242d)).m8677g(false).m8683i(C3625n.m9115b(f6257s)).m8686j(C3625n.m9115b(f6258t)).m8690k(-1).m8695l(C3625n.m9115b(f6195Q)).m8565ab(-1).m8522X(-1).m8749z(false).m8654c(C3625n.m9117c(i11)).m8659d(C3625n.m9115b(f6243e)).m8698m(-1).m8703n(C3625n.m9115b(f6196R)).m8568ac(-1).m8524Y(-1).m8728t(false).m8460A(false).m8664e(C3625n.m9117c(f6245g)).m8669f(C3625n.m9115b(i13)).m8536a(false).m8474F(-1).m8476G(C3625n.m9115b(f6197S)).m8608b(C3625n.m9119d(f6262x)).m8570ad(-1).m8526Z(-1).m8462B(false).m8660d(C3625n.m9122e(f6248j)).m8684i(C3625n.m9119d(f6249k)).m8679h(C3625n.m9117c(f6250l)).m8734v(C3625n.m9115b(i13)).m8739w(C3625n.m9115b(f6199U)).m8742x(C3625n.m9115b(f6190L)).m8745y(-1).m8748z(C3625n.m9115b(f6200V)).m8571ae(-1).m8564aa(-1).m8469D(false).m8736v(false).m8609b(false);
        int i16 = f6247i;
        C3563ag c3563agM8733u = c3563agM8609b.m8674g(C3625n.m9117c(i16)).m8655c(C3625n.m9122e(f6251m)).m8681h(false).m8528a(1.0f).m8604b(1.0f).m8706o(-1).m8710p(-1).m8714q(C3625n.m9115b(f6198T)).m8718r(-1).m8480H(C3625n.m9117c(i11)).m8688j(false).m8466C(false).m8733u(false);
        int i17 = f6189K;
        C3563ag c3563agM8723s = c3563agM8733u.m8483I(C3625n.m9115b(i17)).m8687j(C3625n.m9119d(f6179A)).m8691k(C3625n.m9119d(f6180B)).m8696l(C3625n.m9119d(f6182D)).m8699m(C3625n.m9119d(f6181C)).m8704n(C3625n.m9119d(f6183E)).m8707o(C3625n.m9119d(f6184F)).m8711p(C3625n.m9119d(f6185G)).m8715q(C3625n.m9119d(f6186H)).m8719r(C3625n.m9119d(f6187I)).m8685i(false).m8471E(C3625n.m9117c(f6192N)).m8468D(C3625n.m9115b(i17)).m8459A(-1).m8461B(-1).m8465C(C3625n.m9115b(f6201W)).m8574af(-1).m8472E(false).m8685i(false).m8722s(C3625n.m9117c(i16)).m8726t(C3625n.m9117c(i16)).m8731u(C3625n.m9117c(i16)).m8692k(false).m8700m(false).m8697l(false).m8705n(false).m8708o(false).m8741w(false).m8743x(false).m8576ag(0).m8723s(C3625n.m9119d(f6263y));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        return c3563agM8723s.m8532a(scaleType).m8607b(scaleType).m8675g(C3625n.m9122e(i12)).m8502O(false).m8508Q(false).m8585al(C3625n.m9115b(i14)).m8587am(C3625n.m9115b(i15)).m8592ao(C3625n.m9117c(i11)).m8589an(C3625n.m9115b(i13)).m8505P(false);
    }

    /* renamed from: a */
    public C3563ag m8382a(LandUiSettings landUiSettings) {
        C3563ag c3563agM8381e = m8381e();
        if (landUiSettings != null) {
            C3563ag c3563agM8535a = c3563agM8381e.m8534a(landUiSettings.getNeedFitsSystemWindow()).m8529a(C3625n.m9116b(landUiSettings.getNavColorId(), f6205a)).m8535a(C3625n.m9114a(landUiSettings.getNavTextId(), landUiSettings.getNavText(), -1));
            int navTextColorId = landUiSettings.getNavTextColorId();
            int i11 = f6240b;
            C3563ag c3563agM8605b = c3563agM8535a.m8605b(C3625n.m9116b(navTextColorId, i11));
            int navCloseImgId = landUiSettings.getNavCloseImgId();
            Drawable navCloseImg = landUiSettings.getNavCloseImg();
            int i12 = f6241c;
            C3563ag c3563agM8532a = c3563agM8605b.m8530a(C3625n.m9113a(navCloseImgId, navCloseImg, i12)).m8662d(landUiSettings.isNavTransparent()).m8657c(landUiSettings.isNavHidden()).m8667e(landUiSettings.isNavCloseImgHidden()).m8532a(landUiSettings.getNavCloseImgScaleType());
            int navTextSize = landUiSettings.getNavTextSize();
            int i13 = f6188J;
            C3563ag c3563agM8498N = c3563agM8532a.m8498N(C3625n.m9111a(navTextSize, i13));
            int navCloseImgWidth = landUiSettings.getNavCloseImgWidth();
            int i14 = f6193O;
            C3563ag c3563agM8501O = c3563agM8498N.m8501O(C3625n.m9111a(navCloseImgWidth, i14));
            int navCloseImgHeight = landUiSettings.getNavCloseImgHeight();
            int i15 = f6194P;
            C3563ag c3563agM8609b = c3563agM8501O.m8504P(C3625n.m9111a(navCloseImgHeight, i15)).m8507Q(C3625n.m9111a(landUiSettings.getNavCloseImgOffsetX(), -1)).m8510R(C3625n.m9111a(landUiSettings.getNavCloseImgOffsetRightX(), -1)).m8512S(C3625n.m9111a(landUiSettings.getNavCloseImgOffsetY(), -1)).m8665e(C3625n.m9113a(landUiSettings.getBackgroundImgId(), landUiSettings.getBackgroundImg(), f6256r)).m8672f(landUiSettings.isBackgroundClickClose()).m8606b(C3625n.m9113a(landUiSettings.getLogoImgId(), landUiSettings.getLogoImg(), C3625n.m9126i(f6242d))).m8677g(landUiSettings.isLogoHidden()).m8683i(C3625n.m9111a(landUiSettings.getLogoWidth(), f6257s)).m8686j(C3625n.m9111a(landUiSettings.getLogoHeight(), f6258t)).m8690k(C3625n.m9111a(landUiSettings.getLogoOffsetX(), -1)).m8695l(C3625n.m9111a(landUiSettings.getLogoOffsetY(), f6195Q)).m8522X(C3625n.m9111a(landUiSettings.getLogoOffsetBottomY(), -1)).m8565ab(C3625n.m9111a(landUiSettings.getLogoOffsetRightX(), -1)).m8749z(landUiSettings.isLogoAlignParentRight()).m8654c(C3625n.m9116b(landUiSettings.getNumberColorId(), i11)).m8659d(C3625n.m9111a(landUiSettings.getNumberSizeId(), f6243e)).m8698m(C3625n.m9111a(landUiSettings.getNumberOffsetX(), -1)).m8703n(C3625n.m9111a(landUiSettings.getNumberOffsetY(), f6196R)).m8728t(landUiSettings.isNumberHidden()).m8524Y(C3625n.m9111a(landUiSettings.getNumberOffsetBottomY(), -1)).m8568ac(C3625n.m9111a(landUiSettings.getNumberOffsetRightX(), -1)).m8460A(landUiSettings.isNumberAlignParentRight()).m8664e(C3625n.m9116b(landUiSettings.getSwitchAccColorId(), f6245g)).m8669f(C3625n.m9111a(landUiSettings.getSwitchAccTextSize(), i13)).m8536a(landUiSettings.isSwitchAccHidden()).m8474F(C3625n.m9111a(landUiSettings.getSwitchAccOffsetX(), -1)).m8476G(C3625n.m9111a(landUiSettings.getSwitchAccOffsetY(), f6197S)).m8608b(C3625n.m9114a(landUiSettings.getSwitchAccText(), landUiSettings.getSwitchAccTextString(), f6262x)).m8526Z(C3625n.m9111a(landUiSettings.getSwitchAccOffsetBottomY(), -1)).m8570ad(C3625n.m9111a(landUiSettings.getSwitchAccOffsetRightX(), -1)).m8462B(landUiSettings.isSwitchAccAlignParentRight()).m8660d(C3625n.m9113a(landUiSettings.getLoginBtnImgId(), landUiSettings.getLoginBtnImg(), f6248j)).m8684i(C3625n.m9114a(landUiSettings.getLoginBtnTextId(), landUiSettings.getLoginBtnText(), f6249k)).m8679h(C3625n.m9116b(landUiSettings.getLoginBtnTextColorId(), f6250l)).m8734v(C3625n.m9111a(landUiSettings.getLoginBtnTextSize(), i13)).m8739w(C3625n.m9111a(landUiSettings.getLoginBtnWidth(), f6199U)).m8742x(C3625n.m9111a(landUiSettings.getLoginBtnHeight(), f6190L)).m8745y(C3625n.m9111a(landUiSettings.getLoginBtnOffsetX(), -1)).m8748z(C3625n.m9111a(landUiSettings.getLoginBtnOffsetY(), f6200V)).m8736v(landUiSettings.isLoginBtnHidden()).m8564aa(C3625n.m9111a(landUiSettings.getLoginBtnOffsetBottomY(), -1)).m8571ae(C3625n.m9111a(landUiSettings.getLoginBtnOffsetRightX(), -1)).m8469D(landUiSettings.isLoginBtnAlignParentRight()).m8609b(landUiSettings.getCheckboxDefaultState());
            int agreementColorId = landUiSettings.getAgreementColorId();
            int i16 = f6247i;
            C3563ag c3563agM8718r = c3563agM8609b.m8674g(C3625n.m9116b(agreementColorId, i16)).m8655c(C3625n.m9113a(landUiSettings.getCheckboxImgId(), landUiSettings.getCheckboxImg(), f6251m)).m8681h(landUiSettings.isCheckboxHidden()).m8577ah(C3625n.m9111a(landUiSettings.getCheckboxOffsetX(), -1)).m8579ai(C3625n.m9111a(landUiSettings.getCheckboxOffsetRightX(), -1)).m8581aj(C3625n.m9111a(landUiSettings.getCheckboxOffsetY(), -1)).m8583ak(C3625n.m9111a(landUiSettings.getCheckboxOffsetBottomY(), -1)).m8528a(landUiSettings.getCheckboxScaleX()).m8604b(landUiSettings.getCheckboxScaleY()).m8480H(C3625n.m9116b(landUiSettings.getAgreementBaseTextColorId(), i11)).m8688j(landUiSettings.isAgreementGravityLeft()).m8706o(C3625n.m9111a(landUiSettings.getAgreementOffsetX(), -1)).m8710p(C3625n.m9111a(landUiSettings.getAgreementOffsetRightX(), -1)).m8714q(C3625n.m9111a(landUiSettings.getAgreementOffsetY(), f6198T)).m8718r(C3625n.m9111a(landUiSettings.getAgreementOffsetBottomY(), -1));
            int agreementTextSize = landUiSettings.getAgreementTextSize();
            int i17 = f6189K;
            c3563agM8718r.m8483I(C3625n.m9111a(agreementTextSize, i17)).m8733u(landUiSettings.isAgreementHidden()).m8687j(C3625n.m9114a(landUiSettings.getAgreementCmccText(), landUiSettings.getAgreementCmccTextString(), f6179A)).m8691k(C3625n.m9114a(landUiSettings.getAgreementCMHKText(), landUiSettings.getAgreementCMHKTextString(), f6180B)).m8696l(C3625n.m9114a(landUiSettings.getAgreementCuccText(), landUiSettings.getAgreementCuccTextString(), f6182D)).m8699m(C3625n.m9114a(landUiSettings.getAgreementCtccText(), landUiSettings.getAgreementCtccTextString(), f6181C)).m8704n(C3625n.m9114a(landUiSettings.getAgreementTextStart(), landUiSettings.getAgreementTextStartString(), f6183E)).m8707o(C3625n.m9114a(landUiSettings.getAgreementTextAnd1(), landUiSettings.getAgreementTextAndString1(), f6184F)).m8711p(C3625n.m9114a(landUiSettings.getAgreementTextAnd2(), landUiSettings.getAgreementTextAndString2(), f6185G)).m8715q(C3625n.m9114a(landUiSettings.getAgreementTextAnd3(), landUiSettings.getAgreementTextAndString3(), f6186H)).m8719r(C3625n.m9114a(landUiSettings.getAgreementTextEnd(), landUiSettings.getAgreementTextEndString(), f6187I)).m8466C(landUiSettings.isAgreementAlignParentRight()).m8685i(landUiSettings.isSloganHidden()).m8471E(C3625n.m9116b(landUiSettings.getSloganTextColor(), f6192N)).m8468D(C3625n.m9111a(landUiSettings.getSloganTextSize(), i17)).m8459A(C3625n.m9111a(landUiSettings.getSloganOffsetX(), -1)).m8461B(C3625n.m9111a(landUiSettings.getSloganOffsetY(), -1)).m8574af(C3625n.m9111a(landUiSettings.getSloganOffsetRightX(), -1)).m8472E(landUiSettings.isSloganAlignParentRight()).m8720r(landUiSettings.isImmersiveTheme()).m8724s(landUiSettings.isImmersiveStatusTextColorBlack()).m8741w(landUiSettings.isDialogTheme()).m8743x(landUiSettings.isDialogAlignBottom()).m8692k(landUiSettings.isTranslateAnim()).m8700m(landUiSettings.isRightTranslateAnim()).m8697l(landUiSettings.isBottomTranslateAnim()).m8705n(landUiSettings.isZoomAnim()).m8708o(landUiSettings.isFadeAnim()).m8576ag(landUiSettings.getAgreementUncheckHintType()).m8723s(C3625n.m9114a(landUiSettings.getAgreementUncheckHintTextId(), landUiSettings.getAgreementUncheckHintText(), f6263y)).m8475F(landUiSettings.isNavTextBold()).m8481H(landUiSettings.isNumberBold()).m8484I(landUiSettings.isSwitchAccTextBold()).m8490K(landUiSettings.isLoginBtnTextBold()).m8486J(landUiSettings.isAgreementTextBold()).m8493L(landUiSettings.isSloganTextBold()).m8496M(landUiSettings.isAgreementTextWithUnderLine()).m8477G(landUiSettings.isFullScreen()).m8499N(landUiSettings.isVirtualButtonTransparent()).m8727t(C3625n.m9114a(landUiSettings.getAgreementPageTitle(), landUiSettings.getAgreementPageTitleString(), -1)).m8732u(C3625n.m9114a(landUiSettings.getCusAgreementPageOneTitle(), landUiSettings.getCusAgreementPageOneTitleString(), -1)).m8735v(C3625n.m9114a(landUiSettings.getCusAgreementPageTwoTitle(), landUiSettings.getCusAgreementPageTwoTitleString(), -1)).m8740w(C3625n.m9114a(landUiSettings.getCusAgreementPageThreeTitle(), landUiSettings.getCusAgreementPageThreeTitleString(), -1)).m8675g(C3625n.m9113a(landUiSettings.getAgreementPageCloseImgId(), landUiSettings.getAgreementPageCloseImg(), i12)).m8585al(C3625n.m9111a(landUiSettings.getAgreementPageCloseImgWidth(), i14)).m8587am(C3625n.m9111a(landUiSettings.getAgreementPageCloseImgHeight(), i15)).m8502O(landUiSettings.isAgreementPageCloseImgHidden()).m8607b(landUiSettings.getAgreementPageCloseImgScaleType()).m8508Q(landUiSettings.isAgreementPageTitleHidden()).m8592ao(C3625n.m9116b(landUiSettings.getAgreementPageTitleTextColor(), i11)).m8589an(C3625n.m9111a(landUiSettings.getAgreementPageTitleTextSize(), i13)).m8505P(landUiSettings.isAgreementPageTitleTextBold());
            c3563agM8381e.m8465C(C3625n.m9111a(landUiSettings.getSloganOffsetY(), -1) <= 0 ? C3625n.m9111a(landUiSettings.getSloganOffsetBottomY(), f6201W) : C3625n.m9111a(landUiSettings.getSloganOffsetBottomY(), -1));
            if ((landUiSettings.getCusAgreementNameId1() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName1())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl1())) {
                c3563agM8381e.m8656c(C3625n.m9114a(landUiSettings.getCusAgreementNameId1(), landUiSettings.getCusAgreementName1(), f6253o)).m8661d(landUiSettings.getCusAgreementUrl1());
                c3563agM8381e.m8722s(C3625n.m9116b(landUiSettings.isCusAgreementColor1Seted() ? landUiSettings.getCusAgreementColor1() : landUiSettings.getAgreementColorId(), i16));
            }
            if ((landUiSettings.getCusAgreementNameId2() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName2())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl2())) {
                c3563agM8381e.m8666e(C3625n.m9114a(landUiSettings.getCusAgreementNameId2(), landUiSettings.getCusAgreementName2(), f6254p)).m8671f(landUiSettings.getCusAgreementUrl2());
                c3563agM8381e.m8726t(C3625n.m9116b(landUiSettings.isCusAgreementColor2Seted() ? landUiSettings.getCusAgreementColor2() : landUiSettings.getAgreementColorId(), i16));
            }
            if ((landUiSettings.getCusAgreementNameId3() > 0 || !TextUtils.isEmpty(landUiSettings.getCusAgreementName3())) && !TextUtils.isEmpty(landUiSettings.getCusAgreementUrl3())) {
                c3563agM8381e.m8676g(C3625n.m9114a(landUiSettings.getCusAgreementNameId3(), landUiSettings.getCusAgreementName3(), f6255q)).m8680h(landUiSettings.getCusAgreementUrl3());
                c3563agM8381e.m8731u(C3625n.m9116b(landUiSettings.isCusAgreementColor3Seted() ? landUiSettings.getCusAgreementColor3() : landUiSettings.getAgreementColorId(), i16));
            }
            if (landUiSettings.getAgreementText() != null) {
                c3563agM8381e.m8531a(landUiSettings.getAgreementText());
            }
            if (landUiSettings.getAgreementUncheckToast() != null) {
                c3563agM8381e.m8533a(landUiSettings.getAgreementUncheckToast());
            }
            if (landUiSettings.hasStartActivityAnim()) {
                c3563agM8381e.m8712p(true).m8485J(C3625n.m9121e(landUiSettings.getStartInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m8489K(C3625n.m9121e(landUiSettings.getStartOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (landUiSettings.hasFinishActivityAnim()) {
                c3563agM8381e.m8716q(true).m8492L(C3625n.m9121e(landUiSettings.getFinishInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m8495M(C3625n.m9121e(landUiSettings.getFinishOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (landUiSettings.isDialogTheme()) {
                c3563agM8381e.m8518V(C3625n.m9111a(landUiSettings.getDialogWidth(), f6207aB)).m8520W(C3625n.m9111a(landUiSettings.getDialogHeight(), f6208aC)).m8514T(C3625n.m9111a(landUiSettings.getDialogOffsetX(), f6209aD)).m8516U(C3625n.m9111a(landUiSettings.getDialogOffsetY(), f6210aE)).m8670f(C3625n.m9113a(landUiSettings.getDialogMaskBackground(), landUiSettings.getDialogBackgroundDrawable(), f6212aG)).m8746y(landUiSettings.isDialogBackgroundClickClose()).m8690k(C3625n.m9111a(landUiSettings.getLogoOffsetX(), f6225al)).m8695l(C3625n.m9111a(landUiSettings.getLogoOffsetY(), f6226am)).m8698m(C3625n.m9111a(landUiSettings.getNumberOffsetX(), f6227an)).m8703n(C3625n.m9111a(landUiSettings.getNumberOffsetY(), f6228ao)).m8474F(C3625n.m9111a(landUiSettings.getSwitchAccOffsetX(), f6229ap)).m8476G(C3625n.m9111a(landUiSettings.getSwitchAccOffsetY(), f6230aq)).m8748z(C3625n.m9111a(landUiSettings.getLoginBtnOffsetY(), f6232as)).m8714q(C3625n.m9111a(landUiSettings.getAgreementOffsetY(), f6231ar)).m8706o(C3625n.m9111a(landUiSettings.getAgreementOffsetX(), -1)).m8710p(C3625n.m9111a(landUiSettings.getAgreementOffsetRightX(), -1));
                if (landUiSettings.isDialogAlignBottom()) {
                    c3563agM8381e.m8520W(C3625n.m9111a(landUiSettings.getDialogHeight(), f6211aF)).m8690k(C3625n.m9111a(landUiSettings.getLogoOffsetX(), f6216ac)).m8695l(C3625n.m9111a(landUiSettings.getLogoOffsetY(), f6233at)).m8698m(C3625n.m9111a(landUiSettings.getNumberOffsetX(), f6217ad)).m8703n(C3625n.m9111a(landUiSettings.getNumberOffsetY(), f6234au)).m8474F(C3625n.m9111a(landUiSettings.getSwitchAccOffsetX(), f6218ae)).m8476G(C3625n.m9111a(landUiSettings.getSwitchAccOffsetY(), f6235av)).m8748z(C3625n.m9111a(landUiSettings.getLoginBtnOffsetY(), f6236aw)).m8714q(C3625n.m9111a(landUiSettings.getAgreementOffsetY(), f6237ax)).m8706o(C3625n.m9111a(landUiSettings.getAgreementOffsetY(), f6238ay)).m8459A(C3625n.m9111a(landUiSettings.getSloganOffsetX(), f6239az)).m8461B(C3625n.m9111a(landUiSettings.getSloganOffsetY(), f6206aA)).m8465C(C3625n.m9111a(landUiSettings.getSloganOffsetBottomY(), -1));
                }
            }
        }
        return c3563agM8381e;
    }

    /* renamed from: b */
    public C3563ag m8385b(UiSettings uiSettings) {
        C3563ag c3563agM8380d = m8380d();
        if (uiSettings != null) {
            C3563ag c3563agM8535a = c3563agM8380d.m8534a(uiSettings.getNeedFitsSystemWindow()).m8529a(C3625n.m9116b(uiSettings.getNavColorId(), f6205a)).m8535a(C3625n.m9114a(uiSettings.getNavTextId(), uiSettings.getNavText(), -1));
            int navTextColorId = uiSettings.getNavTextColorId();
            int i11 = f6240b;
            C3563ag c3563agM8605b = c3563agM8535a.m8605b(C3625n.m9116b(navTextColorId, i11));
            int navCloseImgId = uiSettings.getNavCloseImgId();
            Drawable navCloseImg = uiSettings.getNavCloseImg();
            int i12 = f6241c;
            C3563ag c3563agM8532a = c3563agM8605b.m8530a(C3625n.m9113a(navCloseImgId, navCloseImg, i12)).m8662d(uiSettings.isNavTransparent()).m8657c(uiSettings.isNavHidden()).m8667e(uiSettings.isNavCloseImgHidden()).m8532a(uiSettings.getNavCloseImgScaleType());
            int navTextSize = uiSettings.getNavTextSize();
            int i13 = f6188J;
            C3563ag c3563agM8498N = c3563agM8532a.m8498N(C3625n.m9111a(navTextSize, i13));
            int navCloseImgWidth = uiSettings.getNavCloseImgWidth();
            int i14 = f6193O;
            C3563ag c3563agM8501O = c3563agM8498N.m8501O(C3625n.m9111a(navCloseImgWidth, i14));
            int navCloseImgHeight = uiSettings.getNavCloseImgHeight();
            int i15 = f6194P;
            C3563ag c3563agM8609b = c3563agM8501O.m8504P(C3625n.m9111a(navCloseImgHeight, i15)).m8507Q(C3625n.m9111a(uiSettings.getNavCloseImgOffsetX(), -1)).m8510R(C3625n.m9111a(uiSettings.getNavCloseImgOffsetRightX(), -1)).m8512S(C3625n.m9111a(uiSettings.getNavCloseImgOffsetY(), -1)).m8665e(C3625n.m9113a(uiSettings.getBackgroundImgId(), uiSettings.getBackgroundImg(), f6256r)).m8672f(uiSettings.isBackgroundClickClose()).m8606b(C3625n.m9113a(uiSettings.getLogoImgId(), uiSettings.getLogoImg(), C3625n.m9126i(f6242d))).m8677g(uiSettings.isLogoHidden()).m8683i(C3625n.m9111a(uiSettings.getLogoWidth(), f6257s)).m8686j(C3625n.m9111a(uiSettings.getLogoHeight(), f6258t)).m8690k(C3625n.m9111a(uiSettings.getLogoOffsetX(), -1)).m8695l(C3625n.m9111a(uiSettings.getLogoOffsetY(), f6259u)).m8522X(C3625n.m9111a(uiSettings.getLogoOffsetBottomY(), -1)).m8565ab(C3625n.m9111a(uiSettings.getLogoOffsetRightX(), -1)).m8749z(uiSettings.isLogoAlignParentRight()).m8654c(C3625n.m9116b(uiSettings.getNumberColorId(), i11)).m8659d(C3625n.m9111a(uiSettings.getNumberSizeId(), f6243e)).m8698m(C3625n.m9111a(uiSettings.getNumberOffsetX(), -1)).m8703n(C3625n.m9111a(uiSettings.getNumberOffsetY(), f6260v)).m8728t(uiSettings.isNumberHidden()).m8524Y(C3625n.m9111a(uiSettings.getNumberOffsetBottomY(), -1)).m8568ac(C3625n.m9111a(uiSettings.getNumberOffsetRightX(), -1)).m8460A(uiSettings.isNumberAlignParentRight()).m8664e(C3625n.m9116b(uiSettings.getSwitchAccColorId(), f6245g)).m8669f(C3625n.m9111a(uiSettings.getSwitchAccTextSize(), i13)).m8536a(uiSettings.isSwitchAccHidden()).m8474F(C3625n.m9111a(uiSettings.getSwitchAccOffsetX(), -1)).m8476G(C3625n.m9111a(uiSettings.getSwitchAccOffsetY(), f6261w)).m8608b(C3625n.m9114a(uiSettings.getSwitchAccText(), uiSettings.getSwitchAccTextString(), f6262x)).m8526Z(C3625n.m9111a(uiSettings.getSwitchAccOffsetBottomY(), -1)).m8570ad(C3625n.m9111a(uiSettings.getSwitchAccOffsetRightX(), -1)).m8462B(uiSettings.isSwitchAccAlignParentRight()).m8660d(C3625n.m9113a(uiSettings.getLoginBtnImgId(), uiSettings.getLoginBtnImg(), f6248j)).m8684i(C3625n.m9114a(uiSettings.getLoginBtnTextId(), uiSettings.getLoginBtnText(), f6249k)).m8679h(C3625n.m9116b(uiSettings.getLoginBtnTextColorId(), f6250l)).m8734v(C3625n.m9111a(uiSettings.getLoginBtnTextSize(), i13)).m8739w(C3625n.m9111a(uiSettings.getLoginBtnWidth(), -1)).m8742x(C3625n.m9111a(uiSettings.getLoginBtnHeight(), f6190L)).m8745y(C3625n.m9111a(uiSettings.getLoginBtnOffsetX(), -1)).m8748z(C3625n.m9111a(uiSettings.getLoginBtnOffsetY(), f6191M)).m8736v(uiSettings.isLoginBtnHidden()).m8564aa(C3625n.m9111a(uiSettings.getLoginBtnOffsetBottomY(), -1)).m8571ae(C3625n.m9111a(uiSettings.getLoginBtnOffsetRightX(), -1)).m8469D(uiSettings.isLoginBtnAlignParentRight()).m8609b(uiSettings.getCheckboxDefaultState());
            int agreementColorId = uiSettings.getAgreementColorId();
            int i16 = f6247i;
            C3563ag c3563agM8718r = c3563agM8609b.m8674g(C3625n.m9116b(agreementColorId, i16)).m8655c(C3625n.m9113a(uiSettings.getCheckboxImgId(), uiSettings.getCheckboxImg(), f6251m)).m8681h(uiSettings.isCheckboxHidden()).m8577ah(C3625n.m9111a(uiSettings.getCheckboxOffsetX(), -1)).m8579ai(C3625n.m9111a(uiSettings.getCheckboxOffsetRightX(), -1)).m8581aj(C3625n.m9111a(uiSettings.getCheckboxOffsetY(), -1)).m8583ak(C3625n.m9111a(uiSettings.getCheckboxOffsetBottomY(), -1)).m8528a(uiSettings.getCheckboxScaleX()).m8604b(uiSettings.getCheckboxScaleY()).m8480H(C3625n.m9116b(uiSettings.getAgreementBaseTextColorId(), i11)).m8688j(uiSettings.isAgreementGravityLeft()).m8706o(C3625n.m9111a(uiSettings.getAgreementOffsetX(), -1)).m8710p(C3625n.m9111a(uiSettings.getAgreementOffsetRightX(), -1)).m8714q(C3625n.m9111a(uiSettings.getAgreementOffsetY(), f6264z)).m8718r(C3625n.m9111a(uiSettings.getAgreementOffsetBottomY(), -1));
            int agreementTextSize = uiSettings.getAgreementTextSize();
            int i17 = f6189K;
            c3563agM8718r.m8483I(C3625n.m9111a(agreementTextSize, i17)).m8733u(uiSettings.isAgreementHidden()).m8687j(C3625n.m9114a(uiSettings.getAgreementCmccText(), uiSettings.getAgreementCmccTextString(), f6179A)).m8691k(C3625n.m9114a(uiSettings.getAgreementCMHKText(), uiSettings.getAgreementCMHKTextString(), f6180B)).m8696l(C3625n.m9114a(uiSettings.getAgreementCuccText(), uiSettings.getAgreementCuccTextString(), f6182D)).m8699m(C3625n.m9114a(uiSettings.getAgreementCtccText(), uiSettings.getAgreementCtccTextString(), f6181C)).m8704n(C3625n.m9114a(uiSettings.getAgreementTextStart(), uiSettings.getAgreementTextStartString(), f6183E)).m8707o(C3625n.m9114a(uiSettings.getAgreementTextAnd1(), uiSettings.getAgreementTextAndString1(), f6184F)).m8711p(C3625n.m9114a(uiSettings.getAgreementTextAnd2(), uiSettings.getAgreementTextAndString2(), f6185G)).m8715q(C3625n.m9114a(uiSettings.getAgreementTextAnd3(), uiSettings.getAgreementTextAndString3(), f6186H)).m8719r(C3625n.m9114a(uiSettings.getAgreementTextEnd(), uiSettings.getAgreementTextEndString(), f6187I)).m8466C(uiSettings.isAgreementAlignParentRight()).m8685i(uiSettings.isSloganHidden()).m8471E(C3625n.m9116b(uiSettings.getSloganTextColor(), f6192N)).m8468D(C3625n.m9111a(uiSettings.getSloganTextSize(), i17)).m8459A(C3625n.m9111a(uiSettings.getSloganOffsetX(), -1)).m8461B(C3625n.m9111a(uiSettings.getSloganOffsetY(), -1)).m8574af(C3625n.m9111a(uiSettings.getSloganOffsetRightX(), -1)).m8472E(uiSettings.isSloganAlignParentRight()).m8720r(uiSettings.isImmersiveTheme()).m8724s(uiSettings.isImmersiveStatusTextColorBlack()).m8741w(uiSettings.isDialogTheme()).m8743x(uiSettings.isDialogAlignBottom()).m8692k(uiSettings.isTranslateAnim()).m8700m(uiSettings.isRightTranslateAnim()).m8697l(uiSettings.isBottomTranslateAnim()).m8705n(uiSettings.isZoomAnim()).m8708o(uiSettings.isFadeAnim()).m8576ag(uiSettings.getAgreementUncheckHintType()).m8723s(C3625n.m9114a(uiSettings.getAgreementUncheckHintTextId(), uiSettings.getAgreementUncheckHintText(), f6263y)).m8475F(uiSettings.isNavTextBold()).m8481H(uiSettings.isNumberBold()).m8484I(uiSettings.isSwitchAccTextBold()).m8490K(uiSettings.isLoginBtnTextBold()).m8486J(uiSettings.isAgreementTextBold()).m8493L(uiSettings.isSloganTextBold()).m8496M(uiSettings.isAgreementTextWithUnderLine()).m8477G(uiSettings.isFullScreen()).m8499N(uiSettings.isVirtualButtonTransparent()).m8727t(C3625n.m9114a(uiSettings.getAgreementPageTitle(), uiSettings.getAgreementPageTitleString(), -1)).m8732u(C3625n.m9114a(uiSettings.getCusAgreementPageOneTitle(), uiSettings.getCusAgreementPageOneTitleString(), -1)).m8735v(C3625n.m9114a(uiSettings.getCusAgreementPageTwoTitle(), uiSettings.getCusAgreementPageTwoTitleString(), -1)).m8740w(C3625n.m9114a(uiSettings.getCusAgreementPageThreeTitle(), uiSettings.getCusAgreementPageThreeTitleString(), -1)).m8675g(C3625n.m9113a(uiSettings.getAgreementPageCloseImgId(), uiSettings.getAgreementPageCloseImg(), i12)).m8585al(C3625n.m9111a(uiSettings.getAgreementPageCloseImgWidth(), i14)).m8587am(C3625n.m9111a(uiSettings.getAgreementPageCloseImgHeight(), i15)).m8502O(uiSettings.isAgreementPageCloseImgHidden()).m8607b(uiSettings.getAgreementPageCloseImgScaleType()).m8508Q(uiSettings.isAgreementPageTitleHidden()).m8592ao(C3625n.m9116b(uiSettings.getAgreementPageTitleTextColor(), i11)).m8589an(C3625n.m9111a(uiSettings.getAgreementPageTitleTextSize(), i13)).m8505P(uiSettings.isAgreementPageTitleTextBold());
            c3563agM8380d.m8465C(C3625n.m9111a(uiSettings.getSloganOffsetY(), -1) <= 0 ? C3625n.m9111a(uiSettings.getSloganOffsetBottomY(), 30) : C3625n.m9111a(uiSettings.getSloganOffsetBottomY(), -1));
            if ((uiSettings.getCusAgreementNameId1() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName1())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl1())) {
                c3563agM8380d.m8656c(C3625n.m9114a(uiSettings.getCusAgreementNameId1(), uiSettings.getCusAgreementName1(), f6253o)).m8661d(uiSettings.getCusAgreementUrl1());
                c3563agM8380d.m8722s(C3625n.m9116b(uiSettings.isCusAgreementColor1Seted() ? uiSettings.getCusAgreementColor1() : uiSettings.getAgreementColorId(), i16));
            }
            if ((uiSettings.getCusAgreementNameId2() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName2())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl2())) {
                c3563agM8380d.m8666e(C3625n.m9114a(uiSettings.getCusAgreementNameId2(), uiSettings.getCusAgreementName2(), f6254p)).m8671f(uiSettings.getCusAgreementUrl2());
                c3563agM8380d.m8726t(C3625n.m9116b(uiSettings.isCusAgreementColor2Seted() ? uiSettings.getCusAgreementColor2() : uiSettings.getAgreementColorId(), i16));
            }
            if ((uiSettings.getCusAgreementNameId3() > 0 || !TextUtils.isEmpty(uiSettings.getCusAgreementName3())) && !TextUtils.isEmpty(uiSettings.getCusAgreementUrl3())) {
                c3563agM8380d.m8676g(C3625n.m9114a(uiSettings.getCusAgreementNameId3(), uiSettings.getCusAgreementName3(), f6255q)).m8680h(uiSettings.getCusAgreementUrl3());
                c3563agM8380d.m8731u(C3625n.m9116b(uiSettings.isCusAgreementColor3Seted() ? uiSettings.getCusAgreementColor3() : uiSettings.getAgreementColorId(), i16));
            }
            if (uiSettings.getAgreementText() != null) {
                c3563agM8380d.m8531a(uiSettings.getAgreementText());
            }
            if (uiSettings.getAgreementUncheckToast() != null) {
                c3563agM8380d.m8533a(uiSettings.getAgreementUncheckToast());
            }
            if (uiSettings.hasStartActivityAnim()) {
                c3563agM8380d.m8712p(true).m8485J(C3625n.m9121e(uiSettings.getStartInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m8489K(C3625n.m9121e(uiSettings.getStartOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (uiSettings.hasFinishActivityAnim()) {
                c3563agM8380d.m8716q(true).m8492L(C3625n.m9121e(uiSettings.getFinishInAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_in"))).m8495M(C3625n.m9121e(uiSettings.getFinishOutAnim(), ResHelper.getAnimRes(FlySDK.getContext(), "fly_verify_translate_out")));
            }
            if (uiSettings.isDialogTheme()) {
                c3563agM8380d.m8518V(C3625n.m9111a(uiSettings.getDialogWidth(), f6207aB)).m8520W(C3625n.m9111a(uiSettings.getDialogHeight(), f6208aC)).m8514T(C3625n.m9111a(uiSettings.getDialogOffsetX(), f6209aD)).m8516U(C3625n.m9111a(uiSettings.getDialogOffsetY(), f6210aE)).m8670f(C3625n.m9113a(uiSettings.getDialogMaskBackground(), uiSettings.getDialogBackgroundDrawable(), f6212aG)).m8746y(uiSettings.isDialogBackgroundClickClose()).m8695l(C3625n.m9111a(uiSettings.getLogoOffsetY(), f6202X)).m8703n(C3625n.m9111a(uiSettings.getNumberOffsetY(), f6203Y)).m8476G(C3625n.m9111a(uiSettings.getSwitchAccOffsetY(), f6204Z)).m8748z(C3625n.m9111a(uiSettings.getLoginBtnOffsetY(), f6215ab)).m8714q(C3625n.m9111a(uiSettings.getAgreementOffsetY(), f6214aa));
                if (uiSettings.isDialogAlignBottom()) {
                    c3563agM8380d.m8690k(C3625n.m9111a(uiSettings.getLogoOffsetX(), f6216ac)).m8695l(C3625n.m9111a(uiSettings.getLogoOffsetY(), f6219af)).m8698m(C3625n.m9111a(uiSettings.getNumberOffsetX(), f6217ad)).m8703n(C3625n.m9111a(uiSettings.getNumberOffsetY(), f6220ag)).m8474F(C3625n.m9111a(uiSettings.getSwitchAccOffsetX(), f6218ae)).m8476G(C3625n.m9111a(uiSettings.getSwitchAccOffsetY(), f6221ah)).m8748z(C3625n.m9111a(uiSettings.getLoginBtnOffsetY(), f6222ai)).m8714q(C3625n.m9111a(uiSettings.getAgreementOffsetY(), f6223aj));
                }
            }
        }
        return c3563agM8380d;
    }

    private C3557aa() {
    }

    /* renamed from: c */
    private GenAuthThemeConfig.Builder m8379c() {
        double dPxToDip = ResHelper.pxToDip(FlySDK.getContext(), ResHelper.getScreenHeight(FlySDK.getContext()));
        int i11 = (int) (0.35d * dPxToDip);
        GenAuthThemeConfig.Builder builder = new GenAuthThemeConfig.Builder();
        int i12 = f6240b;
        GenAuthThemeConfig.Builder clauseColor = builder.setNavTextColor(C3625n.m9117c(i12)).setNumberColor(C3625n.m9117c(i12)).setNumberSize(C3625n.m9115b(f6243e), false).setLogBtnImgPath(C3625n.m9124g(f6248j)).setLogBtnText(C3625n.m9119d(f6249k)).setLogBtnTextColor(C3625n.m9117c(f6250l)).setPrivacyState(true).setClauseColor(C3625n.m9117c(f6246h), C3625n.m9117c(f6247i));
        int i13 = f6251m;
        return clauseColor.setUncheckedImgPath(C3625n.m9124g(i13)).setCheckedImgPath(C3625n.m9124g(i13)).setNumFieldOffsetY((int) (0.2d * dPxToDip)).setLogBtnOffsetY(i11).setPrivacyOffsetY((int) (dPxToDip * 0.43d));
    }

    /* renamed from: a */
    public GenAuthThemeConfig m8383a(UiSettings uiSettings) {
        GenAuthThemeConfig.Builder builderM8379c = m8379c();
        if (uiSettings != null) {
            int navTextColorId = uiSettings.getNavTextColorId();
            int i11 = f6240b;
            GenAuthThemeConfig.Builder clauseColor = builderM8379c.setNavTextColor(C3625n.m9116b(navTextColorId, i11)).setNumberColor(C3625n.m9116b(uiSettings.getNumberColorId(), i11)).setNumberSize(C3625n.m9111a(uiSettings.getNumberSizeId(), f6243e), false).setLogBtnImgPath(C3625n.m9120d(uiSettings.getLoginBtnImgId(), f6248j)).setLogBtnText(C3625n.m9118c(uiSettings.getLoginBtnTextId(), f6249k)).setLogBtnTextColor(C3625n.m9116b(uiSettings.getLoginBtnTextColorId(), f6250l)).setPrivacyState(uiSettings.getCheckboxDefaultState()).setClauseColor(C3625n.m9117c(f6246h), C3625n.m9116b(uiSettings.getAgreementColorId(), f6247i));
            int checkboxImgId = uiSettings.getCheckboxImgId();
            int i12 = f6251m;
            clauseColor.setUncheckedImgPath(C3625n.m9120d(checkboxImgId, i12)).setCheckedImgPath(C3625n.m9120d(uiSettings.getCheckboxImgId(), i12));
            if (uiSettings.getCusAgreementNameId1() > 0) {
                TextUtils.isEmpty(uiSettings.getCusAgreementUrl1());
            }
            if (uiSettings.getCusAgreementNameId2() > 0) {
                TextUtils.isEmpty(uiSettings.getCusAgreementUrl2());
            }
        }
        return builderM8379c.build();
    }
}
