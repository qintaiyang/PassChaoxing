package p518dl;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.player.resource.model.VideoData;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import de.C32518b;
import java.util.List;
import t80.InterfaceC40242f;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC32630b {

    /* renamed from: a */
    public static final String f126018a = "https://learn.chaoxing.com/apis/scribe/getScribeVideoItems?dxid=%s&cpage=1&pagesize=1000&type=android";

    /* renamed from: b */
    public static final String f126019b = "http://www.chaoxing.cc/iphone/getdata.aspx?action=search&page=0&count=214748364&sid=";

    @InterfaceC40242f
    /* renamed from: a */
    LiveData<C32518b<VideoData>> m132620a(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<List<VideoSeriesItem>>> m132621b(@InterfaceC40261y String url);
}
