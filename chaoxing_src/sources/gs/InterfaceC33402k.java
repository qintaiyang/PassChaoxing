package gs;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: gs.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC33402k {
    @Insert(onConflict = 1)
    /* renamed from: a */
    long[] mo135337a(List<BlackedPersonEntity> entities);

    @Query("DELETE FROM BlackedPersonEntity")
    /* renamed from: b */
    int mo135338b();

    @Query("SELECT * FROM BlackedPersonEntity WHERE thePuid = :thePuid AND deleted = 0")
    /* renamed from: c */
    BlackedPersonEntity mo135339c(String thePuid);

    @Query("SELECT * FROM BlackedPersonEntity WHERE deleted = 0 AND thePuid in (:thePuids)")
    /* renamed from: d */
    List<BlackedPersonEntity> mo135340d(String thePuids);

    @Query("SELECT * FROM BlackedPersonEntity WHERE deleted = 0")
    List<BlackedPersonEntity> getAll();
}
