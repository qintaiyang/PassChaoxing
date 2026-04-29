package com.rkcloud.conferenceengine.device.action;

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
public final class ActionRequestJsonAdapter extends AbstractC30154h<ActionRequest> {

    /* renamed from: a */
    public final JsonReader.C30138b f113492a;

    /* renamed from: b */
    public final AbstractC30154h f113493b;

    /* renamed from: c */
    public final AbstractC30154h f113494c;

    /* renamed from: d */
    public volatile Constructor f113495d;

    public ActionRequestJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("data", "meetingId", "roomId", "uid", "type");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113492a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(C30170x.m122176m(List.class, Object.class), C35424v1.m143436k(), "data");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113493b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(String.class, C35424v1.m143436k(), "meetingId");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113494c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ActionRequest mo121129b(JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        char c11;
        C35645f0.m144276p(reader, "reader");
        reader.mo121979h();
        int i11 = -1;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (reader.mo121988q()) {
            int iMo121995v0 = reader.mo121995v0(this.f113492a);
            if (iMo121995v0 == -1) {
                reader.mo121970A0();
                reader.mo121971B0();
            } else if (iMo121995v0 == 0) {
                list = (List) this.f113493b.mo121129b(reader);
                if (list == null) {
                    throw C37858c.m155786B("data_", "data", reader);
                }
            } else if (iMo121995v0 == 1) {
                str = (String) this.f113494c.mo121129b(reader);
                if (str == null) {
                    throw C37858c.m155786B("meetingId", "meetingId", reader);
                }
            } else if (iMo121995v0 == 2) {
                str2 = (String) this.f113494c.mo121129b(reader);
                if (str2 == null) {
                    throw C37858c.m155786B("roomId", "roomId", reader);
                }
            } else if (iMo121995v0 == 3) {
                str3 = (String) this.f113494c.mo121129b(reader);
                if (str3 == null) {
                    throw C37858c.m155786B("uid", "uid", reader);
                }
            } else if (iMo121995v0 == 4) {
                str4 = (String) this.f113494c.mo121129b(reader);
                if (str4 == null) {
                    throw C37858c.m155786B("type", "type", reader);
                }
                i11 = -17;
            } else {
                continue;
            }
        }
        reader.mo121982j();
        if (i11 == -17) {
            if (list == null) {
                throw C37858c.m155805s("data_", "data", reader);
            }
            if (str == null) {
                throw C37858c.m155805s("meetingId", "meetingId", reader);
            }
            if (str2 == null) {
                throw C37858c.m155805s("roomId", "roomId", reader);
            }
            if (str3 == null) {
                throw C37858c.m155805s("uid", "uid", reader);
            }
            C35645f0.m144274n(str4, "null cannot be cast to non-null type kotlin.String");
            return new ActionRequest(list, str, str2, str3, str4);
        }
        Constructor declaredConstructor = this.f113495d;
        if (declaredConstructor == null) {
            c11 = 1;
            declaredConstructor = ActionRequest.class.getDeclaredConstructor(List.class, String.class, String.class, String.class, String.class, Integer.TYPE, C37858c.f139797c);
            this.f113495d = declaredConstructor;
            C35645f0.m144275o(declaredConstructor, "also(...)");
        } else {
            c11 = 1;
        }
        if (list == null) {
            throw C37858c.m155805s("data_", "data", reader);
        }
        if (str == null) {
            throw C37858c.m155805s("meetingId", "meetingId", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("roomId", "roomId", reader);
        }
        if (str3 == null) {
            throw C37858c.m155805s("uid", "uid", reader);
        }
        Integer numValueOf = Integer.valueOf(i11);
        Object[] objArr = new Object[7];
        objArr[0] = list;
        objArr[c11] = str;
        objArr[2] = str2;
        objArr[3] = str3;
        objArr[4] = str4;
        objArr[5] = numValueOf;
        objArr[6] = null;
        Object objNewInstance = declaredConstructor.newInstance(objArr);
        C35645f0.m144275o(objNewInstance, "newInstance(...)");
        return (ActionRequest) objNewInstance;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("ActionRequest");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, ActionRequest actionRequest) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (actionRequest != null) {
            writer.mo122078i();
            writer.mo122079l0("data");
            this.f113493b.mo121130m(writer, actionRequest.m121133a());
            writer.mo122079l0("meetingId");
            this.f113494c.mo121130m(writer, actionRequest.m121134b());
            writer.mo122079l0("roomId");
            this.f113494c.mo121130m(writer, actionRequest.m121135c());
            writer.mo122079l0("uid");
            this.f113494c.mo121130m(writer, actionRequest.m121137e());
            writer.mo122079l0("type");
            this.f113494c.mo121130m(writer, actionRequest.m121136d());
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
