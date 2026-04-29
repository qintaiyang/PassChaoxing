package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParser;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29574b {

    /* renamed from: c */
    private static final String f111626c = "NBSAgent.LogTrackConfig";

    /* renamed from: d */
    private static final String f111627d = "logConfig";

    /* renamed from: e */
    private static final String f111628e = "logTrackS";

    /* renamed from: f */
    private static C29574b f111629f;

    /* renamed from: a */
    protected int f111630a = ((a.DEBUG.f111639e | a.INFO.f111639e) | a.WARM.f111639e) | a.ERROR.f111639e;

    /* renamed from: b */
    protected int f111631b = 10;

    /* renamed from: g */
    private String f111632g = "";

    /* renamed from: h */
    private String f111633h = m118920d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.c.b$a */
    public enum a {
        DEBUG(1),
        INFO(2),
        WARM(4),
        ERROR(8);


        /* renamed from: e */
        private int f111639e;

        /* renamed from: a */
        public int m118926a() {
            return this.f111639e;
        }

        a(int i11) {
            this.f111639e = i11;
        }
    }

    /* renamed from: a */
    public static C29574b m118919a() {
        return f111629f;
    }

    /* renamed from: b */
    public String m118922b() {
        return this.f111632g;
    }

    static {
        try {
            f111629f = new C29574b();
        } catch (Throwable th2) {
            Logger.debug(f111626c, "error init LogTrackConfig", th2);
        }
    }

    /* renamed from: d */
    private String m118920d() {
        try {
            String strM119662h = C29682ag.m119662h(16);
            String upperCase = C29682ag.m119619b(strM119662h.getBytes()).toUpperCase();
            if (!C29713x.m120074c(upperCase) && upperCase.length() == 32) {
                Logger.debug(f111626c, "randomString:" + strM119662h + ", hexString:" + upperCase);
                return upperCase;
            }
            Logger.error(f111626c, "error produceSk:" + upperCase);
            return "";
        } catch (Throwable th2) {
            Logger.debug(f111626c, "error produceSk", th2);
            return "";
        }
    }

    /* renamed from: a */
    public void m118921a(String str) {
        try {
            JsonObject jsonObject = (JsonObject) new JsonParser().parse(str);
            if (jsonObject.has(f111627d)) {
                JsonObject asJsonObject = jsonObject.get(f111627d).getAsJsonObject();
                asJsonObject.add(f111628e, new JsonPrimitive(this.f111633h));
                this.f111632g = asJsonObject.toString();
                m118923b(asJsonObject.toString());
            }
        } catch (Throwable th2) {
            Logger.warning(f111626c, "error getJSONObjectField:" + th2);
        }
    }

    /* renamed from: b */
    public void m118923b(String str) {
        try {
            Logger.debug(f111626c, "par log config is:" + str);
            JsonObject jsonObject = (JsonObject) new JsonParser().parse(str);
            this.f111630a = jsonObject.get("logLevel").getAsInt();
            this.f111631b = jsonObject.get("logCacheSize").getAsInt();
            this.f111633h = jsonObject.get(f111628e).getAsString();
        } catch (Throwable th2) {
            Logger.warning(f111626c, "error parseConfig:" + th2);
        }
    }

    /* renamed from: c */
    public String m118924c() {
        return this.f111633h;
    }

    private C29574b() {
    }
}
