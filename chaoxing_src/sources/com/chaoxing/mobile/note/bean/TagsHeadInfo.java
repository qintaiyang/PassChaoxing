package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TagsHeadInfo implements Parcelable {
    public static final Parcelable.Creator<TagsHeadInfo> CREATOR = new C17320a();
    private int creator;
    private List<ListTagInfo> dataLabelArr;
    private int discuss;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.TagsHeadInfo$a */
    public class C17320a implements Parcelable.Creator<TagsHeadInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TagsHeadInfo createFromParcel(Parcel source) {
            return new TagsHeadInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TagsHeadInfo[] newArray(int size) {
            return new TagsHeadInfo[size];
        }
    }

    public TagsHeadInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TagsHeadInfo(Parcel in2) {
        this.creator = in2.readInt();
        this.dataLabelArr = in2.createTypedArrayList(ListTagInfo.CREATOR);
        this.discuss = in2.readInt();
    }

    public int getCreator() {
        return this.creator;
    }

    public int getDiscuss() {
        return this.discuss;
    }

    public List<ListTagInfo> getList() {
        return this.dataLabelArr;
    }

    public void setCreator(int pCreator) {
        this.creator = pCreator;
    }

    public void setDiscuss(int discuss) {
        this.discuss = discuss;
    }

    public void setList(List<ListTagInfo> pList) {
        this.dataLabelArr = pList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.creator);
        dest.writeTypedList(this.dataLabelArr);
        dest.writeInt(this.discuss);
    }

    public void readFromParcel(Parcel source) {
        this.creator = source.readInt();
        this.dataLabelArr = source.createTypedArrayList(ListTagInfo.CREATOR);
        this.discuss = source.readInt();
    }
}
