package p789nq;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.reader.epub.BookFont;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: nq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37989a {
    @Update
    /* renamed from: a */
    int mo156448a(List<BookFont> bookFontList);

    @Query("delete from BookFont where id = :id")
    /* renamed from: b */
    int mo156449b(int id2);

    @Query("select * from BookFont")
    /* renamed from: c */
    List<BookFont> mo156450c();

    @Delete
    /* renamed from: d */
    int mo156451d(BookFont bookFont);

    @Update
    /* renamed from: e */
    int mo156452e(BookFont... bookFonts);

    @Insert(onConflict = 1)
    /* renamed from: f */
    long mo156453f(BookFont bookFont);

    @Query("select * from BookFont where objectId = :objectId")
    /* renamed from: g */
    BookFont mo156454g(String objectId);

    @Update
    /* renamed from: h */
    int mo156455h(BookFont bookFont);

    @Insert(onConflict = 1)
    /* renamed from: i */
    long mo156456i(BookFont bookFont);
}
