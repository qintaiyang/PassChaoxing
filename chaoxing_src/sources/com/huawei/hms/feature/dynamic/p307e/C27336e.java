package com.huawei.hms.feature.dynamic.p307e;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27336e implements DynamicModule.VersionPolicy {

    /* renamed from: a */
    public static final String f103017a = "e";

    @Override // com.huawei.hms.feature.dynamic.DynamicModule.VersionPolicy
    public Bundle getModuleInfo(Context context, String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException, DynamicModule.LoadingException {
        Bundle remoteModuleInfo = DynamicModule.getRemoteModuleInfo(context, str);
        if (remoteModuleInfo.getInt(InterfaceC27329b.f102989k) > 0) {
            Logger.m109755i(f103017a, "Prefer remote: The version of remote module " + str + Constants.COLON_SEPARATOR + remoteModuleInfo.getInt(InterfaceC27329b.f102989k));
            return remoteModuleInfo;
        }
        Bundle localModuleInfo = DynamicModule.getLocalModuleInfo(context, str);
        if (localModuleInfo.getInt(InterfaceC27329b.f102990l) > 0) {
            Logger.m109755i(f103017a, "Choose local: The version of local module " + str + Constants.COLON_SEPARATOR + localModuleInfo.getInt(InterfaceC27329b.f102990l));
            return localModuleInfo;
        }
        Logger.m109755i(f103017a, "Cannot get module info in remote or local.");
        return new Bundle();
    }
}
