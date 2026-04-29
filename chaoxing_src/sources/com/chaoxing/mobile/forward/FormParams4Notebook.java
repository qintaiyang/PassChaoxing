package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.common.AlbumItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FormParams4Notebook implements Parcelable {
    public static final Parcelable.Creator<FormParams4Notebook> CREATOR = new C13295a();
    private String content;
    private DestinationInfo4NoteBook destinationInfo;
    private List<AlbumItem> images;
    private SourceInfo sourceInfo;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.FormParams4Notebook$a */
    public class C13295a implements Parcelable.Creator<FormParams4Notebook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FormParams4Notebook createFromParcel(Parcel in2) {
            return new FormParams4Notebook(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FormParams4Notebook[] newArray(int size) {
            return new FormParams4Notebook[size];
        }
    }

    public FormParams4Notebook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FormParams4Notebook(Parcel in2) {
        this.title = in2.readString();
        this.content = in2.readString();
        this.images = in2.createTypedArrayList(AlbumItem.CREATOR);
        this.sourceInfo = (SourceInfo) in2.readParcelable(SourceInfo.class.getClassLoader());
        this.destinationInfo = (DestinationInfo4NoteBook) in2.readParcelable(DestinationInfo4NoteBook.class.getClassLoader());
    }

    public String getContent() {
        return this.content;
    }

    public DestinationInfo4NoteBook getDestinationInfo() {
        return this.destinationInfo;
    }

    public List<AlbumItem> getImages() {
        return this.images;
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

    public void setDestinationInfo(DestinationInfo4NoteBook destinationInfo) {
        this.destinationInfo = destinationInfo;
    }

    public void setImages(List<AlbumItem> images) {
        this.images = images;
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
        dest.writeParcelable(this.sourceInfo, flags);
        dest.writeParcelable(this.destinationInfo, flags);
    }
}
