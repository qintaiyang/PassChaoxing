package com.networkbench.agent.impl.harvest.type;

import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.networkbench.com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BaseHarvestable implements Harvestable {
    protected final Type GSON_STRING_MAP_TYPE = new TypeToken<Map>() { // from class: com.networkbench.agent.impl.harvest.type.BaseHarvestable.1
    }.getType();
    private final HarvestableType type;

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        return null;
    }

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        return null;
    }

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonPrimitive asJsonPrimitive() {
        return null;
    }

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonElement asJson() {
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0) {
            return asJsonObject();
        }
        if (iOrdinal == 1) {
            return asJsonArray();
        }
        if (iOrdinal != 2) {
            return null;
        }
        return asJsonPrimitive();
    }

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public HarvestableType getType() {
        return this.type;
    }

    public void notEmpty(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Missing Harvestable field.");
        }
    }

    public void notNull(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Null field in Harvestable object");
        }
    }

    public String optional(String str) {
        return str == null ? "" : str;
    }

    public BaseHarvestable(HarvestableType harvestableType) {
        this.type = harvestableType;
    }

    @Override // com.networkbench.agent.impl.harvest.type.Harvestable
    public String toJsonString() {
        return asJson().toString();
    }
}
