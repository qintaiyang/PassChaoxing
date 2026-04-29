package ec;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.bean.AlbumFolder;
import com.chaoxing.gallery.data.MediaMineType;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import p878q9.C39260c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ec.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32803b {

    /* renamed from: a */
    public static final String[] f126442a = {"_id", "mime_type", "width", "height", "_data", "_size", "date_modified", "bucket_id", "bucket_display_name", "duration"};

    /* renamed from: b */
    public static final String[] f126443b = {"_id", "mime_type", "width", "height", "_data", "_size", "date_modified", "_display_name", "bucket_id", "bucket_display_name"};

    /* renamed from: b */
    public static AlbumFolder m133370b(String str, String str2) {
        AlbumFolder albumFolder = new AlbumFolder(str);
        albumFolder.setBucketName(str2);
        albumFolder.setAlbumList(new ArrayList());
        return albumFolder;
    }

    /* renamed from: c */
    public static Uri m133371c(long j11) {
        return ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j11);
    }

    /* renamed from: d */
    public static Uri m133372d(long j11) {
        return ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j11);
    }

    /* renamed from: e */
    public static List<AlbumFolder> m133373e(Context context, int i11, AlbumSelector.UriMode uriMode, List<String> list) {
        ArrayList<Album> arrayList = new ArrayList();
        if (i11 == 0) {
            arrayList.addAll(m133374f(context, uriMode, list));
        } else if (i11 == 1) {
            arrayList.addAll(m133375g(context, uriMode));
        } else {
            arrayList.addAll(m133374f(context, uriMode, list));
            arrayList.addAll(m133375g(context, uriMode));
        }
        m133382n(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Album album : arrayList) {
            AlbumFolder albumFolderM133370b = (AlbumFolder) linkedHashMap.get(album.getParentId());
            if (albumFolderM133370b == null) {
                albumFolderM133370b = m133370b(album.getParentId(), album.getParentName());
                linkedHashMap.put(album.getParentId(), albumFolderM133370b);
            }
            albumFolderM133370b.getAlbumList().add(album);
        }
        ArrayList arrayList2 = new ArrayList();
        for (AlbumFolder albumFolder : linkedHashMap.values()) {
            albumFolder.setAlbumCount(albumFolder.getAlbumList().size());
            arrayList2.add(albumFolder);
        }
        AlbumFolder albumFolderM133370b2 = m133370b("-1", m133376h(context, i11));
        albumFolderM133370b2.getAlbumList().addAll(arrayList);
        albumFolderM133370b2.setAlbumCount(albumFolderM133370b2.getAlbumList().size());
        arrayList2.add(albumFolderM133370b2);
        return arrayList2;
    }

    /* renamed from: f */
    public static List<Album> m133374f(Context context, AlbumSelector.UriMode uriMode, List<String> list) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f126443b, null, null, "date_modified DESC");
            if (cursorQuery != null && cursorQuery.getCount() != 0) {
                boolean z11 = (list == null || list.isEmpty()) ? false : true;
                while (cursorQuery.moveToNext()) {
                    String strM133379k = m133379k(cursorQuery, "_display_name");
                    if (!z11 || m133380l(list, strM133379k)) {
                        Album album = new Album(m133378j(cursorQuery, "_id") + "");
                        album.setMediaMineType(new MediaMineType(m133379k(cursorQuery, "mime_type")));
                        album.setWidth(m133377i(cursorQuery, "width"));
                        album.setHeight(m133377i(cursorQuery, "height"));
                        album.setSize(m133378j(cursorQuery, "_size").longValue());
                        album.setDateTaken(m133378j(cursorQuery, "date_modified").longValue());
                        String strM133379k2 = m133379k(cursorQuery, "_data");
                        String strM133379k3 = m133379k(cursorQuery, "bucket_id");
                        String strM133379k4 = m133379k(cursorQuery, "bucket_display_name");
                        album.setParentId(strM133379k3);
                        album.setParentName(strM133379k4);
                        if (uriMode == AlbumSelector.UriMode.MEDIA) {
                            album.setUri(m133371c(Long.parseLong(album.getId())));
                        } else if (!TextUtils.isEmpty(strM133379k2)) {
                            album.setUri(Uri.parse("file://" + strM133379k2));
                        }
                        arrayList.add(album);
                    }
                }
                cursorQuery.close();
                return arrayList;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
                return arrayList;
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List<Album> m133375g(Context context, AlbumSelector.UriMode uriMode) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, f126442a, null, null, "date_modified DESC");
            if (cursorQuery != null && cursorQuery.getCount() != 0) {
                while (cursorQuery.moveToNext()) {
                    Album album = new Album(m133378j(cursorQuery, "_id") + "");
                    album.setMediaMineType(new MediaMineType(m133379k(cursorQuery, "mime_type")));
                    album.setWidth(m133377i(cursorQuery, "width"));
                    album.setHeight(m133377i(cursorQuery, "height"));
                    album.setSize(m133378j(cursorQuery, "_size").longValue());
                    album.setDateTaken(m133378j(cursorQuery, "date_modified").longValue());
                    album.setDuration(m133378j(cursorQuery, "duration").longValue());
                    String strM133379k = m133379k(cursorQuery, "_data");
                    String strM133379k2 = m133379k(cursorQuery, "bucket_id");
                    String strM133379k3 = m133379k(cursorQuery, "bucket_display_name");
                    album.setParentId(strM133379k2);
                    album.setParentName(strM133379k3);
                    if (uriMode == AlbumSelector.UriMode.MEDIA) {
                        album.setUri(m133372d(Long.parseLong(album.getId())));
                    } else if (!TextUtils.isEmpty(strM133379k)) {
                        album.setUri(Uri.parse("file://" + strM133379k));
                    }
                    arrayList.add(album);
                }
                cursorQuery.close();
                return arrayList;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
                return arrayList;
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m133376h(Context context, int i11) {
        return i11 == 0 ? context.getResources().getString(C7441R.string.cx_gallery_album_all_picture) : i11 == 1 ? context.getResources().getString(C7441R.string.cx_gallery_album_all_video) : context.getResources().getString(C7441R.string.cx_gallery_album_all_media);
    }

    /* renamed from: l */
    public static boolean m133380l(List<String> list, String str) {
        String strM159710c;
        if (str == null || (strM159710c = C39260c.m159710c(str)) == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Objects.equals(strM159710c.toLowerCase(), it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static void m133382n(List<Album> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Collections.sort(list, new Comparator() { // from class: ec.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((Album) obj2).getDateTaken(), ((Album) obj).getDateTaken());
            }
        });
    }

    /* renamed from: i */
    public static int m133377i(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex != -1) {
            return cursor.getInt(columnIndex);
        }
        return 0;
    }

    /* renamed from: j */
    public static Long m133378j(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex != -1) {
            return Long.valueOf(cursor.getLong(columnIndex));
        }
        return 0L;
    }

    /* renamed from: k */
    public static String m133379k(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex != -1) {
            return cursor.getString(columnIndex);
        }
        return "";
    }

    /* renamed from: m */
    public static Album m133381m(Context context, Uri uri, AlbumSelector.UriMode uriMode) {
        Throwable th2;
        Album album = null;
        try {
            Cursor cursorQuery = context.getApplicationContext().getContentResolver().query(uri, f126443b, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        Album album2 = new Album(m133378j(cursorQuery, "_id") + "");
                        try {
                            album2.setMediaMineType(new MediaMineType(m133379k(cursorQuery, "mime_type")));
                            album2.setWidth(m133377i(cursorQuery, "width"));
                            album2.setHeight(m133377i(cursorQuery, "height"));
                            album2.setSize(m133378j(cursorQuery, "_size").longValue());
                            album2.setDateTaken(m133378j(cursorQuery, "date_modified").longValue());
                            String strM133379k = m133379k(cursorQuery, "_data");
                            String strM133379k2 = m133379k(cursorQuery, "bucket_id");
                            String strM133379k3 = m133379k(cursorQuery, "bucket_display_name");
                            album2.setParentId(strM133379k2);
                            album2.setParentName(strM133379k3);
                            if (uriMode == AlbumSelector.UriMode.MEDIA) {
                                album2.setUri(m133371c(Long.parseLong(album2.getId())));
                            } else if (!TextUtils.isEmpty(strM133379k)) {
                                album2.setUri(Uri.fromFile(new File(strM133379k)));
                            }
                            album = album2;
                        } catch (Throwable th3) {
                            th2 = th3;
                            album = album2;
                            try {
                                cursorQuery.close();
                                throw th2;
                            } catch (Throwable th4) {
                                th2.addSuppressed(th4);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return album;
        } catch (Throwable th6) {
            th6.printStackTrace();
            return album;
        }
    }
}
