package com.chaoxing.mobile.resource;

import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21081a0 {
    /* renamed from: c */
    public static boolean m83143c(String type, List<String> supports) {
        if (supports == null) {
            return true;
        }
        Iterator<String> it = supports.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(type, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Resource m83142b() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(C6759c.m24571b(C8207R.string.note_root));
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: f */
    public static Resource m83146f(String json) {
        try {
            JSONObject jSONObject = new JSONObject(json);
            Resource resource = new Resource();
            resource.setCataid(jSONObject.optString("cataid"));
            resource.setCataName(jSONObject.optString("cataName"));
            resource.setKey(jSONObject.optString("key"));
            resource.setCfid(jSONObject.optLong("cfid"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject != null) {
                resource.setContent(jSONObjectOptJSONObject.toString());
            }
            resource.setTopsign(jSONObject.optInt("topsign"));
            resource.setOrder(jSONObject.optInt(C35196j.f132968h));
            return resource;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static FolderInfo m83141a(Resource resource) {
        return (FolderInfo) resource.getContents();
    }

    /* renamed from: d */
    public static boolean m83144d(Resource resource, List<String> supportsExpName) {
        if (C26117w.m106852d(resource.getCataid(), "100000019")) {
            return m83145e(((YunPan) ResourceClassBridge.m82675A(resource)).getSuffix(), supportsExpName);
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m83145e(String expName, List<String> supportsExpName) {
        if (supportsExpName.isEmpty()) {
            return true;
        }
        Iterator<String> it = supportsExpName.iterator();
        while (it.hasNext()) {
            if (C26117w.m106853e(expName, it.next())) {
                return true;
            }
        }
        return false;
    }
}
