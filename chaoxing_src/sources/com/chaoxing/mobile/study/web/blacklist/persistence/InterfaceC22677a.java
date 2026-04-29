package com.chaoxing.mobile.study.web.blacklist.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.data.ListModel;
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import de.C32518b;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC22677a {
    @InterfaceC40242f("apis/report/getBans")
    /* renamed from: a */
    LiveData<C32518b<DataModel<ListModel<BlacklistEntity>>>> m90878a(@InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("type") int type);

    @InterfaceC40242f("apis/report/getBans")
    /* renamed from: b */
    LiveData<C32518b<DataModel<ListModel<WhitelistEntity>>>> m90879b(@InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("type") int type, @InterfaceC40256t("fid") String fid);
}
