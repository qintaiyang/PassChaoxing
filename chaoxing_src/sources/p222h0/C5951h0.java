package p222h0;

import android.graphics.PointF;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p024c0.C2635a;
import p190e0.C5786i;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5951h0 implements InterfaceC5963n0<C5786i> {

    /* renamed from: a */
    public static final C5951h0 f18602a = new C5951h0();

    /* renamed from: b */
    public static final JsonReader.C3168a f18603b = JsonReader.C3168a.m6257a("c", DispatchConstants.VERSION, "i", "o");

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5786i mo20014a(JsonReader jsonReader, float f10) throws IOException {
        if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo6244g();
        }
        jsonReader.mo6245h();
        List<PointF> listM20077f = null;
        List<PointF> listM20077f2 = null;
        List<PointF> listM20077f3 = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18603b);
            if (iMo6250n0 != 0) {
                if (iMo6250n0 != 1) {
                    if (iMo6250n0 != 2) {
                        if (iMo6250n0 != 3) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            listM20077f3 = C5969s.m20077f(jsonReader, f10);
                        }
                    } else {
                        listM20077f2 = C5969s.m20077f(jsonReader, f10);
                    }
                } else {
                    listM20077f = C5969s.m20077f(jsonReader, f10);
                }
            } else {
                zMo6254q = jsonReader.mo6254q();
            }
        }
        jsonReader.mo6247j();
        if (jsonReader.mo6248l0() == JsonReader.Token.END_ARRAY) {
            jsonReader.mo6246i();
        }
        if (listM20077f != null && listM20077f2 != null && listM20077f3 != null) {
            if (listM20077f.isEmpty()) {
                return new C5786i(new PointF(), false, Collections.EMPTY_LIST);
            }
            int size = listM20077f.size();
            PointF pointF = listM20077f.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i9 = 1; i9 < size; i9++) {
                PointF pointF2 = listM20077f.get(i9);
                int i10 = i9 - 1;
                arrayList.add(new C2635a(C6005i.m20226a(listM20077f.get(i10), listM20077f3.get(i10)), C6005i.m20226a(pointF2, listM20077f2.get(i9)), pointF2));
            }
            if (zMo6254q) {
                PointF pointF3 = listM20077f.get(0);
                int i11 = size - 1;
                arrayList.add(new C2635a(C6005i.m20226a(listM20077f.get(i11), listM20077f3.get(i11)), C6005i.m20226a(pointF3, listM20077f2.get(0)), pointF3));
            }
            return new C5786i(pointF, zMo6254q, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
