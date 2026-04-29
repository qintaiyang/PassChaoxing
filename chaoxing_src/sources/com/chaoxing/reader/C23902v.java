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
/* renamed from: com.chaoxing.reader.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23902v implements CReaderCallback {

    /* renamed from: a */
    public static final String f89753a = "";

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderBindingInfo(String username, String uniqueId) {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public C40346d getCReaderConfig() {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderCurUserName() {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderCurUserRootDir() {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderPublicDir() {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public SQLiteDatabase getCReaderUserDB() {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserId(String username, String uniqueId) {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserLibInfo(String username, String uniqueId) {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserNameAll(String username, String uniqueId) {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public Uri getUriForFile(Context context, File file) {
        return null;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean isShowNote() {
        return true;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean isSupportAnalysis(String type) {
        return false;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void share(Activity activity, CBook cBook) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean unzipPdzx(Application application, File pdzx, File output) throws Throwable {
        return false;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    @NonNull
    public String getUserId() {
        return "";
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void share(Activity activity, CBook cBook, String content, int requestCode) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void setCReaderUserName(String userName) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void closeCReaderUserDB() {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void statisticalAnalysis() {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void addCommonRecord(AppCompatActivity activity, CBook cBook) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void deleteNote(Activity activity, CBook cBook, PageMark mark, InterfaceC23720h callback) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void editNote(Activity activity, CBook cBook, PageMark mark, int requestCode) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void loadNote(Activity activity, CBook cBook, PageMark mark, InterfaceC23677r1 callback) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void loadNotes(Activity activity, CBook cBook, List<PageMark> markList, InterfaceC23677r1 callback) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void openNote(Activity activity, CBook cBook, PageMark mark, int requestCode) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void sendReadBookJob(String ssid, int curPageNo, int curPageType, int pages) {
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void takeNotes(Activity activity, CBook cBook, PageMark mark, int requestCode) {
    }
}
