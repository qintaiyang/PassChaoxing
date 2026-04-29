package com.umeng.message.api;

import android.content.Context;
import com.umeng.message.entity.UMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface UPushInAppMessageCallback {
    void onClick(Context context, UMessage uMessage);

    void onDismiss(Context context, UMessage uMessage);

    void onShow(Context context, UMessage uMessage);
}
