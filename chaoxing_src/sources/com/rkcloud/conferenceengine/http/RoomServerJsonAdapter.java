package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RoomServerJsonAdapter extends AbstractC30154h<RoomServer> {

    /* renamed from: a */
    public final JsonReader.C30138b f113608a;

    /* renamed from: b */
    public final AbstractC30154h f113609b;

    public RoomServerJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("host", "lps", "wsPort", "wssPort");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113608a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "host");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113609b = abstractC30154hM122124g;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public RoomServer mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113608a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113609b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("host", "host", reader);
                }
            } else if (iMo121995v0 == 1) {
                str2 = (String) this.f113609b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("lps", "lps", reader);
                }
            } else if (iMo121995v0 == 2) {
                str3 = (String) this.f113609b.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("wsPort", "wsPort", reader);
                }
            } else if (iMo121995v0 == 3 && (str4 = (String) this.f113609b.mo121129b(reader)) == null) {
                throw C37858c.m155786B("wssPort", "wssPort", reader);
            }
        }
        reader.mo121982j();
        if (str == null) {
            throw C37858c.m155805s("host", "host", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("lps", "lps", reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("wsPort", "wsPort", reader);
        }
        if (str4 != null) {
            return new RoomServer(str, str2, str3, str4);
        }
        throw C37858c.m155805s("wssPort", "wssPort", reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("RoomServer");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, RoomServer roomServer) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (roomServer != null) {
            writer.mo122078i();
            writer.mo122079l0("host");
            this.f113609b.mo121130m(writer, roomServer.m121231a());
            writer.mo122079l0("lps");
            this.f113609b.mo121130m(writer, roomServer.m121232b());
            writer.mo122079l0("wsPort");
            this.f113609b.mo121130m(writer, roomServer.m121233c());
            writer.mo122079l0("wssPort");
            this.f113609b.mo121130m(writer, roomServer.m121234d());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
