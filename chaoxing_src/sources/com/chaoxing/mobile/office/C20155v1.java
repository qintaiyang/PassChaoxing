package com.chaoxing.mobile.office;

import com.chaoxing.mobile.office.bean.LastPunchTimeEntity;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20155v1 {

    /* renamed from: b */
    public static volatile C20155v1 f73982b;

    /* renamed from: a */
    public final List<LastPunchTimeEntity> f73983a = new ArrayList();

    /* renamed from: a */
    public static C20155v1 m79548a() {
        if (C20086d1.m79258a(f73982b)) {
            synchronized (C20155v1.class) {
                try {
                    if (C20086d1.m79258a(f73982b)) {
                        f73982b = new C20155v1();
                    }
                } finally {
                }
            }
        }
        return f73982b;
    }

    /* renamed from: b */
    public long m79549b() {
        LastPunchTimeEntity lastPunchTimeEntity = new LastPunchTimeEntity(C39002a2.m159036a(), AccountManager.m97946E().m97969F().getPuid());
        Iterator<LastPunchTimeEntity> it = this.f73983a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LastPunchTimeEntity next = it.next();
            if (lastPunchTimeEntity.equals(next)) {
                lastPunchTimeEntity = next;
                break;
            }
        }
        return lastPunchTimeEntity.getTime();
    }

    /* renamed from: c */
    public void m79550c() {
        this.f73983a.clear();
        f73982b = null;
    }

    /* renamed from: d */
    public void m79551d(long clockDate) {
        LastPunchTimeEntity lastPunchTimeEntity = new LastPunchTimeEntity(C39002a2.m159036a(), AccountManager.m97946E().m97969F().getPuid());
        if (this.f73983a.contains(lastPunchTimeEntity)) {
            m79552e(lastPunchTimeEntity, clockDate);
        } else {
            lastPunchTimeEntity.setTime(clockDate);
            this.f73983a.add(lastPunchTimeEntity);
        }
    }

    /* renamed from: e */
    public void m79552e(LastPunchTimeEntity lastPunchTimeEntity, long clockDate) {
        for (LastPunchTimeEntity lastPunchTimeEntity2 : this.f73983a) {
            if (Objects.equals(lastPunchTimeEntity2, lastPunchTimeEntity)) {
                lastPunchTimeEntity2.setTime(clockDate);
                return;
            }
        }
    }
}
