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
public final class MuteJsonAdapter extends AbstractC30154h<Mute> {

    /* renamed from: a */
    public final JsonReader.C30138b f113570a;

    /* renamed from: b */
    public final AbstractC30154h f113571b;

    public MuteJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("meetingId", "ss", "dst", "muted");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113570a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "meetingId");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113571b = abstractC30154hM122124g;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Mute mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113570a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113571b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("meetingId", "meetingId", reader);
                }
            } else if (iMo121995v0 == 1) {
                str2 = (String) this.f113571b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("ss", "ss", reader);
                }
            } else if (iMo121995v0 == 2) {
                str3 = (String) this.f113571b.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("dst", "dst", reader);
                }
            } else if (iMo121995v0 == 3 && (str4 = (String) this.f113571b.mo121129b(reader)) == null) {
                throw C37858c.m155786B("muted", "muted", reader);
            }
        }
        reader.mo121982j();
        if (str == null) {
            throw C37858c.m155805s("meetingId", "meetingId", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("ss", "ss", reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("dst", "dst", reader);
        }
        if (str4 != null) {
            return new Mute(str, str2, str3, str4);
        }
        throw C37858c.m155805s("muted", "muted", reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Mute");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, Mute mute) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (mute != null) {
            writer.mo122078i();
            writer.mo122079l0("meetingId");
            this.f113571b.mo121130m(writer, mute.m121202b());
            writer.mo122079l0("ss");
            this.f113571b.mo121130m(writer, mute.m121204d());
            writer.mo122079l0("dst");
            this.f113571b.mo121130m(writer, mute.m121201a());
            writer.mo122079l0("muted");
            this.f113571b.mo121130m(writer, mute.m121203c());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
