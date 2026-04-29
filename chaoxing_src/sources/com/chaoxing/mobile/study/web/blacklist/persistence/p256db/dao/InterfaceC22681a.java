package com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC22681a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo90904a(List<BlacklistEntity> entities);

    @Query("DELETE FROM BlacklistEntity")
    /* renamed from: b */
    int mo90905b();

    @Query("SELECT * FROM BlacklistEntity")
    /* renamed from: c */
    LiveData<List<BlacklistEntity>> mo90906c();

    @Query("SELECT * FROM BlacklistEntity WHERE blackData = :blackData")
    /* renamed from: d */
    LiveData<BlacklistEntity> mo90907d(String blackData);
}
