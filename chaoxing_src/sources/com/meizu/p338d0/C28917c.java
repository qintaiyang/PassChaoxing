package com.meizu.p338d0;

import android.content.Context;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.umeng.socialize.common.SocializeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28917c {
    /* renamed from: a */
    public static int m115586a(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_bigtext_defaultView", "id");
    }

    /* renamed from: b */
    public static int m115587b(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_bigview_defaultView", "id");
    }

    /* renamed from: c */
    public static int m115588c(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_notification_content", "id");
    }

    /* renamed from: d */
    public static int m115589d(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_notification_date", "id");
    }

    /* renamed from: e */
    public static int m115590e(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_notification_icon", "id");
    }

    /* renamed from: f */
    public static int m115591f(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_big_notification_title", "id");
    }

    /* renamed from: g */
    public static int m115592g(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_expandable_big_image_notification", "layout");
    }

    /* renamed from: h */
    public static int m115593h(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_expandable_big_text_notification", "layout");
    }

    /* renamed from: i */
    public static int m115594i(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_pure_bigview_banner", "id");
    }

    /* renamed from: j */
    public static int m115595j(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_pure_bigview_expanded", "id");
    }

    /* renamed from: k */
    public static int m115596k(Context context) {
        return C28918d.m115599a(context).m115601a(context, "push_pure_close", "id");
    }

    /* renamed from: l */
    public static int m115597l(Context context) throws NumberFormatException {
        String str;
        C28918d c28918dM115599a = C28918d.m115599a(context);
        int flymeVersion = MzSystemUtils.getFlymeVersion();
        if (flymeVersion > 0 && flymeVersion <= 6) {
            str = "push_pure_pic_notification_f6";
        } else if (flymeVersion == 7) {
            str = "push_pure_pic_notification_f7";
        } else if (flymeVersion == 8) {
            str = "push_pure_pic_notification_f8";
        } else {
            String strValueOf = String.valueOf(context.getResources().getDisplayMetrics().density);
            if (strValueOf.length() > 3) {
                strValueOf = strValueOf.substring(0, 3);
            }
            if (!"2.0".equals(strValueOf) && !SocializeConstants.PROTOCOL_VERSON.equals(strValueOf) && !"4.0".equals(strValueOf) && !"6.0".equals(strValueOf)) {
                if (!"3.3".equals(strValueOf) && !"2.2".equals(strValueOf)) {
                    str = "push_pure_pic_notification_f9_275";
                } else {
                    str = "push_pure_pic_notification_f9_337";
                }
            } else {
                str = "push_pure_pic_notification_f9";
            }
        }
        return c28918dM115599a.m115601a(context, str, "layout");
    }

    /* renamed from: m */
    public static int m115598m(Context context) {
        return C28918d.m115599a(context).m115601a(context, "stat_sys_third_app_notify", "drawable");
    }
}
