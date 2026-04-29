package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaseMapCallback {

    /* renamed from: a */
    private static final ConcurrentHashMap<Long, InterfaceC5259a> f15271a = new ConcurrentHashMap<>(2);

    /* renamed from: b */
    private static final ConcurrentHashMap<Long, MapSDKLayerDataInterface> f15272b = new ConcurrentHashMap<>(2);

    public static void release(long j11) {
        f15271a.remove(Long.valueOf(j11));
        f15272b.remove(Long.valueOf(j11));
    }

    public static int reqLayerData(Bundle bundle, long j11, int i11) {
        ConcurrentHashMap<Long, InterfaceC5259a> concurrentHashMap = f15271a;
        if (concurrentHashMap.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<Long, InterfaceC5259a>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC5259a value = it.next().getValue();
            if (value != null && value.hasLayer(j11)) {
                return value.mapLayerDataReq(bundle, j11, i11);
            }
        }
        Iterator<Map.Entry<Long, MapSDKLayerDataInterface>> it2 = f15272b.entrySet().iterator();
        while (it2.hasNext()) {
            MapSDKLayerDataInterface value2 = it2.next().getValue();
            if (value2 != null && value2.hasLayer(j11)) {
                return value2.mapLayerDataReq(bundle, j11, i11);
            }
        }
        return 0;
    }

    public static boolean setMapCallback(long j11, InterfaceC5259a interfaceC5259a) {
        if (interfaceC5259a == null || j11 == 0) {
            return false;
        }
        f15271a.put(Long.valueOf(j11), interfaceC5259a);
        return true;
    }

    public static boolean setMapSDKCallback(long j11, MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface == null || j11 == 0) {
            return false;
        }
        f15272b.put(Long.valueOf(j11), mapSDKLayerDataInterface);
        return true;
    }
}
