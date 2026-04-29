package com.chaoxing.mobile.live;

import com.ndk.cxim.CXIMMessage;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatMessage implements Serializable {
    private CXIMMessage cximMessage;
    private boolean isShowTime = false;
    private boolean firstTimeToday = false;

    public CXIMMessage getCximMessage() {
        return this.cximMessage;
    }

    public boolean isFirstTimeToday() {
        return this.firstTimeToday;
    }

    public boolean isShowTime() {
        return this.isShowTime;
    }

    public void setCximMessage(CXIMMessage cximMessage) {
        this.cximMessage = cximMessage;
    }

    public void setFirstTimeToday(boolean firstTimeToday) {
        this.firstTimeToday = firstTimeToday;
    }

    public void setShowTime(boolean showTime) {
        this.isShowTime = showTime;
    }
}
