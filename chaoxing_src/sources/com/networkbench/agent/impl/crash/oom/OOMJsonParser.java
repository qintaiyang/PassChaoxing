package com.networkbench.agent.impl.crash.oom;

import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class OOMJsonParser {
    private static final String GC_ROOT_TIP = "GC Root: ";
    private static final String TAG = "NBSAgent.OOMJsonParser";
    public List<OOMClassInfo> classInfos;
    public List<OOMGCPath> gcPaths;
    public List<OOMLeakObject> leakObjects;
    public RunningInfo runningInfo;
    private Map<String, OOMGCPath> searchReference = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OOMClassInfo {
        public String className;
        public String instanceCount;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OOMGCPath {
        public String gcRoot;
        public int instanceCount;
        public String leakObjectId;
        public String leakReason;
        public List<OOMSinglePath> path;
        public List<OOMSinglePath> selfTracePath;
        public String signature;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OOMLeakObject {
        public String className;
        public String extDetail;
        public String objectId;
        public String size;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OOMSinglePath {
        public Set<String> childIds = new HashSet();
        public String declaredClass;
        public String reference;
        public String referenceId;
        public String referenceType;
        public int retainedHeapByteSize;
        public int retainedObjectCount;
        public int shallowSize;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RunningInfo {
        public String heapMetaData;
    }

    private String[] constructReference(OOMGCPath oOMGCPath) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<OOMSinglePath> it = oOMGCPath.selfTracePath.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OOMSinglePath next = it.next();
            if (!C29713x.m120074c(next.reference)) {
                sb2.append(next.reference);
                sb2.append("\n\t");
                break;
            }
        }
        oOMGCPath.path.listIterator();
        ListIterator<OOMSinglePath> listIterator = oOMGCPath.path.listIterator();
        while (listIterator.hasNext()) {
            listIterator.next();
        }
        String str = "";
        while (listIterator.hasPrevious()) {
            OOMSinglePath oOMSinglePathPrevious = listIterator.previous();
            if (!C29713x.m120074c(oOMSinglePathPrevious.reference)) {
                sb2.append(oOMSinglePathPrevious.reference);
                sb2.append("\n\t");
            }
            if (str.equals("") && isRealLeakClassName(oOMSinglePathPrevious.declaredClass, oOMSinglePathPrevious.reference)) {
                str = oOMSinglePathPrevious.declaredClass;
            }
        }
        return new String[]{sb2.toString(), str};
    }

    private String getStringValue(String str) {
        return str == null ? "" : str;
    }

    public JsonArray getBigObjectReference() {
        JsonArray jsonArray = new JsonArray();
        try {
            return new C29231a(Long.valueOf(this.runningInfo.heapMetaData).longValue(), this).m117397a();
        } catch (Throwable th2) {
            Logger.error(TAG, "error getBigDataReference", th2);
            return jsonArray;
        }
    }

    public JsonArray getLeakReferenceChain() {
        JsonArray jsonArray = new JsonArray();
        try {
            List<OOMGCPath> list = this.gcPaths;
            if (list != null && list.size() > 0) {
                for (OOMGCPath oOMGCPath : this.gcPaths) {
                    List<OOMSinglePath> list2 = oOMGCPath.path;
                    if (list2 != null && list2.size() > 0) {
                        JsonObject jsonObject = new JsonObject();
                        String[] strArrConstructReference = constructReference(oOMGCPath);
                        jsonObject.add("leakClass", new JsonPrimitive(strArrConstructReference[1]));
                        jsonObject.add("gcRoot", new JsonPrimitive(GC_ROOT_TIP + getStringValue(oOMGCPath.gcRoot)));
                        jsonObject.add("ref", new JsonPrimitive(strArrConstructReference[0]));
                        jsonArray.add(jsonObject);
                    }
                }
            }
            return jsonArray;
        } catch (Throwable th2) {
            Logger.error(TAG, "error getReferenceChain", th2);
            return jsonArray;
        }
    }

    public void setSearchReference() {
        List<OOMGCPath> list = this.gcPaths;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (OOMGCPath oOMGCPath : this.gcPaths) {
            this.searchReference.put(oOMGCPath.leakObjectId, oOMGCPath);
        }
    }

    private boolean isRealLeakClassName(String str, String str2) {
        if (C29713x.m120074c(str) || C29713x.m120074c(str2) || str.equals("java.lang.Object[]") || str.equals("java.util.ArrayList") || str2.equals("java.util.ArrayList.elementData") || str2.equals("java.lang.Object[]")) {
            return false;
        }
        return true;
    }
}
