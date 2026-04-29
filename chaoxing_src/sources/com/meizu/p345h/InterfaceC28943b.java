package com.meizu.p345h;

import android.content.Context;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC28943b {
    /* renamed from: a */
    void mo115410a(Context context, MzPushMessage mzPushMessage);

    /* renamed from: a */
    void mo115411a(Context context, PushSwitchStatus pushSwitchStatus);

    /* renamed from: a */
    void mo115412a(Context context, RegisterStatus registerStatus);

    /* renamed from: a */
    void mo115413a(Context context, SubAliasStatus subAliasStatus);

    /* renamed from: a */
    void mo115414a(Context context, SubTagsStatus subTagsStatus);

    /* renamed from: a */
    void mo115415a(Context context, UnRegisterStatus unRegisterStatus);

    /* renamed from: a */
    void mo115416a(Context context, String str);

    /* renamed from: a */
    void mo115417a(Context context, String str, String str2);

    /* renamed from: a */
    void mo115418a(Context context, boolean z11);

    /* renamed from: a */
    void mo115419a(PushNotificationBuilder pushNotificationBuilder);

    /* renamed from: b */
    void mo115420b(Context context, MzPushMessage mzPushMessage);

    /* renamed from: b */
    void mo115421b(Context context, String str);

    /* renamed from: c */
    void mo115422c(Context context, MzPushMessage mzPushMessage);

    /* renamed from: c */
    void mo115423c(Context context, String str);
}
