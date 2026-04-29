package p879qb;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import de.C32518b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p983ub.C40493b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC39266a {
    @InterfaceC40242f
    /* renamed from: a */
    LiveData<C32518b<StudentInClazzResult>> m159754a(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: b */
    InterfaceC39530d<String> m159755b(@InterfaceC40261y String url);

    @InterfaceC40242f("course/phone/get-course-setting")
    /* renamed from: c */
    LiveData<C32518b<Result<CourseAuthority>>> m159756c(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f
    /* renamed from: d */
    InterfaceC39530d<C40493b> m159757d(@InterfaceC40261y String url);

    @InterfaceC40251o("job/myjobsnodesmap")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<List<Knowledge2>>> m159758e(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f
    /* renamed from: f */
    LiveData<C32518b<List<CourseAuthority>>> m159759f(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f
    /* renamed from: g */
    LiveData<C32518b<Boolean>> m159760g(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: h */
    LiveData<C32518b<Boolean>> m159761h(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: i */
    LiveData<C32518b<SimpleData>> m159762i(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: j */
    LiveData<C32518b<Course2>> m159763j(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: k */
    LiveData<C32518b<Boolean>> m159764k(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: l */
    LiveData<C32518b<String>> m159765l(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: m */
    LiveData<C32518b<Knowledge2>> m159766m(@InterfaceC40261y String url);
}
