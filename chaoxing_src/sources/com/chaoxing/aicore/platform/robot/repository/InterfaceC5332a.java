package com.chaoxing.aicore.platform.robot.repository;

import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotConversation;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotInfo;
import java.util.Map;
import okhttp3.RequestBody;
import p352t4.C7271r;
import retrofit2.InterfaceC6804d;
import t80.InterfaceC7305a;
import t80.InterfaceC7310f;
import t80.InterfaceC7313i;
import t80.InterfaceC7315k;
import t80.InterfaceC7319o;
import t80.InterfaceC7324t;
import t80.InterfaceC7325u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5332a {

    /* renamed from: a */
    public static final String f15415a = "https://robot.chaoxing.com/";

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("v1/api/client/question/feedback")
    /* renamed from: a */
    LiveData<C7271r<AiDataModel>> m16372a(@InterfaceC7313i("signature") String signature, @InterfaceC7305a RequestBody json);

    @InterfaceC7310f("v1/api-agent/sse/chat/manualEndLlmReply")
    /* renamed from: b */
    InterfaceC6804d<RobotDataModel<String>> m16373b(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7310f("v1/api-agent/getRobotInfoByRobotId")
    /* renamed from: c */
    InterfaceC6804d<RobotDataModel<RobotInfo>> m16374c(@InterfaceC7324t("appId") String appId, @InterfaceC7324t("robotId") String robotId, @InterfaceC7324t("unitId") String unitId, @InterfaceC7324t("signature") String signature);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("v1/api-agent/robot/conversation/create")
    /* renamed from: d */
    LiveData<C7271r<RobotDataModel<RobotConversation>>> m16375d(@InterfaceC7313i("signature") String signature, @InterfaceC7305a RequestBody json);
}
