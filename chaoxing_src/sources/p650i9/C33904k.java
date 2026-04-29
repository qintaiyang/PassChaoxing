package p650i9;

import android.database.Cursor;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.cxfile.mediastore.Audio;
import com.chaoxing.android.cxfile.mediastore.Download;
import com.chaoxing.android.cxfile.mediastore.Image;
import com.chaoxing.android.cxfile.mediastore.MFile;
import com.chaoxing.android.cxfile.mediastore.Media;
import com.chaoxing.android.cxfile.mediastore.Video;
import java.util.ArrayList;
import java.util.Arrays;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33904k {
    /* renamed from: a */
    public static String[] m136987a(String[] strArr) {
        if (strArr == null) {
            return strArr;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (String str : strArr) {
            if ("_id".equals(str)) {
                z11 = true;
            } else if ("volume_name".equals(str)) {
                z12 = true;
            }
        }
        if (z11 && z12) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        if (!z11) {
            arrayList.add("_id");
        }
        if (!z12) {
            arrayList.add("volume_name");
        }
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        return strArr2;
    }

    /* renamed from: b */
    public static Audio m136988b(Cursor cursor) {
        Audio audio = new Audio();
        int columnCount = cursor.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            String columnName = cursor.getColumnName(i11);
            if (!m136993g(audio, cursor, i11, columnName)) {
                columnName.getClass();
                switch (columnName) {
                    case "is_ringtone":
                        audio.setIsRingtone(cursor.getInt(i11));
                        break;
                    case "is_audiobook":
                        audio.setIsAudiobook(cursor.getInt(i11));
                        break;
                    case "is_recording":
                        audio.setIsRecording(cursor.getInt(i11));
                        break;
                    case "is_notification":
                        audio.setIsNotification(cursor.getInt(i11));
                        break;
                    case "is_alarm":
                        audio.setIsAlarm(cursor.getInt(i11));
                        break;
                    case "is_music":
                        audio.setIsMusic(cursor.getInt(i11));
                        break;
                    case "is_podcast":
                        audio.setIsPodcast(cursor.getInt(i11));
                        break;
                }
            }
        }
        return audio;
    }

    @RequiresApi(api = 29)
    /* renamed from: c */
    public static Download m136989c(Cursor cursor) {
        Download download = new Download();
        int columnCount = cursor.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            String columnName = cursor.getColumnName(i11);
            if (!m136993g(download, cursor, i11, columnName)) {
                columnName.getClass();
                if (columnName.equals("referer_uri")) {
                    download.setRefererUri(cursor.getString(i11));
                } else if (columnName.equals("download_uri")) {
                    download.setDownloadUri(cursor.getString(i11));
                }
            }
        }
        return download;
    }

    /* renamed from: d */
    public static MFile m136990d(Cursor cursor) {
        MFile mFile = new MFile();
        int columnCount = cursor.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            String columnName = cursor.getColumnName(i11);
            if (!m136993g(mFile, cursor, i11, columnName)) {
                columnName.getClass();
                if (columnName.equals("parent")) {
                    mFile.setParent(cursor.getInt(i11));
                } else if (columnName.equals(C39569b.a.f143591d)) {
                    mFile.setMediaType(cursor.getInt(i11));
                }
            }
        }
        return mFile;
    }

    /* renamed from: e */
    public static Image m136991e(Cursor cursor) {
        Image image = new Image();
        int columnCount = cursor.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            String columnName = cursor.getColumnName(i11);
            if (!m136993g(image, cursor, i11, columnName)) {
                columnName.getClass();
                switch (columnName) {
                    case "description":
                        image.setDescription(cursor.getString(i11));
                        break;
                    case "f_number":
                        image.setfNumber(cursor.getString(i11));
                        break;
                    case "scene_capture_type":
                        image.setSceneCaptureType(cursor.getInt(i11));
                        break;
                    case "iso":
                        image.setIso(cursor.getInt(i11));
                        break;
                    case "exposure_time":
                        image.setExposureTime(cursor.getString(i11));
                        break;
                }
            }
        }
        return image;
    }

    /* renamed from: f */
    public static Video m136992f(Cursor cursor) {
        Video video = new Video();
        int columnCount = cursor.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            String columnName = cursor.getColumnName(i11);
            if (!m136993g(video, cursor, i11, columnName)) {
                columnName.getClass();
                switch (columnName) {
                    case "description":
                        video.setDescription(cursor.getString(i11));
                        break;
                    case "language":
                        video.setLanguage(cursor.getString(i11));
                        break;
                    case "color_transfer":
                        video.setColorTransfer(cursor.getInt(i11));
                        break;
                    case "color_standard":
                        video.setColorStandard(cursor.getInt(i11));
                        break;
                    case "tags":
                        video.setTags(cursor.getString(i11));
                        break;
                    case "category":
                        video.setCategory(cursor.getString(i11));
                        break;
                    case "color_range":
                        video.setColorRange(cursor.getInt(i11));
                        break;
                }
            }
        }
        return video;
    }

    /* renamed from: g */
    public static boolean m136993g(Media media, Cursor cursor, int i11, String str) {
        str.getClass();
        switch (str) {
            case "duration":
                media.setDuration(cursor.getLong(i11));
                return true;
            case "resolution":
                media.setResolution(cursor.getString(i11));
                return true;
            case "orientation":
                media.setOrientation(cursor.getInt(i11));
                return true;
            case "artist":
                media.setArtist(cursor.getString(i11));
                return true;
            case "author":
                media.setAuthor(cursor.getString(i11));
                return true;
            case "height":
                media.setHeight(cursor.getInt(i11));
                return true;
            case "is_drm":
                media.setIsDrm(cursor.getInt(i11));
                return true;
            case "owner_package_name":
                media.setOwnerPackageName(cursor.getString(i11));
                return true;
            case "date_modified":
                media.setDateModified(cursor.getLong(i11));
                return true;
            case "date_expires":
                media.setDateExpires(cursor.getLong(i11));
                return true;
            case "composer":
                media.setComposer(cursor.getString(i11));
                return true;
            case "_display_name":
                media.setDisplayName(cursor.getString(i11));
                return true;
            case "datetaken":
                media.setDateTaken(cursor.getLong(i11));
                return true;
            case "mime_type":
                media.setMimeType(cursor.getString(i11));
                return true;
            case "bitrate":
                media.setBitrate(cursor.getInt(i11));
                return true;
            case "_id":
                media.setId(cursor.getLong(i11));
                return true;
            case "year":
                media.setYear(cursor.getInt(i11));
                return true;
            case "_data":
                media.setData(cursor.getString(i11));
                return true;
            case "_size":
                media.setSize(cursor.getLong(i11));
                return true;
            case "album":
                media.setAlbum(cursor.getString(i11));
                return true;
            case "genre":
                media.setGenre(cursor.getString(i11));
                return true;
            case "title":
                media.setTitle(cursor.getString(i11));
                return true;
            case "width":
                media.setWidth(cursor.getInt(i11));
                return true;
            case "is_trashed":
                media.setIsTrashed(cursor.getInt(i11));
                return true;
            case "is_download":
                media.setIsDownload(cursor.getInt(i11));
                return true;
            case "is_pending":
                media.setIsPending(cursor.getInt(i11));
                return true;
            case "date_added":
                media.setDateAdded(cursor.getLong(i11));
                return true;
            case "relative_path":
                media.setRelativePath(cursor.getString(i11));
                return true;
            default:
                return false;
        }
    }
}
