package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26947q;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class NumberTypeAdapter extends TypeAdapter<Number> {

    /* renamed from: b */
    public static final InterfaceC26948r f101319b = m108108k(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* renamed from: a */
    public final InterfaceC26947q f101320a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.NumberTypeAdapter$a */
    public static /* synthetic */ class C26880a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101322a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f101322a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101322a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101322a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: j */
    public static InterfaceC26948r m108107j(InterfaceC26947q interfaceC26947q) {
        return interfaceC26947q == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f101319b : m108108k(interfaceC26947q);
    }

    /* renamed from: k */
    public static InterfaceC26948r m108108k(InterfaceC26947q interfaceC26947q) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                if (c2815a.m2968f() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    public NumberTypeAdapter(InterfaceC26947q interfaceC26947q) {
        this.f101320a = interfaceC26947q;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Number mo18837e(C3031a c3031a) throws IOException {
        JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
        int i11 = C26880a.f101322a[jsonTokenMo4741y0.ordinal()];
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3) {
                throw new JsonSyntaxException("Expecting number, got: " + jsonTokenMo4741y0 + "; at path " + c3031a.getPath());
            }
            return this.f101320a.readNumber(c3031a);
        }
        c3031a.mo4736u0();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Number number) throws IOException {
        c3033c.mo4747C0(number);
    }
}
