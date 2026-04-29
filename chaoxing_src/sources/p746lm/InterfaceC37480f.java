package p746lm;

import androidx.lifecycle.LiveData;
import de.C32518b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37480f {

    /* renamed from: a */
    public static final String f138372a = "https://passport2-api.chaoxing.com/";

    /* renamed from: b */
    public static final String f138373b = "https://data-xxt.aichaoxing.com/";

    /* renamed from: c */
    public static final String f138374c = "https://data-xxt.aichaoxing.com/analysis/tab?u=%s&m=%s&enc=%s";

    @InterfaceC40242f("api/recordDevNumber")
    /* renamed from: a */
    InterfaceC39530d<String> m154211a();

    @InterfaceC40242f("")
    /* renamed from: b */
    InterfaceC39530d<String> m154212b(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/service/config")
    /* renamed from: c */
    LiveData<C32518b<String>> m154213c();
}
