package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import com.chaoxing.mobile.course.bean.MissionLibListData;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11574e0 {
    /* renamed from: a */
    public Result m44450a(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        MissionLibListData missionLibListData = (MissionLibListData) C0133a.m637b(rawData, MissionLibListData.class);
        if (missionLibListData.getResult() == 1) {
            result.setData(missionLibListData);
            result.setStatus(1);
            return result;
        }
        String msg = missionLibListData.getMsg();
        result.setStatus(0);
        if (C26117w.m106865q(msg)) {
            msg = "数据出错了。。。";
        }
        result.setMessage(msg);
        return result;
    }
}
