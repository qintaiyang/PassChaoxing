package com.huawei.agconnect;

import com.huawei.agconnect.core.p303a.C27219a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AGCInitFinishManager {
    private static final AGCInitFinishManager INSTANCE = new C27219a();

    public interface AGCInitFinishCallback {
        void onFinish();
    }

    public abstract void addAGCInitFinishCallback(AGCInitFinishCallback aGCInitFinishCallback);

    public static AGCInitFinishManager getInstance() {
        return INSTANCE;
    }
}
