package p746lm;

import androidx.lifecycle.LiveData;
import com.fanzhou.loader.Result;
import de.C32518b;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37476b {

    /* renamed from: a */
    public static final String f138361a = "https://study-api.chaoxing.com/";

    @InterfaceC40251o("apis/active/chapter/newChapterActive")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<Result>> m154034a(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String clazzId, @InterfaceC40239c("chapterData") String chapterData);
}
