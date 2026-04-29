package p610h0;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.fanzhou.document.SpeechInfo;
import com.ksyun.media.player.p329d.C28264d;
import java.io.IOException;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33476i implements InterfaceC33487n0<DocumentData> {

    /* renamed from: a */
    public static final C33476i f128198a = new C33476i();

    /* renamed from: b */
    public static final JsonReader.C3693a f128199b = JsonReader.C3693a.m9545a("t", C39598f.f143720f, "s", "j", "tr", "lh", SpeechInfo.IS_LAST_SENTENCE, "fc", SpeechInfo.SCORE, C28264d.f106600ap, MapBundleKey.MapObjKey.OBJ_OFFSET);

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo135567a(JsonReader jsonReader, float f11) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.mo9533h();
        DocumentData.Justification justification2 = justification;
        String strMo9531f0 = null;
        String strMo9531f02 = null;
        float fMo9544v = 0.0f;
        int iMo9529D = 0;
        float fMo9544v2 = 0.0f;
        float fMo9544v3 = 0.0f;
        int iM135628d = 0;
        int iM135628d2 = 0;
        float fMo9544v4 = 0.0f;
        boolean zMo9542q = true;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128199b)) {
                case 0:
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                case 1:
                    strMo9531f02 = jsonReader.mo9531f0();
                    break;
                case 2:
                    fMo9544v = (float) jsonReader.mo9544v();
                    break;
                case 3:
                    int iMo9529D2 = jsonReader.mo9529D();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iMo9529D2 <= justification2.ordinal() && iMo9529D2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iMo9529D2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iMo9529D = jsonReader.mo9529D();
                    break;
                case 5:
                    fMo9544v2 = (float) jsonReader.mo9544v();
                    break;
                case 6:
                    fMo9544v3 = (float) jsonReader.mo9544v();
                    break;
                case 7:
                    iM135628d = C33493s.m135628d(jsonReader);
                    break;
                case 8:
                    iM135628d2 = C33493s.m135628d(jsonReader);
                    break;
                case 9:
                    fMo9544v4 = (float) jsonReader.mo9544v();
                    break;
                case 10:
                    zMo9542q = jsonReader.mo9542q();
                    break;
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    break;
            }
        }
        jsonReader.mo9535j();
        return new DocumentData(strMo9531f0, strMo9531f02, fMo9544v, justification2, iMo9529D, fMo9544v2, fMo9544v3, iM135628d, iM135628d2, fMo9544v4, zMo9542q);
    }
}
