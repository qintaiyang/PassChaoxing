package p610h0;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.C3690o0;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.document.SpeechInfo;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p054c0.C3041b;
import p054c0.C3042c;
import p054c0.C3046g;
import p641i0.C33735f;
import p641i0.C33739j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33497w {

    /* renamed from: a */
    public static final JsonReader.C3693a f128241a = JsonReader.C3693a.m9545a(SpeechInfo.WORD, "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", SocializeProtocolConstants.PROTOCOL_KEY_FR, "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b */
    public static JsonReader.C3693a f128242b = JsonReader.C3693a.m9545a("id", "layers", SpeechInfo.WORD, "h", "p", C30777bt.f117964aN);

    /* renamed from: c */
    public static final JsonReader.C3693a f128243c = JsonReader.C3693a.m9545a("list");

    /* renamed from: d */
    public static final JsonReader.C3693a f128244d = JsonReader.C3693a.m9545a(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_COUNT, "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* renamed from: a */
    public static C3677k m135644a(JsonReader jsonReader) throws IOException {
        float f11;
        JsonReader jsonReader2 = jsonReader;
        float fM136672e = C33739j.m136672e();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat<C3042c> sparseArrayCompat = new SparseArrayCompat<>();
        C3677k c3677k = new C3677k();
        jsonReader2.mo9533h();
        float fMo9544v = 0.0f;
        float fMo9544v2 = 0.0f;
        float fMo9544v3 = 0.0f;
        int iMo9529D = 0;
        int iMo9529D2 = 0;
        while (jsonReader2.mo9540p()) {
            switch (jsonReader2.mo9538n0(f128241a)) {
                case 0:
                    iMo9529D = jsonReader.mo9529D();
                    jsonReader2 = jsonReader;
                    break;
                case 1:
                    iMo9529D2 = jsonReader.mo9529D();
                    jsonReader2 = jsonReader;
                    break;
                case 2:
                    f11 = fM136672e;
                    fMo9544v = (float) jsonReader.mo9544v();
                    jsonReader2 = jsonReader;
                    fM136672e = f11;
                    break;
                case 3:
                    f11 = fM136672e;
                    fMo9544v2 = ((float) jsonReader.mo9544v()) - 0.01f;
                    jsonReader2 = jsonReader;
                    fM136672e = f11;
                    break;
                case 4:
                    f11 = fM136672e;
                    fMo9544v3 = (float) jsonReader.mo9544v();
                    jsonReader2 = jsonReader;
                    fM136672e = f11;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader2.mo9531f0().split("\\.");
                    if (!C33739j.m136677j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c3677k.m9368a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jsonReader2 = jsonReader;
                    break;
                case 6:
                    m135648e(jsonReader2, c3677k, arrayList, longSparseArray);
                    jsonReader2 = jsonReader;
                    break;
                case 7:
                    m135645b(jsonReader2, c3677k, map, map2);
                    jsonReader2 = jsonReader;
                    break;
                case 8:
                    m135647d(jsonReader2, map3);
                    jsonReader2 = jsonReader;
                    break;
                case 9:
                    m135646c(jsonReader2, c3677k, sparseArrayCompat);
                    jsonReader2 = jsonReader;
                    break;
                case 10:
                    m135649f(jsonReader2, arrayList2);
                    jsonReader2 = jsonReader;
                    break;
                default:
                    jsonReader2.mo9539o0();
                    jsonReader2.mo9541p0();
                    jsonReader2 = jsonReader;
                    break;
            }
        }
        float f12 = fM136672e;
        c3677k.m9390w(new Rect(0, 0, (int) (iMo9529D * f12), (int) (iMo9529D2 * f12)), fMo9544v, fMo9544v2, fMo9544v3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return c3677k;
    }

    /* renamed from: b */
    public static void m135645b(JsonReader jsonReader, C3677k c3677k, Map<String, List<Layer>> map, Map<String, C3690o0> map2) throws IOException {
        jsonReader.mo9532g();
        while (jsonReader.mo9540p()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo9533h();
            String strMo9531f0 = null;
            String strMo9531f02 = null;
            String strMo9531f03 = null;
            int iMo9529D = 0;
            int iMo9529D2 = 0;
            while (jsonReader.mo9540p()) {
                int iMo9538n0 = jsonReader.mo9538n0(f128242b);
                if (iMo9538n0 != 0) {
                    if (iMo9538n0 != 1) {
                        if (iMo9538n0 != 2) {
                            if (iMo9538n0 != 3) {
                                if (iMo9538n0 != 4) {
                                    if (iMo9538n0 != 5) {
                                        jsonReader.mo9539o0();
                                        jsonReader.mo9541p0();
                                    } else {
                                        strMo9531f03 = jsonReader.mo9531f0();
                                    }
                                } else {
                                    strMo9531f02 = jsonReader.mo9531f0();
                                }
                            } else {
                                iMo9529D2 = jsonReader.mo9529D();
                            }
                        } else {
                            iMo9529D = jsonReader.mo9529D();
                        }
                    } else {
                        jsonReader.mo9532g();
                        while (jsonReader.mo9540p()) {
                            Layer layerM135643b = C33496v.m135643b(jsonReader, c3677k);
                            longSparseArray.put(layerM135643b.m9458d(), layerM135643b);
                            arrayList.add(layerM135643b);
                        }
                        jsonReader.mo9534i();
                    }
                } else {
                    strMo9531f0 = jsonReader.mo9531f0();
                }
            }
            jsonReader.mo9535j();
            if (strMo9531f02 != null) {
                C3690o0 c3690o0 = new C3690o0(iMo9529D, iMo9529D2, strMo9531f0, strMo9531f02, strMo9531f03);
                map2.put(c3690o0.m9522e(), c3690o0);
            } else {
                map.put(strMo9531f0, arrayList);
            }
        }
        jsonReader.mo9534i();
    }

    /* renamed from: c */
    public static void m135646c(JsonReader jsonReader, C3677k c3677k, SparseArrayCompat<C3042c> sparseArrayCompat) throws IOException {
        jsonReader.mo9532g();
        while (jsonReader.mo9540p()) {
            C3042c c3042cM135614a = C33484m.m135614a(jsonReader, c3677k);
            sparseArrayCompat.put(c3042cM135614a.hashCode(), c3042cM135614a);
        }
        jsonReader.mo9534i();
    }

    /* renamed from: d */
    public static void m135647d(JsonReader jsonReader, Map<String, C3041b> map) throws IOException {
        jsonReader.mo9533h();
        while (jsonReader.mo9540p()) {
            if (jsonReader.mo9538n0(f128243c) != 0) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                jsonReader.mo9532g();
                while (jsonReader.mo9540p()) {
                    C3041b c3041bM135616a = C33486n.m135616a(jsonReader);
                    map.put(c3041bM135616a.m4835c(), c3041bM135616a);
                }
                jsonReader.mo9534i();
            }
        }
        jsonReader.mo9535j();
    }

    /* renamed from: e */
    public static void m135648e(JsonReader jsonReader, C3677k c3677k, List<Layer> list, LongSparseArray<Layer> longSparseArray) throws IOException {
        jsonReader.mo9532g();
        int i11 = 0;
        while (jsonReader.mo9540p()) {
            Layer layerM135643b = C33496v.m135643b(jsonReader, c3677k);
            if (layerM135643b.m9460f() == Layer.LayerType.IMAGE) {
                i11++;
            }
            list.add(layerM135643b);
            longSparseArray.put(layerM135643b.m9458d(), layerM135643b);
            if (i11 > 4) {
                C33735f.m136628e("You have " + i11 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo9534i();
    }

    /* renamed from: f */
    public static void m135649f(JsonReader jsonReader, List<C3046g> list) throws IOException {
        jsonReader.mo9532g();
        while (jsonReader.mo9540p()) {
            jsonReader.mo9533h();
            float fMo9544v = 0.0f;
            String strMo9531f0 = null;
            float fMo9544v2 = 0.0f;
            while (jsonReader.mo9540p()) {
                int iMo9538n0 = jsonReader.mo9538n0(f128244d);
                if (iMo9538n0 != 0) {
                    if (iMo9538n0 != 1) {
                        if (iMo9538n0 != 2) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            fMo9544v2 = (float) jsonReader.mo9544v();
                        }
                    } else {
                        fMo9544v = (float) jsonReader.mo9544v();
                    }
                } else {
                    strMo9531f0 = jsonReader.mo9531f0();
                }
            }
            jsonReader.mo9535j();
            list.add(new C3046g(strMo9531f0, fMo9544v, fMo9544v2));
        }
        jsonReader.mo9534i();
    }
}
