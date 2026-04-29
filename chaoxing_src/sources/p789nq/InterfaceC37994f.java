package p789nq;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.reader.epub.mark.PageMark;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: nq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37994f {
    @Update
    /* renamed from: a */
    int mo156497a(List<PageMark> pageMarkList);

    @Query("delete from note where bookId = :bookId and uuid = :uuid")
    /* renamed from: b */
    int mo156498b(String bookId, String uuid);

    @Insert(onConflict = 1)
    /* renamed from: c */
    long mo156499c(PageMark pageMark);

    @Update
    /* renamed from: d */
    int mo156500d(PageMark pageMark);

    @Query("select * from note where bookId = :bookId and fileId = :fileId order by fileId asc , createTime desc")
    /* renamed from: e */
    List<PageMark> mo156501e(String bookId, int fileId);

    @Insert(onConflict = 1)
    /* renamed from: f */
    long mo156502f(PageMark pageMark);

    @Query("select * from note where bookId = :bookId and userId = '' order by fileId asc,createTime desc")
    /* renamed from: g */
    List<PageMark> mo156503g(String bookId);

    @Delete
    /* renamed from: h */
    int mo156504h(PageMark pageMark);

    @Query("select * from note where bookId = :bookId and userId = :puid and operation != :operation order by fileId asc , contentId asc")
    /* renamed from: i */
    List<PageMark> mo156505i(String bookId, String puid, int operation);

    @Query("select * from note where bookId = :bookId and userId = :puid order by fileId asc , createTime desc")
    /* renamed from: j */
    List<PageMark> mo156506j(String bookId, String puid);

    @Query("select * from note where bookId = :bookId and fileId = :fileId and operation != :operation order by fileId asc , createTime desc")
    /* renamed from: k */
    List<PageMark> mo156507k(String bookId, int fileId, int operation);

    @Update
    /* renamed from: l */
    int mo156508l(PageMark... pageMarks);
}
