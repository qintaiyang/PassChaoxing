package com.chaoxing.mobile.player.course.danmu;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.player.InterfaceC20403b;
import com.chaoxing.mobile.player.danmu.model.RoomData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.SimpleData;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.util.List;
import p047bk.C2986a;
import p716kf.C35308d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.danmu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20553d {
    /* renamed from: b */
    public LiveData<C32518b<DataModel<List<DanmuData>>>> m81377b(String courseid, String classid, String mid, String knowledgeId, String objectId, String timebegin, String timeend) {
        return ((InterfaceC20403b) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC20403b.class)).m80791c(courseid, classid, mid, knowledgeId, objectId, timebegin, timeend, "2000");
    }

    /* renamed from: d */
    public LiveData<C32518b<SimpleData>> m81379d(String courseid, String classid, String mid, String content, String time) {
        return ((InterfaceC20403b) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC20403b.class)).m80789a(courseid, classid, mid, content, time);
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m81376a(String resId, String objectId) {
        return ((InterfaceC20403b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC20403b.class)).m80790b(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: c */
    public LiveData<C32518b<RoomData>> m81378c(String resId, String objectId) {
        return ((InterfaceC20403b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC20403b.class)).m80792d(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }
}
