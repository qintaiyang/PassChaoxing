package com.chaoxing.reader.pdz;

import cr.C32293b;
import p929rq.C39596d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23800b {
    /* renamed from: a */
    public static CReadRecord m96452a(String ssid) throws Throwable {
        C39596d c39596dM131634f = new C32293b().m131634f(ssid);
        if (c39596dM131634f == null) {
            return null;
        }
        CReadRecord cReadRecord = new CReadRecord();
        cReadRecord.setSsid(ssid);
        cReadRecord.setPageNo(c39596dM131634f.m160653b());
        cReadRecord.setPageType(c39596dM131634f.m160654c());
        cReadRecord.setLastReadTime(Math.max(c39596dM131634f.m160652a(), c39596dM131634f.m160658g()));
        return cReadRecord;
    }
}
