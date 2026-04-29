package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comapi.util.C5018c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PermissionUtils {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.PermissionUtils$b */
    public static class C4828b {

        /* renamed from: a */
        private static final PermissionUtils f12312a = new PermissionUtils();
    }

    private PermissionUtils() {
    }

    public static PermissionUtils getInstance() {
        return C4828b.f12312a;
    }

    public boolean isBWNaviInfoAuthorized() {
        return C5018c.m15184a().m15188b();
    }

    public boolean isEnglishMapAuthorized() {
        return C5018c.m15184a().m15189c();
    }

    public boolean isIndoorNaviAuthorized() {
        return C5018c.m15184a().m15190d();
    }

    public boolean isWalkARNaviAuthorized() {
        return C5018c.m15184a().m15191e();
    }
}
