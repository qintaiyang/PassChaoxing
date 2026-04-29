package com.networkbench.agent.impl.crash.oom;

import com.networkbench.agent.impl.crash.oom.OOMJsonParser;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.networkbench.com.google.gson.reflect.TypeToken;
import io.noties.markwon.image.C34306j;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29231a {

    /* renamed from: a */
    protected static int f110264a = 262144;

    /* renamed from: d */
    private static String f110265d = "NBSAgent.OOMBigObjectPathCalc";

    /* renamed from: e */
    private static final int f110266e = 10;

    /* renamed from: f */
    private long f110269f;

    /* renamed from: g */
    private OOMJsonParser f110270g;

    /* renamed from: c */
    protected Set<String> f110268c = new HashSet();

    /* renamed from: b */
    protected Map<String, OOMJsonParser.OOMSinglePath> f110267b = new HashMap();

    /* renamed from: a */
    private void m117393a(int i11, String str) {
        if (i11 < f110264a) {
            Logger.debug(f110265d, "root paths not add referenceId, threshold is small than default");
            return;
        }
        Logger.debug(f110265d, "root paths add referenceId:" + str);
        this.f110268c.add(str);
    }

    /* renamed from: b */
    private void m117396b() {
        List<OOMJsonParser.OOMGCPath> list = this.f110270g.gcPaths;
        if (list == null) {
            return;
        }
        for (OOMJsonParser.OOMGCPath oOMGCPath : list) {
            oOMGCPath.path.listIterator();
            ListIterator<OOMJsonParser.OOMSinglePath> listIterator = oOMGCPath.path.listIterator();
            while (listIterator.hasNext()) {
                listIterator.next();
            }
            boolean z11 = false;
            String str = "";
            int i11 = 0;
            while (listIterator.hasPrevious()) {
                OOMJsonParser.OOMSinglePath oOMSinglePathPrevious = listIterator.previous();
                if (!this.f110267b.containsKey(oOMSinglePathPrevious.referenceId)) {
                    this.f110267b.put(oOMSinglePathPrevious.referenceId, oOMSinglePathPrevious);
                }
                if (!C29713x.m120074c(str)) {
                    OOMJsonParser.OOMSinglePath oOMSinglePath = this.f110267b.get(oOMSinglePathPrevious.referenceId);
                    if (oOMSinglePath != null) {
                        oOMSinglePath.childIds.add(str);
                    } else {
                        Logger.warning(f110265d, "value is null, please check");
                    }
                }
                if (i11 > oOMSinglePathPrevious.retainedHeapByteSize && !z11) {
                    Logger.debug(f110265d, "found wrong retainedsize, add referenceId:" + oOMSinglePathPrevious.referenceId);
                    m117393a(i11, str);
                    z11 = true;
                }
                i11 = oOMSinglePathPrevious.retainedHeapByteSize;
                str = oOMSinglePathPrevious.referenceId;
            }
            if (!z11) {
                m117393a(i11, str);
            }
            for (OOMJsonParser.OOMSinglePath oOMSinglePath2 : oOMGCPath.selfTracePath) {
                if (!this.f110267b.containsKey(oOMSinglePath2.referenceId)) {
                    this.f110267b.put(oOMSinglePath2.referenceId, oOMSinglePath2);
                }
                List<OOMJsonParser.OOMSinglePath> list2 = oOMGCPath.path;
                if (list2 != null && list2.size() > 0) {
                    List<OOMJsonParser.OOMSinglePath> list3 = oOMGCPath.path;
                    OOMJsonParser.OOMSinglePath oOMSinglePath3 = list3.get(list3.size() - 1);
                    if (oOMSinglePath3 != null) {
                        OOMJsonParser.OOMSinglePath oOMSinglePath4 = this.f110267b.get(oOMSinglePath3.referenceId);
                        if (oOMSinglePath4 != null) {
                            oOMSinglePath4.childIds.add(oOMSinglePath2.referenceId);
                        } else {
                            Logger.warning(f110265d, "parent is null, please check");
                        }
                    }
                }
            }
        }
    }

    public C29231a(long j11, OOMJsonParser oOMJsonParser) {
        this.f110269f = j11;
        this.f110270g = oOMJsonParser;
        m117396b();
    }

    /* renamed from: a */
    private boolean m117394a(String str, boolean z11) {
        if (str.contains("contextClassLoader") || str.contains("runtimeInternalObjects")) {
            return true;
        }
        return z11 && str.equals("java.lang.Object[]");
    }

    /* renamed from: a */
    public JsonArray m117397a() {
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = this.f110268c.iterator();
        while (it.hasNext()) {
            jsonArray.add(m117399a(it.next()));
        }
        for (OOMJsonParser.OOMLeakObject oOMLeakObject : this.f110270g.leakObjects) {
            if (!this.f110267b.containsKey(oOMLeakObject.objectId)) {
                jsonArray.add(m117391a(oOMLeakObject));
            }
        }
        return m117392a(jsonArray);
    }

    /* renamed from: a */
    private JsonArray m117392a(JsonArray jsonArray) {
        List list = (List) new Gson().fromJson(jsonArray, new TypeToken<List<JsonArray>>() { // from class: com.networkbench.agent.impl.crash.oom.a.1
        }.getType());
        JsonArray[] jsonArrayArr = (JsonArray[]) list.toArray(new JsonArray[0]);
        Arrays.sort(jsonArrayArr, new Comparator<JsonArray>() { // from class: com.networkbench.agent.impl.crash.oom.a.2
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(JsonArray jsonArray2, JsonArray jsonArray3) {
                return Float.valueOf(jsonArray3.get(4).getAsString().replaceAll(C34306j.f129810a, "")).compareTo(Float.valueOf(jsonArray2.get(4).getAsString().replaceAll(C34306j.f129810a, "")));
            }
        });
        JsonArray jsonArray2 = new JsonArray();
        for (int i11 = 0; i11 < jsonArrayArr.length; i11++) {
            if (i11 < 10) {
                jsonArray2.add(jsonArrayArr[i11]);
            }
        }
        return jsonArray2;
    }

    /* renamed from: a */
    public JsonArray m117399a(String str) {
        JsonArray jsonArrayM117398a = m117398a(this.f110267b.get(str));
        Set<String> set = this.f110267b.get(str).childIds;
        if (set.size() == 0) {
            jsonArrayM117398a.add(new JsonArray());
            return jsonArrayM117398a;
        }
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            jsonArray.add(m117399a(it.next()));
        }
        jsonArrayM117398a.add(m117392a(jsonArray));
        return jsonArrayM117398a;
    }

    /* renamed from: b */
    private String m117395b(OOMJsonParser.OOMSinglePath oOMSinglePath) {
        if (!C29713x.m120074c(oOMSinglePath.declaredClass)) {
            return oOMSinglePath.declaredClass + " @ " + oOMSinglePath.referenceId;
        }
        if (oOMSinglePath.reference.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(oOMSinglePath.reference.substring(0, r1.length() - 2));
            sb2.append("[");
            sb2.append(oOMSinglePath.retainedHeapByteSize);
            sb2.append("] @ ");
            sb2.append(oOMSinglePath.referenceId);
            return sb2.toString();
        }
        return oOMSinglePath.reference + " @ " + oOMSinglePath.referenceId;
    }

    /* renamed from: a */
    public JsonArray m117398a(OOMJsonParser.OOMSinglePath oOMSinglePath) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(m117395b(oOMSinglePath)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(oOMSinglePath.retainedObjectCount)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(oOMSinglePath.shallowSize)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(oOMSinglePath.retainedHeapByteSize)));
        jsonArray.add(new JsonPrimitive(m117400a(oOMSinglePath.retainedHeapByteSize)));
        return jsonArray;
    }

    /* renamed from: a */
    private JsonArray m117391a(OOMJsonParser.OOMLeakObject oOMLeakObject) throws NumberFormatException {
        int i11;
        try {
            i11 = Integer.parseInt(oOMLeakObject.size);
        } catch (NumberFormatException unused) {
            i11 = 0;
        }
        String str = oOMLeakObject.className;
        if (i11 > 0 && str.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            str = oOMLeakObject.className.substring(0, str.length() - 1) + oOMLeakObject.size + "]";
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(str + " @ " + oOMLeakObject.objectId));
        jsonArray.add(new JsonPrimitive((Number) 1));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(i11)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(i11)));
        jsonArray.add(new JsonPrimitive(m117400a(i11)));
        jsonArray.add(new JsonArray());
        return jsonArray;
    }

    /* renamed from: a */
    public String m117400a(int i11) {
        long j11 = this.f110269f;
        return j11 <= ((long) i11) ? "0.00%" : String.format("%.2f%%", Float.valueOf((i11 / j11) * 100.0f));
    }
}
