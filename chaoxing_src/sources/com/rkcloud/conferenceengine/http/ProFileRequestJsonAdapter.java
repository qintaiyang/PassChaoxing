package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;
import p921rh.C39569b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProFileRequestJsonAdapter extends AbstractC30154h<ProFileRequest> {

    /* renamed from: a */
    public final JsonReader.C30138b f113577a;

    /* renamed from: b */
    public final AbstractC30154h f113578b;

    /* renamed from: c */
    public final AbstractC30154h f113579c;

    public ProFileRequestJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("clientKey", C39569b.a.f143600m, "passWord", "userId", C41199a.f149530c);
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113577a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "clientKey");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113578b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Info.class, C35424v1.m143436k(), C39569b.a.f143600m);
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113579c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ProFileRequest mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        String str = null;
        Info info = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113577a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113578b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("clientKey", "clientKey", reader);
                }
            } else if (iMo121995v0 == 1) {
                info = (Info) this.f113579c.mo121129b(reader);
                if (info == null) {
                    throw C37858c.m155786B(C39569b.a.f143600m, C39569b.a.f143600m, reader);
                }
            } else if (iMo121995v0 == 2) {
                str2 = (String) this.f113578b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("passWord", "passWord", reader);
                }
            } else if (iMo121995v0 == 3) {
                str3 = (String) this.f113578b.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("userId", "userId", reader);
                }
            } else if (iMo121995v0 == 4 && (str4 = (String) this.f113578b.mo121129b(reader)) == null) {
                throw C37858c.m155786B(C41199a.f149530c, C41199a.f149530c, reader);
            }
        }
        reader.mo121982j();
        if (str == null) {
            throw C37858c.m155805s("clientKey", "clientKey", reader);
        }
        if (info == null) {
            throw C37858c.m155805s(C39569b.a.f143600m, C39569b.a.f143600m, reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("passWord", "passWord", reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("userId", "userId", reader);
        }
        if (str4 != null) {
            return new ProFileRequest(str, info, str2, str3, str4);
        }
        throw C37858c.m155805s(C41199a.f149530c, C41199a.f149530c, reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(36);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("ProFileRequest");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, ProFileRequest proFileRequest) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (proFileRequest != null) {
            writer.mo122078i();
            writer.mo122079l0("clientKey");
            this.f113578b.mo121130m(writer, proFileRequest.m121207a());
            writer.mo122079l0(C39569b.a.f143600m);
            this.f113579c.mo121130m(writer, proFileRequest.m121208b());
            writer.mo122079l0("passWord");
            this.f113578b.mo121130m(writer, proFileRequest.m121209c());
            writer.mo122079l0("userId");
            this.f113578b.mo121130m(writer, proFileRequest.m121210d());
            writer.mo122079l0(C41199a.f149530c);
            this.f113578b.mo121130m(writer, proFileRequest.m121211e());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
