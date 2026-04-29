package com.networkbench.agent.impl.session.screen;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p403h.p404a.C29392h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSScreenActionData extends HarvestableArray {
    private static final String TAG = "NBSAgent.NBSGestureDetector";
    String frameID;
    C29392h gesture;
    public float scale;

    private JsonArray getPathArray(ArrayList<NBSActionPath> arrayList) {
        JsonArray jsonArray = new JsonArray();
        Iterator<NBSActionPath> it = arrayList.iterator();
        while (it.hasNext()) {
            NBSActionPath next = it.next();
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("time", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119916e(next.time))));
            jsonObject.add("x", new JsonPrimitive((Number) Float.valueOf(next.f111887x * this.scale)));
            jsonObject.add("y", new JsonPrimitive((Number) Float.valueOf(next.f111888y * this.scale)));
            jsonArray.add(jsonObject);
        }
        return jsonArray;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        if (this.gesture != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("frameId", new JsonPrimitive(this.frameID));
            jsonObject.add("path", getPathArray(reTranslationScreenData(this.gesture)));
            jsonArray.add(jsonObject);
            for (int i11 = 0; i11 < this.gesture.f111021a.size(); i11++) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("frameId", new JsonPrimitive(this.frameID));
                jsonObject2.add("path", getPathArray(reTranslationScreenData(this.gesture.f111021a.poll())));
                jsonArray.add(jsonObject2);
            }
        }
        return jsonArray;
    }

    public ArrayList reTranslationScreenData(C29392h c29392h) {
        ArrayList arrayList = new ArrayList();
        if (c29392h != null) {
            LinkedList<NBSMotionEvent> linkedListM118320e = c29392h.m118320e();
            for (int i11 = 0; i11 < linkedListM118320e.size(); i11++) {
                arrayList.add(new NBSActionPath(linkedListM118320e.get(i11)));
            }
        }
        return arrayList;
    }

    public NBSScreenActionData(String str, C29392h c29392h) {
        this.frameID = str;
        this.gesture = c29392h;
    }
}
