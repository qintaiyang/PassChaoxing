package com.chaoxing.mobile.clouddisk.persistence.p218db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC10379c {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo39579a(List<CloudDiskFile1> entities);

    @Query("SELECT * FROM cloud_disk WHERE cloudUserId = :userId AND cloudType = :cloudType AND cfid = :cfid")
    /* renamed from: b */
    LiveData<List<CloudDiskFile1>> mo39580b(String userId, int cloudType, String cfid);

    @Query("DELETE FROM cloud_disk WHERE cloudUserId = :userId AND cloudType = :cloudType AND cfid = :cfid")
    /* renamed from: c */
    int mo39581c(String userId, int cloudType, String cfid);
}
