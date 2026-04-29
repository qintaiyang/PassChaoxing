package com.networkbench.agent.impl.p377b;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.crash.C29225e;
import com.networkbench.agent.impl.crash.C29227g;
import com.networkbench.agent.impl.crash.NBSErrorEventType;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.ActionDatas;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p377b.p378a.C29131b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29141k extends HarvestableArray {

    /* renamed from: h */
    private static final String f109917h = "NBSAgent.ANR.NBSStackService";

    /* renamed from: m */
    private static InterfaceC29242e f109918m = C29243f.m117462a();

    /* renamed from: q */
    private static String f109919q = "android.os.MessageQueue.nativePollOnce";

    /* renamed from: r */
    private static final String[] f109920r = {"Permission", AttributionReporter.SYSTEM_PERMISSION, "postFrameCallback", "uncaughtException"};

    /* renamed from: a */
    public String f109921a;

    /* renamed from: d */
    public List<C29131b> f109924d;

    /* renamed from: g */
    Map<Thread, StackTraceElement[]> f109927g;

    /* renamed from: i */
    private long f109928i;

    /* renamed from: j */
    private int f109929j;

    /* renamed from: t */
    private Map f109936t;

    /* renamed from: b */
    public int f109922b = 1;

    /* renamed from: k */
    private SecureRandom f109930k = C29682ag.m119599a();

    /* renamed from: l */
    private String f109931l = null;

    /* renamed from: p */
    private String f109934p = "";

    /* renamed from: e */
    public String f109925e = "ANR";

    /* renamed from: f */
    public String f109926f = "Dear developer,a slowly operation is blocking the main thread.";

    /* renamed from: s */
    private String f109935s = "";

    /* renamed from: c */
    public C29142l<String> f109923c = new C29142l<>();

    /* renamed from: n */
    private String f109932n = ScreenNameManager.getCurrentScreenName();

    /* renamed from: o */
    private HashMap<String, JsonObject> f109933o = new HashMap<>();

    /* renamed from: a */
    public void m117002a() {
        this.f109931l = m116999l();
    }

    /* renamed from: b */
    public HashMap<String, JsonObject> m117005b() {
        return this.f109933o;
    }

    /* renamed from: c */
    public String m117007c() {
        return this.f109934p;
    }

    /* renamed from: b */
    private boolean m116995b(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(f109919q) || str.startsWith("sun.misc.Unsafe.park");
    }

    /* renamed from: c */
    private boolean m116996c(String str) {
        if (str != null) {
            for (String str2 : f109920r) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @RequiresApi(api = 3)
    /* renamed from: j */
    private JsonArray m116997j() {
        JsonArray jsonArray = new JsonArray();
        if (C29705p.m119822v().m119866aC() == -1) {
            Iterator<String> it = this.f109923c.iterator();
            while (it.hasNext()) {
                String next = it.next();
                JsonArray jsonArray2 = new JsonArray();
                jsonArray2.add(new JsonPrimitive((Number) Long.valueOf(Looper.getMainLooper().getThread().getId())));
                jsonArray2.add(new JsonPrimitive(Looper.getMainLooper().getThread().getName()));
                jsonArray2.add(new JsonPrimitive(next));
                jsonArray.add(jsonArray2);
            }
            Logger.debug(f109917h, "NBSBlockInfo  stackTraces size : " + this.f109924d.size());
        }
        return jsonArray;
    }

    @RequiresApi(api = 16)
    /* renamed from: l */
    private String m116999l() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("pu", (Number) 0);
        jsonObject.addProperty("ppu", (Number) 0);
        if (C29705p.m119822v().m119844V()) {
            C29220b.m117297a(C29705p.m119822v().m119833K(), jsonObject);
            jsonObject.addProperty("sp_free", C29220b.m117298b());
        } else {
            jsonObject.addProperty("mem", Long.valueOf(C29220b.m117308i(C29705p.m119822v().m119833K())));
            jsonObject.addProperty("sp", Long.valueOf(C29220b.m117301c()));
        }
        JsonObject jsonObjectM117356a = C29225e.m117356a();
        f109918m.mo117454a("cust is" + jsonObjectM117356a.toString());
        jsonObject.add("cust", jsonObjectM117356a);
        jsonObject.add("tr", C29682ag.m119628c());
        jsonObject.add(HiAnalyticsConstant.Direction.REQUEST, m117012h());
        return jsonObject.toString();
    }

    /* renamed from: a */
    public void m117003a(String str) {
        this.f109934p = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    @RequiresApi(api = 3)
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(TimeUnit.SECONDS.convert(this.f109928i, TimeUnit.MILLISECONDS)))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(m116998k()))));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(C29682ag.m119656g())));
        jsonArray.add(new JsonPrimitive(this.f109925e));
        String str = this.f109932n;
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        jsonArray.add(new JsonPrimitive(this.f109926f));
        jsonArray.add(m116997j());
        String str2 = this.f109932n;
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        jsonArray.add(new JsonPrimitive(this.f109934p));
        jsonArray.add(new JsonPrimitive(this.f109921a));
        jsonArray.add(C29709t.m120056g(C29705p.m119822v().m119833K()));
        jsonArray.add(C29709t.m120032a());
        String str3 = this.f109931l;
        if (str3 == null) {
            str3 = "";
        }
        jsonArray.add(new JsonPrimitive(str3));
        jsonArray.add(new JsonPrimitive(""));
        jsonArray.add(null);
        HashMap<String, JsonObject> map = this.f109933o;
        if (map != null) {
            jsonArray.add(C29682ag.m119629c((Map<String, JsonObject>) map));
        } else {
            jsonArray.add(new JsonObject());
        }
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive(this.f109935s));
            C29250a c29250a = new C29250a(C29705p.m119822v(), NBSBitmapBeansControl.getInstance().getSessionId());
            c29250a.m117543a().add("anr_type", new JsonPrimitive((Number) Integer.valueOf(this.f109922b)));
            c29250a.m117543a().add("anr_duration", new JsonPrimitive((Number) Integer.valueOf(C29682ag.m119660h())));
            c29250a.m117543a().add("anr_stack_interval", new JsonPrimitive((Number) Integer.valueOf(C29705p.m119822v().m119866aC())));
            jsonArray.add(new JsonPrimitive(c29250a.asJsonObject().toString()));
            if (C29705p.m119822v().m119866aC() != -1) {
                jsonArray.add(new JsonPrimitive(m117000a(this.f109924d, this.f109929j).toString()));
            }
        }
        return jsonArray;
    }

    /* renamed from: d */
    public JsonArray m117008d() {
        JsonArray jsonArray = new JsonArray();
        List<C29131b> list = this.f109924d;
        if (list != null && list.size() > 0) {
            C29131b c29131b = this.f109924d.get(r1.size() - 1);
            if (c29131b != null) {
                String string = m116994a(this.f109929j, c29131b.m116945a(), 0).toString();
                JsonArray jsonArray2 = new JsonArray();
                jsonArray2.add(new JsonPrimitive((Number) Long.valueOf(Looper.getMainLooper().getThread().getId())));
                jsonArray2.add(new JsonPrimitive(Looper.getMainLooper().getThread().getName()));
                if (string == null) {
                    string = "";
                }
                jsonArray2.add(new JsonPrimitive(string));
                jsonArray.add(jsonArray2);
            }
        }
        return jsonArray;
    }

    /* renamed from: e */
    public String m117009e() {
        return this.f109928i + "";
    }

    /* renamed from: f */
    public boolean m117010f() {
        C29142l<String> c29142l = this.f109923c;
        if (c29142l == null || c29142l.size() <= 1) {
            return false;
        }
        Iterator<String> it = this.f109923c.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null) {
                if (m116996c(next)) {
                    return false;
                }
                if (next.contains("com.networkbench.agent") && this.f109923c.size() == 1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: g */
    public void m117011g() {
        Iterator<C29131b> it = this.f109924d.iterator();
        while (it.hasNext()) {
            StackTraceElement[] stackTraceElementArrM116945a = it.next().m116945a();
            if (stackTraceElementArrM116945a.length <= 0 || !m116995b(stackTraceElementArrM116945a[0].toString())) {
                String string = m116994a(this.f109929j, stackTraceElementArrM116945a, 0).toString();
                if (!TextUtils.isEmpty(string)) {
                    this.f109923c.m117014a(string);
                }
            }
        }
    }

    /* renamed from: h */
    public JsonArray m117012h() {
        JsonArray jsonArray = new JsonArray();
        ActionDatas actionDatas = Harvest.getInstance().getHarvestData().getActionDatas();
        int anrAction = HarvestConfiguration.getDefaultHarvestConfiguration().getAnrAction();
        if (anrAction != -1) {
            for (ActionData actionData : actionDatas.getActionDatas()) {
                if (actionData.getTimestamp().longValue() > this.f109928i && (anrAction == 0 || anrAction > jsonArray.size())) {
                    JsonArray jsonArrayAsJsonArray = new C29138h(actionData, this.f109928i, actionData.getTimestamp().longValue()).asJsonArray();
                    if (jsonArrayAsJsonArray != null) {
                        jsonArray.add(jsonArrayAsJsonArray);
                    }
                }
            }
        }
        return jsonArray;
    }

    public C29141k(long j11) throws C29693d {
        this.f109929j = 100;
        this.f109928i = j11;
        int stackDepth = Harvest.getInstance().getConfiguration().getStackDepth();
        this.f109929j = stackDepth;
        if (stackDepth == 0) {
            this.f109929j = 100;
        }
    }

    /* renamed from: a */
    private StringBuilder m116994a(int i11, StackTraceElement[] stackTraceElementArr, int i12) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 0 || stackTraceElementArr == null || stackTraceElementArr.length == 0 || i12 >= stackTraceElementArr.length) {
            f109918m.mo117454a("anr getShortStackTrace failed");
            return sb2;
        }
        int i13 = 0;
        while (true) {
            if (i12 >= stackTraceElementArr.length) {
                break;
            }
            if (i13 >= i11) {
                if (!TextUtils.isEmpty(sb2)) {
                    sb2.append("\t...");
                    sb2.append(stackTraceElementArr.length - i12);
                    sb2.append(" more");
                    return sb2;
                }
            } else {
                i13++;
                if (!stackTraceElementArr[i12].toString().startsWith("java.")) {
                    sb2.append("\tat " + stackTraceElementArr[i12] + "\n");
                }
                i12++;
            }
        }
        return sb2;
    }

    /* renamed from: k */
    private long m116998k() {
        long jM119841S = C29705p.m119822v().m119841S();
        if (jM119841S <= 0) {
            return this.f109928i;
        }
        return jM119841S;
    }

    /* renamed from: i */
    public void m117013i() {
        this.f109935s = C29705p.m119822v().m119912d(System.currentTimeMillis());
        C29227g.m117360a().m117370a(NBSErrorEventType.anr, this.f109935s);
    }

    /* renamed from: b */
    public void m117006b(Map<Thread, StackTraceElement[]> map) {
        this.f109927g = map;
    }

    /* renamed from: a */
    public void m117004a(Map map) {
        this.f109936t = map;
    }

    /* renamed from: a */
    public JsonArray m117000a(List<C29131b> list, int i11) {
        JsonArray jsonArray = new JsonArray();
        if (list != null) {
            try {
                if (list.size() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JsonArray jsonArrayM117001a = m117001a(list.get(0).m116945a(), i11);
                    if (list.size() == 1) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.add("count", new JsonPrimitive((Number) 1));
                        jsonObject.add("stack", jsonArrayM117001a);
                        jsonArray.add(jsonObject);
                        return jsonArray;
                    }
                    linkedHashMap.put(jsonArrayM117001a, 1);
                    for (int i12 = 1; i12 < list.size(); i12++) {
                        JsonArray jsonArrayM117001a2 = m117001a(list.get(i12).m116945a(), i11);
                        if (linkedHashMap.containsKey(jsonArrayM117001a2)) {
                            linkedHashMap.put(jsonArrayM117001a2, Integer.valueOf(((Integer) linkedHashMap.get(jsonArrayM117001a2)).intValue() + 1));
                        } else {
                            linkedHashMap.put(jsonArrayM117001a2, 1);
                        }
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        JsonObject jsonObject2 = new JsonObject();
                        Integer num = (Integer) entry.getValue();
                        num.intValue();
                        jsonObject2.add("count", new JsonPrimitive((Number) num));
                        jsonObject2.add("stack", (JsonArray) entry.getKey());
                        jsonArray.add(jsonObject2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jsonArray;
    }

    /* renamed from: a */
    public JsonArray m117001a(StackTraceElement[] stackTraceElementArr, int i11) {
        JsonArray jsonArray = new JsonArray();
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            int i12 = 1;
            for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
                i12++;
                jsonArray.add(new JsonPrimitive(stackTraceElementArr[length].toString()));
                if (i12 > i11) {
                    jsonArray.add(new JsonPrimitive("... more"));
                    return jsonArray;
                }
            }
        }
        return jsonArray;
    }
}
