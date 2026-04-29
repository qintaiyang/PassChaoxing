package com.chaoxing.mobile.clouddisk.persistence.p218db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC10377a {
    @Update(onConflict = 1)
    /* renamed from: a */
    int mo39562a(DownCloudData data);

    @Query("DELETE FROM cloud_down WHERE puid = :userId AND objectId=:objectId")
    /* renamed from: b */
    int mo39563b(String userId, String objectId);

    @Insert(onConflict = 1)
    /* renamed from: c */
    void mo39564c(List<DownCloudData> listData);

    @Query("DELETE FROM cloud_down WHERE puid = :userId AND downState = :downState")
    /* renamed from: d */
    int mo39565d(String userId, int downState);

    @Query("SELECT * FROM cloud_down WHERE puid = :userId")
    /* renamed from: e */
    LiveData<List<DownCloudData>> mo39566e(String userId);

    @Query("SELECT * FROM cloud_down WHERE puid = :puid AND objectId in (:objectIds)")
    /* renamed from: f */
    List<DownCloudData> mo39567f(String puid, List<String> objectIds);

    @Query("SELECT * FROM cloud_down WHERE puid = :puid AND objectId = :objectId ")
    /* renamed from: g */
    DownCloudData mo39568g(String puid, String objectId);

    @Query("SELECT * FROM cloud_down WHERE puid = :userId")
    /* renamed from: h */
    List<DownCloudData> mo39569h(String userId);

    @Query("SELECT * FROM cloud_down WHERE puid = :userId AND downState = :downState")
    /* renamed from: i */
    LiveData<List<DownCloudData>> mo39570i(String userId, int downState);

    @Query("DELETE FROM cloud_down WHERE puid = :userId")
    /* renamed from: j */
    int mo39571j(String userId);

    @Query("SELECT * FROM cloud_down WHERE puid = :puid AND objectId = :objectId")
    /* renamed from: k */
    LiveData<DownCloudData> mo39572k(String puid, String objectId);

    @Query("SELECT * FROM cloud_down WHERE puid = :puid AND objectId in (:objectIds)")
    /* renamed from: l */
    LiveData<List<DownCloudData>> mo39573l(String puid, List<String> objectIds);

    @Insert(onConflict = 1)
    /* renamed from: m */
    void mo39574m(DownCloudData data);
}
