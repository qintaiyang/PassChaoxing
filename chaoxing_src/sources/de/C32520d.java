package de;

import java.util.HashMap;
import org.apache.http.HttpHeaders;
import p575fe.C33042a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32520d extends AbstractC32521e {
    @Override // de.AbstractC32521e
    /* renamed from: a */
    public C33042a mo31480a() {
        HashMap map = new HashMap();
        map.put("User-Agent", C32522f.m132399f());
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        return new C33042a(map);
    }
}
