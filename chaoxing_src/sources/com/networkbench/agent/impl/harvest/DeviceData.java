package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DeviceData extends HarvestableArray {
    private static final InterfaceC29242e log = C29243f.m117462a();
    public static String oldUserId;
    public static String userId;
    private String carrier = "";
    private int connectType = 0;
    private String netwrokType = "";
    private double latitude = 0.0d;
    private double longitude = 0.0d;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.carrier));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.connectType)));
        jsonArray.add(new JsonPrimitive(this.netwrokType));
        setLocation();
        jsonArray.add(new JsonPrimitive((Number) Double.valueOf(this.latitude)));
        jsonArray.add(new JsonPrimitive((Number) Double.valueOf(this.longitude)));
        jsonArray.add(new JsonPrimitive(processUserId()));
        return jsonArray;
    }

    public String formatStringInfo() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("carrier", new JsonPrimitive(this.carrier));
        jsonObject.add("connect_type", new JsonPrimitive((Number) Integer.valueOf(this.connectType)));
        jsonObject.add(C30777bt.f117943T, new JsonPrimitive(this.netwrokType));
        setLocation();
        jsonObject.add("latitude", new JsonPrimitive((Number) Double.valueOf(this.latitude)));
        jsonObject.add("longitude", new JsonPrimitive((Number) Double.valueOf(this.longitude)));
        jsonObject.add("user_id", new JsonPrimitive(processUserId()));
        return "common" + jsonObject.toString();
    }

    public String getCarrier() {
        return this.carrier;
    }

    public int getConnectType() {
        return this.connectType;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getNetwrokType() {
        return this.netwrokType;
    }

    public void setCarrier(String str) {
        this.carrier = str;
    }

    public void setConnectType(int i11) {
        this.connectType = i11;
    }

    public void setLatitude(double d11) {
        this.latitude = d11;
    }

    public void setLongitude(double d11) {
        this.longitude = d11;
    }

    public void setNetwrokType(String str) {
        this.netwrokType = str;
    }

    private boolean isSame() {
        if (C29705p.m119822v().m119974u().equals(oldUserId)) {
            return true;
        }
        return false;
    }

    private String processUserId() {
        String strM119974u = C29705p.m119822v().m119974u();
        userId = strM119974u;
        if (strM119974u == null) {
            return "";
        }
        return strM119974u;
    }

    private void setLocation() {
        if (C29705p.m119822v().m119967r() != null) {
            try {
                this.latitude = C29705p.m119822v().m119967r().m119985a();
                this.longitude = C29705p.m119822v().m119967r().m119987b();
            } catch (Exception e11) {
                log.mo117455a("location is not null,but getLatitude() or getLongtitude() occur an error ", e11);
            }
        }
    }
}
