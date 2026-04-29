package p789nq;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.reader.epub.mark.BookMarks;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: nq.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37991c {
    @Update
    /* renamed from: a */
    int mo156461a(List<BookMarks> bookMarksList);

    @Query("delete from bookMark where bookId = :bookId and uuid = :uuid")
    /* renamed from: b */
    int mo156462b(String bookId, String uuid);

    @Delete
    /* renamed from: c */
    int mo156463c(BookMarks bookMarks);

    @Query("select * from bookMark where bookId = :bookId and userId = '' order by fileId asc,createTime desc")
    /* renamed from: d */
    List<BookMarks> mo156464d(String bookId);

    @Insert(onConflict = 1)
    /* renamed from: e */
    long mo156465e(BookMarks bookMarks);

    @Update
    /* renamed from: f */
    int mo156466f(BookMarks bookMarks);

    @Query("select * from bookMark where bookId = :bookId and userId = :puid order by fileId asc , createTime desc")
    /* renamed from: g */
    List<BookMarks> mo156467g(String bookId, String puid);

    @Query("select * from bookMark where bookId = :bookId and userId = :puid and operation != :operation order by fileId asc , createTime desc")
    /* renamed from: h */
    List<BookMarks> mo156468h(String bookId, String puid, int operation);

    @Query("select * from bookMark where uuid = :uuid and bookId = :bookId")
    /* renamed from: i */
    BookMarks mo156469i(String bookId, String uuid);

    @Insert(onConflict = 1)
    /* renamed from: j */
    long mo156470j(BookMarks bookMarks);

    @Query("select * from bookMark where uuid = :uuid")
    /* renamed from: k */
    BookMarks mo156471k(String uuid);

    @Update
    /* renamed from: l */
    int mo156472l(BookMarks... bookMarks);
}
