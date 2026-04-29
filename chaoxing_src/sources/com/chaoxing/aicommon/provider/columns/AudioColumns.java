package com.chaoxing.aicommon.provider.columns;

import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.android.media.composer.C6431e;
import java.util.Arrays;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AudioColumns extends MediaColumns {
    private static final int AUDIO_COLUMNS_COUNT;
    public static final Parcelable.Creator<AudioColumns> CREATOR;
    public static final String[] PROJECTION;
    private static final int SIMPLE_AUDIO_COLUMNS_COUNT = 11;
    public static final String[] SIMPLE_PROJECTION;
    private String album;
    private String album_id;
    private String album_key;
    private String artist;
    private int artist_id;
    private String artist_key;
    private int bookmark;
    private String composer;
    private int is_alarm;
    private int is_audiobook;
    private int is_music;
    private int is_notification;
    private int is_podcast;
    private int is_ringtone;
    private String title_key;
    private int track;
    private int year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.provider.columns.AudioColumns$a */
    public class C5651a implements Parcelable.Creator<AudioColumns> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AudioColumns createFromParcel(Parcel in2) {
            return new AudioColumns(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AudioColumns[] newArray(int size) {
            return new AudioColumns[size];
        }
    }

    public AudioColumns(Uri uri) {
        super(uri);
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        int i12 = i11 < 29 ? 16 : 17;
        AUDIO_COLUMNS_COUNT = i12;
        String[] strArr = MediaColumns.PROJECTION;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + i12);
        PROJECTION = strArr2;
        strArr2[strArr.length] = "title_key";
        strArr2[strArr.length + 1] = C41381a.f150568b;
        strArr2[strArr.length + 2] = "artist_id";
        strArr2[strArr.length + 3] = "artist";
        strArr2[strArr.length + 4] = "artist_key";
        strArr2[strArr.length + 5] = C6431e.f19831a;
        strArr2[strArr.length + 6] = "album_id";
        strArr2[strArr.length + 7] = "album";
        strArr2[strArr.length + 8] = "album_key";
        strArr2[strArr.length + 9] = "track";
        strArr2[strArr.length + 10] = "year";
        strArr2[strArr.length + 11] = "is_music";
        strArr2[strArr.length + 12] = "is_podcast";
        strArr2[strArr.length + 13] = "is_ringtone";
        strArr2[strArr.length + 14] = "is_alarm";
        strArr2[strArr.length + 15] = "is_notification";
        if (i11 >= 29) {
            strArr2[strArr.length + 16] = "is_audiobook";
        }
        String[] strArr3 = MediaColumns.SIMPLE_PROJECTION;
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length + 11);
        SIMPLE_PROJECTION = strArr4;
        strArr4[strArr3.length] = "title_key";
        strArr4[strArr3.length + 1] = C41381a.f150568b;
        strArr4[strArr3.length + 2] = "artist_id";
        strArr4[strArr3.length + 3] = "artist";
        strArr4[strArr3.length + 4] = "artist_key";
        strArr4[strArr3.length + 5] = C6431e.f19831a;
        strArr4[strArr3.length + 6] = "album_id";
        strArr4[strArr3.length + 7] = "album";
        strArr4[strArr3.length + 8] = "album_key";
        strArr4[strArr3.length + 9] = "track";
        strArr4[strArr3.length + 10] = "year";
        CREATOR = new C5651a();
    }

    public AudioColumns(Parcel in2) {
        super(in2);
        this.title_key = in2.readString();
        this.bookmark = in2.readInt();
        this.artist_id = in2.readInt();
        this.artist = in2.readString();
        this.artist_key = in2.readString();
        this.composer = in2.readString();
        this.album_id = in2.readString();
        this.album = in2.readString();
        this.album_key = in2.readString();
        this.track = in2.readInt();
        this.year = in2.readInt();
        this.is_music = in2.readInt();
        this.is_podcast = in2.readInt();
        this.is_ringtone = in2.readInt();
        this.is_alarm = in2.readInt();
        this.is_notification = in2.readInt();
        this.is_audiobook = in2.readInt();
    }

    public String getAlbum() {
        return this.album;
    }

    public String getAlbum_id() {
        return this.album_id;
    }

    public String getAlbum_key() {
        return this.album_key;
    }

    public String getArtist() {
        return this.artist;
    }

    public int getArtist_id() {
        return this.artist_id;
    }

    public String getArtist_key() {
        return this.artist_key;
    }

    public int getBookmark() {
        return this.bookmark;
    }

    public String getComposer() {
        return this.composer;
    }

    public int getIs_alarm() {
        return this.is_alarm;
    }

    public int getIs_audiobook() {
        return this.is_audiobook;
    }

    public int getIs_music() {
        return this.is_music;
    }

    public int getIs_notification() {
        return this.is_notification;
    }

    public int getIs_podcast() {
        return this.is_podcast;
    }

    public int getIs_ringtone() {
        return this.is_ringtone;
    }

    public String getTitle_key() {
        return this.title_key;
    }

    public int getTrack() {
        return this.track;
    }

    public int getYear() {
        return this.year;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setAlbum_id(String album_id) {
        this.album_id = album_id;
    }

    public void setAlbum_key(String album_key) {
        this.album_key = album_key;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setArtist_id(int artist_id) {
        this.artist_id = artist_id;
    }

    public void setArtist_key(String artist_key) {
        this.artist_key = artist_key;
    }

    public void setBookmark(int bookmark) {
        this.bookmark = bookmark;
    }

    public void setComposer(String composer) {
        this.composer = composer;
    }

    public void setIs_alarm(int is_alarm) {
        this.is_alarm = is_alarm;
    }

    public void setIs_audiobook(int is_audiobook) {
        this.is_audiobook = is_audiobook;
    }

    public void setIs_music(int is_music) {
        this.is_music = is_music;
    }

    public void setIs_notification(int is_notification) {
        this.is_notification = is_notification;
    }

    public void setIs_podcast(int is_podcast) {
        this.is_podcast = is_podcast;
    }

    public void setIs_ringtone(int is_ringtone) {
        this.is_ringtone = is_ringtone;
    }

    public void setTitle_key(String title_key) {
        this.title_key = title_key;
    }

    public void setTrack(int track) {
        this.track = track;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns
    public String toString() {
        return super.toString() + " AudioColumns{title_key='" + this.title_key + "', bookmark=" + this.bookmark + ", artist_id=" + this.artist_id + ", artist='" + this.artist + "', artist_key='" + this.artist_key + "', composer='" + this.composer + "', album_id='" + this.album_id + "', album='" + this.album + "', album_key='" + this.album_key + "', track=" + this.track + ", year=" + this.year + ", is_music=" + this.is_music + ", is_podcast=" + this.is_podcast + ", is_ringtone=" + this.is_ringtone + ", is_alarm=" + this.is_alarm + ", is_notification=" + this.is_notification + ", is_audiobook=" + this.is_audiobook + '}';
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.chaoxing.aicommon.provider.columns.MediaColumns, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.title_key);
        dest.writeInt(this.bookmark);
        dest.writeInt(this.artist_id);
        dest.writeString(this.artist);
        dest.writeString(this.artist_key);
        dest.writeString(this.composer);
        dest.writeString(this.album_id);
        dest.writeString(this.album);
        dest.writeString(this.album_key);
        dest.writeInt(this.track);
        dest.writeInt(this.year);
        dest.writeInt(this.is_music);
        dest.writeInt(this.is_podcast);
        dest.writeInt(this.is_ringtone);
        dest.writeInt(this.is_alarm);
        dest.writeInt(this.is_notification);
        dest.writeInt(this.is_audiobook);
    }
}
