package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.base.log.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27279c implements InterfaceC27280d {

    /* renamed from: a */
    private InterfaceC27280d f102727a;

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109628a(Context context, String str) {
        InterfaceC27280d interfaceC27280d = this.f102727a;
        if (interfaceC27280d != null) {
            interfaceC27280d.mo109628a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109629a(InterfaceC27280d interfaceC27280d) {
        this.f102727a = interfaceC27280d;
    }

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109630a(String str, int i11, String str2, String str3) {
        Log.println(i11, "HMSSDK_" + str2, str3);
        InterfaceC27280d interfaceC27280d = this.f102727a;
        if (interfaceC27280d != null) {
            interfaceC27280d.mo109630a(str, i11, str2, str3);
        }
    }
}
