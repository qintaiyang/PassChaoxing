package com.xiaomi.push.service;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.an */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32160an {

    /* renamed from: A */
    public static String f124004A = "ext_auth_method";

    /* renamed from: B */
    public static String f124005B = "ext_security";

    /* renamed from: C */
    public static String f124006C = "ext_kick";

    /* renamed from: D */
    public static String f124007D = "ext_client_attr";

    /* renamed from: E */
    public static String f124008E = "ext_cloud_attr";

    /* renamed from: F */
    public static String f124009F = "ext_pkg_name";

    /* renamed from: G */
    public static String f124010G = "ext_notify_id";

    /* renamed from: H */
    public static String f124011H = "ext_clicked_button";

    /* renamed from: I */
    public static String f124012I = "ext_notify_type";

    /* renamed from: J */
    public static String f124013J = "ext_session";

    /* renamed from: K */
    public static String f124014K = "sig";

    /* renamed from: L */
    public static String f124015L = "ext_notify_title";

    /* renamed from: M */
    public static String f124016M = "ext_notify_description";

    /* renamed from: N */
    public static String f124017N = "ext_messenger";

    /* renamed from: O */
    public static String f124018O = "title";

    /* renamed from: P */
    public static String f124019P = "description";

    /* renamed from: Q */
    public static String f124020Q = "notifyId";

    /* renamed from: R */
    public static String f124021R = "dump";

    /* renamed from: a */
    public static String f124022a = "1";

    /* renamed from: b */
    public static String f124023b = "2";

    /* renamed from: c */
    public static String f124024c = "3";

    /* renamed from: d */
    public static String f124025d = "com.xiaomi.push.OPEN_CHANNEL";

    /* renamed from: e */
    public static String f124026e = "com.xiaomi.push.SEND_MESSAGE";

    /* renamed from: f */
    public static String f124027f = "com.xiaomi.push.SEND_IQ";

    /* renamed from: g */
    public static String f124028g = "com.xiaomi.push.BATCH_SEND_MESSAGE";

    /* renamed from: h */
    public static String f124029h = "com.xiaomi.push.SEND_PRES";

    /* renamed from: i */
    public static String f124030i = "com.xiaomi.push.CLOSE_CHANNEL";

    /* renamed from: j */
    public static String f124031j = "com.xiaomi.push.FORCE_RECONN";

    /* renamed from: k */
    public static String f124032k = "com.xiaomi.push.RESET_CONN";

    /* renamed from: l */
    public static String f124033l = "com.xiaomi.push.UPDATE_CHANNEL_INFO";

    /* renamed from: m */
    public static String f124034m = "com.xiaomi.push.SEND_STATS";

    /* renamed from: n */
    public static String f124035n = "com.xiaomi.push.HANDLE_FCM_MSG";

    /* renamed from: o */
    public static String f124036o = "com.xiaomi.push.APP_NOTIFY_MSG";

    /* renamed from: p */
    public static String f124037p = "com.xiaomi.push.CHANGE_HOST";

    /* renamed from: q */
    public static String f124038q = "com.xiaomi.push.PING_TIMER";

    /* renamed from: r */
    public static String f124039r = "com.xiaomi.push.APP_CHANNEL_SWITCH";

    /* renamed from: s */
    public static String f124040s = "ext_user_id";

    /* renamed from: t */
    public static String f124041t = "ext_user_server";

    /* renamed from: u */
    public static String f124042u = "ext_user_res";

    /* renamed from: v */
    public static String f124043v = "ext_chid";

    /* renamed from: w */
    public static String f124044w = "ext_receive_time";

    /* renamed from: x */
    public static String f124045x = "ext_broadcast_time";

    /* renamed from: y */
    public static String f124046y = "ext_sid";

    /* renamed from: z */
    public static String f124047z = "ext_token";

    /* renamed from: a */
    public static String m130864a(int i11) {
        switch (i11) {
            case 0:
                return "ERROR_OK";
            case 1:
                return "ERROR_SERVICE_NOT_INSTALLED";
            case 2:
                return "ERROR_NETWORK_NOT_AVAILABLE";
            case 3:
                return "ERROR_NETWORK_FAILED";
            case 4:
                return "ERROR_ACCESS_DENIED";
            case 5:
                return "ERROR_AUTH_FAILED";
            case 6:
                return "ERROR_MULTI_LOGIN";
            case 7:
                return "ERROR_SERVER_ERROR";
            case 8:
                return "ERROR_RECEIVE_TIMEOUT";
            case 9:
                return "ERROR_READ_ERROR";
            case 10:
                return "ERROR_SEND_ERROR";
            case 11:
                return "ERROR_RESET";
            case 12:
                return "ERROR_NO_CLIENT";
            case 13:
                return "ERROR_SERVER_STREAM";
            case 14:
                return "ERROR_THREAD_BLOCK";
            case 15:
                return "ERROR_SERVICE_DESTROY";
            case 16:
                return "ERROR_SESSION_CHANGED";
            case 17:
                return "ERROR_READ_TIMEOUT";
            case 18:
                return "ERROR_CONNECTIING_TIMEOUT";
            case 19:
                return "ERROR_USER_BLOCKED";
            case 20:
                return "ERROR_REDIRECT";
            case 21:
                return "ERROR_BIND_TIMEOUT";
            case 22:
                return "ERROR_PING_TIMEOUT";
            default:
                return String.valueOf(i11);
        }
    }
}
