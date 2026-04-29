package com.chaoxing.aicore.platform.star.repository;

import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import com.huawei.hms.push.constant.RemoteMessageConst;
import p956t4.C40175r;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5862a {

    /* renamed from: a */
    public static final String f17143a = "https://literaturesearch.mh.chaoxing.com/";

    @InterfaceC40242f("prompt/data")
    /* renamed from: a */
    LiveData<C40175r<AiGuideResponse>> m19643a(@InterfaceC40256t(RemoteMessageConst.Notification.CHANNEL_ID) String channelId, @InterfaceC40256t("industry") String industry);

    @InterfaceC40242f("prompt/type")
    /* renamed from: b */
    LiveData<C40175r<AiGuideResponse>> m19644b(@InterfaceC40256t("industry") String industry);
}
