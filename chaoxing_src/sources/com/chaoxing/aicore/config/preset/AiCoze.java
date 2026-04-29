package com.chaoxing.aicore.config.preset;

import android.text.TextUtils;
import com.chaoxing.aicore.config.AiCozeConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum AiCoze {
    relation_qa(createRelationQA()),
    relation_question(createRelationQuestion()),
    photo_qa(createPhotoQA()),
    writing(createWriting()),
    translation(createTranslation()),
    course_video(createCourseVideo()),
    summery_extraction(createSummeryExtraction()),
    fallback(createFallback());

    private final AiCozeConfig cozeConfig;

    /* renamed from: of */
    public static AiCoze m19076of(AiCozeConfig cozeConfig) {
        if (cozeConfig != null) {
            return m19077of(cozeConfig.getRobotId());
        }
        return null;
    }

    public static AiCozeConfig createCourseVideo() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7444469164242534415");
        aiCozeConfig.setRobotName("星小讲");
        return aiCozeConfig;
    }

    public static AiCozeConfig createFallback() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7462294880791429131");
        aiCozeConfig.setRobotName("兜底+文档库");
        return aiCozeConfig;
    }

    public static AiCozeConfig createPhotoQA() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7554971851332632615");
        aiCozeConfig.setRobotName("拍题答疑");
        return aiCozeConfig;
    }

    public static AiCozeConfig createRelationQA() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7477422971306016804");
        return aiCozeConfig;
    }

    public static AiCozeConfig createRelationQuestion() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7451935845051400233");
        return aiCozeConfig;
    }

    public static AiCozeConfig createSummeryExtraction() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7532717913044877354");
        aiCozeConfig.setRobotName("内容摘要提取");
        return aiCozeConfig;
    }

    public static AiCozeConfig createTranslation() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7554974559162859559");
        aiCozeConfig.setRobotName("翻译");
        return aiCozeConfig;
    }

    public static AiCozeConfig createWriting() {
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId("1192651262850");
        aiCozeConfig.setRobotId("7554974361569198095");
        aiCozeConfig.setRobotName("写作");
        return aiCozeConfig;
    }

    /* renamed from: of */
    public static AiCoze m19077of(String robotId) {
        AiCoze aiCoze = relation_qa;
        if (TextUtils.equals(robotId, aiCoze.getRobotId())) {
            return aiCoze;
        }
        AiCoze aiCoze2 = relation_question;
        if (TextUtils.equals(robotId, aiCoze2.getRobotId())) {
            return aiCoze2;
        }
        AiCoze aiCoze3 = photo_qa;
        if (TextUtils.equals(robotId, aiCoze3.getRobotId())) {
            return aiCoze3;
        }
        AiCoze aiCoze4 = writing;
        if (TextUtils.equals(robotId, aiCoze4.getRobotId())) {
            return aiCoze4;
        }
        AiCoze aiCoze5 = translation;
        if (TextUtils.equals(robotId, aiCoze5.getRobotId())) {
            return aiCoze5;
        }
        AiCoze aiCoze6 = summery_extraction;
        if (TextUtils.equals(robotId, aiCoze6.getRobotId())) {
            return aiCoze6;
        }
        return null;
    }

    public AiCozeConfig config() {
        return this.cozeConfig;
    }

    public String getAppId() {
        return this.cozeConfig.getAppId();
    }

    public String getRobotId() {
        return this.cozeConfig.getRobotId();
    }

    AiCoze(AiCozeConfig cozeConfig) {
        this.cozeConfig = cozeConfig;
    }
}
