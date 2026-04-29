package com.chaoxing.mobile.player.danmu;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.player.InterfaceC20403b;
import com.chaoxing.mobile.player.danmu.model.RoomData;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import p047bk.C2986a;
import p716kf.C35308d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.danmu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20629c {
    /* renamed from: a */
    public LiveData<C32518b<String>> m81635a(String resId, String objectId) {
        return ((InterfaceC20403b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC20403b.class)).m80790b(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: b */
    public LiveData<C32518b<RoomData>> m81636b(String resId, String objectId) {
        return ((InterfaceC20403b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC20403b.class)).m80792d(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }
}
