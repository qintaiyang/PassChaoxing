package p222h0;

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
public class C5969s {

    /* renamed from: a */
    public static final JsonReader.C3168a f18635a = JsonReader.C3168a.m6257a("x", "y");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h0.s$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18636a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f18636a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18636a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18636a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: e */
    public static PointF m20076e(JsonReader jsonReader, float f10) throws IOException {
        int i9 = a.f18636a[jsonReader.mo6248l0().ordinal()];
        if (i9 == 1) {
            return m20073b(jsonReader, f10);
        }
        if (i9 == 2) {
            return m20072a(jsonReader, f10);
        }
        if (i9 == 3) {
            return m20074c(jsonReader, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo6248l0());
    }

    /* renamed from: f */
    public static List<PointF> m20077f(JsonReader jsonReader, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo6244g();
        while (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo6244g();
            arrayList.add(m20076e(jsonReader, f10));
            jsonReader.mo6246i();
        }
        jsonReader.mo6246i();
        return arrayList;
    }

    /* renamed from: a */
    public static PointF m20072a(JsonReader jsonReader, float f10) throws IOException {
        jsonReader.mo6244g();
        float fMo6256v = (float) jsonReader.mo6256v();
        float fMo6256v2 = (float) jsonReader.mo6256v();
        while (jsonReader.mo6248l0() != JsonReader.Token.END_ARRAY) {
            jsonReader.mo6253p0();
        }
        jsonReader.mo6246i();
        return new PointF(fMo6256v * f10, fMo6256v2 * f10);
    }

    /* renamed from: b */
    public static PointF m20073b(JsonReader jsonReader, float f10) throws IOException {
        float fMo6256v = (float) jsonReader.mo6256v();
        float fMo6256v2 = (float) jsonReader.mo6256v();
        while (jsonReader.mo6252p()) {
            jsonReader.mo6253p0();
        }
        return new PointF(fMo6256v * f10, fMo6256v2 * f10);
    }

    /* renamed from: c */
    public static PointF m20074c(JsonReader jsonReader, float f10) throws IOException {
        jsonReader.mo6245h();
        float fM20078g = 0.0f;
        float fM20078g2 = 0.0f;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18635a);
            if (iMo6250n0 != 0) {
                if (iMo6250n0 != 1) {
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                } else {
                    fM20078g2 = m20078g(jsonReader);
                }
            } else {
                fM20078g = m20078g(jsonReader);
            }
        }
        jsonReader.mo6247j();
        return new PointF(fM20078g * f10, fM20078g2 * f10);
    }

    @ColorInt
    /* renamed from: d */
    public static int m20075d(JsonReader jsonReader) throws IOException {
        jsonReader.mo6244g();
        int iMo6256v = (int) (jsonReader.mo6256v() * 255.0d);
        int iMo6256v2 = (int) (jsonReader.mo6256v() * 255.0d);
        int iMo6256v3 = (int) (jsonReader.mo6256v() * 255.0d);
        while (jsonReader.mo6252p()) {
            jsonReader.mo6253p0();
        }
        jsonReader.mo6246i();
        return Color.argb(255, iMo6256v, iMo6256v2, iMo6256v3);
    }

    /* renamed from: g */
    public static float m20078g(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenMo6248l0 = jsonReader.mo6248l0();
        int i9 = a.f18636a[tokenMo6248l0.ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                jsonReader.mo6244g();
                float fMo6256v = (float) jsonReader.mo6256v();
                while (jsonReader.mo6252p()) {
                    jsonReader.mo6253p0();
                }
                jsonReader.mo6246i();
                return fMo6256v;
            }
            throw new IllegalArgumentException("Unknown value for token of type " + tokenMo6248l0);
        }
        return (float) jsonReader.mo6256v();
    }
}
