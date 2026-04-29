package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class InfoJsonAdapter extends AbstractC30154h<Info> {

    /* renamed from: a */
    public final JsonReader.C30138b f113549a;

    /* renamed from: b */
    public final AbstractC30154h f113550b;

    public InfoJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("deviceid", SocializeProtocolConstants.PROTOCOL_KEY_DT, "os", "osv", SocializeProtocolConstants.PROTOCOL_KEY_VERSION);
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113549a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "deviceid");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113550b = abstractC30154hM122124g;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Info mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113549a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113550b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("deviceid", "deviceid", reader);
                }
            } else if (iMo121995v0 == 1) {
                str2 = (String) this.f113550b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B(SocializeProtocolConstants.PROTOCOL_KEY_DT, SocializeProtocolConstants.PROTOCOL_KEY_DT, reader);
                }
            } else if (iMo121995v0 == 2) {
                str3 = (String) this.f113550b.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("os", "os", reader);
                }
            } else if (iMo121995v0 == 3) {
                str4 = (String) this.f113550b.mo121129b(reader);
                if (str4 == null) {
                    throw C37858c.m155786B("osv", "osv", reader);
                }
            } else if (iMo121995v0 == 4 && (str5 = (String) this.f113550b.mo121129b(reader)) == null) {
                throw C37858c.m155786B(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, SocializeProtocolConstants.PROTOCOL_KEY_VERSION, reader);
            }
        }
        reader.mo121982j();
        if (str == null) {
            throw C37858c.m155805s("deviceid", "deviceid", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s(SocializeProtocolConstants.PROTOCOL_KEY_DT, SocializeProtocolConstants.PROTOCOL_KEY_DT, reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("os", "os", reader);
        }
        if (str4 == null) {
            throw C37858c.m155805s("osv", "osv", reader);
        }
        if (str5 != null) {
            return new Info(str, str2, str3, str4, str5);
        }
        throw C37858c.m155805s(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, SocializeProtocolConstants.PROTOCOL_KEY_VERSION, reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Info");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, Info info) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (info != null) {
            writer.mo122078i();
            writer.mo122079l0("deviceid");
            this.f113550b.mo121130m(writer, info.m121180a());
            writer.mo122079l0(SocializeProtocolConstants.PROTOCOL_KEY_DT);
            this.f113550b.mo121130m(writer, info.m121181b());
            writer.mo122079l0("os");
            this.f113550b.mo121130m(writer, info.m121182c());
            writer.mo122079l0("osv");
            this.f113550b.mo121130m(writer, info.m121183d());
            writer.mo122079l0(SocializeProtocolConstants.PROTOCOL_KEY_VERSION);
            this.f113550b.mo121130m(writer, info.m121184e());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
