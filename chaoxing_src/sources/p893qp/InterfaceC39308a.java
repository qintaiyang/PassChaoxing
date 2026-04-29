package p893qp;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.model.PreloadNote;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: qp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39308a {
    @Query("delete from PreloadNote where noteId=:noteId")
    /* renamed from: a */
    void mo160018a(String noteId);

    @Insert(onConflict = 1)
    /* renamed from: b */
    void mo160019b(PreloadNote preloadNote);

    @Query("select version from PreloadNote where noteId=:noteId")
    /* renamed from: c */
    int mo160020c(String noteId);

    @Query("select * from PreloadNote where noteId=:noteId")
    /* renamed from: d */
    PreloadNote mo160021d(String noteId);

    @Query("delete from PreloadNote where createTime<:time")
    /* renamed from: e */
    void mo160022e(long time);
}
