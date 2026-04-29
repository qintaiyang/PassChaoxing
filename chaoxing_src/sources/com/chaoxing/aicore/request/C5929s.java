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
public class C5929s {

    /* renamed from: a */
    public String f17395a;

    /* renamed from: b */
    public AiRobotConfig f17396b;

    /* renamed from: c */
    public AiCozeConfig f17397c;

    /* renamed from: e */
    public LearningRobot f17399e;

    /* renamed from: f */
    public String f17400f;

    /* renamed from: g */
    public List<AiSession> f17401g;

    /* renamed from: i */
    public String f17403i;

    /* renamed from: k */
    public C5929s f17405k;

    /* renamed from: d */
    public CozeConMode f17398d = CozeConMode.normal;

    /* renamed from: h */
    public RequestExtra f17402h = new RequestExtra();

    /* renamed from: j */
    public AiPlatform f17404j = AiPlatform.star;
}
