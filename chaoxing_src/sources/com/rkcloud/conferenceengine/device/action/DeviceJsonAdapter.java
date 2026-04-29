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
public final class DeviceJsonAdapter extends AbstractC30154h<Device> {

    /* renamed from: a */
    public final JsonReader.C30138b f113502a;

    /* renamed from: b */
    public final AbstractC30154h f113503b;

    /* renamed from: c */
    public final AbstractC30154h f113504c;

    /* renamed from: d */
    public volatile Constructor f113505d;

    public DeviceJsonAdapter(C30166t moshi) {
        C35645f0.m144276p(moshi, "moshi");
        JsonReader.C30138b c30138bM122000a = JsonReader.C30138b.m122000a("name", "devicetype", "state", "type", "subtype", "timestamp");
        C35645f0.m144275o(c30138bM122000a, "of(...)");
        this.f113502a = c30138bM122000a;
        AbstractC30154h abstractC30154hM122124g = moshi.m122124g(String.class, C35424v1.m143436k(), "name");
        C35645f0.m144275o(abstractC30154hM122124g, "adapter(...)");
        this.f113503b = abstractC30154hM122124g;
        AbstractC30154h abstractC30154hM122124g2 = moshi.m122124g(Long.TYPE, C35424v1.m143436k(), "timestamp");
        C35645f0.m144275o(abstractC30154hM122124g2, "adapter(...)");
        this.f113504c = abstractC30154hM122124g2;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Device mo121129b(JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        char c11;
        C35645f0.m144276p(reader, "reader");
        Long l11 = 0L;
        reader.mo121979h();
        int i11 = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (reader.mo121988q()) {
            switch (reader.mo121995v0(this.f113502a)) {
                case -1:
                    reader.mo121970A0();
                    reader.mo121971B0();
                    break;
                case 0:
                    str = (String) this.f113503b.mo121129b(reader);
                    if (str == null) {
                        throw C37858c.m155786B("name", "name", reader);
                    }
                    break;
                case 1:
                    str2 = (String) this.f113503b.mo121129b(reader);
                    if (str2 == null) {
                        throw C37858c.m155786B("deviceType", "devicetype", reader);
                    }
                    break;
                case 2:
                    str3 = (String) this.f113503b.mo121129b(reader);
                    if (str3 == null) {
                        throw C37858c.m155786B("state", "state", reader);
                    }
                    i11 &= -5;
                    break;
                case 3:
                    str4 = (String) this.f113503b.mo121129b(reader);
                    if (str4 == null) {
                        throw C37858c.m155786B("type", "type", reader);
                    }
                    i11 &= -9;
                    break;
                case 4:
                    str5 = (String) this.f113503b.mo121129b(reader);
                    if (str5 == null) {
                        throw C37858c.m155786B("subtype", "subtype", reader);
                    }
                    i11 &= -17;
                    break;
                case 5:
                    l11 = (Long) this.f113504c.mo121129b(reader);
                    if (l11 == null) {
                        throw C37858c.m155786B("timestamp", "timestamp", reader);
                    }
                    i11 &= -33;
                    break;
            }
        }
        reader.mo121982j();
        if (i11 == -61) {
            if (str == null) {
                throw C37858c.m155805s("name", "name", reader);
            }
            if (str2 == null) {
                throw C37858c.m155805s("deviceType", "devicetype", reader);
            }
            C35645f0.m144274n(str3, "null cannot be cast to non-null type kotlin.String");
            C35645f0.m144274n(str4, "null cannot be cast to non-null type kotlin.String");
            C35645f0.m144274n(str5, "null cannot be cast to non-null type kotlin.String");
            return new Device(str, str2, str3, str4, str5, l11.longValue());
        }
        Constructor declaredConstructor = this.f113505d;
        if (declaredConstructor == null) {
            c11 = 7;
            declaredConstructor = Device.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, Long.TYPE, Integer.TYPE, C37858c.f139797c);
            this.f113505d = declaredConstructor;
            C35645f0.m144275o(declaredConstructor, "also(...)");
        } else {
            c11 = 7;
        }
        if (str == null) {
            throw C37858c.m155805s("name", "name", reader);
        }
        if (str2 == null) {
            throw C37858c.m155805s("deviceType", "devicetype", reader);
        }
        Integer numValueOf = Integer.valueOf(i11);
        Object[] objArr = new Object[8];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        objArr[3] = str4;
        objArr[4] = str5;
        objArr[5] = l11;
        objArr[6] = numValueOf;
        objArr[c11] = null;
        Object objNewInstance = declaredConstructor.newInstance(objArr);
        C35645f0.m144275o(objNewInstance, "newInstance(...)");
        return (Device) objNewInstance;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Device");
        sb2.append(')');
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo121130m(AbstractC30163q writer, Device device) throws IOException {
        C35645f0.m144276p(writer, "writer");
        if (device != null) {
            writer.mo122078i();
            writer.mo122079l0("name");
            this.f113503b.mo121130m(writer, device.m121141b());
            writer.mo122079l0("devicetype");
            this.f113503b.mo121130m(writer, device.m121140a());
            writer.mo122079l0("state");
            this.f113503b.mo121130m(writer, device.m121142c());
            writer.mo122079l0("type");
            this.f113503b.mo121130m(writer, device.m121145f());
            writer.mo122079l0("subtype");
            this.f113503b.mo121130m(writer, device.m121143d());
            writer.mo122079l0("timestamp");
            this.f113504c.mo121130m(writer, Long.valueOf(device.m121144e()));
            writer.mo122083v();
            return;
        }
        throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
    }
}
