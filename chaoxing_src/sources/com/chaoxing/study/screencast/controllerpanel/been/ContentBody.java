package com.chaoxing.study.screencast.controllerpanel.been;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContentBody implements Serializable {
    private int opt;
    private long time;
    private int type = Type.AUDIO.value;
    private List<String> urls;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OptType {
        CLOSE,
        START,
        PLAY_PAUSE,
        DRAG,
        ADDVOLUME,
        DECVOLUME
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        AUDIO(4);

        int value;

        Type(int i11) {
            this.value = i11;
        }
    }

    public int getOpt() {
        return this.opt;
    }

    public long getTime() {
        return this.time;
    }

    public int getType() {
        return this.type;
    }

    public List<String> getUrls() {
        return this.urls;
    }

    public void setOpt(int i11) {
        this.opt = i11;
    }

    public void setTime(long j11) {
        this.time = j11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setUrls(List<String> list) {
        this.urls = list;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.type);
            jSONObject.put("opt", this.opt);
            if (this.opt == OptType.START.ordinal()) {
                jSONObject.put("urls", new JSONArray((Collection) this.urls));
                return jSONObject;
            }
            if (this.opt == OptType.DRAG.ordinal()) {
                jSONObject.put("time", this.time);
            }
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    public ContentBody(int i11) {
        this.opt = i11;
    }
}
