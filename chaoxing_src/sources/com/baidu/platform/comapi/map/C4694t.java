package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;
import com.baidu.platform.comapi.util.EglConfigUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4694t {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.t$a */
    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    /* renamed from: a */
    public static InterfaceSurfaceHolderCallback2C4693s m13231a(SurfaceView surfaceView, a aVar, boolean z9, Context context) {
        C4680f c4680f = new C4680f(surfaceView);
        c4680f.m13155a(3);
        int i9 = !z9 ? 0 : 4;
        try {
            if (EglConfigUtils.isSupportConfig(8, 8, 8, 8, 24, 8)) {
                c4680f.m13156a(8, 8, 8, 8, 24, 8, z9 ? 1 : 0, i9);
            } else {
                c4680f.m13159a(true);
            }
        } catch (IllegalArgumentException unused) {
            c4680f.m13159a(true);
        }
        c4680f.m13160b(true);
        return c4680f;
    }
}
