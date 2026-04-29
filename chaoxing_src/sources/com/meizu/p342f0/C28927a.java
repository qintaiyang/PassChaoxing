package com.meizu.p342f0;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p340e0.C28922b;
import com.meizu.p363q.C29008a;
import com.meizu.p365r.C29015c;
import java.io.File;
import java.util.LinkedHashMap;
import me.C37737b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.f0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28927a {

    /* renamed from: a */
    private String f108836a;

    /* renamed from: b */
    private String f108837b;

    /* renamed from: c */
    private String f108838c;

    /* renamed from: d */
    private String f108839d;

    /* renamed from: e */
    private String f108840e;

    /* renamed from: f */
    private String f108841f;

    /* renamed from: g */
    private String f108842g;

    /* renamed from: h */
    private String f108843h;

    /* renamed from: i */
    private String f108844i;

    /* renamed from: j */
    private String f108845j;

    /* renamed from: k */
    private String f108846k;

    /* renamed from: l */
    private String f108847l;

    /* renamed from: m */
    private String f108848m;

    /* renamed from: n */
    private String f108849n;

    /* renamed from: o */
    private String f108850o;

    /* renamed from: a */
    public C29015c m115631a(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "checkPush post map " + linkedHashMap2);
        return C29008a.m116101a(this.f108840e).m116223a(linkedHashMap2).m116224a().m116184d();
    }

    /* renamed from: b */
    public C29015c m115636b(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "checkPush post map " + linkedHashMap2);
        return C29008a.m116101a(this.f108846k).m116223a(linkedHashMap2).m116224a().m116184d();
    }

    /* renamed from: c */
    public C29015c m115638c(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "subScribeAllTags post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108845j).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    public C28927a(Context context) {
        this.f108836a = "https://api-push.meizu.com/garcia/api/client/";
        this.f108837b = this.f108836a + "message/registerPush";
        this.f108838c = this.f108836a + "message/unRegisterPush";
        this.f108839d = this.f108836a + "advance/unRegisterPush";
        this.f108840e = this.f108836a + "message/getRegisterSwitch";
        this.f108841f = this.f108836a + "message/changeRegisterSwitch";
        this.f108842g = this.f108836a + "message/changeAllSwitch";
        this.f108843h = this.f108836a + "message/subscribeTags";
        this.f108844i = this.f108836a + "message/unSubscribeTags";
        this.f108845j = this.f108836a + "message/unSubAllTags";
        this.f108846k = this.f108836a + "message/getSubTags";
        this.f108847l = this.f108836a + "message/subscribeAlias";
        this.f108848m = this.f108836a + "message/unSubscribeAlias";
        this.f108849n = this.f108836a + "message/getSubAlias";
        this.f108850o = this.f108836a + "advance/changeRegisterSwitch";
        C29008a.m116102a();
        if (MzSystemUtils.isOverseas()) {
            this.f108836a = "https://api-push.in.meizu.com/garcia/api/client/";
            this.f108837b = this.f108836a + "message/registerPush";
            this.f108838c = this.f108836a + "message/unRegisterPush";
            this.f108839d = this.f108836a + "advance/unRegisterPush";
            this.f108840e = this.f108836a + "message/getRegisterSwitch";
            this.f108841f = this.f108836a + "message/changeRegisterSwitch";
            this.f108842g = this.f108836a + "message/changeAllSwitch";
            this.f108843h = this.f108836a + "message/subscribeTags";
            this.f108844i = this.f108836a + "message/unSubscribeTags";
            this.f108845j = this.f108836a + "message/unSubAllTags";
            this.f108846k = this.f108836a + "message/getSubTags";
            this.f108847l = this.f108836a + "message/subscribeAlias";
            this.f108848m = this.f108836a + "message/unSubscribeAlias";
            this.f108849n = this.f108836a + "message/getSubAlias";
            this.f108850o = this.f108836a + "advance/changeRegisterSwitch";
        }
    }

    /* renamed from: a */
    public C29015c m115632a(String str, String str2, String str3, int i11, boolean z11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("msgType", String.valueOf(i11));
        linkedHashMap.put("subSwitch", z11 ? "1" : "0");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", this.f108841f + " switchPush post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108841f).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: b */
    public C29015c m115637b(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put("appKey", str2);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("alias", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108847l).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: c */
    public C29015c m115639c(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("tags", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108843h).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: d */
    public C29015c m115640d(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        if (TextUtils.isEmpty(str4)) {
            linkedHashMap.put("deviceId", str3);
        } else {
            linkedHashMap.put("fdId", str4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "unregister post map " + linkedHashMap2);
        return C29008a.m116101a(this.f108838c).m116223a(linkedHashMap2).m116224a().m116184d();
    }

    /* renamed from: e */
    public C29015c m115641e(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("alias", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108848m).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: f */
    public C29015c m115642f(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("tags", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108844i).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: a */
    public C29015c m115633a(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        if (TextUtils.isEmpty(str4)) {
            linkedHashMap.put("deviceId", str3);
        } else {
            linkedHashMap.put("fdId", str4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", "register post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108837b).m116257a(linkedHashMap2).m116258a().m116184d();
    }

    /* renamed from: a */
    public C29015c<String> m115634a(String str, String str2, String str3, String str4, File file) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RemoteMessageConst.MSGID, str);
        if (TextUtils.isEmpty(str3)) {
            linkedHashMap.put("deviceId", str2);
        } else {
            linkedHashMap.put("fdId", str3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, "4a2ca769d79f4856bb3bd982d30de790"));
        if (!TextUtils.isEmpty(str4)) {
            linkedHashMap2.put("errorMsg", str4);
        }
        DebugLogger.m115485i("PushAPI", "uploadLogFile post map " + linkedHashMap2);
        return C29008a.m116104c("https://api-push.meizu.com/garcia/api/client/log/upload").m116238a(linkedHashMap2).m116237a("logFile", file).m116239a().m116184d();
    }

    /* renamed from: a */
    public C29015c m115635a(String str, String str2, String str3, boolean z11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C37737b.f139172f, str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("subSwitch", z11 ? "1" : "0");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C28922b.m115617a(linkedHashMap, str2));
        DebugLogger.m115485i("PushAPI", this.f108842g + " switchPush post map " + linkedHashMap2);
        return C29008a.m116103b(this.f108842g).m116257a(linkedHashMap2).m116258a().m116184d();
    }
}
