package anet.channel;

import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface RequestCb {
    void onDataReceive(ByteArray byteArray, boolean z11);

    void onFinish(int i11, String str, RequestStatistic requestStatistic);

    void onResponseCode(int i11, Map<String, List<String>> map);
}
