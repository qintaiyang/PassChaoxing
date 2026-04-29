package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAPresence;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPresence extends EMBase<EMAPresence> {
    /* JADX WARN: Multi-variable type inference failed */
    public long getExpiryTime() {
        return ((EMAPresence) this.emaObject).getExpiryTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getExt() {
        return ((EMAPresence) this.emaObject).getExt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getLatestTime() {
        return ((EMAPresence) this.emaObject).getLatestTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getPublisher() {
        return ((EMAPresence) this.emaObject).getPublisher();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, Integer> getStatusList() {
        return ((EMAPresence) this.emaObject).getStatusList();
    }

    public String toString() {
        return "EMPresence{ \n publisher=" + getPublisher() + "，\n ext=" + getExt() + "，\n latesttime=" + getLatestTime() + "，\n expirytime=" + getExpiryTime() + "，\n statusList=" + getStatuListString(getStatusList()) + " }";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMPresence(EMAPresence eMAPresence) {
        this.emaObject = eMAPresence;
    }

    private String getStatuListString(Map<String, Integer> map) {
        String str = "";
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            str = str + "platform=" + entry.getKey() + ",value=" + entry.getValue() + "\n";
        }
        return str;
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
