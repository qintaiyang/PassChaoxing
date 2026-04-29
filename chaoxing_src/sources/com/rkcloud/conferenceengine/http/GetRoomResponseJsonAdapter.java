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
public final class GetRoomResponseJsonAdapter extends AbstractC30154h<GetRoomResponse> {

    /* renamed from: a */
    public final JsonReader.C30138b f113541a;

    /* renamed from: b */
    public final AbstractC30154h f113542b;

    /* renamed from: c */
    public final AbstractC30154h f113543c;

    public GetRoomResponseJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("meetingId", "roomServer");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113541a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "meetingId");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113542b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(RoomServer.class, C35424v1.m143436k(), "roomServer");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113543c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public GetRoomResponse mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        String str = null;
        RoomServer roomServer = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113541a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113542b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("meetingId", "meetingId", reader);
                }
            } else if (iMo121995v0 == 1 && (roomServer = (RoomServer) this.f113543c.mo121129b(reader)) == null) {
                throw C37858c.m155786B("roomServer", "roomServer", reader);
            }
        }
        reader.mo121982j();
        if (str == null) {
            throw C37858c.m155805s("meetingId", "meetingId", reader);
        }
        if (roomServer != null) {
            return new GetRoomResponse(str, roomServer);
        }
        throw C37858c.m155805s("roomServer", "roomServer", reader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("GetRoomResponse");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, GetRoomResponse getRoomResponse) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (getRoomResponse != null) {
            writer.mo122078i();
            writer.mo122079l0("meetingId");
            this.f113542b.mo121130m(writer, getRoomResponse.m121176a());
            writer.mo122079l0("roomServer");
            this.f113543c.mo121130m(writer, getRoomResponse.m121177b());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
