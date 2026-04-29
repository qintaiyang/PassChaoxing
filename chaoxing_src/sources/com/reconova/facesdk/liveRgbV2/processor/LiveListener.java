package com.reconova.facesdk.liveRgbV2.processor;

import com.reconova.facesdk.detect.bean.RwFaceRect;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface LiveListener {
    void onDetect(ArrayList<RwFaceRect> arrayList);

    void onFaceNoPass(RwFaceRect rwFaceRect, Integer num);

    void onLive(int i11, String str, long j11, ArrayList<Float> arrayList, Integer num);
}
