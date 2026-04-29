package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.harvest.type.MetricCategory;
import com.networkbench.agent.impl.util.C29682ag;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSObjectInstrumentation {
    private static final ArrayList<String> categoryParams = new ArrayList<>(Arrays.asList("category", MetricCategory.class.getName(), "JSON"));

    @NBSReplaceCallSite(scope = "org.json.JSONObject")
    public static String toString(JSONObject jSONObject) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "JSONObject#toString", categoryParams);
        String string = jSONObject.toString();
        NBSTraceEngine.exitMethod();
        return string;
    }

    public static JSONObject init(String str) throws JSONException {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "JSONObject#<init>", categoryParams);
            JSONObject jSONObject = new JSONObject(str);
            NBSTraceEngine.exitMethod();
            return jSONObject;
        } catch (JSONException e11) {
            NBSTraceEngine.exitMethod();
            throw e11;
        }
    }

    @NBSReplaceCallSite(scope = "org.json.JSONObject")
    public static String toString(JSONObject jSONObject, int i11) throws JSONException {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "JSONObject#toString", categoryParams);
        try {
            String string = jSONObject.toString(i11);
            NBSTraceEngine.exitMethod();
            return string;
        } catch (JSONException e11) {
            NBSTraceEngine.exitMethod();
            throw e11;
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m118545a() {
    }
}
