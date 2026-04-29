package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicRecommend implements Parcelable {
    public static final Parcelable.Creator<DynamicRecommend> CREATOR = new C13505a();
    private String content;
    private DynamicGroup dynamicGroup;
    private DynamicNote dynamicNote;
    private DynamicPersonInfo dynamicPersonInfo;
    private DynamicSubject dynamicSubject;
    private DynamicTopic dynamicTopic;
    private int puid;
    private String relationId;
    private String title;
    private int type;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicRecommend$a */
    public class C13505a implements Parcelable.Creator<DynamicRecommend> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicRecommend createFromParcel(Parcel source) {
            return new DynamicRecommend(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicRecommend[] newArray(int size) {
            return new DynamicRecommend[size];
        }
    }

    public DynamicRecommend() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicRecommend(Parcel in2) {
        this.uname = in2.readString();
        this.title = in2.readString();
        this.type = in2.readInt();
        this.content = in2.readString();
        this.dynamicSubject = (DynamicSubject) in2.readParcelable(DynamicSubject.class.getClassLoader());
        this.dynamicTopic = (DynamicTopic) in2.readParcelable(DynamicTopic.class.getClassLoader());
        this.dynamicNote = (DynamicNote) in2.readParcelable(DynamicNote.class.getClassLoader());
        this.dynamicGroup = (DynamicGroup) in2.readParcelable(DynamicGroup.class.getClassLoader());
        this.dynamicPersonInfo = (DynamicPersonInfo) in2.readParcelable(DynamicPersonInfo.class.getClassLoader());
        this.puid = in2.readInt();
        this.relationId = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public DynamicGroup getDynamicGroup() {
        return this.dynamicGroup;
    }

    public DynamicNote getDynamicNote() {
        return this.dynamicNote;
    }

    public DynamicPersonInfo getDynamicPersonInfo() {
        return this.dynamicPersonInfo;
    }

    public DynamicSubject getDynamicSubject() {
        return this.dynamicSubject;
    }

    public DynamicTopic getDynamicTopic() {
        return this.dynamicTopic;
    }

    public int getPuid() {
        return this.puid;
    }

    public String getRelationId() {
        return this.relationId;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUname() {
        return this.uname;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDynamicGroup(DynamicGroup dynamicGroup) {
        this.dynamicGroup = dynamicGroup;
    }

    public void setDynamicNote(DynamicNote dynamicNote) {
        this.dynamicNote = dynamicNote;
    }

    public void setDynamicPersonInfo(DynamicPersonInfo dynamicPersonInfo) {
        this.dynamicPersonInfo = dynamicPersonInfo;
    }

    public void setDynamicSubject(DynamicSubject dynamicSubject) {
        this.dynamicSubject = dynamicSubject;
    }

    public void setDynamicTopic(DynamicTopic dynamicTopic) {
        this.dynamicTopic = dynamicTopic;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uname);
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeString(this.content);
        dest.writeParcelable(this.dynamicSubject, flags);
        dest.writeParcelable(this.dynamicTopic, flags);
        dest.writeParcelable(this.dynamicNote, flags);
        dest.writeParcelable(this.dynamicGroup, flags);
        dest.writeParcelable(this.dynamicPersonInfo, flags);
        dest.writeInt(this.puid);
        dest.writeString(this.relationId);
    }
}
