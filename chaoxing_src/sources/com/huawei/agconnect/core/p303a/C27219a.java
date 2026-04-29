package com.huawei.agconnect.core.p303a;

import com.huawei.agconnect.AGCInitFinishManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.huawei.agconnect.core.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27219a extends AGCInitFinishManager {

    /* renamed from: a */
    private static final List<AGCInitFinishManager.AGCInitFinishCallback> f102445a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static void m109355a() {
        Iterator<AGCInitFinishManager.AGCInitFinishCallback> it = f102445a.iterator();
        while (it.hasNext()) {
            it.next().onFinish();
        }
    }

    @Override // com.huawei.agconnect.AGCInitFinishManager
    public void addAGCInitFinishCallback(AGCInitFinishManager.AGCInitFinishCallback aGCInitFinishCallback) {
        if (aGCInitFinishCallback != null) {
            f102445a.add(aGCInitFinishCallback);
        }
    }
}
