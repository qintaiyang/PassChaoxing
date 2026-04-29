package com.chaoxing.study.screencast.controllerpanel.been;

import java.io.Serializable;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PanelBody implements Serializable {
    protected static final String RESOURCE_TOSCREEN = "resourceToScreen";
    private String cmd = RESOURCE_TOSCREEN;
    private ContentBody content;

    public String getCmd() {
        return this.cmd;
    }

    public ContentBody getContent() {
        return this.content;
    }

    public JSONObject json() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cmd", this.cmd);
            jSONObject.put("content", this.content.toJson());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setContent(ContentBody contentBody) {
        this.content = contentBody;
    }

    public PanelBody(ContentBody contentBody) {
        this.content = contentBody;
    }
}
