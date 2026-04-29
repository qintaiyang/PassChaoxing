package p610h0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p500d0.C32329a;
import p500d0.C32330b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33480k {

    /* renamed from: f */
    public static final JsonReader.C3693a f128207f = JsonReader.C3693a.m9545a("ef");

    /* renamed from: g */
    public static final JsonReader.C3693a f128208g = JsonReader.C3693a.m9545a("nm", "v");

    /* renamed from: a */
    public C32329a f128209a;

    /* renamed from: b */
    public C32330b f128210b;

    /* renamed from: c */
    public C32330b f128211c;

    /* renamed from: d */
    public C32330b f128212d;

    /* renamed from: e */
    public C32330b f128213e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m135609a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        jsonReader.mo9533h();
        String strMo9531f0 = "";
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128208g);
            if (iMo9538n0 != 0) {
                char c11 = 1;
                if (iMo9538n0 != 1) {
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                } else {
                    strMo9531f0.getClass();
                    switch (strMo9531f0.hashCode()) {
                        case 353103893:
                            if (!strMo9531f0.equals("Distance")) {
                                c11 = 65535;
                                break;
                            } else {
                                c11 = 0;
                                break;
                            }
                        case 397447147:
                            if (!strMo9531f0.equals("Opacity")) {
                            }
                            break;
                        case 1041377119:
                            if (strMo9531f0.equals("Direction")) {
                                c11 = 2;
                                break;
                            }
                            break;
                        case 1379387491:
                            if (strMo9531f0.equals("Shadow Color")) {
                                c11 = 3;
                                break;
                            }
                            break;
                        case 1383710113:
                            if (strMo9531f0.equals("Softness")) {
                                c11 = 4;
                                break;
                            }
                            break;
                    }
                    switch (c11) {
                        case 0:
                            this.f128212d = C33466d.m135584e(jsonReader, c3677k);
                            break;
                        case 1:
                            this.f128210b = C33466d.m135585f(jsonReader, c3677k, false);
                            break;
                        case 2:
                            this.f128211c = C33466d.m135585f(jsonReader, c3677k, false);
                            break;
                        case 3:
                            this.f128209a = C33466d.m135582c(jsonReader, c3677k);
                            break;
                        case 4:
                            this.f128213e = C33466d.m135584e(jsonReader, c3677k);
                            break;
                        default:
                            jsonReader.mo9541p0();
                            break;
                    }
                }
            } else {
                strMo9531f0 = jsonReader.mo9531f0();
            }
        }
        jsonReader.mo9535j();
    }

    @Nullable
    /* renamed from: b */
    public C33478j m135610b(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32330b c32330b;
        C32330b c32330b2;
        C32330b c32330b3;
        C32330b c32330b4;
        while (jsonReader.mo9540p()) {
            if (jsonReader.mo9538n0(f128207f) != 0) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                jsonReader.mo9532g();
                while (jsonReader.mo9540p()) {
                    m135609a(jsonReader, c3677k);
                }
                jsonReader.mo9534i();
            }
        }
        C32329a c32329a = this.f128209a;
        if (c32329a != null && (c32330b = this.f128210b) != null && (c32330b2 = this.f128211c) != null && (c32330b3 = this.f128212d) != null && (c32330b4 = this.f128213e) != null) {
            return new C33478j(c32329a, c32330b, c32330b2, c32330b3, c32330b4);
        }
        return null;
    }
}
