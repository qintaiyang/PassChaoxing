package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.C30170x;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProFileResponseJsonAdapter extends AbstractC30154h<ProFileResponse> {

    /* renamed from: a */
    public final JsonReader.C30138b f113585a;

    /* renamed from: b */
    public final AbstractC30154h f113586b;

    /* renamed from: c */
    public final AbstractC30154h f113587c;

    /* renamed from: d */
    public final AbstractC30154h f113588d;

    /* renamed from: e */
    public volatile Constructor f113589e;

    public ProFileResponseJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("ss", "userId", "logHost", "logs", "sdkConfig");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113585a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "ss");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113586b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(C30170x.m122176m(List.class, String.class), C35424v1.m143436k(), "logs");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113587c = abstractC30154hM122124g2;
        AbstractC30154h abstractC30154hM122124g3 = moshi.m122124g(C30170x.m122176m(List.class, SdkConfig.class), C35424v1.m143436k(), "sdkConfig");
        C35645f0.m144275o(abstractC30154hM122124g3, "adapter(...)");
        this.f113588d = abstractC30154hM122124g3;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ProFileResponse mo121129b(JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        char c11;
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        int i11 = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113585a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113586b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("ss", "ss", reader);
                }
            } else if (iMo121995v0 == 1) {
                str2 = (String) this.f113586b.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("userId", "userId", reader);
                }
            } else if (iMo121995v0 == 2) {
                str3 = (String) this.f113586b.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("logHost", "logHost", reader);
                }
            } else if (iMo121995v0 == 3) {
                list = (List) this.f113587c.mo121129b(reader);
                if (list == null) {
                    throw C37858c.m155786B("logs", "logs", reader);
                }
            } else if (iMo121995v0 == 4) {
                list2 = (List) this.f113588d.mo121129b(reader);
                i11 = -17;
            }
        }
        reader.mo121982j();
        if (i11 == -17) {
            if (str == null) {
                throw C37858c.m155805s("ss", "ss", reader);
            }
            if (str2 == null) {
                throw C37858c.m155805s("userId", "userId", reader);
            }
            if (str3 == null) {
                throw C37858c.m155805s("logHost", "logHost", reader);
            }
            if (list != null) {
                return new ProFileResponse(str, str2, str3, list, list2);
            }
            throw C37858c.m155805s("logs", "logs", reader);
        }
        Constructor declaredConstructor = this.f113589e;
        if (declaredConstructor == null) {
            c11 = 2;
            declaredConstructor = ProFileResponse.class.getDeclaredConstructor(String.class, String.class, String.class, List.class, List.class, Integer.TYPE, C37858c.f139797c);
            this.f113589e = declaredConstructor;
            C35645f0.m144275o(declaredConstructor, "also(...)");
        } else {
            c11 = 2;
        }
        if (str == null) {
            throw C37858c.m155805s("ss", "ss", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("userId", "userId", reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("logHost", "logHost", reader);
        }
        if (list == null) {
            throw C37858c.m155805s("logs", "logs", reader);
        }
        Integer numValueOf = Integer.valueOf(i11);
        Object[] objArr = new Object[7];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[c11] = str3;
        objArr[3] = list;
        objArr[4] = list2;
        objArr[5] = numValueOf;
        objArr[6] = null;
        Object objNewInstance = declaredConstructor.newInstance(objArr);
        C35645f0.m144275o(objNewInstance, "newInstance(...)");
        return (ProFileResponse) objNewInstance;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("ProFileResponse");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, ProFileResponse proFileResponse) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (proFileResponse != null) {
            writer.mo122078i();
            writer.mo122079l0("ss");
            this.f113586b.mo121130m(writer, proFileResponse.m121217d());
            writer.mo122079l0("userId");
            this.f113586b.mo121130m(writer, proFileResponse.m121218e());
            writer.mo122079l0("logHost");
            this.f113586b.mo121130m(writer, proFileResponse.m121214a());
            writer.mo122079l0("logs");
            this.f113587c.mo121130m(writer, proFileResponse.m121215b());
            writer.mo122079l0("sdkConfig");
            this.f113588d.mo121130m(writer, proFileResponse.m121216c());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
