package p808ob;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.fanzhou.loader.SimpleData;
import de.C32518b;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ob.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC38124a {
    @InterfaceC40242f
    /* renamed from: a */
    LiveData<C32518b<Course>> m156929a(@InterfaceC40261y String courseUrl);

    @InterfaceC40242f("gas/clazz")
    /* renamed from: b */
    LiveData<C32518b<Clazz>> m156930b(@InterfaceC40256t("id") String clazzId, @InterfaceC40256t("fields") String fields, @InterfaceC40256t("view") String json);

    @InterfaceC40242f
    /* renamed from: c */
    LiveData<C32518b<String>> m156931c(@InterfaceC40261y String courseUrl);

    @InterfaceC40251o("ppt/activeAPI/delActiveOneOrMoreFromLib")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<SimpleData>> m156932d(@InterfaceC40239c("activeIds") String activeIds);

    @InterfaceC40242f
    /* renamed from: e */
    LiveData<C32518b<Clazz>> m156933e(@InterfaceC40261y String courseUrl);
}
