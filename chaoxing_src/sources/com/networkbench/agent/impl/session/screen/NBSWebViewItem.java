package com.networkbench.agent.impl.session.screen;

import com.chaoxing.fanya.common.model.StudyStatistics;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebViewItem extends HarvestableObject {
    private int webviewHeight;
    private String webviewId;
    private int webviewLeft;
    private int webviewTop;
    private int webviewWidth;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        String str = this.webviewId;
        if (str == null) {
            str = "";
        }
        jsonObject.add("id", new JsonPrimitive(str));
        jsonObject.add("width", new JsonPrimitive((Number) Integer.valueOf(this.webviewWidth)));
        jsonObject.add("height", new JsonPrimitive((Number) Integer.valueOf(this.webviewHeight)));
        jsonObject.add(StudyStatistics.LEFT, new JsonPrimitive((Number) Integer.valueOf(this.webviewLeft)));
        jsonObject.add("top", new JsonPrimitive((Number) Integer.valueOf(this.webviewTop)));
        return jsonObject;
    }

    public NBSWebViewItem(String str, int i11, int i12, int i13, int i14) {
        this.webviewId = str;
        this.webviewWidth = i11;
        this.webviewHeight = i12;
        this.webviewLeft = i13;
        this.webviewTop = i14;
    }
}
