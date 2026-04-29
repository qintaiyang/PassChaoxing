package p610h0;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.document.SpeechInfo;
import com.ksyun.media.player.p329d.C28264d;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p500d0.C32330b;
import p500d0.C32338j;
import p500d0.C32339k;
import p500d0.C32340l;
import p531e0.C32670a;
import p531e0.InterfaceC32672c;
import p641i0.C33739j;
import p669j0.C34998a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33496v {

    /* renamed from: a */
    public static final JsonReader.C3693a f128237a = JsonReader.C3693a.m9545a("nm", "ind", "refId", "ty", "parent", C28264d.f106600ap, "sh", SpeechInfo.SCORE, "ks", PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, "masksProperties", "shapes", "t", "ef", "sr", "st", SpeechInfo.WORD, "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "tm", "cl", "hd");

    /* renamed from: b */
    public static final JsonReader.C3693a f128238b = JsonReader.C3693a.m9545a("d", "a");

    /* renamed from: c */
    public static final JsonReader.C3693a f128239c = JsonReader.C3693a.m9545a("ty", "nm");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h0.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f128240a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f128240a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f128240a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public static Layer m135643b(JsonReader jsonReader, C3677k c3677k) throws IOException {
        Float f11;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.mo9533h();
        Layer.MatteType matteType2 = matteType;
        String strMo9531f0 = null;
        C32340l c32340lM135578g = null;
        C32338j c32338jM135583d = null;
        C32339k c32339kM135569a = null;
        C32330b c32330bM135585f = null;
        C32670a c32670aM135593b = null;
        C33478j c33478jM135610b = null;
        long jMo9529D = 0;
        long jMo9529D2 = -1;
        float fMo9544v = 1.0f;
        float fMo9544v2 = 0.0f;
        float fM9373f = 0.0f;
        int iMo9529D = 0;
        int iMo9529D2 = 0;
        int color = 0;
        int iMo9529D3 = 0;
        int iMo9529D4 = 0;
        float fMo9544v3 = 0.0f;
        boolean zMo9542q = false;
        String strMo9531f02 = "UNSET";
        String strMo9531f03 = null;
        Layer.LayerType layerType = null;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128237a)) {
                case 0:
                    strMo9531f02 = jsonReader.mo9531f0();
                    break;
                case 1:
                    jMo9529D = jsonReader.mo9529D();
                    break;
                case 2:
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                case 3:
                    int iMo9529D5 = jsonReader.mo9529D();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iMo9529D5 >= layerType.ordinal()) {
                        break;
                    } else {
                        layerType = Layer.LayerType.values()[iMo9529D5];
                        break;
                    }
                case 4:
                    jMo9529D2 = jsonReader.mo9529D();
                    break;
                case 5:
                    iMo9529D = (int) (jsonReader.mo9529D() * C33739j.m136672e());
                    break;
                case 6:
                    iMo9529D2 = (int) (jsonReader.mo9529D() * C33739j.m136672e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo9531f0());
                    break;
                case 8:
                    c32340lM135578g = C33464c.m135578g(jsonReader, c3677k);
                    break;
                case 9:
                    int iMo9529D6 = jsonReader.mo9529D();
                    if (iMo9529D6 < Layer.MatteType.values().length) {
                        matteType2 = Layer.MatteType.values()[iMo9529D6];
                        int i11 = a.f128240a[matteType2.ordinal()];
                        if (i11 == 1) {
                            c3677k.m9368a("Unsupported matte type: Luma");
                        } else if (i11 == 2) {
                            c3677k.m9368a("Unsupported matte type: Luma Inverted");
                        }
                        c3677k.m9389v(1);
                        break;
                    } else {
                        c3677k.m9368a("Unsupported matte type: " + iMo9529D6);
                        break;
                    }
                case 10:
                    jsonReader.mo9532g();
                    while (jsonReader.mo9540p()) {
                        arrayList.add(C33498x.m135650a(jsonReader, c3677k));
                    }
                    c3677k.m9389v(arrayList.size());
                    jsonReader.mo9534i();
                    break;
                case 11:
                    jsonReader.mo9532g();
                    while (jsonReader.mo9540p()) {
                        InterfaceC32672c interfaceC32672cM135599a = C33474h.m135599a(jsonReader, c3677k);
                        if (interfaceC32672cM135599a != null) {
                            arrayList2.add(interfaceC32672cM135599a);
                        }
                    }
                    jsonReader.mo9534i();
                    break;
                case 12:
                    jsonReader.mo9533h();
                    while (jsonReader.mo9540p()) {
                        int iMo9538n0 = jsonReader.mo9538n0(f128238b);
                        if (iMo9538n0 == 0) {
                            c32338jM135583d = C33466d.m135583d(jsonReader, c3677k);
                        } else if (iMo9538n0 != 1) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            jsonReader.mo9532g();
                            if (jsonReader.mo9540p()) {
                                c32339kM135569a = C33462b.m135569a(jsonReader, c3677k);
                            }
                            while (jsonReader.mo9540p()) {
                                jsonReader.mo9541p0();
                            }
                            jsonReader.mo9534i();
                        }
                    }
                    jsonReader.mo9535j();
                    break;
                case 13:
                    jsonReader.mo9532g();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.mo9540p()) {
                        jsonReader.mo9533h();
                        while (jsonReader.mo9540p()) {
                            int iMo9538n02 = jsonReader.mo9538n0(f128239c);
                            if (iMo9538n02 == 0) {
                                int iMo9529D7 = jsonReader.mo9529D();
                                if (iMo9529D7 == 29) {
                                    c32670aM135593b = C33468e.m135593b(jsonReader, c3677k);
                                } else if (iMo9529D7 == 25) {
                                    c33478jM135610b = new C33480k().m135610b(jsonReader, c3677k);
                                }
                            } else if (iMo9538n02 != 1) {
                                jsonReader.mo9539o0();
                                jsonReader.mo9541p0();
                            } else {
                                arrayList3.add(jsonReader.mo9531f0());
                            }
                        }
                        jsonReader.mo9535j();
                    }
                    jsonReader.mo9534i();
                    c3677k.m9368a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fMo9544v = (float) jsonReader.mo9544v();
                    break;
                case 15:
                    fMo9544v3 = (float) jsonReader.mo9544v();
                    break;
                case 16:
                    iMo9529D3 = (int) (jsonReader.mo9529D() * C33739j.m136672e());
                    break;
                case 17:
                    iMo9529D4 = (int) (jsonReader.mo9529D() * C33739j.m136672e());
                    break;
                case 18:
                    fMo9544v2 = (float) jsonReader.mo9544v();
                    break;
                case 19:
                    fM9373f = (float) jsonReader.mo9544v();
                    break;
                case 20:
                    c32330bM135585f = C33466d.m135585f(jsonReader, c3677k, false);
                    break;
                case 21:
                    strMo9531f03 = jsonReader.mo9531f0();
                    break;
                case 22:
                    zMo9542q = jsonReader.mo9542q();
                    break;
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    break;
            }
        }
        jsonReader.mo9535j();
        ArrayList arrayList4 = new ArrayList();
        if (fMo9544v2 > 0.0f) {
            f11 = fValueOf2;
            arrayList4.add(new C34998a(c3677k, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fMo9544v2)));
        } else {
            f11 = fValueOf2;
        }
        if (fM9373f <= 0.0f) {
            fM9373f = c3677k.m9373f();
        }
        arrayList4.add(new C34998a(c3677k, fValueOf, fValueOf, null, fMo9544v2, Float.valueOf(fM9373f)));
        arrayList4.add(new C34998a(c3677k, f11, f11, null, fM9373f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo9531f02.endsWith(".ai") || "ai".equals(strMo9531f03)) {
            c3677k.m9368a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, c3677k, strMo9531f02, jMo9529D, layerType, jMo9529D2, strMo9531f0, arrayList, c32340lM135578g, iMo9529D, iMo9529D2, color, fMo9544v, fMo9544v3, iMo9529D3, iMo9529D4, c32338jM135583d, c32339kM135569a, arrayList4, matteType2, c32330bM135585f, zMo9542q, c32670aM135593b, c33478jM135610b);
    }

    /* renamed from: a */
    public static Layer m135642a(C3677k c3677k) {
        Rect rectM9369b = c3677k.m9369b();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, c3677k, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new C32340l(), 0, 0, 0, 0.0f, 0.0f, rectM9369b.width(), rectM9369b.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null);
    }
}
