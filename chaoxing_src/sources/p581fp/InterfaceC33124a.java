package p581fp;

import androidx.lifecycle.LiveData;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData;
import com.chaoxing.library.data.DataModel;
import de.C32518b;
import java.util.Map;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC33124a {

    /* renamed from: a */
    public static final String f127366a = "https://watermarkyd.chaoxing.com/";

    @InterfaceC40251o("apis/watermark/addAppMark")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<DataModel>> m134506a(@InterfaceC40240d Map<String, Object> params);

    @InterfaceC40242f("apis/watermark/getFontList")
    /* renamed from: b */
    LiveData<C32518b<DataModel<WatermarkFontData>>> m134507b(@InterfaceC40256t("puid") String puid);
}
