package p222h0;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p178d0.C5656b;
import p178d0.C5664j;
import p178d0.C5665k;
import p178d0.C5666l;
import p190e0.C5778a;
import p190e0.InterfaceC5780c;
import p232i0.C6006j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5972v {

    /* renamed from: a */
    public static final JsonReader.C3168a f18643a = JsonReader.C3168a.m6257a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", DispatchConstants.TIMESTAMP, "ef", "sr", "st", "w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "tm", "cl", "hd");

    /* renamed from: b */
    public static final JsonReader.C3168a f18644b = JsonReader.C3168a.m6257a(C2706d.f2295l, "a");

    /* renamed from: c */
    public static final JsonReader.C3168a f18645c = JsonReader.C3168a.m6257a("ty", "nm");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h0.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18646a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f18646a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18646a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public static Layer m20090b(JsonReader jsonReader, C3152k c3152k) throws IOException {
        Float f10;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.mo6245h();
        Layer.MatteType matteType2 = matteType;
        String strMo6243f0 = null;
        C5666l c5666lM20025g = null;
        C5664j c5664jM20030d = null;
        C5665k c5665kM20016a = null;
        C5656b c5656bM20032f = null;
        C5778a c5778aM20040b = null;
        C5954j c5954jM20057b = null;
        long jMo6241D = 0;
        long jMo6241D2 = -1;
        float fMo6256v = 1.0f;
        float fMo6256v2 = 0.0f;
        float fM6084f = 0.0f;
        int iMo6241D = 0;
        int iMo6241D2 = 0;
        int color = 0;
        int iMo6241D3 = 0;
        int iMo6241D4 = 0;
        float fMo6256v3 = 0.0f;
        boolean zMo6254q = false;
        String strMo6243f02 = "UNSET";
        String strMo6243f03 = null;
        Layer.LayerType layerType = null;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18643a)) {
                case 0:
                    strMo6243f02 = jsonReader.mo6243f0();
                    break;
                case 1:
                    jMo6241D = jsonReader.mo6241D();
                    break;
                case 2:
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                case 3:
                    int iMo6241D5 = jsonReader.mo6241D();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iMo6241D5 >= layerType.ordinal()) {
                        break;
                    } else {
                        layerType = Layer.LayerType.values()[iMo6241D5];
                        break;
                    }
                case 4:
                    jMo6241D2 = jsonReader.mo6241D();
                    break;
                case 5:
                    iMo6241D = (int) (jsonReader.mo6241D() * C6006j.m20243e());
                    break;
                case 6:
                    iMo6241D2 = (int) (jsonReader.mo6241D() * C6006j.m20243e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo6243f0());
                    break;
                case 8:
                    c5666lM20025g = C5940c.m20025g(jsonReader, c3152k);
                    break;
                case 9:
                    int iMo6241D6 = jsonReader.mo6241D();
                    if (iMo6241D6 < Layer.MatteType.values().length) {
                        matteType2 = Layer.MatteType.values()[iMo6241D6];
                        int i9 = a.f18646a[matteType2.ordinal()];
                        if (i9 == 1) {
                            c3152k.m6079a("Unsupported matte type: Luma");
                        } else if (i9 == 2) {
                            c3152k.m6079a("Unsupported matte type: Luma Inverted");
                        }
                        c3152k.m6100v(1);
                        break;
                    } else {
                        c3152k.m6079a("Unsupported matte type: " + iMo6241D6);
                        break;
                    }
                case 10:
                    jsonReader.mo6244g();
                    while (jsonReader.mo6252p()) {
                        arrayList.add(C5974x.m20097a(jsonReader, c3152k));
                    }
                    c3152k.m6100v(arrayList.size());
                    jsonReader.mo6246i();
                    break;
                case 11:
                    jsonReader.mo6244g();
                    while (jsonReader.mo6252p()) {
                        InterfaceC5780c interfaceC5780cM20046a = C5950h.m20046a(jsonReader, c3152k);
                        if (interfaceC5780cM20046a != null) {
                            arrayList2.add(interfaceC5780cM20046a);
                        }
                    }
                    jsonReader.mo6246i();
                    break;
                case 12:
                    jsonReader.mo6245h();
                    while (jsonReader.mo6252p()) {
                        int iMo6250n0 = jsonReader.mo6250n0(f18644b);
                        if (iMo6250n0 == 0) {
                            c5664jM20030d = C5942d.m20030d(jsonReader, c3152k);
                        } else if (iMo6250n0 != 1) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            jsonReader.mo6244g();
                            if (jsonReader.mo6252p()) {
                                c5665kM20016a = C5938b.m20016a(jsonReader, c3152k);
                            }
                            while (jsonReader.mo6252p()) {
                                jsonReader.mo6253p0();
                            }
                            jsonReader.mo6246i();
                        }
                    }
                    jsonReader.mo6247j();
                    break;
                case 13:
                    jsonReader.mo6244g();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.mo6252p()) {
                        jsonReader.mo6245h();
                        while (jsonReader.mo6252p()) {
                            int iMo6250n02 = jsonReader.mo6250n0(f18645c);
                            if (iMo6250n02 == 0) {
                                int iMo6241D7 = jsonReader.mo6241D();
                                if (iMo6241D7 == 29) {
                                    c5778aM20040b = C5944e.m20040b(jsonReader, c3152k);
                                } else if (iMo6241D7 == 25) {
                                    c5954jM20057b = new C5956k().m20057b(jsonReader, c3152k);
                                }
                            } else if (iMo6250n02 != 1) {
                                jsonReader.mo6251o0();
                                jsonReader.mo6253p0();
                            } else {
                                arrayList3.add(jsonReader.mo6243f0());
                            }
                        }
                        jsonReader.mo6247j();
                    }
                    jsonReader.mo6246i();
                    c3152k.m6079a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fMo6256v = (float) jsonReader.mo6256v();
                    break;
                case 15:
                    fMo6256v3 = (float) jsonReader.mo6256v();
                    break;
                case 16:
                    iMo6241D3 = (int) (jsonReader.mo6241D() * C6006j.m20243e());
                    break;
                case 17:
                    iMo6241D4 = (int) (jsonReader.mo6241D() * C6006j.m20243e());
                    break;
                case 18:
                    fMo6256v2 = (float) jsonReader.mo6256v();
                    break;
                case 19:
                    fM6084f = (float) jsonReader.mo6256v();
                    break;
                case 20:
                    c5656bM20032f = C5942d.m20032f(jsonReader, c3152k, false);
                    break;
                case 21:
                    strMo6243f03 = jsonReader.mo6243f0();
                    break;
                case 22:
                    zMo6254q = jsonReader.mo6254q();
                    break;
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    break;
            }
        }
        jsonReader.mo6247j();
        ArrayList arrayList4 = new ArrayList();
        if (fMo6256v2 > 0.0f) {
            f10 = fValueOf2;
            arrayList4.add(new j0.a(c3152k, fValueOf2, fValueOf2, (Interpolator) null, 0.0f, Float.valueOf(fMo6256v2)));
        } else {
            f10 = fValueOf2;
        }
        if (fM6084f <= 0.0f) {
            fM6084f = c3152k.m6084f();
        }
        arrayList4.add(new j0.a(c3152k, fValueOf, fValueOf, (Interpolator) null, fMo6256v2, Float.valueOf(fM6084f)));
        arrayList4.add(new j0.a(c3152k, f10, f10, (Interpolator) null, fM6084f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo6243f02.endsWith(".ai") || "ai".equals(strMo6243f03)) {
            c3152k.m6079a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, c3152k, strMo6243f02, jMo6241D, layerType, jMo6241D2, strMo6243f0, arrayList, c5666lM20025g, iMo6241D, iMo6241D2, color, fMo6256v, fMo6256v3, iMo6241D3, iMo6241D4, c5664jM20030d, c5665kM20016a, arrayList4, matteType2, c5656bM20032f, zMo6254q, c5778aM20040b, c5954jM20057b);
    }

    /* renamed from: a */
    public static Layer m20089a(C3152k c3152k) {
        Rect rectM6080b = c3152k.m6080b();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, c3152k, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new C5666l(), 0, 0, 0, 0.0f, 0.0f, rectM6080b.width(), rectM6080b.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null);
    }
}
