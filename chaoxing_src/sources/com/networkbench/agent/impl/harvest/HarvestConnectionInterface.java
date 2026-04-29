package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.harvest.p406a.AbstractC29415h;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface HarvestConnectionInterface {
    AbstractC29433c sendDataFile(Map<String, String[]> map, AbstractC29415h abstractC29415h) throws Exception;

    AbstractC29433c sendDataGet(AbstractC29415h abstractC29415h) throws Exception;

    AbstractC29433c sendDataOutputStream(byte[] bArr, AbstractC29415h abstractC29415h) throws Exception;

    AbstractC29433c sendDataStr(String str, AbstractC29415h abstractC29415h) throws Exception;
}
