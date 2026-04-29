package com.chaoxing.aicore.config.preset;

import com.chaoxing.aicore.config.AiRobotConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum AiRobot {
    writing,
    translation,
    rel_question;

    public static AiRobotConfig createRelQuestionRobot() {
        return new AiRobotConfig.C5686b().m18993h("10008360").m18996k("9f75b1ea96ad4a5196684949263c780f").m18994i("4a1e131bd4f6b1f779efed0134c34ef9").m18992g();
    }

    public static AiRobotConfig createTranslationRobot() {
        return new AiRobotConfig.C5686b().m18993h("10008360").m18996k("1f2c9f27ed4e4700b2dd2f90048ae309").m18994i("4a1e131bd4f6b1f779efed0134c34ef9").m18992g();
    }

    public static AiRobotConfig createWritingRobot() {
        return new AiRobotConfig.C5686b().m18993h("10008360").m18996k("4477f84205b94d3ea80f71d0d2350fbc").m18994i("4a1e131bd4f6b1f779efed0134c34ef9").m18992g();
    }

    public static AiRobotConfig getRobot(AiRobot robot) {
        if (robot == writing) {
            return createWritingRobot();
        }
        if (robot == translation) {
            return createTranslationRobot();
        }
        if (robot == rel_question) {
            return createRelQuestionRobot();
        }
        return null;
    }
}
