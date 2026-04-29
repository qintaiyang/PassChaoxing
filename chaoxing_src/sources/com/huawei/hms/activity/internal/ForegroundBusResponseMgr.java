package com.huawei.hms.activity.internal;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ForegroundBusResponseMgr {

    /* renamed from: b */
    private static final ForegroundBusResponseMgr f102554b = new ForegroundBusResponseMgr();

    /* renamed from: a */
    private final Map<String, BusResponseCallback> f102555a = new HashMap();

    public static ForegroundBusResponseMgr getInstance() {
        return f102554b;
    }

    public BusResponseCallback get(String str) {
        BusResponseCallback busResponseCallback;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f102555a) {
            busResponseCallback = this.f102555a.get(str);
        }
        return busResponseCallback;
    }

    public void registerObserver(String str, BusResponseCallback busResponseCallback) {
        if (!TextUtils.isEmpty(str) && busResponseCallback != null) {
            synchronized (this.f102555a) {
                try {
                    if (!this.f102555a.containsKey(str)) {
                        this.f102555a.put(str, busResponseCallback);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void unRegisterObserver(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f102555a) {
            this.f102555a.remove(str);
        }
    }
}
