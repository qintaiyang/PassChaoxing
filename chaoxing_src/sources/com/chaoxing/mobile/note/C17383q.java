package com.chaoxing.mobile.note;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.camera.core.CameraInfo;
import com.chaoxing.bookshelf.imports.AudioItem;
import com.chaoxing.record.C23912c;
import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17383q implements FileFilter {

    /* renamed from: a */
    public long f62334a = 52428800;

    /* renamed from: a */
    public static AudioItem m67681a(Context context, String path) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, "_data=?", new String[]{path}, null);
        AudioItem audioItem = null;
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            audioItem = new AudioItem();
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("artist"));
            if (CameraInfo.IMPLEMENTATION_TYPE_UNKNOWN.equals(string2)) {
                string2 = "未知艺术家";
            }
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("album"));
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            audioItem.setTitle(string);
            audioItem.setArrtist(string2);
            audioItem.setAlbum(string3);
            audioItem.setSize(j12);
            audioItem.setUrl(string4);
            audioItem.setName(string5);
            audioItem.setId(j11);
            cursorQuery.close();
        }
        return audioItem;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: b */
    public static boolean m67682b(File file) {
        if (!file.getAbsolutePath().toLowerCase().endsWith(".mp3") && !file.getAbsolutePath().toLowerCase().endsWith(C23912c.f89897h) && !file.getAbsolutePath().toLowerCase().endsWith(".acc")) {
            return false;
        }
        return true;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isFile() && file.length() < this.f62334a) {
            if (m67682b(file)) {
                return true;
            }
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        return false;
    }
}
