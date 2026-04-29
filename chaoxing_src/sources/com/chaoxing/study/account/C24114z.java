package com.chaoxing.study.account;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24114z implements InterfaceC24113y {
    @Override // com.chaoxing.study.account.InterfaceC24113y
    /* renamed from: a */
    public void mo65116a() {
        InterfaceC24113y interfaceC24113yM98001V = AccountManager.m97946E().m98001V();
        if (interfaceC24113yM98001V != null) {
            interfaceC24113yM98001V.mo65116a();
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24113y
    public void onError(String str) {
        InterfaceC24113y interfaceC24113yM98001V = AccountManager.m97946E().m98001V();
        if (interfaceC24113yM98001V != null) {
            interfaceC24113yM98001V.onError(str);
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24113y
    public void onSuccess(String str) {
        InterfaceC24113y interfaceC24113yM98001V = AccountManager.m97946E().m98001V();
        if (interfaceC24113yM98001V != null) {
            interfaceC24113yM98001V.onSuccess(str);
        }
    }
}
