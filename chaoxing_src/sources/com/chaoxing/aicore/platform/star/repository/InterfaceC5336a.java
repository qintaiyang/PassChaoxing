package com.chaoxing.aicore.platform.star.repository;

import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import p278m6.C6236c;
import p352t4.C7271r;
import t80.InterfaceC7310f;
import t80.InterfaceC7324t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5336a {

    /* renamed from: a */
    public static final String f15416a = "https://literaturesearch.mh.chaoxing.com/";

    @InterfaceC7310f("prompt/data")
    /* renamed from: a */
    LiveData<C7271r<AiGuideResponse>> m16383a(@InterfaceC7324t("channelId") String channelId, @InterfaceC7324t(C6236c.f19182g) String industry);

    @InterfaceC7310f("prompt/type")
    /* renamed from: b */
    LiveData<C7271r<AiGuideResponse>> m16384b(@InterfaceC7324t(C6236c.f19182g) String industry);
}
