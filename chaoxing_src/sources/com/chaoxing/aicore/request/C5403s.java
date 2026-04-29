package com.chaoxing.aicore.request;

import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeConMode;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.prop.RequestExtra;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5403s {

    /* renamed from: a */
    public String f15668a;

    /* renamed from: b */
    public AiRobotConfig f15669b;

    /* renamed from: c */
    public AiCozeConfig f15670c;

    /* renamed from: e */
    public LearningRobot f15672e;

    /* renamed from: f */
    public String f15673f;

    /* renamed from: g */
    public List<AiSession> f15674g;

    /* renamed from: i */
    public String f15676i;

    /* renamed from: k */
    public C5403s f15678k;

    /* renamed from: d */
    public CozeConMode f15671d = CozeConMode.normal;

    /* renamed from: h */
    public RequestExtra f15675h = new RequestExtra();

    /* renamed from: j */
    public AiPlatform f15677j = AiPlatform.star;
}
