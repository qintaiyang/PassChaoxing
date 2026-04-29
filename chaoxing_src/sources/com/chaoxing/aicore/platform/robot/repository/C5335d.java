package com.chaoxing.aicore.platform.robot.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.platform.robot.model.RobotConversation;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotInfo;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.TreeMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p278m6.C6238e;
import p352t4.C7255b;
import p352t4.C7271r;
import p362u4.InterfaceC7370d;
import p412z4.C7905a;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5335d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.repository.d$a */
    public class a extends ax.a<RobotDataModel<RobotInfo>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.repository.d$b */
    public class b extends ax.a<List<String>> {
    }

    /* renamed from: b */
    public static LiveData<C7271r<RobotDataModel<RobotConversation>>> m16378b(AiRobotConfig robot, String unitId) throws JSONException, NoSuchAlgorithmException {
        TreeMap treeMap = new TreeMap();
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (TextUtils.isEmpty(unitId)) {
            unitId = "";
        }
        treeMap.put("appId", robot.getRobotAppId());
        treeMap.put("robotId", robot.getRobotId());
        treeMap.put("timestamp", System.currentTimeMillis() + "");
        treeMap.put("unitId", unitId);
        treeMap.put("visitorId", uid);
        treeMap.put("channel", "xuexitong");
        treeMap.put("scene", "course");
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : treeMap.keySet()) {
                jSONObject.put(str, treeMap.get(str));
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String string = jSONObject.toString();
        return ((InterfaceC5332a) C7255b.m24272e(InterfaceC5332a.f15415a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5332a.class)).m16375d(C5142m.m15644c(string + robot.getRobotAppKey()), RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string));
    }

    /* renamed from: c */
    public static InterfaceC6804d<RobotDataModel<String>> m16379c(String appId, String robotAppKey, String conversationId) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("appId", appId);
        treeMap.put("conversationId", conversationId);
        treeMap.put("signature", C5333b.m16376a(treeMap, robotAppKey));
        return ((InterfaceC5332a) C7255b.m24272e(InterfaceC5332a.f15415a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5332a.class)).m16373b(treeMap);
    }

    /* renamed from: d */
    public static LiveData<C7271r<AiDataModel>> m16380d(String cause, String robotId, String msgId, String conversationId) throws JSONException, NoSuchAlgorithmException {
        TreeMap treeMap = new TreeMap();
        treeMap.put("useful", "1");
        treeMap.put("robotId", robotId);
        treeMap.put("uid", AiAccountManager.m15657c().m15659d().getUid());
        treeMap.put("messageId", msgId);
        treeMap.put("conversationId", conversationId);
        treeMap.put("cause", cause);
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : treeMap.keySet()) {
                jSONObject.put(str, treeMap.get(str));
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String string = jSONObject.toString();
        return ((InterfaceC5332a) C7255b.m24272e(InterfaceC5332a.f15415a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5332a.class)).m16372a(C5142m.m15644c("4a1e131bd4f6b1f779efed0134c34e11" + string), RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string));
    }

    /* renamed from: f */
    public static RobotDataModel<RobotInfo> m16382f(String json) {
        RobotDataModel<RobotInfo> robotDataModel = (RobotDataModel) C7905a.m26114b(json, new a().g());
        if (robotDataModel.getStatusCode() != 0 || robotDataModel.getData() == null) {
            robotDataModel.setStatusCode(0);
            return robotDataModel;
        }
        robotDataModel.setStatusCode(1);
        try {
            String strOptString = new JSONObject(robotDataModel.getData().getWelcomeList()).optString(C5281m.f15347c);
            if (!TextUtils.isEmpty(strOptString)) {
                robotDataModel.getData().setWelText((List) C7905a.m26114b(strOptString, new b().g()));
            }
        } catch (Exception unused) {
        }
        return robotDataModel;
    }

    /* renamed from: e */
    public static InterfaceC6804d<RobotDataModel<RobotInfo>> m16381e(AiRobotConfig robot, String unitId) {
        String robotAppId = robot.getRobotAppId();
        String robotAppKey = robot.getRobotAppKey();
        String robotId = robot.getRobotId();
        if (TextUtils.isEmpty(unitId)) {
            unitId = "";
        }
        return ((InterfaceC5332a) C7255b.m24272e(InterfaceC5332a.f15415a).m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.platform.robot.repository.c
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5335d.m16382f(responseBody.string());
            }
        }).m24602n(C6238e.m20736d()).m24603o(InterfaceC5332a.class)).m16374c(robotAppId, robotId, unitId, C5142m.m15644c(String.format("appId=%srobotId=%sunitId=%s" + robotAppKey, robotAppId, robotId, unitId)));
    }
}
