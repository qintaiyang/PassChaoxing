package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.chaoxing.mobile.login.C16774n;
import java.io.IOException;
import p500d0.C32332d;
import p500d0.C32336h;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33498x {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mask m135650a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        String strMo9530c0;
        char c11;
        jsonReader.mo9533h();
        Mask.MaskMode maskMode = null;
        C32336h c32336hM135590k = null;
        C32332d c32332dM135587h = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            strMo9530c0 = jsonReader.mo9530c0();
            strMo9530c0.getClass();
            c11 = 3;
            switch (strMo9530c0) {
                case "o":
                    c32332dM135587h = C33466d.m135587h(jsonReader, c3677k);
                    break;
                case "pt":
                    c32336hM135590k = C33466d.m135590k(jsonReader, c3677k);
                    break;
                case "inv":
                    zMo9542q = jsonReader.mo9542q();
                    break;
                case "mode":
                    String strMo9531f0 = jsonReader.mo9531f0();
                    strMo9531f0.getClass();
                    switch (strMo9531f0.hashCode()) {
                        case 97:
                            if (!strMo9531f0.equals("a")) {
                                c11 = 65535;
                                break;
                            } else {
                                c11 = 0;
                                break;
                            }
                        case 105:
                            if (strMo9531f0.equals("i")) {
                                c11 = 1;
                                break;
                            }
                            break;
                        case 110:
                            if (strMo9531f0.equals(C16774n.f59671j)) {
                                c11 = 2;
                                break;
                            }
                            break;
                        case 115:
                            if (!strMo9531f0.equals("s")) {
                            }
                            break;
                    }
                    switch (c11) {
                        case 0:
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case 1:
                            c3677k.m9368a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case 2:
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case 3:
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            C33735f.m136628e("Unknown mask mode " + strMo9530c0 + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                default:
                    jsonReader.mo9541p0();
                    break;
            }
        }
        jsonReader.mo9535j();
        return new Mask(maskMode, c32336hM135590k, c32332dM135587h, zMo9542q);
    }
}
