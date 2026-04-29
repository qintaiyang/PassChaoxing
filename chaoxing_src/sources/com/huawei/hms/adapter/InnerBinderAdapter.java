package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class InnerBinderAdapter extends BinderAdapter {

    /* renamed from: j */
    private static final Object f102598j = new Object();

    /* renamed from: k */
    private static BinderAdapter f102599k;

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.m112536i("InnerBinderAdapter", "InnerBinderAdapter getInstance.");
        synchronized (f102598j) {
            try {
                if (f102599k == null) {
                    f102599k = new InnerBinderAdapter(context, str, str2);
                }
                binderAdapter = f102599k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return binderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getConnTimeOut() {
        return 2001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getMsgDelayDisconnect() {
        return 2002;
    }

    private InnerBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }
}
