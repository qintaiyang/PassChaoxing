package p1055wm;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: wm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41216a {
    @Query("DELETE FROM praiseTable WHERE puid = :puid AND recommendId = :recommendId")
    /* renamed from: a */
    int mo166636a(String puid, int recommendId);

    @Insert(onConflict = 1)
    /* renamed from: b */
    void mo166637b(PraiseItem item);

    @Query("SELECT * FROM praiseTable WHERE puid = :puid")
    /* renamed from: c */
    List<PraiseItem> mo166638c(String puid);
}
