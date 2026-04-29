package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAUserInfoManager extends EMABase {
    public native String nativeFetchUserInfoByAttribute(List<String> list, List<String> list2, EMAError eMAError);

    public native String nativeUpdateOwnInfo(String str, EMAError eMAError);

    public String fetchUserInfoByAttribute(List<String> list, List<String> list2, EMAError eMAError) {
        return nativeFetchUserInfoByAttribute(list, list2, eMAError);
    }

    public String updateOwnInfo(String str, EMAError eMAError) {
        return nativeUpdateOwnInfo(str, eMAError);
    }
}
