package com.chaoxing.study.screencast.websocket.message;

import com.google.gson.C26941k;
import com.google.gson.Gson;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TeachPlanBody extends WSBody {
    private TeachPlanData content;

    public TeachPlanBody(TeachPlanType teachPlanType) {
        this.cmd = "teachPlan";
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TeachPlanData implements Serializable {
        int tabPosition;
        String teachPlanId;
        String type;

        public TeachPlanData(int i11, String str, String str2) {
            this.tabPosition = i11;
            this.teachPlanId = str;
            this.type = str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TeachPlanType {
        CHANGE_TAB("changeTab");

        String value;

        TeachPlanType(String str) {
            this.value = str;
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.message.WSBody
    public C26941k json() {
        C26941k c26941k = new C26941k();
        c26941k.m108260G("cmd", this.cmd);
        c26941k.m108256B("content", new Gson().m107920K(this.content));
        return c26941k;
    }

    public TeachPlanBody(TeachPlanType teachPlanType, TeachPlanData teachPlanData) {
        this.cmd = "teachPlan";
        this.type = teachPlanType.value;
        this.content = teachPlanData;
    }
}
