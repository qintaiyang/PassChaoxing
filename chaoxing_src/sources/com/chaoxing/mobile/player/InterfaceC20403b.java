package com.chaoxing.mobile.player;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.player.course.danmu.DanmuData;
import com.chaoxing.mobile.player.danmu.model.RoomData;
import com.fanzhou.loader.SimpleData;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import de.C32518b;
import java.util.List;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC20403b {
    @InterfaceC40251o("videodanmaku/release")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<SimpleData>> m80789a(@InterfaceC40239c("courseid") String courseid, @InterfaceC40239c("classid") String classid, @InterfaceC40239c("mid") String mid, @InterfaceC40239c("content") String content, @InterfaceC40239c("timeline") String timeline);

    @InterfaceC40251o("api/createChatRoom")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<String>> m80790b(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("objectid") String objectId);

    @InterfaceC40242f("videodanmaku/timerange-danmakulist")
    /* renamed from: c */
    LiveData<C32518b<DataModel<List<DanmuData>>>> m80791c(@InterfaceC40256t("courseid") String courseid, @InterfaceC40256t("classid") String classid, @InterfaceC40256t("mid") String mid, @InterfaceC40256t("knowledgeid") String knowledgeid, @InterfaceC40256t("objectid") String objectid, @InterfaceC40256t("timebegin") String timebegin, @InterfaceC40256t("timeend") String timeend, @InterfaceC40256t(ConfigurationName.CELLINFO_LIMIT) String limit);

    @InterfaceC40242f("api/resourceBarrage")
    /* renamed from: d */
    LiveData<C32518b<RoomData>> m80792d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("objectid") String objectId);
}
