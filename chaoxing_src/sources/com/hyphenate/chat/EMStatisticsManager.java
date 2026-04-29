package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMessageStatistics;
import com.hyphenate.chat.adapter.EMAStatisticsManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMStatisticsManager extends EMBase<EMAStatisticsManager> {
    EMClient mClient;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMSearchMessageDirect {
        SEND(0),
        RECEIVE(1),
        ALL(100);

        private final int index;

        public int getIndex() {
            return this.index;
        }

        EMSearchMessageDirect(int i11) {
            this.index = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMSearchMessageType {
        TXT(0),
        IMAGE(1),
        VIDEO(2),
        LOCATION(3),
        VOICE(4),
        FILE(5),
        CMD(6),
        CUSTOM(7),
        ALL(100);

        private final int index;

        public int getIndex() {
            return this.index;
        }

        EMSearchMessageType(int i11) {
            this.index = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getMessageCount(long j11, long j12, EMSearchMessageDirect eMSearchMessageDirect, EMSearchMessageType eMSearchMessageType) {
        return ((EMAStatisticsManager) this.emaObject).searchMsgStatisticsNumber(j11, j12, eMSearchMessageDirect.getIndex(), eMSearchMessageType.getIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getMessageSize(long j11, long j12, EMSearchMessageDirect eMSearchMessageDirect, EMSearchMessageType eMSearchMessageType) {
        return ((EMAStatisticsManager) this.emaObject).searchMsgStatisticsSize(j11, j12, eMSearchMessageDirect.getIndex(), eMSearchMessageType.getIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessageStatistics getMessageStatistics(String str) {
        EMAMessageStatistics msgStatistics = ((EMAStatisticsManager) this.emaObject).getMsgStatistics(str);
        if (msgStatistics != null) {
            return new EMMessageStatistics(msgStatistics);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean removeMessagesBeforeTime(long j11) {
        return ((EMAStatisticsManager) this.emaObject).removeMsgStatisticsBeforeTime(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMStatisticsManager(EMClient eMClient, EMAStatisticsManager eMAStatisticsManager) {
        this.emaObject = eMAStatisticsManager;
        this.mClient = eMClient;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
