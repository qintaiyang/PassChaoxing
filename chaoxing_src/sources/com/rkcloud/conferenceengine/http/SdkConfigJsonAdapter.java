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
public final class SdkConfigJsonAdapter extends AbstractC30154h<SdkConfig> {

    /* renamed from: a */
    public final JsonReader.C30138b f113614a;

    /* renamed from: b */
    public final AbstractC30154h f113615b;

    /* renamed from: c */
    public final AbstractC30154h f113616c;

    /* renamed from: d */
    public final AbstractC30154h f113617d;

    /* renamed from: e */
    public final AbstractC30154h f113618e;

    /* renamed from: f */
    public volatile Constructor f113619f;

    public SdkConfigJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("name", "enable", "mode", "list");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113614a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "name");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113615b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Boolean.class, C35424v1.m143436k(), "enable");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113616c = abstractC30154hM122124g2;
        AbstractC30154h abstractC30154hM122124g3 = moshi.m122124g(String.class, C35424v1.m143436k(), "mode");
        C35645f0.m144275o(abstractC30154hM122124g3, "adapter(...)");
        this.f113617d = abstractC30154hM122124g3;
        AbstractC30154h abstractC30154hM122124g4 = moshi.m122124g(C30170x.m122176m(List.class, String.class), C35424v1.m143436k(), "list");
        C35645f0.m144275o(abstractC30154hM122124g4, "adapter(...)");
        this.f113618e = abstractC30154hM122124g4;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SdkConfig mo121129b(JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        char c11;
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        int i11 = -1;
        String str = null;
        Boolean bool = null;
        String str2 = null;
        List list = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113614a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                str = (String) this.f113615b.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("name", "name", reader);
                }
            } else if (iMo121995v0 == 1) {
                bool = (Boolean) this.f113616c.mo121129b(reader);
                i11 &= -3;
            } else if (iMo121995v0 == 2) {
                str2 = (String) this.f113617d.mo121129b(reader);
                i11 &= -5;
            } else if (iMo121995v0 == 3) {
                list = (List) this.f113618e.mo121129b(reader);
                i11 &= -9;
            }
        }
        reader.mo121982j();
        if (i11 == -15) {
            if (str != null) {
                return new SdkConfig(str, bool, str2, list);
            }
            throw C37858c.m155805s("name", "name", reader);
        }
        Constructor declaredConstructor = this.f113619f;
        if (declaredConstructor == null) {
            c11 = 5;
            declaredConstructor = SdkConfig.class.getDeclaredConstructor(String.class, Boolean.class, String.class, List.class, Integer.TYPE, C37858c.f139797c);
            this.f113619f = declaredConstructor;
            C35645f0.m144275o(declaredConstructor, "also(...)");
        } else {
            c11 = 5;
        }
        if (str == null) {
            throw C37858c.m155805s("name", "name", reader);
        }
        Integer numValueOf = Integer.valueOf(i11);
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = bool;
        objArr[2] = str2;
        objArr[3] = list;
        objArr[4] = numValueOf;
        objArr[c11] = null;
        Object objNewInstance = declaredConstructor.newInstance(objArr);
        C35645f0.m144275o(objNewInstance, "newInstance(...)");
        return (SdkConfig) objNewInstance;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("SdkConfig");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, SdkConfig sdkConfig) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (sdkConfig != null) {
            writer.mo122078i();
            writer.mo122079l0("name");
            this.f113615b.mo121130m(writer, sdkConfig.m121240d());
            writer.mo122079l0("enable");
            this.f113616c.mo121130m(writer, sdkConfig.m121237a());
            writer.mo122079l0("mode");
            this.f113617d.mo121130m(writer, sdkConfig.m121239c());
            writer.mo122079l0("list");
            this.f113618e.mo121130m(writer, sdkConfig.m121238b());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
