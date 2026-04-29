package p554eq;

import com.chaoxing.library.data.DataModel;
import com.chaoxing.ocr.core.bean.ImageOcrData;
import java.util.List;
import okhttp3.RequestBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40245i;
import t80.InterfaceC40247k;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC32878a {

    /* renamed from: a */
    public static final String f126708a = "http://ai.chaoxing.com/";

    @InterfaceC40247k({"Content-Type:application/json;charset=utf-8"})
    @InterfaceC40251o("api/v1/ocr/common/sync")
    /* renamed from: a */
    InterfaceC39530d<DataModel<List<ImageOcrData>>> m133678a(@InterfaceC40237a RequestBody requestBody, @InterfaceC40245i("CX-Signature") String str);
}
