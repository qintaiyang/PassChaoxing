package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RkStatusResponseJsonAdapter<DATA> extends AbstractC30154h<RkStatusResponse<DATA>> {

    /* renamed from: a */
    public final JsonReader.C30138b f113600a;

    /* renamed from: b */
    public final AbstractC30154h f113601b;

    /* renamed from: c */
    public final AbstractC30154h f113602c;

    /* renamed from: d */
    public final AbstractC30154h f113603d;

    public RkStatusResponseJsonAdapter(C30166t moshi, Type[] types) {
        C35645f0.m144276p(moshi, "moshi");
        C35645f0.m144276p(types, "types");
        if (types.length != 1) {
            String str = "TypeVariable mismatch: Expecting 1 type for generic type variables [DATA], but received " + types.length;
            C35645f0.m144275o(str, "toString(...)");
            throw new IllegalArgumentException(str.toString());
        }
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("data", "status", "message");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113600a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(types[0], C35424v1.m143436k(), "data");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113601b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Integer.TYPE, C35424v1.m143436k(), "status");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113602c = abstractC30154hM122124g2;
        AbstractC30154h abstractC30154hM122124g3 = moshi.m122124g(String.class, C35424v1.m143436k(), "message");
        C35645f0.m144275o(abstractC30154hM122124g3, "adapter(...)");
        this.f113603d = abstractC30154hM122124g3;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public RkStatusResponse mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        Integer num = null;
        Object objMo121129b = null;
        String str = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113600a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                objMo121129b = this.f113601b.mo121129b(reader);
            } else if (iMo121995v0 == 1) {
                num = (Integer) this.f113602c.mo121129b(reader);
                if (num == null) {
                    throw C37858c.m155786B("status", "status", reader);
                }
            } else if (iMo121995v0 == 2) {
                str = (String) this.f113603d.mo121129b(reader);
            }
        }
        reader.mo121982j();
        if (num != null) {
            return new RkStatusResponse(objMo121129b, num.intValue(), str);
        }
        throw C37858c.m155805s("status", "status", reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("RkStatusResponse");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, RkStatusResponse rkStatusResponse) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (rkStatusResponse != null) {
            writer.mo122078i();
            writer.mo122079l0("data");
            this.f113601b.mo121130m(writer, rkStatusResponse.m121226a());
            writer.mo122079l0("status");
            this.f113602c.mo121130m(writer, Integer.valueOf(rkStatusResponse.m121228c()));
            writer.mo122079l0("message");
            this.f113603d.mo121130m(writer, rkStatusResponse.m121227b());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
