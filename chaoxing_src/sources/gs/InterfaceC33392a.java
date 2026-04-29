package gs;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: gs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC33392a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    long[] mo135320a(List<BlackPersonEntity> entities);

    @Query("DELETE FROM BlackPersonEntity")
    /* renamed from: b */
    int mo135321b();

    @Query("SELECT * FROM BlackPersonEntity WHERE thePuid = :thePuid AND deleted = 0")
    /* renamed from: c */
    BlackPersonEntity mo135322c(String thePuid);

    @Insert(onConflict = 1)
    /* renamed from: d */
    long mo135323d(BlackPersonEntity entity);

    @Query("DELETE FROM BlackPersonEntity WHERE thePuid = :thePuid")
    /* renamed from: e */
    int mo135324e(String thePuid);

    @Query("SELECT * FROM BlackPersonEntity WHERE thePuid = :thePuid")
    /* renamed from: f */
    BlackPersonEntity mo135325f(String thePuid);

    @Query("SELECT * FROM BlackPersonEntity WHERE deleted = 0 AND (fullPinyin LIKE :kw OR name LIKE :kw OR simplepinyin LIKE :kw)")
    /* renamed from: g */
    List<BlackPersonEntity> mo135326g(String kw2);

    @Query("SELECT * FROM BlackPersonEntity WHERE deleted = 0")
    List<BlackPersonEntity> getAll();
}
