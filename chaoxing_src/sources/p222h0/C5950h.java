package p222h0;

import androidx.annotation.Nullable;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p190e0.InterfaceC5780c;
import p232i0.C6002f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5950h {

    /* renamed from: a */
    public static final JsonReader.C3168a f18601a = JsonReader.C3168a.m6257a("ty", C2706d.f2295l);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC5780c m20046a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        InterfaceC5780c interfaceC5780cM20042a;
        String strMo6243f0;
        jsonReader.mo6245h();
        char c10 = 2;
        int iMo6241D = 2;
        while (true) {
            interfaceC5780cM20042a = null;
            if (jsonReader.mo6252p()) {
                int iMo6250n0 = jsonReader.mo6250n0(f18601a);
                if (iMo6250n0 != 0) {
                    if (iMo6250n0 != 1) {
                        jsonReader.mo6251o0();
                        jsonReader.mo6253p0();
                    } else {
                        iMo6241D = jsonReader.mo6241D();
                    }
                } else {
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                }
            } else {
                strMo6243f0 = null;
                break;
            }
        }
        if (strMo6243f0 == null) {
            return null;
        }
        switch (strMo6243f0.hashCode()) {
            case 3239:
                if (!strMo6243f0.equals("el")) {
                    c10 = 65535;
                    break;
                } else {
                    c10 = 0;
                    break;
                }
            case 3270:
                if (strMo6243f0.equals("fl")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3295:
                if (!strMo6243f0.equals("gf")) {
                }
                break;
            case 3307:
                if (strMo6243f0.equals("gr")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3308:
                if (strMo6243f0.equals("gs")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3488:
                if (strMo6243f0.equals("mm")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3633:
                if (strMo6243f0.equals("rc")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3634:
                if (strMo6243f0.equals("rd")) {
                    c10 = 7;
                    break;
                }
                break;
            case 3646:
                if (strMo6243f0.equals("rp")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 3669:
                if (strMo6243f0.equals("sh")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 3679:
                if (strMo6243f0.equals("sr")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 3681:
                if (strMo6243f0.equals("st")) {
                    c10 = 11;
                    break;
                }
                break;
            case 3705:
                if (strMo6243f0.equals("tm")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 3710:
                if (strMo6243f0.equals("tr")) {
                    c10 = '\r';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                interfaceC5780cM20042a = C5946f.m20042a(jsonReader, c3152k, iMo6241D);
                break;
            case 1:
                interfaceC5780cM20042a = C5953i0.m20049a(jsonReader, c3152k);
                break;
            case 2:
                interfaceC5780cM20042a = C5966p.m20069a(jsonReader, c3152k);
                break;
            case 3:
                interfaceC5780cM20042a = C5955j0.m20055a(jsonReader, c3152k);
                break;
            case 4:
                interfaceC5780cM20042a = C5967q.m20070a(jsonReader, c3152k);
                break;
            case 5:
                interfaceC5780cM20042a = C5975y.m20098a(jsonReader);
                c3152k.m6079a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC5780cM20042a = C5943d0.m20038a(jsonReader, c3152k);
                break;
            case 7:
                interfaceC5780cM20042a = C5947f0.m20043a(jsonReader, c3152k);
                break;
            case '\b':
                interfaceC5780cM20042a = C5945e0.m20041a(jsonReader, c3152k);
                break;
            case '\t':
                interfaceC5780cM20042a = C5957k0.m20058a(jsonReader, c3152k);
                break;
            case '\n':
                interfaceC5780cM20042a = C5941c0.m20026a(jsonReader, c3152k, iMo6241D);
                break;
            case 11:
                interfaceC5780cM20042a = C5959l0.m20060a(jsonReader, c3152k);
                break;
            case '\f':
                interfaceC5780cM20042a = C5961m0.m20062a(jsonReader, c3152k);
                break;
            case '\r':
                interfaceC5780cM20042a = C5940c.m20025g(jsonReader, c3152k);
                break;
            default:
                C6002f.m20199e("Unknown shape type " + strMo6243f0);
                break;
        }
        while (jsonReader.mo6252p()) {
            jsonReader.mo6253p0();
        }
        jsonReader.mo6247j();
        return interfaceC5780cM20042a;
    }
}
