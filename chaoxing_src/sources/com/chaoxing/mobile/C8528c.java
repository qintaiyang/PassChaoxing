package com.chaoxing.mobile;

import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.fanzhou.util.C26117w;
import java.util.List;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8528c {
    /* renamed from: b */
    public static void m32295b() {
        C40267b.m163477b(null, null, null, null, null, null);
        if (AccountManager.m97946E().m98018i0()) {
            Mirror mirror = AccountManager.m97946E().m97997T().getMirror();
            C40267b.m163478c(true, mirror.getCourseDomain(), mirror.getFanyaAppDomain(), mirror.getMoocDomain(), mirror.getPassport2Domain(), mirror.getStatisticalWebDomain(), mirror.getStudyStatisticalDomain());
        }
    }

    /* renamed from: c */
    public static void m32296c(String fid) {
        Mirror mirror;
        C40267b.m163477b(null, null, null, null, null, null);
        if (m32294a(fid) != null) {
            C40267b.m163478c(true, m32294a(fid).getCourseDomain(), m32294a(fid).getFanyaAppDomain(), m32294a(fid).getMoocDomain(), m32294a(fid).getPassport2Domain(), m32294a(fid).getStatisticalWebDomain(), m32294a(fid).getStudyStatisticalDomain());
        }
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos == null || unitConfigInfos.isEmpty()) {
            return;
        }
        for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
            if (C26117w.m106852d(fid, unitConfigInfo.getFid() + "") && (mirror = unitConfigInfo.getMirror()) != null) {
                C40267b.m163478c(true, mirror.getCourseDomain(), mirror.getFanyaAppDomain(), mirror.getMoocDomain(), mirror.getPassport2Domain(), mirror.getStatisticalWebDomain(), mirror.getStudyStatisticalDomain());
            }
        }
    }

    /* renamed from: a */
    public static Mirror m32294a(String fid) {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (C26117w.m106852d(fid, unitConfigInfo.getFid() + "")) {
                    return unitConfigInfo.getMirror();
                }
            }
            return null;
        }
        return null;
    }
}
