package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30892g implements InterfaceC30890e {
    @Override // com.umeng.commonsdk.config.InterfaceC30890e
    /* renamed from: a */
    public void mo125942a(String str, Object obj, String[] strArr) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            long j11 = Long.parseLong(str);
            if (j11 == -1) {
                UMRTLog.m125952e(Config.TAG, "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
                return;
            }
            UMRTLog.m125953i(Config.TAG, "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
            if (obj == null || !(obj instanceof C30887b)) {
                return;
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    String str2 = strArr[i11];
                    if (C30889d.m125943a(str2)) {
                        ((C30887b) obj).mo125940a(str2, Boolean.valueOf(C30886a.m125932a(j11, i11)));
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
        } catch (Throwable unused2) {
            UMRTLog.m125952e(Config.TAG, "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
        }
    }
}
