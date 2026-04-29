package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AudioList implements Parcelable {
    public static final Parcelable.Creator<AudioList> CREATOR = new C22687a();
    private SourceConfig SourceConfig;
    private int activeIndex;
    private List<SubjectAudioProfile> list;
    private int playerDisplayType;
    private String playlist;
    private int recordPosition = 1;
    private int sourceType;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.AudioList$a */
    public class C22687a implements Parcelable.Creator<AudioList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AudioList createFromParcel(Parcel in2) {
            return new AudioList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AudioList[] newArray(int size) {
            return new AudioList[size];
        }
    }

    public AudioList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveIndex() {
        return this.activeIndex;
    }

    public List<SubjectAudioProfile> getList() {
        return this.list;
    }

    public int getPlayerDisplayType() {
        return this.playerDisplayType;
    }

    public String getPlaylist() {
        return this.playlist;
    }

    public int getRecordPosition() {
        return this.recordPosition;
    }

    public SourceConfig getSourceConfig() {
        return this.SourceConfig;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    public void setList(List<SubjectAudioProfile> list) {
        this.list = list;
    }

    public void setPlayerDisplayType(int playerDisplayType) {
        this.playerDisplayType = playerDisplayType;
    }

    public void setPlaylist(String playlist) {
        this.playlist = playlist;
    }

    public void setRecordPosition(int recordPosition) {
        this.recordPosition = recordPosition;
    }

    public void setSourceConfig(SourceConfig sourceConfig) {
        this.SourceConfig = sourceConfig;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.sourceType);
        dest.writeParcelable(this.SourceConfig, flags);
        dest.writeString(this.title);
        dest.writeInt(this.activeIndex);
        dest.writeTypedList(this.list);
        dest.writeString(this.playlist);
        dest.writeInt(this.playerDisplayType);
    }

    public AudioList(Parcel in2) {
        this.sourceType = in2.readInt();
        this.SourceConfig = (SourceConfig) in2.readParcelable(SourceConfig.class.getClassLoader());
        this.title = in2.readString();
        this.activeIndex = in2.readInt();
        this.list = in2.createTypedArrayList(SubjectAudioProfile.CREATOR);
        this.playlist = in2.readString();
        this.playerDisplayType = in2.readInt();
    }
}
