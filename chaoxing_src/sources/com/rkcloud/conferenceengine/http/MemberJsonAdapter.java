package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MemberJsonAdapter extends AbstractC30154h<Member> {

    /* renamed from: a */
    public final JsonReader.C30138b f113563a;

    /* renamed from: b */
    public final AbstractC30154h f113564b;

    /* renamed from: c */
    public final AbstractC30154h f113565c;

    public MemberJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("audioState", "joinTime", "leaveTime", "shareState", "userId", C41199a.f149530c, "videoState");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113563a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(Integer.TYPE, C35424v1.m143436k(), "audioState");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113564b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(String.class, C35424v1.m143436k(), "joinTime");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113565c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Member mo121129b(JsonReader reader) throws IOException {
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (true) {
            Integer num4 = num;
            if (!reader.mo121988q()) {
                reader.mo121982j();
                Integer num5 = num2;
                if (num4 == null) {
                    throw C37858c.m155805s("audioState", "audioState", reader);
                }
                int iIntValue = num4.intValue();
                if (str == null) {
                    throw C37858c.m155805s("joinTime", "joinTime", reader);
                }
                if (str2 == null) {
                    throw C37858c.m155805s("leaveTime", "leaveTime", reader);
                }
                if (num5 == null) {
                    throw C37858c.m155805s("shareState", "shareState", reader);
                }
                int iIntValue2 = num5.intValue();
                if (str3 == null) {
                    throw C37858c.m155805s("userId", "userId", reader);
                }
                if (str4 == null) {
                    throw C37858c.m155805s(C41199a.f149530c, C41199a.f149530c, reader);
                }
                if (num3 != null) {
                    return new Member(iIntValue, str, str2, iIntValue2, str3, str4, num3.intValue());
                }
                throw C37858c.m155805s("videoState", "videoState", reader);
            }
            switch (reader.mo121995v0(this.f113563a)) {
                case -1:
                    reader.mo121970A0();
                    reader.mo121971B0();
                    break;
                case 0:
                    num = (Integer) this.f113564b.mo121129b(reader);
                    if (num == null) {
                        throw C37858c.m155786B("audioState", "audioState", reader);
                    }
                    continue;
                case 1:
                    str = (String) this.f113565c.mo121129b(reader);
                    if (str == null) {
                        throw C37858c.m155786B("joinTime", "joinTime", reader);
                    }
                    break;
                case 2:
                    str2 = (String) this.f113565c.mo121129b(reader);
                    if (str2 == null) {
                        throw C37858c.m155786B("leaveTime", "leaveTime", reader);
                    }
                    break;
                case 3:
                    num2 = (Integer) this.f113564b.mo121129b(reader);
                    if (num2 == null) {
                        throw C37858c.m155786B("shareState", "shareState", reader);
                    }
                    break;
                case 4:
                    str3 = (String) this.f113565c.mo121129b(reader);
                    if (str3 == null) {
                        throw C37858c.m155786B("userId", "userId", reader);
                    }
                    break;
                case 5:
                    str4 = (String) this.f113565c.mo121129b(reader);
                    if (str4 == null) {
                        throw C37858c.m155786B(C41199a.f149530c, C41199a.f149530c, reader);
                    }
                    break;
                case 6:
                    num3 = (Integer) this.f113564b.mo121129b(reader);
                    if (num3 == null) {
                        throw C37858c.m155786B("videoState", "videoState", reader);
                    }
                    break;
            }
            num = num4;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Member");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, Member member) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (member != null) {
            writer.mo122078i();
            writer.mo122079l0("audioState");
            this.f113564b.mo121130m(writer, Integer.valueOf(member.m121192a()));
            writer.mo122079l0("joinTime");
            this.f113565c.mo121130m(writer, member.m121193b());
            writer.mo122079l0("leaveTime");
            this.f113565c.mo121130m(writer, member.m121194c());
            writer.mo122079l0("shareState");
            this.f113564b.mo121130m(writer, Integer.valueOf(member.m121195d()));
            writer.mo122079l0("userId");
            this.f113565c.mo121130m(writer, member.m121196e());
            writer.mo122079l0(C41199a.f149530c);
            this.f113565c.mo121130m(writer, member.m121197f());
            writer.mo122079l0("videoState");
            this.f113564b.mo121130m(writer, Integer.valueOf(member.m121198g()));
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
