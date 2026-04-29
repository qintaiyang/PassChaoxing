package p222h0;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5975y {

    /* renamed from: a */
    public static final JsonReader.C3168a f18651a = JsonReader.C3168a.m6257a("nm", "mm", "hd");

    /* renamed from: a */
    public static MergePaths m20098a(JsonReader jsonReader) throws IOException {
        String strMo6243f0 = null;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18651a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.mo6241D());
            } else if (iMo6250n0 != 2) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                zMo6254q = jsonReader.mo6254q();
            }
        }
        return new MergePaths(strMo6243f0, mergePathsModeForId, zMo6254q);
    }
}
