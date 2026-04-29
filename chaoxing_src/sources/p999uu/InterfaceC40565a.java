package p999uu;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.xingyun.apm.storage.model.NetModel;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: uu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC40565a {
    @Query("update monitor_net set state=:state where recordId in(:ids)")
    /* renamed from: a */
    void mo165041a(int state, String... ids);

    @Query("update monitor_net set state=0 where state=1")
    /* renamed from: b */
    void mo165042b();

    @Insert(onConflict = 1)
    /* renamed from: c */
    void mo165043c(NetModel netModel);

    @Query("delete from monitor_net where recordId in(:ids)")
    /* renamed from: d */
    void mo165044d(String... ids);

    @Query("delete from monitor_net where createTime <:time")
    /* renamed from: e */
    void mo165045e(long time);

    @Query("select * from monitor_net where state=0 order by createTime desc limit :count")
    /* renamed from: f */
    List<NetModel> mo165046f(int count);
}
