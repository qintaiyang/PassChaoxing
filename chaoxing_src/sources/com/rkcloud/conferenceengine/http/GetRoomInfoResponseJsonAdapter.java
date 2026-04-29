package com.rkcloud.conferenceengine.http;

import bf.C2964q;
import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.C30170x;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.util.List;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetRoomInfoResponseJsonAdapter extends AbstractC30154h<GetRoomInfoResponse> {

    /* renamed from: a */
    public final JsonReader.C30138b f113529a;

    /* renamed from: b */
    public final AbstractC30154h f113530b;

    /* renamed from: c */
    public final AbstractC30154h f113531c;

    /* renamed from: d */
    public final AbstractC30154h f113532d;

    public GetRoomInfoResponseJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("audioState", "meetingId", C2964q.f3067f, "shareState", "videoState");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113529a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(Integer.TYPE, C35424v1.m143436k(), "audioState");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113530b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(String.class, C35424v1.m143436k(), "meetingId");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113531c = abstractC30154hM122124g2;
        AbstractC30154h abstractC30154hM122124g3 = moshi.m122124g(C30170x.m122176m(List.class, Member.class), C35424v1.m143436k(), C2964q.f3067f);
        C35645f0.m144275o(abstractC30154hM122124g3, "adapter(...)");
        this.f113532d = abstractC30154hM122124g3;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public GetRoomInfoResponse mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str = null;
        List list = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113529a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                num = (Integer) this.f113530b.mo121129b(reader);
                if (num == null) {
                    throw C37858c.m155786B("audioState", "audioState", reader);
                }
            } else if (iMo121995v0 == 1) {
                str = (String) this.f113531c.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("meetingId", "meetingId", reader);
                }
            } else if (iMo121995v0 == 2) {
                list = (List) this.f113532d.mo121129b(reader);
                if (list == null) {
                    throw C37858c.m155786B(C2964q.f3067f, C2964q.f3067f, reader);
                }
            } else if (iMo121995v0 == 3) {
                num2 = (Integer) this.f113530b.mo121129b(reader);
                if (num2 == null) {
                    throw C37858c.m155786B("shareState", "shareState", reader);
                }
            } else if (iMo121995v0 == 4 && (num3 = (Integer) this.f113530b.mo121129b(reader)) == null) {
                throw C37858c.m155786B("videoState", "videoState", reader);
            }
        }
        reader.mo121982j();
        Integer num4 = num2;
        if (num == null) {
            throw C37858c.m155805s("audioState", "audioState", reader);
        }
        int iIntValue = num.intValue();
        if (str == null) {
            throw C37858c.m155805s("meetingId", "meetingId", reader);
        }
        if (list == null) {
            throw C37858c.m155805s(C2964q.f3067f, C2964q.f3067f, reader);
        }
        if (num4 == null) {
            throw C37858c.m155805s("shareState", "shareState", reader);
        }
        int iIntValue2 = num4.intValue();
        if (num3 != null) {
            return new GetRoomInfoResponse(iIntValue, str, list, iIntValue2, num3.intValue());
        }
        throw C37858c.m155805s("videoState", "videoState", reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("GetRoomInfoResponse");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, GetRoomInfoResponse getRoomInfoResponse) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (getRoomInfoResponse != null) {
            writer.mo122078i();
            writer.mo122079l0("audioState");
            this.f113530b.mo121130m(writer, Integer.valueOf(getRoomInfoResponse.m121163a()));
            writer.mo122079l0("meetingId");
            this.f113531c.mo121130m(writer, getRoomInfoResponse.m121164b());
            writer.mo122079l0(C2964q.f3067f);
            this.f113532d.mo121130m(writer, getRoomInfoResponse.m121165c());
            writer.mo122079l0("shareState");
            this.f113530b.mo121130m(writer, Integer.valueOf(getRoomInfoResponse.m121166d()));
            writer.mo122079l0("videoState");
            this.f113530b.mo121130m(writer, Integer.valueOf(getRoomInfoResponse.m121167e()));
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
