package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DestinationInfo4NoteBook implements Parcelable {
    public static final Parcelable.Creator<DestinationInfo4NoteBook> CREATOR = new C13293a();
    private List<SourceNotebook> source_circles;
    private int source_type;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.DestinationInfo4NoteBook$a */
    public class C13293a implements Parcelable.Creator<DestinationInfo4NoteBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DestinationInfo4NoteBook createFromParcel(Parcel in2) {
            return new DestinationInfo4NoteBook(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DestinationInfo4NoteBook[] newArray(int size) {
            return new DestinationInfo4NoteBook[size];
        }
    }

    public DestinationInfo4NoteBook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DestinationInfo4NoteBook(Parcel in2) {
        this.type = in2.readInt();
        this.source_type = in2.readInt();
        this.source_circles = in2.createTypedArrayList(SourceNotebook.CREATOR);
    }

    public List<SourceNotebook> getSource_circles() {
        return this.source_circles;
    }

    public int getSource_type() {
        return this.source_type;
    }

    public int getType() {
        return this.type;
    }

    public void setSource_circles(List<SourceNotebook> source_circles) {
        this.source_circles = source_circles;
    }

    public void setSource_type(int source_type) {
        this.source_type = source_type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeInt(this.source_type);
        dest.writeTypedList(this.source_circles);
    }
}
