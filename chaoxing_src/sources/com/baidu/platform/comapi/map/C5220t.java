package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;
import com.baidu.platform.comapi.util.EglConfigUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5220t {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.t$a */
    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    /* renamed from: a */
    public static InterfaceSurfaceHolderCallback2C5219s m16512a(SurfaceView surfaceView, a aVar, boolean z11, Context context) {
        C5206f c5206f = new C5206f(surfaceView);
        c5206f.m16436a(3);
        int i11 = !z11 ? 0 : 4;
        try {
            if (EglConfigUtils.isSupportConfig(8, 8, 8, 8, 24, 8)) {
                c5206f.m16437a(8, 8, 8, 8, 24, 8, z11 ? 1 : 0, i11);
            } else {
                c5206f.m16440a(true);
            }
        } catch (IllegalArgumentException unused) {
            c5206f.m16440a(true);
        }
        c5206f.m16441b(true);
        return c5206f;
    }
}
