package com.umeng.analytics.pro;

import com.google.gson.internal.bind.TypeAdapters;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30836f {

    /* renamed from: A */
    public static final String f118308A = "ts";

    /* renamed from: B */
    public static final String f118309B = "locations";

    /* renamed from: C */
    public static final String f118310C = "lat";

    /* renamed from: D */
    public static final String f118311D = "lng";

    /* renamed from: E */
    public static final String f118312E = "ts";

    /* renamed from: F */
    public static final String f118313F = "traffic";

    /* renamed from: G */
    public static final String f118314G = "upload_traffic";

    /* renamed from: H */
    public static final String f118315H = "download_traffic";

    /* renamed from: I */
    public static final String f118316I = "activate_msg";

    /* renamed from: J */
    public static final String f118317J = "ts";

    /* renamed from: K */
    public static final String f118318K = "group_info";

    /* renamed from: L */
    public static final String f118319L = "active_user";

    /* renamed from: M */
    public static final String f118320M = "provider";

    /* renamed from: N */
    public static final String f118321N = "puid";

    /* renamed from: O */
    public static final String f118322O = "_$!mobile";

    /* renamed from: P */
    public static final String f118323P = "_$!email";

    /* renamed from: Q */
    public static final String f118324Q = "_#$$$";

    /* renamed from: R */
    public static final String f118325R = "up";

    /* renamed from: S */
    public static final String f118326S = "pk";

    /* renamed from: T */
    public static final String f118327T = "pv";

    /* renamed from: U */
    public static final String f118328U = "error";

    /* renamed from: V */
    public static final String f118329V = "ts";

    /* renamed from: W */
    public static final String f118330W = "error_source";

    /* renamed from: X */
    public static final String f118331X = "context";

    /* renamed from: Y */
    public static final String f118332Y = "ekv";

    /* renamed from: Z */
    public static final String f118333Z = "gkv";

    /* renamed from: a */
    public static final String f118334a = "appkey";

    /* renamed from: aB */
    public static final String f118336aB = "_$pp";

    /* renamed from: aC */
    public static final String f118337aC = "session";

    /* renamed from: aD */
    public static final String f118338aD = "pageview";

    /* renamed from: aE */
    public static final String f118339aE = "versioncode";

    /* renamed from: aF */
    public static final String f118340aF = "versionname";

    /* renamed from: aG */
    public static final String f118341aG = "userlevel";

    /* renamed from: aH */
    public static final String f118342aH = "eof";

    /* renamed from: aI */
    public static final String f118343aI = "exception";

    /* renamed from: aa */
    public static final String f118349aa = "id";

    /* renamed from: ab */
    public static final String f118350ab = "ts";

    /* renamed from: ad */
    public static final String f118352ad = "userlevel";

    /* renamed from: af */
    public static final String f118354af = "dplus";

    /* renamed from: ag */
    public static final String f118355ag = "analytics";

    /* renamed from: ah */
    public static final String f118356ah = "push";

    /* renamed from: ai */
    public static final String f118357ai = "share";

    /* renamed from: aj */
    public static final String f118358aj = "content";

    /* renamed from: ak */
    public static final String f118359ak = "header";

    /* renamed from: al */
    public static final String f118360al = "ds";

    /* renamed from: am */
    public static final String f118361am = "pn";

    /* renamed from: an */
    public static final String f118362an = "pro_ver";

    /* renamed from: ao */
    public static final String f118363ao = "1.0.0";

    /* renamed from: ap */
    public static final String f118364ap = "atm";

    /* renamed from: aq */
    public static final String f118365aq = "st";

    /* renamed from: at */
    public static final String f118368at = "ekv_bl_ver";

    /* renamed from: au */
    public static final String f118369au = "ekv_wl_ver";

    /* renamed from: av */
    public static final String f118370av = "$ekv_bl_ver";

    /* renamed from: aw */
    public static final String f118371aw = "$ekv_wl_ver";

    /* renamed from: ax */
    public static final String f118372ax = "events";

    /* renamed from: b */
    public static final String f118375b = "channel";

    /* renamed from: c */
    public static final String f118376c = "secret";

    /* renamed from: d */
    public static final String f118377d = "app_version";

    /* renamed from: e */
    public static final String f118378e = "version_code";

    /* renamed from: f */
    public static final String f118379f = "wrapper_type";

    /* renamed from: g */
    public static final String f118380g = "wrapper_version";

    /* renamed from: h */
    public static final String f118381h = "sdk_version";

    /* renamed from: i */
    public static final String f118382i = "vertical_type";

    /* renamed from: j */
    public static final String f118383j = "device_id";

    /* renamed from: k */
    public static final String f118384k = "device_model";

    /* renamed from: l */
    public static final String f118385l = "$pr_ve";

    /* renamed from: m */
    public static final String f118386m = "$ud_da";

    /* renamed from: n */
    public static final String f118387n = "sessions";

    /* renamed from: o */
    public static final String f118388o = "id";

    /* renamed from: p */
    public static final String f118389p = "start_time";

    /* renamed from: q */
    public static final String f118390q = "end_time";

    /* renamed from: r */
    public static final String f118391r = "duration";

    /* renamed from: s */
    public static final String f118392s = "duration_old";

    /* renamed from: t */
    public static final String f118393t = "pages";

    /* renamed from: u */
    public static final String f118394u = "autopages";

    /* renamed from: v */
    public static final String f118395v = "page_name";

    /* renamed from: w */
    public static final String f118396w = "duration";

    /* renamed from: x */
    public static final String f118397x = "page_start";

    /* renamed from: y */
    public static final String f118398y = "type";

    /* renamed from: z */
    public static final String f118399z = "$page_num";

    /* renamed from: ar */
    public static final String f118366ar = C30761bd.m125244b().m125247b(C30761bd.f117881t);

    /* renamed from: as */
    public static final String f118367as = C30761bd.m125244b().m125247b(C30761bd.f117882u);

    /* renamed from: aJ */
    public static final String f118344aJ = "_$!deep_link";

    /* renamed from: aK */
    public static final String f118345aK = "_$!link";

    /* renamed from: aL */
    public static final String[] f118346aL = {f118344aJ, f118345aK};

    /* renamed from: ac */
    public static final String f118351ac = "du";

    /* renamed from: ae */
    public static final String f118353ae = "$st_fl";

    /* renamed from: aA */
    public static final String f118335aA = "_$sp";

    /* renamed from: aM */
    public static final String[] f118347aM = {"id", "ts", f118351ac, f118353ae, "ds", "pn", f118335aA};

    /* renamed from: ay */
    public static final String f118373ay = "_$!ts";

    /* renamed from: az */
    public static final String f118374az = "_$!id";

    /* renamed from: aN */
    public static final String[] f118348aN = {f118373ay, f118374az, "_$!du", "_$!c", f118353ae, "_$!sp", "event_name", "token", "time", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, C30777bt.f117938O, AgConnectInfo.AgConnectKey.REGION, "city", "browser", "os", C30777bt.f117929F, "device_version", C30777bt.f117985ai, "screen_width", "screen_height", "referrer", "referrer_domain", "initial_referrer", "initial_referrer_domain", "initial_view_time", "search_engine", "keyword", "ali_lib", "utm_source", "utm_medium", "utm_term", "utm_content", "utm_campaign", "date", "hour", TypeAdapters.C2690526.f101424e, "app_version", "sp"};
}
