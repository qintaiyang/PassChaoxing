package com.chaoxing.aicore.platform.star.multimodal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum AiChannelVisible {
    gone,
    no_anim_invisible,
    anim_invisible,
    show,
    anim_show;

    public boolean isAtLeast(AiChannelVisible state) {
        if (compareTo(state) >= 0) {
            return true;
        }
        return false;
    }
}
