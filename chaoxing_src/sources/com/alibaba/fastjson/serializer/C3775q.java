package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3775q {
    /* renamed from: a */
    public static void m9893a(InterfaceC3776r interfaceC3776r, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        try {
            interfaceC3776r.mo9857B(new C3766h(jSONWriter), obj, obj2, type, 0);
        } catch (IOException e11) {
            throw new JSONException("write error", e11);
        }
    }
}
