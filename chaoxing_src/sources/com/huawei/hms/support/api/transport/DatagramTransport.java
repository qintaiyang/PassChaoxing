package com.huawei.hms.support.api.transport;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface DatagramTransport {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.support.api.transport.DatagramTransport$a */
    public interface InterfaceC27840a {
        /* renamed from: a */
        void mo112488a(int i11, IMessageEntity iMessageEntity);
    }

    void post(ApiClient apiClient, InterfaceC27840a interfaceC27840a);

    void send(ApiClient apiClient, InterfaceC27840a interfaceC27840a);
}
