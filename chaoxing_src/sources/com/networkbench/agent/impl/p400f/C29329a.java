package com.networkbench.agent.impl.p400f;

import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29329a {

    /* renamed from: a */
    private static final String f110789a = "NBSAgent.BlackListManager";

    /* renamed from: b */
    private static volatile C29329a f110790b;

    /* renamed from: c */
    private List<Object> f110791c = new ArrayList();

    /* renamed from: a */
    public static C29329a m118049a() {
        if (f110790b == null) {
            synchronized (C29329a.class) {
                try {
                    if (f110790b == null) {
                        f110790b = new C29329a();
                    }
                } finally {
                }
            }
        }
        return f110790b;
    }

    /* renamed from: b */
    private boolean m118050b(Object obj) {
        if (!(obj instanceof Integer)) {
            return obj instanceof PrivacyDataType;
        }
        int iIntValue = ((Integer) obj).intValue();
        return iIntValue >= 0 && iIntValue <= 12;
    }

    private C29329a() {
    }

    /* renamed from: b */
    public int m118053b() {
        int size;
        synchronized (this.f110791c) {
            size = this.f110791c.size();
        }
        return size;
    }

    /* renamed from: a */
    public void m118051a(List<Object> list) {
        if (list != null && !list.isEmpty()) {
            synchronized (this.f110791c) {
                try {
                    this.f110791c.clear();
                    for (Object obj : list) {
                        if (obj != null && m118050b(obj)) {
                            this.f110791c.add(obj);
                        } else {
                            Logger.debug(f110789a, "addToBlacklist : 无效的项 , 不支持添加到黑名单.");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        Logger.debug(f110789a, "addToBlacklist : 传入的列表为空 . ");
    }

    /* renamed from: a */
    public boolean m118052a(Object obj) {
        boolean zContains;
        synchronized (this.f110791c) {
            zContains = this.f110791c.contains(obj);
        }
        return zContains;
    }
}
