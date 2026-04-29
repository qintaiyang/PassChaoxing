package com.chaoxing.study.screencast.websocket.message;

import com.google.gson.C26941k;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class WSBody<T> implements Serializable {
    protected static final String LASER_PAINTER = "laserPPT";
    protected static final String SPOT_LIGHT = "spotLight";
    protected static final String TEACH_PLAN_CHANGE_TAG = "teachPlan";
    protected String cmd;
    private T content;
    protected String type;

    public abstract C26941k json();
}
