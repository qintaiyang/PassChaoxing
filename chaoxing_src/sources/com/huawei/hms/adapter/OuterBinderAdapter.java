package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OuterBinderAdapter extends BinderAdapter {

    /* renamed from: j */
    private static final Object f102600j = new Object();

    /* renamed from: k */
    private static BinderAdapter f102601k;

    /* renamed from: l */
    private static String f102602l;

    /* renamed from: m */
    private static String f102603m;

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.m112536i("OuterBinderAdapter", "OuterBinderAdapter getInstance.");
        synchronized (f102600j) {
            try {
                if (f102601k == null) {
                    f102602l = str;
                    f102603m = str2;
                    f102601k = new OuterBinderAdapter(context, str, str2);
                } else if (!Objects.equal(f102602l, str) || !Objects.equal(f102603m, str2)) {
                    HMSLog.m112536i("OuterBinderAdapter", "OuterBinderAdapter getInstance refresh adapter");
                    f102602l = str;
                    f102603m = str2;
                    f102601k.unBind();
                    f102601k = new OuterBinderAdapter(context, str, str2);
                }
                binderAdapter = f102601k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return binderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getConnTimeOut() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getMsgDelayDisconnect() {
        return 1002;
    }

    private OuterBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }
}
