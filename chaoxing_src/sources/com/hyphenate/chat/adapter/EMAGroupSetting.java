package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAGroupSetting extends EMABase {
    public static final int EMAGroupStyle_PRIVATE_MEMBER_INVITE = 1;
    public static final int EMAGroupStyle_PRIVATE_OWNER_INVITE = 0;
    public static final int EMAGroupStyle_PUBLIC_ANONYMOUS = 4;
    public static final int EMAGroupStyle_PUBLIC_JOIN_APPROVAL = 2;
    public static final int EMAGroupStyle_PUBLIC_JOIN_OPEN = 3;

    public EMAGroupSetting() {
        nativeInit(0, 200, false, "");
    }

    public native String nativeExtension();

    public native void nativeFinalize();

    public native void nativeInit(int i11, int i12, boolean z11, String str);

    public native void nativeInit(EMAGroupSetting eMAGroupSetting);

    public native boolean nativeInviteNeedConfirm();

    public native int nativeMaxUserCount();

    public native void nativeSetMaxUserCount(int i11);

    public native void nativeSetStyle(int i11);

    public native int nativeStyle();

    public EMAGroupSetting(int i11, int i12, boolean z11, String str) {
        nativeInit(i11, i12, z11, str);
    }

    public String extension() {
        return nativeExtension();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public boolean inviteNeedConfirm() {
        return nativeInviteNeedConfirm();
    }

    public int maxUserCount() {
        return nativeMaxUserCount();
    }

    public void setMaxUserCount(int i11) {
        nativeSetMaxUserCount(i11);
    }

    public void setStyle(int i11) {
        nativeSetStyle(i11);
    }

    public int style() {
        return nativeStyle();
    }

    public EMAGroupSetting(EMAGroupSetting eMAGroupSetting) {
        nativeInit(eMAGroupSetting);
    }
}
