package com.huawei.hms.push;

import com.huawei.hms.push.notification.SubscribedItem;
import com.huawei.hms.support.api.client.Result;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SubscribeResult extends Result {

    /* renamed from: a */
    private String f103535a;

    /* renamed from: b */
    private List<SubscribedItem> f103536b;

    public String getErrorMsg() {
        return this.f103535a;
    }

    public List<SubscribedItem> getSubscribedItems() {
        return this.f103536b;
    }

    public void setErrorMsg(String str) {
        this.f103535a = str;
    }

    public void setSubscribedItems(List<SubscribedItem> list) {
        this.f103536b = list;
    }
}
