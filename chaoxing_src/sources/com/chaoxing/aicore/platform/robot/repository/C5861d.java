package com.chaoxing.aicore.platform.robot.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotConversation;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotInfo;
import com.chaoxing.mobile.C13476g;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.TreeMap;
import me.C37737b;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p761m6.C37667e;
import p956t4.C40159b;
import p956t4.C40175r;
import p977u4.InterfaceC40438d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5861d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.repository.d$a */
    public class a extends C2815a<RobotDataModel<RobotInfo>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.repository.d$b */
    public class b extends C2815a<List<String>> {
    }

    /* renamed from: b */
    public static LiveData<C40175r<RobotDataModel<RobotConversation>>> m19638b(AiRobotConfig robot, String unitId) throws NoSuchAlgorithmException {
        TreeMap treeMap = new TreeMap();
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (TextUtils.isEmpty(unitId)) {
            unitId = "";
        }
        treeMap.put(C37737b.f139172f, robot.getRobotAppId());
        treeMap.put("robotId", robot.getRobotId());
        treeMap.put("timestamp", System.currentTimeMillis() + "");
        treeMap.put("unitId", unitId);
        treeMap.put("visitorId", uid);
        treeMap.put("channel", C13476g.f46365g);
        treeMap.put("scene", "course");
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : treeMap.keySet()) {
                jSONObject.put(str, treeMap.get(str));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String string = jSONObject.toString();
        return ((InterfaceC5858a) C40159b.m163172e(InterfaceC5858a.f17142a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5858a.class)).m19635d(C5668m.m18904c(string + robot.getRobotAppKey()), RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string));
    }

    /* renamed from: c */
    public static InterfaceC39530d<RobotDataModel<String>> m19639c(String appId, String robotAppKey, String conversationId) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(C37737b.f139172f, appId);
        treeMap.put("conversationId", conversationId);
        treeMap.put("signature", C5859b.m19636a(treeMap, robotAppKey));
        return ((InterfaceC5858a) C40159b.m163172e(InterfaceC5858a.f17142a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5858a.class)).m19633b(treeMap);
    }

    /* renamed from: d */
    public static LiveData<C40175r<AiDataModel>> m19640d(String cause, String robotId, String msgId, String conversationId) throws NoSuchAlgorithmException {
        TreeMap treeMap = new TreeMap();
        treeMap.put("useful", "1");
        treeMap.put("robotId", robotId);
        treeMap.put("uid", AiAccountManager.m18917c().m18919d().getUid());
        treeMap.put("messageId", msgId);
        treeMap.put("conversationId", conversationId);
        treeMap.put("cause", cause);
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : treeMap.keySet()) {
                jSONObject.put(str, treeMap.get(str));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String string = jSONObject.toString();
        return ((InterfaceC5858a) C40159b.m163172e(InterfaceC5858a.f17142a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5858a.class)).m19632a(C5668m.m18904c("4a1e131bd4f6b1f779efed0134c34e11" + string), RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string));
    }

    /* renamed from: f */
    public static RobotDataModel<RobotInfo> m19642f(String json) {
        RobotDataModel<RobotInfo> robotDataModel = (RobotDataModel) C41869a.m169302b(json, new a().m2969g());
        if (robotDataModel.getStatusCode() != 0 || robotDataModel.getData() == null) {
            robotDataModel.setStatusCode(0);
            return robotDataModel;
        }
        robotDataModel.setStatusCode(1);
        try {
            String strOptString = new JSONObject(robotDataModel.getData().getWelcomeList()).optString("TEXT");
            if (!TextUtils.isEmpty(strOptString)) {
                robotDataModel.getData().setWelText((List) C41869a.m169302b(strOptString, new b().m2969g()));
            }
        } catch (Exception unused) {
        }
        return robotDataModel;
    }

    /* renamed from: e */
    public static InterfaceC39530d<RobotDataModel<RobotInfo>> m19641e(AiRobotConfig robot, String unitId) {
        String robotAppId = robot.getRobotAppId();
        String robotAppKey = robot.getRobotAppKey();
        String robotId = robot.getRobotId();
        if (TextUtils.isEmpty(unitId)) {
            unitId = "";
        }
        return ((InterfaceC5858a) C40159b.m163172e(InterfaceC5858a.f17142a).m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.platform.robot.repository.c
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5861d.m19642f(responseBody.string());
            }
        }).m164368n(C37667e.m154747d()).m164369o(InterfaceC5858a.class)).m19634c(robotAppId, robotId, unitId, C5668m.m18904c(String.format("appId=%srobotId=%sunitId=%s" + robotAppKey, robotAppId, robotId, unitId)));
    }
}
