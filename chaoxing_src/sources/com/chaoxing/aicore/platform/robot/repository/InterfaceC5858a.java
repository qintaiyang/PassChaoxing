package com.chaoxing.aicore.platform.robot.repository;

import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotConversation;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotInfo;
import java.util.Map;
import me.C37737b;
import okhttp3.RequestBody;
import p956t4.C40175r;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40242f;
import t80.InterfaceC40245i;
import t80.InterfaceC40247k;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5858a {

    /* renamed from: a */
    public static final String f17142a = "https://robot.chaoxing.com/";

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("v1/api/client/question/feedback")
    /* renamed from: a */
    LiveData<C40175r<AiDataModel>> m19632a(@InterfaceC40245i("signature") String signature, @InterfaceC40237a RequestBody json);

    @InterfaceC40242f("v1/api-agent/sse/chat/manualEndLlmReply")
    /* renamed from: b */
    InterfaceC39530d<RobotDataModel<String>> m19633b(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40242f("v1/api-agent/getRobotInfoByRobotId")
    /* renamed from: c */
    InterfaceC39530d<RobotDataModel<RobotInfo>> m19634c(@InterfaceC40256t(C37737b.f139172f) String appId, @InterfaceC40256t("robotId") String robotId, @InterfaceC40256t("unitId") String unitId, @InterfaceC40256t("signature") String signature);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("v1/api-agent/robot/conversation/create")
    /* renamed from: d */
    LiveData<C40175r<RobotDataModel<RobotConversation>>> m19635d(@InterfaceC40245i("signature") String signature, @InterfaceC40237a RequestBody json);
}
