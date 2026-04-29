package com.chaoxing.aicore.persistent.message;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum AiPlatform {
    star,
    coze,
    robot,
    learning,
    cx_chat;

    public static AiPlatform get(int ordinal) {
        AiPlatform[] aiPlatformArrValues = values();
        if (ordinal < 0 || ordinal >= aiPlatformArrValues.length) {
            return null;
        }
        return aiPlatformArrValues[ordinal];
    }

    public static AiPlatform get(String name) {
        if (!TextUtils.isEmpty(name)) {
            for (AiPlatform aiPlatform : values()) {
                if (TextUtils.equals(aiPlatform.name(), name)) {
                    return aiPlatform;
                }
            }
        }
        return star;
    }
}
