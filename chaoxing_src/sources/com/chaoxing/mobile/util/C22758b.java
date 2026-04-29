package com.chaoxing.mobile.util;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumBucket;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26119y;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22758b {

    /* renamed from: a */
    public ContentResolver f84120a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.b$a */
    public class a implements Comparator<AlbumItem> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AlbumItem lImg, AlbumItem rImg) {
            return Long.compare(rImg.getTokenTime(), lImg.getTokenTime());
        }
    }

    /* renamed from: a */
    public void m91288a() {
        this.f84120a = null;
    }

    /* renamed from: b */
    public List<AlbumBucket> m91289b(Context context) {
        LinkedHashMap<String, AlbumBucket> linkedHashMap = new LinkedHashMap<>();
        AlbumBucket albumBucket = new AlbumBucket();
        albumBucket.setBucketId("-1");
        albumBucket.setBucketName(context.getString(C25727R.string.common_all_picture));
        m91295h(linkedHashMap, albumBucket);
        m91297j(albumBucket.getImageList());
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, AlbumBucket>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        arrayList.add(albumBucket);
        return arrayList;
    }

    /* renamed from: c */
    public List<AlbumBucket> m91290c(Context context) {
        LinkedHashMap<String, AlbumBucket> linkedHashMap = new LinkedHashMap<>();
        AlbumBucket albumBucket = new AlbumBucket();
        albumBucket.setBucketId("-1");
        albumBucket.setBucketName(context.getString(C25727R.string.common_all_media));
        m91295h(linkedHashMap, albumBucket);
        m91296i(linkedHashMap, albumBucket);
        m91297j(albumBucket.getImageList());
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, AlbumBucket>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        albumBucket.setCount(albumBucket.getImageList().size());
        arrayList.add(albumBucket);
        return arrayList;
    }

    /* renamed from: d */
    public List<AlbumBucket> m91291d(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AlbumBucket albumBucket = new AlbumBucket();
        albumBucket.setBucketId("-1");
        albumBucket.setBucketName(context.getString(C25727R.string.common_all_video));
        m91296i(linkedHashMap, albumBucket);
        m91297j(albumBucket.getImageList());
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((AlbumBucket) ((Map.Entry) it.next()).getValue());
        }
        arrayList.add(albumBucket);
        return arrayList;
    }

    /* renamed from: f */
    public final void m91293f(HashMap<String, String> thumbnailList) {
        Cursor cursor = null;
        try {
            try {
                ContentResolver contentResolver = this.f84120a;
                if (contentResolver == null) {
                    return;
                }
                Cursor cursorQuery = contentResolver.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{"_id", "image_id", "_data"}, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return;
                    }
                    return;
                }
                while (cursorQuery.moveToNext()) {
                    int columnIndex = cursorQuery.getColumnIndex("image_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("_data");
                    int i11 = cursorQuery.getInt(columnIndex);
                    thumbnailList.put("" + i11, cursorQuery.getString(columnIndex2));
                }
                cursorQuery.close();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (0 != 0) {
                    cursor.close();
                }
            }
        } finally {
        }
    }

    /* renamed from: g */
    public Uri m91294g(Context context, String name, String path) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", name);
        contentValues.put("_display_name", name);
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("orientation", (Integer) 0);
        contentValues.put("_data", path);
        String absolutePath = C39258a.m159705g(context, "image", new String[0]).getDirectory().getAbsolutePath();
        String strValueOf = String.valueOf(absolutePath.hashCode());
        String lowerCase = new File(absolutePath).getName().toLowerCase();
        contentValues.put("bucket_id", strValueOf);
        contentValues.put("bucket_display_name", lowerCase);
        return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* renamed from: h */
    public final void m91295h(LinkedHashMap<String, AlbumBucket> bucketList, AlbumBucket allImgBucket) {
        AlbumBucket albumBucket;
        if (this.f84120a == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        m91293f(map);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = this.f84120a.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "bucket_id", "picasa_id", "_data", "_display_name", "title", "_size", "bucket_display_name", "date_modified"}, null, null, "date_modified desc");
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return;
                    }
                    return;
                }
                while (cursorQuery.moveToNext()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("bucket_display_name");
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("bucket_id");
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("date_modified");
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    String string2 = cursorQuery.getString(columnIndexOrThrow2);
                    String string3 = cursorQuery.getString(columnIndexOrThrow3);
                    String string4 = cursorQuery.getString(columnIndexOrThrow4);
                    long j11 = cursorQuery.getLong(columnIndexOrThrow5);
                    AlbumBucket albumBucket2 = bucketList.get(string4);
                    if (albumBucket2 == null) {
                        albumBucket2 = new AlbumBucket();
                        albumBucket2.setBucketId(string4);
                        albumBucket2.setImageList(new ArrayList());
                        albumBucket2.setBucketName(string3);
                        bucketList.put(string4, albumBucket2);
                    }
                    albumBucket2.setCount(albumBucket2.getCount() + 1);
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setId(string);
                    albumItem.setMediaPath(string2);
                    albumItem.setThumbPath(map.get(string));
                    albumItem.setTokenTime(j11);
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    albumBucket2.getImageList().add(albumItem);
                    if (allImgBucket.getImageList() == null) {
                        albumBucket = allImgBucket;
                        albumBucket.setImageList(new ArrayList());
                    } else {
                        albumBucket = allImgBucket;
                    }
                    albumBucket.getImageList().add(albumItem);
                }
                cursorQuery.close();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: i */
    public final void m91296i(HashMap<String, AlbumBucket> bucketList, AlbumBucket allVideoBucket) {
        ContentResolver contentResolver = this.f84120a;
        if (contentResolver == null) {
            return;
        }
        Cursor cursorQuery = contentResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "bucket_id", "bucket_display_name", "mime_type", "date_modified", "_size", "duration"}, null, null, "date_modified desc");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("bucket_id");
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("bucket_display_name");
                    cursorQuery.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("date_modified");
                    int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow("duration");
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    String string2 = cursorQuery.getString(columnIndexOrThrow2);
                    String string3 = cursorQuery.getString(columnIndexOrThrow3);
                    String string4 = cursorQuery.getString(columnIndexOrThrow4);
                    long j11 = cursorQuery.getLong(columnIndexOrThrow5);
                    long j12 = cursorQuery.getLong(columnIndexOrThrow6);
                    long j13 = cursorQuery.getLong(columnIndexOrThrow7);
                    AlbumBucket albumBucket = bucketList.get(string3);
                    if (albumBucket == null) {
                        albumBucket = new AlbumBucket();
                        albumBucket.setBucketId(string3);
                        albumBucket.setImageList(new ArrayList());
                        albumBucket.setBucketName(string4);
                        bucketList.put(string3, albumBucket);
                    }
                    albumBucket.setCount(albumBucket.getCount() + 1);
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setId(string);
                    albumItem.setMediaPath(string2);
                    albumItem.setTokenTime(j11);
                    albumItem.setSize(j12);
                    albumItem.setDuration(j13);
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
                    albumBucket.getImageList().add(albumItem);
                    if (allVideoBucket.getImageList() == null) {
                        allVideoBucket.setImageList(new ArrayList());
                    }
                    allVideoBucket.getImageList().add(albumItem);
                } catch (Exception unused) {
                    cursorQuery.close();
                    return;
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* renamed from: j */
    public final void m91297j(List<AlbumItem> imageList) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        Collections.sort(imageList, new a());
    }

    public C22758b(Context context) {
        this.f84120a = context.getContentResolver();
    }

    /* renamed from: e */
    public AlbumItem m91292e(Activity activity) {
        Exception exc;
        AlbumItem albumItem;
        Throwable th2;
        Cursor cursor = null;
        albumItem = null;
        AlbumItem albumItem2 = null;
        cursor = null;
        if (C26119y.m106919e0(activity)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        m91293f(map);
        try {
            try {
                ContentResolver contentResolver = this.f84120a;
                if (contentResolver == null) {
                    return null;
                }
                Cursor cursorQuery = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "bucket_id", "picasa_id", "_data", "_display_name", "title", "_size", "bucket_display_name", "date_modified"}, null, null, "date_modified desc,datetaken desc");
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                                int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_data");
                                int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("date_modified");
                                String string = cursorQuery.getString(columnIndexOrThrow);
                                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                                long j11 = cursorQuery.getLong(columnIndexOrThrow3);
                                albumItem = new AlbumItem();
                                try {
                                    albumItem.setId(string);
                                    albumItem.setMediaPath(string2);
                                    albumItem.setThumbPath(map.get(string));
                                    albumItem.setTokenTime(j11 * 1000);
                                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                                    albumItem2 = albumItem;
                                } catch (Exception e11) {
                                    exc = e11;
                                    cursor = cursorQuery;
                                    exc.printStackTrace();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return albumItem;
                                }
                            }
                        } catch (Exception e12) {
                            exc = e12;
                            albumItem = null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                            throw th2;
                        }
                        throw th2;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return albumItem2;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e13) {
            exc = e13;
            albumItem = null;
        }
    }
}
