package com.landicorp.android.band.openmobileapi;

import android.content.Context;
import com.landicorp.android.band.openmobileapi.SEService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSEServiceFactory {
    private static SEService.CallBack mSEServiceCallBack;

    public static SEService newInstance(Context context, final SEServiceCreateCallBack sEServiceCreateCallBack) {
        SEService.CallBack callBack = new SEService.CallBack() { // from class: com.landicorp.android.band.openmobileapi.LDSEServiceFactory.1
            @Override // com.landicorp.android.band.openmobileapi.SEService.CallBack
            public void serviceConnectFailed() {
                LDSEServiceFactory.mSEServiceCallBack = null;
            }

            @Override // com.landicorp.android.band.openmobileapi.SEService.CallBack
            public void serviceConnected(SEService sEService) {
                LDSEServiceFactory.mSEServiceCallBack = null;
                sEServiceCreateCallBack.serviceConnected(sEService);
            }
        };
        mSEServiceCallBack = callBack;
        return new SEService(context, callBack);
    }
}
