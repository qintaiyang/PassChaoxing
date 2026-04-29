package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p859pi.C38993a;
import p859pi.C38994b;
import p859pi.C38995c;
import p859pi.C38996d;
import p886qi.C39289a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16267d {

    /* renamed from: a */
    public static final String f58207a = "d";

    /* renamed from: b */
    public static List<String> f58208b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.d$b */
    public static class b implements Comparator<C38994b> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C38994b lhs, C38994b rhs) {
            long j11 = lhs.f141986e;
            long j12 = rhs.f141986e;
            if (j11 > j12) {
                return -1;
            }
            return j11 < j12 ? 1 : 0;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f58208b = arrayList;
        arrayList.add("mp4");
        f58208b.add("avi");
        f58208b.add("mov");
        f58208b.add("mkv");
        f58208b.add("3gp");
    }

    /* renamed from: b */
    public static void m62937b(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "_display_name", "title", "artist", "album", "_display_name", "duration"}, null, null, "title_key");
        C39289a.f142838i.clear();
        while (cursorQuery.moveToNext()) {
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("artist"));
            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("album"));
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("duration"));
            if (i12 > 5000 && string != null && string.toLowerCase().endsWith(".mp3")) {
                C38993a c38993a = new C38993a();
                c38993a.m158998l(i11);
                c38993a.m158999m(string);
                c38993a.m158996j(string2);
                c38993a.m159000n(string3);
                c38993a.m158995i(string4);
                c38993a.m158994h(string5);
                c38993a.m158997k(i12);
                C39289a.f142838i.add(c38993a);
            }
        }
        cursorQuery.close();
    }

    /* renamed from: c */
    public static void m62938c(Context cxt) {
        int i11;
        C39289a.f142839j.clear();
        Cursor cursorQuery = cxt.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "_data", "_size", "date_modified"}, null, null, null);
        if (cursorQuery == null) {
            return;
        }
        cursorQuery.getColumnIndex("_data");
        int columnIndex = cursorQuery.getColumnIndex("_size");
        int columnIndex2 = cursorQuery.getColumnIndex("_data");
        int columnIndex3 = cursorQuery.getColumnIndex("_id");
        int columnIndex4 = cursorQuery.getColumnIndex("date_modified");
        cursorQuery.getCount();
        while (cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(columnIndex2);
            if (m62936a(string)) {
                try {
                    long j11 = cursorQuery.getLong(columnIndex);
                    int iLastIndexOf = string.lastIndexOf(C3734b.f7400h);
                    if (iLastIndexOf != -1) {
                        String strSubstring = string.substring(iLastIndexOf + 1, string.length());
                        if (strSubstring.contains("doc")) {
                            i11 = 1;
                        } else if (strSubstring.contains("xls")) {
                            i11 = 2;
                        } else if (strSubstring.contains("ppt")) {
                            i11 = 3;
                        } else if (strSubstring.contains("pdf")) {
                            i11 = 4;
                        } else if (strSubstring.contains("txt")) {
                            i11 = 5;
                        }
                        int iLastIndexOf2 = string.lastIndexOf(File.separator);
                        if (iLastIndexOf2 != -1) {
                            C39289a.f142839j.add(new C38994b(cursorQuery.getInt(columnIndex3), string.substring(iLastIndexOf2 + 1, string.length()), "", string, j11, cursorQuery.getLong(columnIndex4), i11));
                            Collections.sort(C39289a.f142839j, new b());
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        cursorQuery.close();
    }

    /* renamed from: e */
    public static void m62940e(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "_display_name", "title", "duration", "datetaken", "_size"}, "mime_type like 'video/%' and _size > 0 ", null, "datetaken desc");
        if (cursorQuery == null) {
            Log.e(f58207a, "queryVideos() failed. mCursor=null");
            return;
        }
        int count = cursorQuery.getCount();
        String str = f58207a;
        Log.e(str, "queryVideos(). mCursor.getCount()=" + count);
        if (count <= 0) {
            Log.e(str, "queryVideos() failed. mCursor.getCount()<=0");
            return;
        }
        C39289a.f142837h.clear();
        while (cursorQuery.moveToNext()) {
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("duration"));
            if (i12 <= 1000) {
                Log.e(f58207a, "queryVideos() error. duration <= 0");
            } else if (string == null) {
                Log.e(f58207a, "queryVideos() error. path == null");
            } else {
                int iLastIndexOf = string.lastIndexOf(C3734b.f7400h);
                if (iLastIndexOf < 0) {
                    Log.e(f58207a, "queryVideos() error.lastIndex < 0");
                } else {
                    String strSubstring = string.substring(iLastIndexOf + 1, string.length());
                    if (strSubstring == null) {
                        Log.e(f58207a, "queryVideos() error.suffix == null");
                    } else {
                        if (f58208b.contains(strSubstring.toLowerCase())) {
                            C38996d c38996d = new C38996d();
                            c38996d.m159019i(i11);
                            c38996d.m159020j(string);
                            c38996d.m159017g(string2);
                            c38996d.m159022l(string3);
                            c38996d.m159018h(i12);
                            C39289a.f142837h.add(c38996d);
                            Log.e(f58207a, "queryVideos() success.");
                        } else {
                            Log.e(f58207a, "queryVideos() error.video format is not supported.");
                        }
                    }
                }
            }
        }
        cursorQuery.close();
    }

    /* renamed from: a */
    public static boolean m62936a(String path) {
        String lowerCase = path.toLowerCase();
        if (!lowerCase.endsWith(".doc") && !lowerCase.endsWith(".docx") && !lowerCase.endsWith(".xls") && !lowerCase.endsWith(".xlsx") && !lowerCase.endsWith(".ppt") && !lowerCase.endsWith(".pptx") && !lowerCase.endsWith(BookFormat.FORMAT_PDF)) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static void m62939d(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        C39289a.f142836g.clear();
        Cursor cursorQuery = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "bucket_display_name", "_display_name", "datetaken", "_size"}, "(mime_type=? or mime_type=? or mime_type=? or mime_type=? ) and _size > 0", new String[]{"image/jpg", "image/png", "image/jpeg"}, "datetaken desc");
        C39289a.f142836g.clear();
        while (cursorQuery.moveToNext()) {
            C38995c c38995c = new C38995c();
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("datetaken"));
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("_size"));
            if (string != null && i12 > 0) {
                c38995c.m159007g(i11);
                c38995c.m159009i(string);
                c38995c.m159008h(string2);
                c38995c.m159006f(j11);
                c38995c.m159010j(i12);
                C39289a.f142836g.add(c38995c);
            }
        }
        cursorQuery.close();
    }
}
