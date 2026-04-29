package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicDataInfo implements Parcelable {
    public static final Parcelable.Creator<DynamicDataInfo> CREATOR = new C13501a();
    private Group4Newest circle;
    private DynamicSubject data;
    private int isActivity;
    private int isRecom;
    private NoteInfo note;
    private NoteBook notebook;
    private int recommend;
    private Topic4Newest topic;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicDataInfo$a */
    public class C13501a implements Parcelable.Creator<DynamicDataInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicDataInfo createFromParcel(Parcel source) {
            return new DynamicDataInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicDataInfo[] newArray(int size) {
            return new DynamicDataInfo[size];
        }
    }

    public DynamicDataInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicDataInfo(Parcel in2) {
        this.note = (NoteInfo) in2.readParcelable(NoteInfo.class.getClassLoader());
        this.notebook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.topic = (Topic4Newest) in2.readParcelable(Topic4Newest.class.getClassLoader());
        this.circle = (Group4Newest) in2.readParcelable(Group.class.getClassLoader());
        this.data = (DynamicSubject) in2.readParcelable(DynamicSubject.class.getClassLoader());
        this.type = in2.readInt();
        this.isRecom = in2.readInt();
        this.recommend = in2.readInt();
        this.isActivity = in2.readInt();
    }

    public Group4Newest getCircle() {
        return this.circle;
    }

    public String getCreateId() {
        NoteInfo noteInfo;
        int i11 = this.type;
        if (i11 != 1 || this.topic == null) {
            return (i11 != 2 || (noteInfo = this.note) == null) ? "" : noteInfo.getCreaterId();
        }
        return this.topic.getCreaterId() + "";
    }

    public DynamicSubject getData() {
        return this.data;
    }

    public int getImageCount() {
        NoteInfo noteInfo;
        Topic4Newest topic4Newest;
        int i11 = this.type;
        if (i11 == 1 && (topic4Newest = this.topic) != null) {
            if (topic4Newest.getContent_imgs() == null) {
                return 0;
            }
            return this.topic.getContent_imgs().size();
        }
        if (i11 != 2 || (noteInfo = this.note) == null) {
            return 0;
        }
        return noteInfo.getImageCount();
    }

    public int getIsActivity() {
        return this.isActivity;
    }

    public int getIsRecom() {
        return this.isRecom;
    }

    public NoteInfo getNote() {
        return this.note;
    }

    public NoteBook getNotebook() {
        return this.notebook;
    }

    public int getRecommend() {
        return this.recommend;
    }

    public Topic4Newest getTopic() {
        return this.topic;
    }

    public int getType() {
        return this.type;
    }

    public void setCircle(Group4Newest circle) {
        this.circle = circle;
    }

    public void setData(DynamicSubject data) {
        this.data = data;
    }

    public void setIsActivity(int isActivity) {
        this.isActivity = isActivity;
    }

    public void setIsRecom(int isRecom) {
        this.isRecom = isRecom;
    }

    public void setNote(NoteInfo note) {
        this.note = note;
    }

    public void setNotebook(NoteBook notebook) {
        this.notebook = notebook;
    }

    public void setRecommend(int recommend) {
        this.recommend = recommend;
    }

    public void setTopic(Topic4Newest topic) {
        this.topic = topic;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.note, flags);
        dest.writeParcelable(this.notebook, flags);
        dest.writeParcelable(this.topic, flags);
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.data, flags);
        dest.writeInt(this.type);
        dest.writeInt(this.isRecom);
        dest.writeInt(this.recommend);
        dest.writeInt(this.isActivity);
    }
}
