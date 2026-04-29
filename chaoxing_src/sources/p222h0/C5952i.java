package p222h0;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5952i implements InterfaceC5963n0<DocumentData> {

    /* renamed from: a */
    public static final C5952i f18604a = new C5952i();

    /* renamed from: b */
    public static final JsonReader.C3168a f18605b = JsonReader.C3168a.m6257a(DispatchConstants.TIMESTAMP, "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", MapBundleKey.MapObjKey.OBJ_OFFSET);

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo20014a(JsonReader jsonReader, float f10) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.mo6245h();
        DocumentData.Justification justification2 = justification;
        String strMo6243f0 = null;
        String strMo6243f02 = null;
        float fMo6256v = 0.0f;
        int iMo6241D = 0;
        float fMo6256v2 = 0.0f;
        float fMo6256v3 = 0.0f;
        int iM20075d = 0;
        int iM20075d2 = 0;
        float fMo6256v4 = 0.0f;
        boolean zMo6254q = true;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18605b)) {
                case 0:
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                case 1:
                    strMo6243f02 = jsonReader.mo6243f0();
                    break;
                case 2:
                    fMo6256v = (float) jsonReader.mo6256v();
                    break;
                case 3:
                    int iMo6241D2 = jsonReader.mo6241D();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iMo6241D2 <= justification2.ordinal() && iMo6241D2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iMo6241D2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iMo6241D = jsonReader.mo6241D();
                    break;
                case 5:
                    fMo6256v2 = (float) jsonReader.mo6256v();
                    break;
                case 6:
                    fMo6256v3 = (float) jsonReader.mo6256v();
                    break;
                case 7:
                    iM20075d = C5969s.m20075d(jsonReader);
                    break;
                case 8:
                    iM20075d2 = C5969s.m20075d(jsonReader);
                    break;
                case 9:
                    fMo6256v4 = (float) jsonReader.mo6256v();
                    break;
                case 10:
                    zMo6254q = jsonReader.mo6254q();
                    break;
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    break;
            }
        }
        jsonReader.mo6247j();
        return new DocumentData(strMo6243f0, strMo6243f02, fMo6256v, justification2, iMo6241D, fMo6256v2, fMo6256v3, iM20075d, iM20075d2, fMo6256v4, zMo6254q);
    }
}
