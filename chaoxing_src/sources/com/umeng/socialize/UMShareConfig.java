package com.umeng.socialize;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.interfaces.CompressListener;
import com.umeng.socialize.uploadlog.UMLog;
import com.umeng.socialize.utils.ContextUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class UMShareConfig {
    public static final int AUTH_TYPE_SSO = 1;
    public static final int AUTH_TYPE_WEBVIEW = 2;
    public static final int KAKAO_ACCOUNT = 2;
    public static final int KAKAO_STORY = 1;
    public static final int KAKAO_TALK = 0;
    public static final int LINED_IN_BASE_PROFILE = 0;
    public static final int LINED_IN_FULL_PROFILE = 1;
    public static final int LINKED_IN_FRIEND_SCOPE_ANYONE = 0;
    public static final int LINKED_IN_FRIEND_SCOPE_CONNECTIONS = 1;
    private CompressListener compressListener;
    private int facebookAuthType;
    private boolean isHideQzoneOnQQFriendList;
    public boolean isNeedAuthOnGetUserInfo;
    private int kakaoAuthType;
    private int linkedInFriendScope;
    private int linkedInProfileScope;
    private int sinaAuthType;
    private boolean isOpenShareEditActivity = true;
    private String platformName = "";
    private boolean isOpenWXAnalytics = false;

    public UMShareConfig isNeedAuthOnGetUserInfo(boolean z11) {
        this.isNeedAuthOnGetUserInfo = z11;
        return this;
    }

    public UMShareConfig isOpenShareEditActivity(boolean z11) {
        this.isOpenShareEditActivity = z11;
        UMLog.setIsOpenShareEdit(z11);
        return this;
    }

    public UMShareConfig setFacebookAuthType(int i11) {
        if (i11 != 1 && i11 != 2) {
            return this;
        }
        this.facebookAuthType = i11;
        return this;
    }

    public UMShareConfig setSinaAuthType(int i11) {
        if (i11 != 1 && i11 != 2) {
            return this;
        }
        this.sinaAuthType = i11;
        return this;
    }

    public final String getAppName() {
        Context context;
        if (TextUtils.isEmpty(this.platformName) && (context = ContextUtil.getContext()) != null) {
            CharSequence charSequenceLoadLabel = context.getApplicationInfo().loadLabel(context.getPackageManager());
            if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                this.platformName = charSequenceLoadLabel.toString();
            }
        }
        return this.platformName;
    }

    public CompressListener getCompressListener() {
        return this.compressListener;
    }

    public boolean getOpenWXAnalytics() {
        return this.isOpenWXAnalytics;
    }

    public final boolean isFacebookAuthWithWebView() {
        return this.facebookAuthType == 2;
    }

    public final boolean isHideQzoneOnQQFriendList() {
        return this.isHideQzoneOnQQFriendList;
    }

    public final boolean isKakaoAuthWithAccount() {
        return this.kakaoAuthType == 2;
    }

    public final boolean isKakaoAuthWithStory() {
        return this.kakaoAuthType == 1;
    }

    public final boolean isKakaoAuthWithTalk() {
        return this.kakaoAuthType == 0;
    }

    public final boolean isLinkedInProfileBase() {
        return this.linkedInProfileScope == 0;
    }

    public final boolean isLinkedInShareToAnyone() {
        return this.linkedInFriendScope == 0;
    }

    public final boolean isNeedAuthOnGetUserInfo() {
        return this.isNeedAuthOnGetUserInfo;
    }

    public final boolean isSinaAuthWithWebView() {
        return this.sinaAuthType == 2;
    }

    public void setCompressListener(CompressListener compressListener) {
        this.compressListener = compressListener;
    }

    public UMShareConfig setKaKaoAuthType(int i11) {
        if (i11 != 0 && i11 != 2 && i11 != 1) {
            return this;
        }
        this.kakaoAuthType = i11;
        return this;
    }

    public UMShareConfig setLinkedInProfileScope(int i11) {
        if (i11 != 0 && i11 != 1) {
            return this;
        }
        this.linkedInProfileScope = i11;
        return this;
    }

    public void setOpenWXAnalytics(boolean z11) {
        this.isOpenWXAnalytics = z11;
    }

    public UMShareConfig setShareToLinkedInFriendScope(int i11) {
        if (i11 != 0 && i11 != 1) {
            return this;
        }
        this.linkedInFriendScope = i11;
        return this;
    }

    public UMShareConfig setShareToQQFriendQzoneItemHide(boolean z11) {
        this.isHideQzoneOnQQFriendList = z11;
        return this;
    }

    public UMShareConfig() {
        setShareToLinkedInFriendScope(Config.LinkedInShareCode);
        setShareToQQFriendQzoneItemHide(Config.QQWITHQZONE == 2);
        setShareToQQPlatformName(Config.appName);
        setSinaAuthType(1);
        setFacebookAuthType(1);
        setKaKaoAuthType(Config.KaKaoLoginType);
        isNeedAuthOnGetUserInfo(Config.isNeedAuth);
        setLinkedInProfileScope(Config.LinkedInProfileScope);
    }

    public final boolean isOpenShareEditActivity() {
        return this.isOpenShareEditActivity;
    }

    public UMShareConfig setShareToQQPlatformName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.platformName = str;
        }
        return this;
    }
}
