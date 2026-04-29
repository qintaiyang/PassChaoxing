package p610h0;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33499y {

    /* renamed from: a */
    public static final JsonReader.C3693a f128245a = JsonReader.C3693a.m9545a("nm", "mm", "hd");

    /* renamed from: a */
    public static MergePaths m135651a(JsonReader jsonReader) throws IOException {
        String strMo9531f0 = null;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128245a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.mo9529D());
            } else if (iMo9538n0 != 2) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        return new MergePaths(strMo9531f0, mergePathsModeForId, zMo9542q);
    }
}
