package com.chaoxing.videoplayer.p270db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.videoplayer.db.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24980c {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo102453a(PlayerRecord record);

    @Update(onConflict = 1)
    /* renamed from: b */
    void mo102454b(PlayerRecord record);

    @Query("SELECT * FROM record_video WHERE video_id = :videoId AND puid = :puid")
    /* renamed from: c */
    PlayerRecord mo102455c(String videoId, String puid);
}
