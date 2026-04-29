package com.huawei.hms.feature.dynamic.p307e;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27334c implements DynamicModule.VersionPolicy {

    /* renamed from: a */
    public static final String f103015a = "c";

    @Override // com.huawei.hms.feature.dynamic.DynamicModule.VersionPolicy
    public Bundle getModuleInfo(Context context, String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException, DynamicModule.LoadingException {
        DynamicModule.LoadingException loadingException;
        Bundle bundle;
        try {
            bundle = DynamicModule.getRemoteModuleInfo(context, str);
            loadingException = null;
        } catch (DynamicModule.LoadingException e11) {
            if (e11.getBundle() != null) {
                loadingException = new DynamicModule.LoadingException(e11.getMessage(), e11.getBundle());
            } else {
                loadingException = new DynamicModule.LoadingException(e11.getMessage());
            }
            Logger.m109759w(f103015a, "Get remote module info failed: " + e11.getMessage() + ". try to query local.");
            bundle = new Bundle();
        }
        Bundle localModuleInfo = DynamicModule.getLocalModuleInfo(context, str);
        String str2 = f103015a;
        Logger.m109755i(str2, "The version of remote module " + str + Constants.COLON_SEPARATOR + bundle.getInt(InterfaceC27329b.f102989k));
        Logger.m109755i(str2, "The version of local module " + str + Constants.COLON_SEPARATOR + localModuleInfo.getInt(InterfaceC27329b.f102990l));
        if (localModuleInfo.getInt(InterfaceC27329b.f102990l) > 0 && localModuleInfo.getInt(InterfaceC27329b.f102990l) >= bundle.getInt(InterfaceC27329b.f102989k)) {
            Logger.m109755i(str2, "Choose local module info.");
            return localModuleInfo;
        }
        if (loadingException != null && bundle.getInt(InterfaceC27329b.f102989k) == 0) {
            throw loadingException;
        }
        Logger.m109755i(str2, "Choose remote module info.");
        return bundle;
    }
}
