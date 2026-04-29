package com.chaoxing.reader.p262db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.reader.db.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23529a {
    @Delete
    /* renamed from: a */
    int mo94858a(Preference preference);

    @Insert(onConflict = 1)
    /* renamed from: b */
    long mo94859b(Preference preference);

    @Update
    /* renamed from: c */
    int mo94860c(Preference preference);

    @Query("SELECT * FROM Preference WHERE userId = :userId LIMIT 1")
    /* renamed from: d */
    LiveData<Preference> mo94861d(String userId);

    @Query("SELECT * FROM Preference WHERE userId = :userId LIMIT 1")
    /* renamed from: e */
    Preference mo94862e(String userId);
}
