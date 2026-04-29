package com.xiaomi.clientreport.processor;

import com.xiaomi.clientreport.data.C31820a;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IEventProcessor extends InterfaceC31824c, InterfaceC31825d {
    String bytesToString(byte[] bArr);

    void setEventMap(HashMap<String, ArrayList<C31820a>> map);

    byte[] stringToBytes(String str);
}
