package com.chaoxing.reader.p262db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.reader.db.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23531c {
    @Update
    /* renamed from: a */
    int mo94868a(ReadingRecord record);

    @Insert(onConflict = 1)
    /* renamed from: b */
    long mo94869b(ReadingRecord record);

    @Query("SELECT * FROM ReadingRecord WHERE userId = :userId AND bookId = :bookId LIMIT 1")
    /* renamed from: c */
    LiveData<ReadingRecord> mo94870c(String userId, String bookId);

    @Query("SELECT * FROM ReadingRecord WHERE userId = :userId AND bookId = :bookId LIMIT 1")
    /* renamed from: d */
    ReadingRecord mo94871d(String userId, String bookId);
}
