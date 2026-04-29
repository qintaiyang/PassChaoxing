package com.umeng.socialize.uploadlog;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.umeng.socialize.Config;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.utils.ContextUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMLog {
    private static boolean isAuth;
    private static boolean isShare;

    public static Bundle getShareAndAuth() {
        Bundle bundle = new Bundle();
        if (ContextUtil.getContext() == null) {
            bundle.putBoolean("share", false);
            bundle.putBoolean("auth", false);
            bundle.putBoolean("isjump", false);
            return bundle;
        }
        SharedPreferences sharedPreferences = ContextUtil.getContext().getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0);
        bundle.putBoolean("share", sharedPreferences.getBoolean("share", false));
        bundle.putBoolean("auth", sharedPreferences.getBoolean("auth", false));
        bundle.putBoolean("isjump", sharedPreferences.getBoolean("isjump", false));
        return bundle;
    }

    public static boolean isOpenShareEdit() {
        if (ContextUtil.getContext() == null) {
            return true;
        }
        return ContextUtil.getContext().getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).getBoolean(SocializeConstants.SP_KEY_IS_OPEN_SHARE_EDIT, true);
    }

    public static void putAuth() {
        if (ContextUtil.getContext() != null && !isAuth) {
            SharedPreferences.Editor editorEdit = ContextUtil.getContext().getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).edit();
            editorEdit.putBoolean("auth", true);
            editorEdit.putBoolean("isjump", Config.isJumptoAppStore);
            editorEdit.commit();
            isShare = true;
        }
    }

    public static void putShare() {
        if (ContextUtil.getContext() != null && !isShare) {
            SharedPreferences.Editor editorEdit = ContextUtil.getContext().getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).edit();
            editorEdit.putBoolean("share", true);
            editorEdit.putBoolean("isjump", Config.isJumptoAppStore);
            editorEdit.commit();
            isShare = true;
        }
    }

    public static void setIsOpenShareEdit(boolean z11) {
        if (ContextUtil.getContext() != null) {
            ContextUtil.getContext().getSharedPreferences(SocializeConstants.SOCIAL_PREFERENCE_NAME, 0).edit().putBoolean(SocializeConstants.SP_KEY_IS_OPEN_SHARE_EDIT, z11).apply();
        }
    }
}
