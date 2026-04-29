package com.chaoxing.mobile.conferencesw.bean;

import io.agora.rtm.RtmChannelMember;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.bean.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11278d extends RtmChannelMember {

    /* renamed from: a */
    public String f38108a;

    /* renamed from: b */
    public String f38109b;

    public C11278d() {
    }

    public C11278d(String userId, String channel) {
        this.f38108a = userId;
        this.f38109b = channel;
    }

    @Override // io.agora.rtm.RtmChannelMember
    public String getChannelId() {
        return this.f38109b;
    }

    @Override // io.agora.rtm.RtmChannelMember
    public String getUserId() {
        return this.f38108a;
    }
}
