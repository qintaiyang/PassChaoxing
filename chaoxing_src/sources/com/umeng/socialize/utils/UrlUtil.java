package com.umeng.socialize.utils;

import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.utils.UmengText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UrlUtil {
    public static final String QQ_TENCENT_INITFAIL = makeUrl("66781");
    public static final String ALL_AUTH_EVERY = makeUrl("66824");
    public static final String ALL_NOCLASSDEFFOUND = makeUrl("66809");
    public static final String FACEBOOK_GRAY = makeUrl("66838");
    public static final String FACEBOOK_CANCEL_SUCCESS = makeUrl("66839");
    public static final String FACEBOOK_AUTH_FAIL = makeUrl("66837");
    public static final String TWITTER_AUTH_FAIL = makeUrl("66841");
    public static final String QQ_SHARESUCCESS_CANCEL = makeUrl("66774");
    public static final String QQ_SHARESUCCESS_NOFOUND = makeUrl("66776");
    public static final String QQ_SHARE_FAIL = makeUrl("66778");
    public static final String QQ_10044 = makeUrl("66779");
    public static final String QQ_NO_CALLBACK = makeUrl("66780");
    public static final String SINA_ERROR_SIGN = makeUrl("66755");
    public static final String WX_NO_LINK = makeUrl("66786");
    public static final String WX_CIRCLE_NOCONTENT = makeUrl("66797");
    public static final String ALL_NO_JAR = makeUrl("66815");
    public static final String ALL_NO_ONACTIVITY = makeUrl("66849");
    public static final String WX_40125 = makeUrl("66802");
    public static final String WX_NO_CALLBACK = makeUrl("66791");
    public static final String WX_ERROR_SIGN = makeUrl("66787");
    public static final String WX_HIT_PUSH = makeUrl("66795");
    public static final String ALL_NO_RES = makeUrl("66810");
    public static final String ALL_NO_APPKEY = makeUrl("66831");
    public static final String ALL_ERROR_APPKEY = makeUrl("67234");
    public static final String ALL_SHAREFAIL = makeUrl("66875");
    public static final String ALL_AUTHFAIL = makeUrl("66876");

    public static void getInfoPrint(SHARE_MEDIA share_media) {
        SLog.m127186AQ(UmengText.AUTH.ALL_AUTH_EVERY, ALL_AUTH_EVERY);
        if (share_media == SHARE_MEDIA.QQ) {
            SLog.m127186AQ(UmengText.C31468QQ.QQ100044, QQ_10044);
        }
        if (share_media == SHARE_MEDIA.WEIXIN) {
            SLog.m127186AQ(UmengText.C31469WX.WX_NO_LINK, WX_NO_LINK);
            SLog.m127186AQ(UmengText.C31469WX.WX_ERROR_SIGN, WX_ERROR_SIGN);
            SLog.m127186AQ(UmengText.C31469WX.WX_40125, WX_40125);
        }
    }

    public static String makeUrl(String str) {
        return "https://developer.umeng.com/docs/66632/detail/" + str + "?um_channel=sdk";
    }

    public static void sharePrint(SHARE_MEDIA share_media) {
        if (share_media == SHARE_MEDIA.QQ) {
            SLog.m127186AQ(UmengText.C31468QQ.NOCALLBACK, QQ_NO_CALLBACK);
            SLog.m127186AQ(UmengText.C31468QQ.ERRORCALLBACK, QQ_SHARESUCCESS_CANCEL);
            SLog.m127186AQ(UmengText.C31468QQ.NOREPLY, QQ_SHARESUCCESS_NOFOUND);
            SLog.m127186AQ(UmengText.C31468QQ.NOPERMISSION, QQ_SHARE_FAIL);
            SLog.m127186AQ(UmengText.C31468QQ.TENCENTFAIL, QQ_TENCENT_INITFAIL);
            SLog.m127186AQ(UmengText.C31468QQ.QQ100044, QQ_10044);
        }
        if (share_media == SHARE_MEDIA.FACEBOOK || share_media == SHARE_MEDIA.FACEBOOK_MESSAGER) {
            SLog.m127186AQ(UmengText.FACEBOOK.FACEBOOK_GRAY, FACEBOOK_GRAY);
            SLog.m127186AQ(UmengText.FACEBOOK.FACEBOOK_CANCEL_SUCCESS, FACEBOOK_CANCEL_SUCCESS);
            SLog.m127186AQ(UmengText.FACEBOOK.FACEBOOK_AUTH_FAIL, FACEBOOK_AUTH_FAIL);
        }
        if (share_media == SHARE_MEDIA.TWITTER) {
            SLog.m127186AQ(UmengText.TWITTER.TWITTER_AUTH_FAIL, TWITTER_AUTH_FAIL);
        }
        if (share_media == SHARE_MEDIA.WEIXIN || share_media == SHARE_MEDIA.WEIXIN_CIRCLE) {
            SLog.m127186AQ(UmengText.C31469WX.WX_NO_CALLBACK, WX_NO_CALLBACK);
            SLog.m127186AQ(UmengText.C31469WX.WX_CIRCLE_NOCONTENT, WX_CIRCLE_NOCONTENT);
            SLog.m127186AQ(UmengText.C31469WX.WX_40125, WX_40125);
            SLog.m127186AQ(UmengText.C31469WX.WX_HIT_PUSH, WX_HIT_PUSH);
        }
    }
}
