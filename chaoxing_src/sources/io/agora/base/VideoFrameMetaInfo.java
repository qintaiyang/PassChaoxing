package io.agora.base;

import android.util.SparseArray;
import io.agora.base.internal.CalledByNative;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class VideoFrameMetaInfo {
    private Map<String, SparseArray<IMetaInfo>> mMetaMap;

    private Map<String, SparseArray<IMetaInfo>> getMetaMap() {
        if (this.mMetaMap == null) {
            this.mMetaMap = new HashMap();
        }
        return this.mMetaMap;
    }

    public int setCustomMetaInfo(IMetaInfo[] iMetaInfoArr) {
        if (iMetaInfoArr == null || iMetaInfoArr.length == 0) {
            return -1;
        }
        SparseArray<IMetaInfo> customMetaInfo = getCustomMetaInfo(iMetaInfoArr[0].getTag());
        for (IMetaInfo iMetaInfo : iMetaInfoArr) {
            customMetaInfo.put(iMetaInfo.getId(), iMetaInfo);
        }
        return 0;
    }

    @CalledByNative
    public SparseArray<IMetaInfo> getCustomMetaInfo(String str) {
        if (!getMetaMap().containsKey(str)) {
            this.mMetaMap.put(str, new SparseArray<>());
        }
        return this.mMetaMap.get(str);
    }

    @CalledByNative
    public IMetaInfo getCustomMetaInfoAt(String str, int i11) {
        if (getMetaMap().containsKey(str) && getMetaMap().get(str).size() >= i11 + 1) {
            return getMetaMap().get(str).get(i11);
        }
        return null;
    }

    @CalledByNative
    public int getCustomMetaInfoSize(String str) {
        return getCustomMetaInfo(str).size();
    }

    public String toString() {
        if (getMetaMap().isEmpty()) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VideoFrameMetaInfo{\n");
        for (String str : getMetaMap().keySet()) {
            sb2.append(str);
            sb2.append(": [\n");
            for (int i11 = 0; i11 < getCustomMetaInfoSize(str); i11++) {
                sb2.append(str);
                sb2.append(getCustomMetaInfoAt(str, i11));
                sb2.append(", \n");
            }
            sb2.append(str);
            sb2.append(": ]\n");
        }
        return sb2.toString();
    }
}
