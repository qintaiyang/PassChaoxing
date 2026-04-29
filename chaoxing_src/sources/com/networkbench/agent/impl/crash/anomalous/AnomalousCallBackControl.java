package com.networkbench.agent.impl.crash.anomalous;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.AnomalousData;
import com.networkbench.agent.impl.instrumentation.TingyunAnomalousDataFeedBack;
import com.networkbench.agent.impl.instrumentation.TingyunErrorIdGenerateBlock;
import com.networkbench.com.google.gson.JsonArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnomalousCallBackControl {
    public static final int ANR = 2;
    public static final int CRASH = 1;
    public static final int HTTPERROR = 4;
    public static final int PAGEKARTUN = 8;
    private TingyunAnomalousDataFeedBack customEventFeedBack;
    private TingyunErrorIdGenerateBlock errorIdGenerateBlock;
    private int type;

    public void answerAnomalousCallBack(int i11, JsonArray jsonArray, JsonArray jsonArray2, String str) {
        AnomalousData anomalousData = new AnomalousData();
        anomalousData.setType(i11);
        anomalousData.setThrowable(str);
        anomalousData.setStacktrace(jsonArray);
        anomalousData.setAllStacktrace(jsonArray2);
        anomalousData.setThreadId(Thread.currentThread().getId());
        anomalousData.setThreadName(Thread.currentThread().getName());
        anomalousData.setBuildId(NBSAgent.getBuildId());
        customEventFeedBack(anomalousData, i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl$a */
    public static class C29219a {

        /* renamed from: a */
        static final AnomalousCallBackControl f110201a = new AnomalousCallBackControl();

        private C29219a() {
        }
    }

    private boolean checkEvenCallBack(int i11) {
        return (i11 & this.type) != 0;
    }

    public static AnomalousCallBackControl getInstance() {
        return C29219a.f110201a;
    }

    public TingyunErrorIdGenerateBlock getErrorIdGenerateBlock() {
        return this.errorIdGenerateBlock;
    }

    public String getUuidCallBack() {
        return this.errorIdGenerateBlock.setErrorIdGenerateBlock();
    }

    public void setAnomalousDataFeedBack(int i11, TingyunAnomalousDataFeedBack tingyunAnomalousDataFeedBack) {
        this.customEventFeedBack = tingyunAnomalousDataFeedBack;
        this.type = i11;
    }

    public void setErrorIdGenerateBlock(TingyunErrorIdGenerateBlock tingyunErrorIdGenerateBlock) {
        this.errorIdGenerateBlock = tingyunErrorIdGenerateBlock;
    }

    public void customEventFeedBack(AnomalousData anomalousData, int i11) {
        if (checkEvenCallBack(i11)) {
            this.customEventFeedBack.dataTypeFeedBack(anomalousData);
        }
    }

    public void answerAnomalousCallBack(int i11, String str, JsonArray jsonArray, JsonArray jsonArray2) {
        AnomalousData anomalousData = new AnomalousData();
        anomalousData.setType(i11);
        anomalousData.setThrowable(str);
        anomalousData.setAllStacktrace(jsonArray);
        anomalousData.setThreadId(Thread.currentThread().getId());
        anomalousData.setThreadName(Thread.currentThread().getName());
        anomalousData.setBuildId(NBSAgent.getBuildId());
        anomalousData.setImageUuid(jsonArray2);
        customEventFeedBack(anomalousData, i11);
    }
}
