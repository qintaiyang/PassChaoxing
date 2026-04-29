package com.chaoxing.study.screencast.websocket.message;

import com.chaoxing.fanya.common.model.StudyStatistics;
import com.google.gson.C26941k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpotLightBody extends WSBody {
    private double left;

    /* renamed from: top, reason: collision with root package name */
    private double f152698top;

    public SpotLightBody(SpotType spotType) {
        this.cmd = "spotLight";
        this.type = spotType.value;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SpotType {
        START("start"),
        MOVE("move"),
        END("end");

        String value;

        SpotType(String str) {
            this.value = str;
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.message.WSBody
    public C26941k json() {
        C26941k c26941k = new C26941k();
        c26941k.m108260G("cmd", this.cmd);
        c26941k.m108260G("type", this.type);
        if (SpotType.MOVE.value.equals(this.type)) {
            c26941k.m108259F(StudyStatistics.LEFT, Double.valueOf(this.left));
            c26941k.m108259F("top", Double.valueOf(this.f152698top));
        }
        return c26941k;
    }

    public SpotLightBody(SpotType spotType, double d11, double d12) {
        this.cmd = "spotLight";
        this.type = spotType.value;
        this.left = d11;
        this.f152698top = d12;
    }
}
