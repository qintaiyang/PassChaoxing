package com.rkcloud.data;

import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoDisplayConfig {

    /* renamed from: a */
    public String f113637a = "";

    /* renamed from: b */
    public ViewGroup f113638b = null;

    /* renamed from: c */
    public VideoType f113639c = VideoType.SHARE;

    /* renamed from: d */
    public ScalingType f113640d = ScalingType.SCALE_ASPECT_FIT;

    /* renamed from: e */
    public ViewType f113641e = ViewType.TEXTURE_VIEW;

    /* renamed from: f */
    public RenderEngine f113642f = RenderEngine.OPENGL;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RenderEngine {
        OPENGL,
        VULKAN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        TEXTURE_VIEW,
        SURFACE_VIEW
    }

    public String toString() {
        return "VideoDisplayConfig{userId='" + this.f113637a + "', container=" + this.f113638b + ", videoType=" + this.f113639c + ", scalingType=" + this.f113640d + ", viewType=" + this.f113641e + ", renderEngine=" + this.f113642f + '}';
    }
}
