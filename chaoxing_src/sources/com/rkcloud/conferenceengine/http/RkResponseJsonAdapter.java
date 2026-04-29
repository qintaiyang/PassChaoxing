package com.rkcloud.conferenceengine.http;

import com.huawei.hms.feature.dynamic.InterfaceC27329b;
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
public final class RkResponseJsonAdapter<DATA> extends AbstractC30154h<RkResponse<DATA>> {

    /* renamed from: a */
    public final JsonReader.C30138b f113593a;

    /* renamed from: b */
    public final AbstractC30154h f113594b;

    /* renamed from: c */
    public final AbstractC30154h f113595c;

    /* renamed from: d */
    public final AbstractC30154h f113596d;

    public RkResponseJsonAdapter(C30166t moshi, Type[] types) {
        C35645f0.m144276p(moshi, "moshi");
        C35645f0.m144276p(types, "types");
        if (types.length != 1) {
            String str = "TypeVariable mismatch: Expecting 1 type for generic type variables [DATA], but received " + types.length;
            C35645f0.m144275o(str, "toString(...)");
            throw new IllegalArgumentException(str.toString());
        }
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("data", InterfaceC27329b.f102986h, "errmsg");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113593a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(types[0], C35424v1.m143436k(), "data");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113594b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Integer.TYPE, C35424v1.m143436k(), InterfaceC27329b.f102986h);
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113595c = abstractC30154hM122124g2;
        AbstractC30154h abstractC30154hM122124g3 = moshi.m122124g(String.class, C35424v1.m143436k(), "errmsg");
        C35645f0.m144275o(abstractC30154hM122124g3, "adapter(...)");
        this.f113596d = abstractC30154hM122124g3;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public RkResponse mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        Integer num = null;
        Object objMo121129b = null;
        String str = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113593a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                objMo121129b = this.f113594b.mo121129b(reader);
            } else if (iMo121995v0 == 1) {
                num = (Integer) this.f113595c.mo121129b(reader);
                if (num == null) {
                    throw C37858c.m155786B(InterfaceC27329b.f102986h, InterfaceC27329b.f102986h, reader);
                }
            } else if (iMo121995v0 == 2) {
                str = (String) this.f113596d.mo121129b(reader);
            }
        }
        reader.mo121982j();
        if (num != null) {
            return new RkResponse(objMo121129b, num.intValue(), str);
        }
        throw C37858c.m155805s(InterfaceC27329b.f102986h, InterfaceC27329b.f102986h, reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("RkResponse");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, RkResponse rkResponse) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (rkResponse != null) {
            writer.mo122078i();
            writer.mo122079l0("data");
            this.f113594b.mo121130m(writer, rkResponse.m121221a());
            writer.mo122079l0(InterfaceC27329b.f102986h);
            this.f113595c.mo121130m(writer, Integer.valueOf(rkResponse.m121222b()));
            writer.mo122079l0("errmsg");
            this.f113596d.mo121130m(writer, rkResponse.m121223c());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
