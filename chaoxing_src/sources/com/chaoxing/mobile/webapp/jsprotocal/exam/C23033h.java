package com.chaoxing.mobile.webapp.jsprotocal.exam;

import ae.C0133a;
import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.exam.bean.LiveControlParams;
import com.chaoxing.mobile.exam.bean.LiveFunConfig;
import com.chaoxing.mobile.exam.live.ExamLiveManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EXAM_LIVE_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23033h extends AbstractC22898a {
    public C23033h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        LiveControlParams liveControlParams;
        LiveFunConfig funConfig;
        if (!TextUtils.isEmpty(value) && (liveControlParams = (LiveControlParams) C0133a.m637b(value, LiveControlParams.class)) != null && (funConfig = liveControlParams.getFunConfig()) != null && funConfig.getCloseLive() == 1) {
            ExamLiveManager.m47084l().m47101y();
            ExamLiveManager.m47084l().m47097u();
            ExamLiveManager.m47084l().m47092p(null);
        }
    }
}
