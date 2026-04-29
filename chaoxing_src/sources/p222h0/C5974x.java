package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5658d;
import p178d0.C5662h;
import p179d1.InterfaceC5687r;
import p232i0.C6002f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5974x {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mask m20097a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        String strMo6242c0;
        char c10;
        jsonReader.mo6245h();
        Mask.MaskMode maskMode = null;
        C5662h c5662hM20037k = null;
        C5658d c5658dM20034h = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            strMo6242c0 = jsonReader.mo6242c0();
            strMo6242c0.getClass();
            c10 = 3;
            switch (strMo6242c0) {
                case "o":
                    c5658dM20034h = C5942d.m20034h(jsonReader, c3152k);
                    break;
                case "pt":
                    c5662hM20037k = C5942d.m20037k(jsonReader, c3152k);
                    break;
                case "inv":
                    zMo6254q = jsonReader.mo6254q();
                    break;
                case "mode":
                    String strMo6243f0 = jsonReader.mo6243f0();
                    strMo6243f0.getClass();
                    switch (strMo6243f0.hashCode()) {
                        case InterfaceC5687r.f17515U /* 97 */:
                            if (!strMo6243f0.equals("a")) {
                                c10 = 65535;
                                break;
                            } else {
                                c10 = 0;
                                break;
                            }
                        case InterfaceC5687r.f17523Y /* 105 */:
                            if (strMo6243f0.equals("i")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case IjkMediaMeta.FF_PROFILE_H264_HIGH_10 /* 110 */:
                            if (strMo6243f0.equals("n")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 115:
                            if (!strMo6243f0.equals("s")) {
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case 1:
                            c3152k.m6079a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case 2:
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case 3:
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            C6002f.m20199e("Unknown mask mode " + strMo6242c0 + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                default:
                    jsonReader.mo6253p0();
                    break;
            }
        }
        jsonReader.mo6247j();
        return new Mask(maskMode, c5662hM20037k, c5658dM20034h, zMo6254q);
    }
}
