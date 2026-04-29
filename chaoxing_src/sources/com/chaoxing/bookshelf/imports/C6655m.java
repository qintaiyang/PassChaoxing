package com.chaoxing.bookshelf.imports;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.camera.core.CameraInfo;
import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6655m implements FileFilter {

    /* renamed from: a */
    public long f20689a = 52428800;

    /* renamed from: a */
    public static AudioItem m24205a(Context context, String path) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, "_data=?", new String[]{path}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    AudioItem audioItem = new AudioItem();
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
                    cursorQuery.close();
                    return audioItem;
                }
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
            return null;
        }
        return null;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: b */
    public static boolean m24206b(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(".mp3");
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isFile() && file.length() < this.f20689a) {
            if (m24206b(file)) {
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
