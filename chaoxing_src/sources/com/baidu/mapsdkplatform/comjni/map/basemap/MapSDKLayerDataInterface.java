package com.baidu.mapsdkplatform.comjni.map.basemap;

import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.InterfaceC5259a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface MapSDKLayerDataInterface extends InterfaceC5259a {
    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    boolean hasLayer(long j11);

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    int mapLayerDataReq(Bundle bundle, long j11, int i11);
}
