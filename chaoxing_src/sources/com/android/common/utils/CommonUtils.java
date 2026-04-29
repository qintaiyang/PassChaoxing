package com.android.common.utils;

import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonUtils {
    public static synchronized boolean isFastClick(long millis) {
        return C33960f.m137134j(millis);
    }

    public static synchronized boolean isFastClick(String tag) {
        return isFastClick(tag, 200L);
    }

    public static synchronized boolean isFastClick(String tag, long millis) {
        return C33960f.m137132h(tag, millis);
    }

    public static synchronized boolean isFastClick() {
        return isFastClick(300L);
    }
}
