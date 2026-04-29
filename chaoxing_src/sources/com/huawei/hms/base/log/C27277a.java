package com.huawei.hms.base.log;

import android.content.Context;
import com.huawei.hms.support.log.HMSExtLogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.base.log.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27277a implements InterfaceC27280d {

    /* renamed from: a */
    private final HMSExtLogger f102722a;

    /* renamed from: b */
    private InterfaceC27280d f102723b;

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109628a(Context context, String str) {
        InterfaceC27280d interfaceC27280d = this.f102723b;
        if (interfaceC27280d != null) {
            interfaceC27280d.mo109628a(context, str);
        }
    }

    public C27277a(HMSExtLogger hMSExtLogger) {
        this.f102722a = hMSExtLogger;
    }

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109629a(InterfaceC27280d interfaceC27280d) {
        this.f102723b = interfaceC27280d;
    }

    @Override // com.huawei.hms.base.log.InterfaceC27280d
    /* renamed from: a */
    public void mo109630a(String str, int i11, String str2, String str3) {
        HMSExtLogger hMSExtLogger = this.f102722a;
        if (hMSExtLogger != null) {
            if (i11 == 3) {
                hMSExtLogger.m112526d(str2, str3);
            } else if (i11 == 4) {
                hMSExtLogger.m112528i(str2, str3);
            } else if (i11 != 5) {
                hMSExtLogger.m112527e(str2, str3);
            } else {
                hMSExtLogger.m112529w(str2, str3);
            }
        }
        InterfaceC27280d interfaceC27280d = this.f102723b;
        if (interfaceC27280d != null) {
            interfaceC27280d.mo109630a(str, i11, str2, str3);
        }
    }
}
