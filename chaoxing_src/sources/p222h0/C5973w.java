package p222h0;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.C3165o0;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p024c0.C2636b;
import p024c0.C2637c;
import p024c0.C2641g;
import p232i0.C6002f;
import p232i0.C6006j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5973w {

    /* renamed from: a */
    public static final JsonReader.C3168a f18647a = JsonReader.C3168a.m6257a("w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "fr", DispatchConstants.VERSION, "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b */
    public static JsonReader.C3168a f18648b = JsonReader.C3168a.m6257a("id", "layers", "w", "h", "p", "u");

    /* renamed from: c */
    public static final JsonReader.C3168a f18649c = JsonReader.C3168a.m6257a("list");

    /* renamed from: d */
    public static final JsonReader.C3168a f18650d = JsonReader.C3168a.m6257a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* renamed from: a */
    public static C3152k m20091a(JsonReader jsonReader) throws IOException {
        float f10;
        JsonReader jsonReader2 = jsonReader;
        float fM20243e = C6006j.m20243e();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat<C2637c> sparseArrayCompat = new SparseArrayCompat<>();
        C3152k c3152k = new C3152k();
        jsonReader2.mo6245h();
        float fMo6256v = 0.0f;
        float fMo6256v2 = 0.0f;
        float fMo6256v3 = 0.0f;
        int iMo6241D = 0;
        int iMo6241D2 = 0;
        while (jsonReader2.mo6252p()) {
            switch (jsonReader2.mo6250n0(f18647a)) {
                case 0:
                    iMo6241D = jsonReader.mo6241D();
                    jsonReader2 = jsonReader;
                    break;
                case 1:
                    iMo6241D2 = jsonReader.mo6241D();
                    jsonReader2 = jsonReader;
                    break;
                case 2:
                    f10 = fM20243e;
                    fMo6256v = (float) jsonReader.mo6256v();
                    jsonReader2 = jsonReader;
                    fM20243e = f10;
                    break;
                case 3:
                    f10 = fM20243e;
                    fMo6256v2 = ((float) jsonReader.mo6256v()) - 0.01f;
                    jsonReader2 = jsonReader;
                    fM20243e = f10;
                    break;
                case 4:
                    f10 = fM20243e;
                    fMo6256v3 = (float) jsonReader.mo6256v();
                    jsonReader2 = jsonReader;
                    fM20243e = f10;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader2.mo6243f0().split("\\.");
                    if (!C6006j.m20248j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c3152k.m6079a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jsonReader2 = jsonReader;
                    break;
                case 6:
                    m20095e(jsonReader2, c3152k, arrayList, longSparseArray);
                    jsonReader2 = jsonReader;
                    break;
                case 7:
                    m20092b(jsonReader2, c3152k, map, map2);
                    jsonReader2 = jsonReader;
                    break;
                case 8:
                    m20094d(jsonReader2, map3);
                    jsonReader2 = jsonReader;
                    break;
                case 9:
                    m20093c(jsonReader2, c3152k, sparseArrayCompat);
                    jsonReader2 = jsonReader;
                    break;
                case 10:
                    m20096f(jsonReader2, arrayList2);
                    jsonReader2 = jsonReader;
                    break;
                default:
                    jsonReader2.mo6251o0();
                    jsonReader2.mo6253p0();
                    jsonReader2 = jsonReader;
                    break;
            }
        }
        float f11 = fM20243e;
        c3152k.m6101w(new Rect(0, 0, (int) (iMo6241D * f11), (int) (iMo6241D2 * f11)), fMo6256v, fMo6256v2, fMo6256v3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return c3152k;
    }

    /* renamed from: b */
    public static void m20092b(JsonReader jsonReader, C3152k c3152k, Map<String, List<Layer>> map, Map<String, C3165o0> map2) throws IOException {
        jsonReader.mo6244g();
        while (jsonReader.mo6252p()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo6245h();
            String strMo6243f0 = null;
            String strMo6243f02 = null;
            String strMo6243f03 = null;
            int iMo6241D = 0;
            int iMo6241D2 = 0;
            while (jsonReader.mo6252p()) {
                int iMo6250n0 = jsonReader.mo6250n0(f18648b);
                if (iMo6250n0 != 0) {
                    if (iMo6250n0 != 1) {
                        if (iMo6250n0 != 2) {
                            if (iMo6250n0 != 3) {
                                if (iMo6250n0 != 4) {
                                    if (iMo6250n0 != 5) {
                                        jsonReader.mo6251o0();
                                        jsonReader.mo6253p0();
                                    } else {
                                        strMo6243f03 = jsonReader.mo6243f0();
                                    }
                                } else {
                                    strMo6243f02 = jsonReader.mo6243f0();
                                }
                            } else {
                                iMo6241D2 = jsonReader.mo6241D();
                            }
                        } else {
                            iMo6241D = jsonReader.mo6241D();
                        }
                    } else {
                        jsonReader.mo6244g();
                        while (jsonReader.mo6252p()) {
                            Layer layerM20090b = C5972v.m20090b(jsonReader, c3152k);
                            longSparseArray.put(layerM20090b.m6169d(), layerM20090b);
                            arrayList.add(layerM20090b);
                        }
                        jsonReader.mo6246i();
                    }
                } else {
                    strMo6243f0 = jsonReader.mo6243f0();
                }
            }
            jsonReader.mo6247j();
            if (strMo6243f02 != null) {
                C3165o0 c3165o0 = new C3165o0(iMo6241D, iMo6241D2, strMo6243f0, strMo6243f02, strMo6243f03);
                map2.put(c3165o0.m6234e(), c3165o0);
            } else {
                map.put(strMo6243f0, arrayList);
            }
        }
        jsonReader.mo6246i();
    }

    /* renamed from: c */
    public static void m20093c(JsonReader jsonReader, C3152k c3152k, SparseArrayCompat<C2637c> sparseArrayCompat) throws IOException {
        jsonReader.mo6244g();
        while (jsonReader.mo6252p()) {
            C2637c c2637cM20061a = C5960m.m20061a(jsonReader, c3152k);
            sparseArrayCompat.put(c2637cM20061a.hashCode(), c2637cM20061a);
        }
        jsonReader.mo6246i();
    }

    /* renamed from: d */
    public static void m20094d(JsonReader jsonReader, Map<String, C2636b> map) throws IOException {
        jsonReader.mo6245h();
        while (jsonReader.mo6252p()) {
            if (jsonReader.mo6250n0(f18649c) != 0) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                jsonReader.mo6244g();
                while (jsonReader.mo6252p()) {
                    C2636b c2636bM20063a = C5962n.m20063a(jsonReader);
                    map.put(c2636bM20063a.m2031c(), c2636bM20063a);
                }
                jsonReader.mo6246i();
            }
        }
        jsonReader.mo6247j();
    }

    /* renamed from: e */
    public static void m20095e(JsonReader jsonReader, C3152k c3152k, List<Layer> list, LongSparseArray<Layer> longSparseArray) throws IOException {
        jsonReader.mo6244g();
        int i9 = 0;
        while (jsonReader.mo6252p()) {
            Layer layerM20090b = C5972v.m20090b(jsonReader, c3152k);
            if (layerM20090b.m6171f() == Layer.LayerType.IMAGE) {
                i9++;
            }
            list.add(layerM20090b);
            longSparseArray.put(layerM20090b.m6169d(), layerM20090b);
            if (i9 > 4) {
                C6002f.m20199e("You have " + i9 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo6246i();
    }

    /* renamed from: f */
    public static void m20096f(JsonReader jsonReader, List<C2641g> list) throws IOException {
        jsonReader.mo6244g();
        while (jsonReader.mo6252p()) {
            jsonReader.mo6245h();
            float fMo6256v = 0.0f;
            String strMo6243f0 = null;
            float fMo6256v2 = 0.0f;
            while (jsonReader.mo6252p()) {
                int iMo6250n0 = jsonReader.mo6250n0(f18650d);
                if (iMo6250n0 != 0) {
                    if (iMo6250n0 != 1) {
                        if (iMo6250n0 != 2) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            fMo6256v2 = (float) jsonReader.mo6256v();
                        }
                    } else {
                        fMo6256v = (float) jsonReader.mo6256v();
                    }
                } else {
                    strMo6243f0 = jsonReader.mo6243f0();
                }
            }
            jsonReader.mo6247j();
            list.add(new C2641g(strMo6243f0, fMo6256v, fMo6256v2));
        }
        jsonReader.mo6246i();
    }
}
