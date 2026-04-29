package p610h0;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33493s {

    /* renamed from: a */
    public static final JsonReader.C3693a f128229a = JsonReader.C3693a.m9545a("x", "y");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h0.s$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f128230a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f128230a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f128230a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f128230a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: e */
    public static PointF m135629e(JsonReader jsonReader, float f11) throws IOException {
        int i11 = a.f128230a[jsonReader.mo9536l0().ordinal()];
        if (i11 == 1) {
            return m135626b(jsonReader, f11);
        }
        if (i11 == 2) {
            return m135625a(jsonReader, f11);
        }
        if (i11 == 3) {
            return m135627c(jsonReader, f11);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo9536l0());
    }

    /* renamed from: f */
    public static List<PointF> m135630f(JsonReader jsonReader, float f11) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo9532g();
        while (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo9532g();
            arrayList.add(m135629e(jsonReader, f11));
            jsonReader.mo9534i();
        }
        jsonReader.mo9534i();
        return arrayList;
    }

    /* renamed from: a */
    public static PointF m135625a(JsonReader jsonReader, float f11) throws IOException {
        jsonReader.mo9532g();
        float fMo9544v = (float) jsonReader.mo9544v();
        float fMo9544v2 = (float) jsonReader.mo9544v();
        while (jsonReader.mo9536l0() != JsonReader.Token.END_ARRAY) {
            jsonReader.mo9541p0();
        }
        jsonReader.mo9534i();
        return new PointF(fMo9544v * f11, fMo9544v2 * f11);
    }

    /* renamed from: b */
    public static PointF m135626b(JsonReader jsonReader, float f11) throws IOException {
        float fMo9544v = (float) jsonReader.mo9544v();
        float fMo9544v2 = (float) jsonReader.mo9544v();
        while (jsonReader.mo9540p()) {
            jsonReader.mo9541p0();
        }
        return new PointF(fMo9544v * f11, fMo9544v2 * f11);
    }

    /* renamed from: c */
    public static PointF m135627c(JsonReader jsonReader, float f11) throws IOException {
        jsonReader.mo9533h();
        float fM135631g = 0.0f;
        float fM135631g2 = 0.0f;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128229a);
            if (iMo9538n0 != 0) {
                if (iMo9538n0 != 1) {
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                } else {
                    fM135631g2 = m135631g(jsonReader);
                }
            } else {
                fM135631g = m135631g(jsonReader);
            }
        }
        jsonReader.mo9535j();
        return new PointF(fM135631g * f11, fM135631g2 * f11);
    }

    @ColorInt
    /* renamed from: d */
    public static int m135628d(JsonReader jsonReader) throws IOException {
        jsonReader.mo9532g();
        int iMo9544v = (int) (jsonReader.mo9544v() * 255.0d);
        int iMo9544v2 = (int) (jsonReader.mo9544v() * 255.0d);
        int iMo9544v3 = (int) (jsonReader.mo9544v() * 255.0d);
        while (jsonReader.mo9540p()) {
            jsonReader.mo9541p0();
        }
        jsonReader.mo9534i();
        return Color.argb(255, iMo9544v, iMo9544v2, iMo9544v3);
    }

    /* renamed from: g */
    public static float m135631g(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenMo9536l0 = jsonReader.mo9536l0();
        int i11 = a.f128230a[tokenMo9536l0.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                jsonReader.mo9532g();
                float fMo9544v = (float) jsonReader.mo9544v();
                while (jsonReader.mo9540p()) {
                    jsonReader.mo9541p0();
                }
                jsonReader.mo9534i();
                return fMo9544v;
            }
            throw new IllegalArgumentException("Unknown value for token of type " + tokenMo9536l0);
        }
        return (float) jsonReader.mo9544v();
    }
}
