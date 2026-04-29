package com.rkcloud.conferenceengine.device.action;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class TelephonyJsonAdapter extends AbstractC30154h<Telephony> {

    /* renamed from: a */
    public final JsonReader.C30138b f113509a;

    /* renamed from: b */
    public final AbstractC30154h f113510b;

    /* renamed from: c */
    public final AbstractC30154h f113511c;

    /* renamed from: d */
    public volatile Constructor f113512d;

    public TelephonyJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("state", "subtype", "timestamp");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113509a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "state");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113510b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Long.TYPE, C35424v1.m143436k(), "timestamp");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113511c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Telephony mo121129b(JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(reader, "reader");
        Long l11 = 0L;
        reader.mo121979h();
        String str = null;
        String str2 = null;
        int i11 = -1;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113509a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113510b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("state", "state", reader);
                }
            } else if (iMo121995v0 == 1) {
                str2 = (String) this.f113510b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("subtype", "subtype", reader);
                }
                i11 &= -3;
            } else if (iMo121995v0 == 2) {
                l11 = (Long) this.f113511c.mo121129b(reader);
                if (l11 == null) {
                    throw C37858c.m155786B("timestamp", "timestamp", reader);
                }
                i11 &= -5;
            } else {
                continue;
            }
        }
        reader.mo121982j();
        if (i11 == -7) {
            if (str == null) {
                throw C37858c.m155805s("state", "state", reader);
            }
            C35645f0.m144274n(str2, "null cannot be cast to non-null type kotlin.String");
            return new Telephony(str, str2, l11.longValue());
        }
        Constructor declaredConstructor = this.f113512d;
        if (declaredConstructor == null) {
            declaredConstructor = Telephony.class.getDeclaredConstructor(String.class, String.class, Long.TYPE, Integer.TYPE, C37858c.f139797c);
            this.f113512d = declaredConstructor;
            C35645f0.m144275o(declaredConstructor, "also(...)");
        }
        if (str == null) {
            throw C37858c.m155805s("state", "state", reader);
        }
        Object objNewInstance = declaredConstructor.newInstance(str, str2, l11, Integer.valueOf(i11), null);
        C35645f0.m144275o(objNewInstance, "newInstance(...)");
        return (Telephony) objNewInstance;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Telephony");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, Telephony telephony) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (telephony != null) {
            writer.mo122078i();
            writer.mo122079l0("state");
            this.f113510b.mo121130m(writer, telephony.m121148a());
            writer.mo122079l0("subtype");
            this.f113510b.mo121130m(writer, telephony.m121149b());
            writer.mo122079l0("timestamp");
            this.f113511c.mo121130m(writer, Long.valueOf(telephony.m121150c()));
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
