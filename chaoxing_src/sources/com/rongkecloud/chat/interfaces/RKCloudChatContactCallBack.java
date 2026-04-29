package com.rongkecloud.chat.interfaces;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKCloudChatContactCallBack {
    String getContactHeaderPhoto(String str);

    Map<String, String> getContactHeaderPhotos(List<String> list);

    String getContactName(String str);

    Map<String, String> getContactNames(List<String> list);
}
