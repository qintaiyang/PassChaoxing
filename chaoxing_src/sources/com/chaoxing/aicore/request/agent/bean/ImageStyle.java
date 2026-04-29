package com.chaoxing.aicore.request.agent.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum ImageStyle {
    auto("auto"),
    photography("photography"),
    portrait("portrait"),
    _3d_cartoon("3d cartoon"),
    anime("anime"),
    oil_painting("oil painting"),
    watercolor("watercolor"),
    sketch("sketch"),
    chinese_painting("chinese painting"),
    flat_illustration("flat illustration");

    public final String value;

    ImageStyle(String value) {
        this.value = value;
    }

    public String mappingName() {
        switch (this) {
            case auto:
                return "默认";
            case photography:
                return "摄影";
            case portrait:
                return "人像写真";
            case _3d_cartoon:
                return "3D卡通";
            case anime:
                return "动画";
            case oil_painting:
                return "油画";
            case watercolor:
                return "水彩";
            case sketch:
                return "素描";
            case chinese_painting:
                return "中国画";
            case flat_illustration:
                return "扁平插画";
            default:
                return "";
        }
    }
}
