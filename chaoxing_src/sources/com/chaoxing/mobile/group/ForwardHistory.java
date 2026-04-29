package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.Resource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardHistory implements Parcelable {
    public static final Parcelable.Creator<ForwardHistory> CREATOR = new C13511a();
    public static final int TARGET_TYPE_CLOUD_DISK_FOLDER = 6;
    public static final int TARGET_TYPE_CONVERSATION = 3;
    public static final int TARGET_TYPE_COURSE_GROUP = 5;
    public static final int TARGET_TYPE_GROUP = 1;
    public static final int TARGET_TYPE_NOTE = 2;
    public static final int TARGET_TYPE_RESOURCE_FOLDER = 4;
    private CloudDiskFile1 chooseFolder;
    private ConversationInfo conversationInfo;
    private Resource folder;
    private Group group;

    /* renamed from: id */
    private String f46444id;
    private String json;
    private NoteBook noteBook;
    private int orderNumber;
    private CloudDiskFile1 rootFolder;
    public boolean selected;
    private int targetType;
    private int topSign;
    private long updateTime;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ForwardHistory$a */
    public class C13511a implements Parcelable.Creator<ForwardHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardHistory createFromParcel(Parcel source) {
            return new ForwardHistory(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardHistory[] newArray(int size) {
            return new ForwardHistory[size];
        }
    }

    public ForwardHistory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardHistory(Parcel in2) {
        this.userId = in2.readString();
        this.f46444id = in2.readString();
        this.targetType = in2.readInt();
        this.json = in2.readString();
        this.updateTime = in2.readLong();
        this.topSign = in2.readInt();
        this.orderNumber = in2.readInt();
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.noteBook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.conversationInfo = (ConversationInfo) in2.readParcelable(ConversationInfo.class.getClassLoader());
        this.folder = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.chooseFolder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.rootFolder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
    }

    public CloudDiskFile1 getChooseFolder() {
        return this.chooseFolder;
    }

    public ConversationInfo getConversationInfo() {
        return this.conversationInfo;
    }

    public Resource getFolder() {
        return this.folder;
    }

    public Group getGroup() {
        return this.group;
    }

    public String getId() {
        return this.f46444id;
    }

    public String getJson() {
        return this.json;
    }

    public NoteBook getNoteBook() {
        return this.noteBook;
    }

    public int getOrderNumber() {
        return this.orderNumber;
    }

    public CloudDiskFile1 getRootFolder() {
        return this.rootFolder;
    }

    public int getTargetType() {
        return this.targetType;
    }

    public int getTopSign() {
        return this.topSign;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setChooseFolder(CloudDiskFile1 chooseFolder) {
        this.chooseFolder = chooseFolder;
    }

    public void setConversationInfo(ConversationInfo conversationInfo) {
        this.conversationInfo = conversationInfo;
    }

    public void setFolder(Resource folder) {
        this.folder = folder;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(String id2) {
        this.f46444id = id2;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public void setNoteBook(NoteBook noteBook) {
        this.noteBook = noteBook;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public void setRootFolder(CloudDiskFile1 rootFolder) {
        this.rootFolder = rootFolder;
    }

    public void setTargetType(int targetType) {
        this.targetType = targetType;
    }

    public void setTopSign(int topSign) {
        this.topSign = topSign;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeString(this.f46444id);
        dest.writeInt(this.targetType);
        dest.writeString(this.json);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.topSign);
        dest.writeInt(this.orderNumber);
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.noteBook, flags);
        dest.writeParcelable(this.conversationInfo, flags);
        dest.writeParcelable(this.folder, flags);
        dest.writeParcelable(this.chooseFolder, flags);
        dest.writeParcelable(this.rootFolder, flags);
    }

    public void readFromParcel(Parcel source) {
        this.userId = source.readString();
        this.f46444id = source.readString();
        this.targetType = source.readInt();
        this.json = source.readString();
        this.updateTime = source.readLong();
        this.topSign = source.readInt();
        this.orderNumber = source.readInt();
        this.group = (Group) source.readParcelable(Group.class.getClassLoader());
        this.noteBook = (NoteBook) source.readParcelable(NoteBook.class.getClassLoader());
        this.conversationInfo = (ConversationInfo) source.readParcelable(ConversationInfo.class.getClassLoader());
        this.folder = (Resource) source.readParcelable(Resource.class.getClassLoader());
        this.chooseFolder = (CloudDiskFile1) source.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.rootFolder = (CloudDiskFile1) source.readParcelable(CloudDiskFile1.class.getClassLoader());
    }
}
