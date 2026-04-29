package com.chaoxing.mobile.attachment.utils;

import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26942l;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JsonStringListTypeAdapter extends TypeAdapter<List<String>> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public List<String> mo18837e(C3031a c3031a) throws JsonSyntaxException, JsonIOException, IOException {
        AbstractC26866i abstractC26866iM108274a = new C26942l().m108274a(c3031a);
        if (!abstractC26866iM108274a.m108034x()) {
            return null;
        }
        C26863f c26863fM108030m = abstractC26866iM108274a.m108030m();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < c26863fM108030m.size(); i11++) {
            arrayList.add(c26863fM108030m.m108010L(i11).toString());
        }
        return arrayList;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, List<String> list) throws IOException {
        C26863f c26863f = new C26863f();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            c26863f.m108001B(new C26942l().m108276c(it.next()));
        }
        c3033c.mo4758l0(c26863f.toString());
    }
}
