package com.fanzhou.glide;

import com.fanzhou.util.C26107m;
import de.AbstractC32521e;
import de.C32522f;
import java.util.HashMap;
import org.apache.http.HttpHeaders;
import p575fe.C33042a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25826b extends AbstractC32521e {
    @Override // de.AbstractC32521e
    /* renamed from: a */
    public C33042a mo31480a() {
        HashMap map = new HashMap();
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        return new C33042a(map);
    }
}
