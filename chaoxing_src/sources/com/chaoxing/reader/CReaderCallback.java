package com.chaoxing.reader;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reader.epub.InterfaceC23677r1;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.router.reader.bean.CBook;
import java.io.File;
import java.util.List;
import tr.C40346d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface CReaderCallback {
    void addCommonRecord(AppCompatActivity activity, CBook cBook);

    void closeCReaderUserDB();

    void deleteNote(Activity activity, CBook cBook, PageMark mark, InterfaceC23720h callback);

    void editNote(Activity activity, CBook cBook, PageMark mark, int requestCode);

    String getCReaderBindingInfo(String username, String uniqueId);

    C40346d getCReaderConfig();

    String getCReaderCurUserName();

    String getCReaderCurUserRootDir();

    String getCReaderPublicDir();

    SQLiteDatabase getCReaderUserDB();

    String getCReaderUserId(String username, String uniqueId);

    String getCReaderUserLibInfo(String username, String uniqueId);

    String getCReaderUserNameAll(String username, String uniqueId);

    Uri getUriForFile(Context context, File file);

    @NonNull
    String getUserId();

    boolean isShowNote();

    boolean isSupportAnalysis(String type);

    void loadNote(Activity activity, CBook cBook, PageMark mark, InterfaceC23677r1 callback);

    void loadNotes(Activity activity, CBook cBook, List<PageMark> markList, InterfaceC23677r1 callback);

    void openNote(Activity activity, CBook cBook, PageMark mark, int requestCode);

    void sendReadBookJob(String ssid, int curPageNo, int curPageType, int pages);

    void setCReaderUserName(String userName);

    void share(Activity activity, CBook cBook);

    void share(Activity activity, CBook cBook, String content, int requestCode);

    void statisticalAnalysis();

    void takeNotes(Activity activity, CBook cBook, PageMark mark, int requestCode);

    boolean unzipPdzx(Application application, File pdzx, File output) throws Throwable;
}
