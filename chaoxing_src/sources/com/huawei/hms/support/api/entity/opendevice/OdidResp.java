package com.huawei.hms.support.api.entity.opendevice;

import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OdidResp extends AbstractMessageEntity {

    /* renamed from: id */
    @Packed
    private String f105027id;

    public String getId() {
        return this.f105027id;
    }

    public void setId(String str) {
        this.f105027id = str;
    }
}
