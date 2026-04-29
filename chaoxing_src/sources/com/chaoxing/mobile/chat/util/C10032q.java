package com.chaoxing.mobile.chat.util;

import com.hyphenate.util.EMLog;
import com.hyphenate.util.PathUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10032q {
    /* renamed from: a */
    public static String m38316a(String remoteUrl) {
        String str = PathUtil.getInstance().getImagePath() + "/" + remoteUrl.substring(remoteUrl.lastIndexOf("/") + 1, remoteUrl.length());
        EMLog.m113210d("msg", "image path:" + str);
        return str;
    }

    /* renamed from: b */
    public static String m38317b(String thumbRemoteUrl) {
        String str = PathUtil.getInstance().getImagePath() + "/th" + thumbRemoteUrl.substring(thumbRemoteUrl.lastIndexOf("/") + 1, thumbRemoteUrl.length());
        EMLog.m113210d("msg", "thum image path:" + str);
        return str;
    }
}
