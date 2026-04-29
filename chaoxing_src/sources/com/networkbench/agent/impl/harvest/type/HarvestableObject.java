package com.networkbench.agent.impl.harvest.type;

import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonObject;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class HarvestableObject extends BaseHarvestable {
    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public abstract JsonObject asJsonObject();

    public HarvestableObject() {
        super(HarvestableType.OBJECT);
    }

    public static HarvestableObject fromMap(final Map<String, Object> map) {
        return new HarvestableObject() { // from class: com.networkbench.agent.impl.harvest.type.HarvestableObject.1
            @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
            public JsonObject asJsonObject() {
                return (JsonObject) new Gson().toJsonTree(map, this.GSON_STRING_MAP_TYPE);
            }
        };
    }

    public static HarvestableObject fromMapString(final Map<String, String> map) {
        return new HarvestableObject() { // from class: com.networkbench.agent.impl.harvest.type.HarvestableObject.2
            @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
            public JsonObject asJsonObject() {
                return (JsonObject) new Gson().toJsonTree(map, this.GSON_STRING_MAP_TYPE);
            }
        };
    }
}
