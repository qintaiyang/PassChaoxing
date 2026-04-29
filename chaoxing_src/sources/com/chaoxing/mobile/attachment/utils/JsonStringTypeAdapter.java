package com.chaoxing.mobile.attachment.utils;

import com.google.gson.C26942l;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JsonStringTypeAdapter extends TypeAdapter<String> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public String mo18837e(C3031a c3031a) throws IOException {
        return new C26942l().m108274a(c3031a).toString();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, String str) throws IOException {
        c3033c.mo4758l0(str);
    }
}
