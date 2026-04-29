package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.common.AlbumItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FormParams4Group implements Parcelable {
    public static final Parcelable.Creator<FormParams4Group> CREATOR = new C13294a();
    private String content;
    private DestinationInfo4Group destinationInfo;
    private String files_url;
    private List<AlbumItem> images;
    private int remind;
    private SourceInfo sourceInfo;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.FormParams4Group$a */
    public class C13294a implements Parcelable.Creator<FormParams4Group> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FormParams4Group createFromParcel(Parcel source) {
            return new FormParams4Group(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FormParams4Group[] newArray(int size) {
            return new FormParams4Group[size];
        }
    }

    public FormParams4Group() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FormParams4Group(Parcel in2) {
        this.title = in2.readString();
        this.content = in2.readString();
        this.images = in2.createTypedArrayList(AlbumItem.CREATOR);
        this.files_url = in2.readString();
        this.sourceInfo = (SourceInfo) in2.readParcelable(SourceInfo.class.getClassLoader());
        this.destinationInfo = (DestinationInfo4Group) in2.readParcelable(DestinationInfo4Group.class.getClassLoader());
        this.remind = in2.readInt();
    }

    public String getContent() {
        return this.content;
    }

    public DestinationInfo4Group getDestinationInfo() {
        return this.destinationInfo;
    }

    public String getFiles_url() {
        return this.files_url;
    }

    public List<AlbumItem> getImages() {
        return this.images;
    }

    public int getRemind() {
        return this.remind;
    }

    public SourceInfo getSourceInfo() {
        return this.sourceInfo;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDestinationInfo(DestinationInfo4Group destinationInfo) {
        this.destinationInfo = destinationInfo;
    }

    public void setFiles_url(String files_url) {
        this.files_url = files_url;
    }

    public void setImages(List<AlbumItem> images) {
        this.images = images;
    }

    public void setRemind(int remind) {
        this.remind = remind;
    }

    public void setSourceInfo(SourceInfo sourceInfo) {
        this.sourceInfo = sourceInfo;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeTypedList(this.images);
        dest.writeString(this.files_url);
        dest.writeParcelable(this.sourceInfo, flags);
        dest.writeParcelable(this.destinationInfo, flags);
        dest.writeInt(this.remind);
    }
}
