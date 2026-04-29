package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WritingHistory implements Serializable {
    private HashMap<String, String> options;
    private String type;

    public HashMap<String, String> getOptions() {
        return this.options;
    }

    public String getType() {
        return this.type;
    }

    public void setOptions(HashMap<String, String> map) {
        this.options = map;
    }

    public void setType(String str) {
        this.type = str;
    }
}
