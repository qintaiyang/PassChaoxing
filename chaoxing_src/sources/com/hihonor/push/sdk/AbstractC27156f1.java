package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.common.data.ApiException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27156f1<TResult> {

    /* renamed from: a */
    public C27174n0<TResult> f102259a;

    /* renamed from: b */
    public final String f102260b;

    /* renamed from: c */
    public final IMessageEntity f102261c;

    /* renamed from: d */
    public final C27191w f102262d;

    /* renamed from: e */
    public RequestHeader f102263e;

    /* renamed from: a */
    public abstract void mo109284a(ApiException apiException, Object obj);

    /* renamed from: b */
    public final void m109293b(ApiException apiException, Object obj) {
        if (this.f102259a != null) {
            mo109284a(apiException, obj);
        }
    }

    public AbstractC27156f1(String str, IMessageEntity iMessageEntity) {
        this.f102260b = str;
        this.f102261c = iMessageEntity;
        this.f102262d = C27191w.m109308a(str);
    }
}
