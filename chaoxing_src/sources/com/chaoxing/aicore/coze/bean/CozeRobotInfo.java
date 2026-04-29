package com.chaoxing.aicore.coze.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeRobotInfo implements Serializable {
    public String app_id;
    public String bot_id;
    public int bot_mode;
    public long create_time;
    public String description;
    public String icon_url;
    public ModelInfo model_info;
    public String name;
    public OnboardingInfo onboarding_info;
    public List<PluginInfo> plugin_info_list;
    public PromptInfo prompt_info;
    public long update_time;
    public boolean upload;
    public String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ApiInfo implements Serializable {
        public String api_id;
        public String description;
        public String name;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ModelInfo implements Serializable {
        public String model_id;
        public String model_name;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OnboardingInfo implements Serializable {
        public String prologue;
        public List<String> suggested_questions;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PluginInfo implements Serializable {
        public List<ApiInfo> api_info_list;
        public String description;
        public String icon_url;
        public String name;
        public String plugin_id;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PromptInfo implements Serializable {
        public String prompt;
    }
}
