package p610h0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p531e0.InterfaceC32672c;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33474h {

    /* renamed from: a */
    public static final JsonReader.C3693a f128195a = JsonReader.C3693a.m9545a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC32672c m135599a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        InterfaceC32672c interfaceC32672cM135595a;
        String strMo9531f0;
        jsonReader.mo9533h();
        char c11 = 2;
        int iMo9529D = 2;
        while (true) {
            interfaceC32672cM135595a = null;
            if (jsonReader.mo9540p()) {
                int iMo9538n0 = jsonReader.mo9538n0(f128195a);
                if (iMo9538n0 != 0) {
                    if (iMo9538n0 != 1) {
                        jsonReader.mo9539o0();
                        jsonReader.mo9541p0();
                    } else {
                        iMo9529D = jsonReader.mo9529D();
                    }
                } else {
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                }
            } else {
                strMo9531f0 = null;
                break;
            }
        }
        if (strMo9531f0 == null) {
            return null;
        }
        switch (strMo9531f0.hashCode()) {
            case 3239:
                if (!strMo9531f0.equals("el")) {
                    c11 = 65535;
                    break;
                } else {
                    c11 = 0;
                    break;
                }
            case 3270:
                if (strMo9531f0.equals("fl")) {
                    c11 = 1;
                    break;
                }
                break;
            case 3295:
                if (!strMo9531f0.equals("gf")) {
                }
                break;
            case 3307:
                if (strMo9531f0.equals("gr")) {
                    c11 = 3;
                    break;
                }
                break;
            case 3308:
                if (strMo9531f0.equals("gs")) {
                    c11 = 4;
                    break;
                }
                break;
            case 3488:
                if (strMo9531f0.equals("mm")) {
                    c11 = 5;
                    break;
                }
                break;
            case 3633:
                if (strMo9531f0.equals("rc")) {
                    c11 = 6;
                    break;
                }
                break;
            case 3634:
                if (strMo9531f0.equals("rd")) {
                    c11 = 7;
                    break;
                }
                break;
            case 3646:
                if (strMo9531f0.equals("rp")) {
                    c11 = '\b';
                    break;
                }
                break;
            case 3669:
                if (strMo9531f0.equals("sh")) {
                    c11 = '\t';
                    break;
                }
                break;
            case 3679:
                if (strMo9531f0.equals("sr")) {
                    c11 = '\n';
                    break;
                }
                break;
            case 3681:
                if (strMo9531f0.equals("st")) {
                    c11 = 11;
                    break;
                }
                break;
            case 3705:
                if (strMo9531f0.equals("tm")) {
                    c11 = '\f';
                    break;
                }
                break;
            case 3710:
                if (strMo9531f0.equals("tr")) {
                    c11 = '\r';
                    break;
                }
                break;
        }
        switch (c11) {
            case 0:
                interfaceC32672cM135595a = C33470f.m135595a(jsonReader, c3677k, iMo9529D);
                break;
            case 1:
                interfaceC32672cM135595a = C33477i0.m135602a(jsonReader, c3677k);
                break;
            case 2:
                interfaceC32672cM135595a = C33490p.m135622a(jsonReader, c3677k);
                break;
            case 3:
                interfaceC32672cM135595a = C33479j0.m135608a(jsonReader, c3677k);
                break;
            case 4:
                interfaceC32672cM135595a = C33491q.m135623a(jsonReader, c3677k);
                break;
            case 5:
                interfaceC32672cM135595a = C33499y.m135651a(jsonReader);
                c3677k.m9368a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC32672cM135595a = C33467d0.m135591a(jsonReader, c3677k);
                break;
            case 7:
                interfaceC32672cM135595a = C33471f0.m135596a(jsonReader, c3677k);
                break;
            case '\b':
                interfaceC32672cM135595a = C33469e0.m135594a(jsonReader, c3677k);
                break;
            case '\t':
                interfaceC32672cM135595a = C33481k0.m135611a(jsonReader, c3677k);
                break;
            case '\n':
                interfaceC32672cM135595a = C33465c0.m135579a(jsonReader, c3677k, iMo9529D);
                break;
            case 11:
                interfaceC32672cM135595a = C33483l0.m135613a(jsonReader, c3677k);
                break;
            case '\f':
                interfaceC32672cM135595a = C33485m0.m135615a(jsonReader, c3677k);
                break;
            case '\r':
                interfaceC32672cM135595a = C33464c.m135578g(jsonReader, c3677k);
                break;
            default:
                C33735f.m136628e("Unknown shape type " + strMo9531f0);
                break;
        }
        while (jsonReader.mo9540p()) {
            jsonReader.mo9541p0();
        }
        jsonReader.mo9535j();
        return interfaceC32672cM135595a;
    }
}
