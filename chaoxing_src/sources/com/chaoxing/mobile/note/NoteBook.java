package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBook implements Parcelable, Comparable<NoteBook> {
    public static final Parcelable.Creator<NoteBook> CREATOR = new C17283a();
    public static final String MY_RESUME_CID = "MY_RESUME_CID";
    public static final String MY_WORKS_CID = "MY_WORKS_CID";
    public static final String SHARE_TO_FRIEND = "共享";
    public static final String SHARE_TO_PERSONAL = "个人笔记";
    public static final String SHARE_TO_PUBLIC = "公开笔记";
    private String authorName;
    private int canSync;
    private int category;
    public ArrayList<HeJiData> childList;
    private String cid;
    private String circleGroupIds;
    private long createTime;
    private String createrName;
    private String createrPic;
    private String createrPuid;
    private int deleted;
    private String deptIds;
    private int displayable;
    private int editStatus;
    private String friendsGroupIds;
    private String groupInfos;
    private int hejiLevel;
    private String introduce;
    public int isCooperate;
    public boolean isExpend;
    private int isPraise;
    private int level;
    private String logo;
    private String name;
    private int note_count;
    private int numCount;
    private int openedState;
    private int operable;
    private NoteBook parent;
    private String pcid;
    private int praiseCount;
    private int readCount;
    private int replyCount;
    private String s_praisecount;
    private String s_readcount;
    private String s_replycount;
    private boolean showIcon;
    private double sort;
    private int subNoteBookCount;
    private String tag;
    private int tagType;

    /* renamed from: top, reason: collision with root package name */
    private int f152685top;
    private long updateTime;
    private String usersGroupId;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteBook$a */
    public class C17283a implements Parcelable.Creator<NoteBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteBook createFromParcel(Parcel source) {
            return new NoteBook(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteBook[] newArray(int size) {
            return new NoteBook[size];
        }
    }

    public NoteBook() {
        this.editStatus = 0;
        this.openedState = 0;
        this.f152685top = 0;
        this.level = 1;
        this.showIcon = true;
        this.tagType = -2;
        this.operable = 1;
        this.displayable = 1;
        this.hejiLevel = 1;
        this.isExpend = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            NoteBook noteBook = (NoteBook) o11;
            if (this.openedState != noteBook.openedState || this.operable != noteBook.operable || this.category != noteBook.category || this.f152685top != noteBook.f152685top || Double.compare(noteBook.sort, this.sort) != 0 || this.level != noteBook.level) {
                return false;
            }
            String str = this.cid;
            if (str == null ? noteBook.cid != null : !str.equals(noteBook.cid)) {
                return false;
            }
            String str2 = this.pcid;
            if (str2 == null ? noteBook.pcid != null : !str2.equals(noteBook.pcid)) {
                return false;
            }
            String str3 = this.name;
            if (str3 == null ? noteBook.name != null : !str3.equals(noteBook.name)) {
                return false;
            }
            String str4 = this.introduce;
            if (str4 == null ? noteBook.introduce != null : !str4.equals(noteBook.introduce)) {
                return false;
            }
            String str5 = this.friendsGroupIds;
            if (str5 == null ? noteBook.friendsGroupIds != null : !str5.equals(noteBook.friendsGroupIds)) {
                return false;
            }
            String str6 = this.usersGroupId;
            if (str6 == null ? noteBook.usersGroupId != null : !str6.equals(noteBook.usersGroupId)) {
                return false;
            }
            String str7 = this.deptIds;
            if (str7 == null ? noteBook.deptIds != null : !str7.equals(noteBook.deptIds)) {
                return false;
            }
            String str8 = this.logo;
            if (str8 == null ? noteBook.logo != null : !str8.equals(noteBook.logo)) {
                return false;
            }
            String str9 = this.authorName;
            if (str9 == null ? noteBook.authorName != null : !str9.equals(noteBook.authorName)) {
                return false;
            }
            String str10 = this.circleGroupIds;
            String str11 = noteBook.circleGroupIds;
            if (str10 != null) {
                return str10.equals(str11);
            }
            if (str11 == null) {
                return true;
            }
        }
        return false;
    }

    public boolean isChangChildState(NoteBook noteBook2) {
        if (noteBook2 == null) {
            return false;
        }
        return (this.category == noteBook2.category && this.openedState == noteBook2.getOpenedState() && C26117w.m106854f(this.friendsGroupIds, noteBook2.friendsGroupIds) && C26117w.m106854f(this.usersGroupId, noteBook2.usersGroupId) && C26117w.m106854f(this.circleGroupIds, noteBook2.circleGroupIds) && C26117w.m106854f(this.deptIds, noteBook2.deptIds) && C26117w.m106854f(this.introduce, noteBook2.getIntroduce())) ? false : true;
    }

    public void addS_praisecount(int count) {
        try {
            this.s_praisecount = ((TextUtils.isEmpty(this.s_praisecount) ? 0 : Integer.parseInt(this.s_praisecount)) + count) + "";
        } catch (Exception unused) {
        }
    }

    public void addS_replycount(int count) {
        try {
            this.s_replycount = ((TextUtils.isEmpty(this.s_replycount) ? 0 : Integer.parseInt(this.s_replycount)) + count) + "";
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(NoteBook another) {
        int i11 = this.f152685top;
        return i11 == another.f152685top ? sortExcludeTop(another) : i11 == 1 ? -1 : 1;
    }

    public void delS_praisecount(int count) {
        if (TextUtils.isEmpty(this.s_praisecount)) {
            this.s_praisecount = "0";
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_praisecount) - count;
            if (i11 <= 0) {
                this.s_praisecount = "0";
                return;
            }
            this.s_praisecount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public void delS_replycount(int count) {
        if (TextUtils.isEmpty(this.s_replycount)) {
            this.s_replycount = "0";
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_replycount) - count;
            if (i11 <= 0) {
                this.s_replycount = "0";
                return;
            }
            this.s_replycount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public AttNoteBook getAttNoteBook() {
        AttNoteBook attNoteBook = new AttNoteBook();
        attNoteBook.setCid(this.cid);
        attNoteBook.setPcid(this.pcid);
        attNoteBook.setIntroduce(this.introduce);
        attNoteBook.setName(this.name);
        attNoteBook.setTop(this.f152685top);
        attNoteBook.setOpenedState(this.openedState);
        attNoteBook.setShowIcon(this.showIcon);
        attNoteBook.setCreaterPuid(this.createrPuid);
        attNoteBook.setCategory(this.category);
        attNoteBook.setAuthorName(this.authorName);
        attNoteBook.setLogo(this.logo);
        return attNoteBook;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public int getCanSync() {
        return this.canSync;
    }

    public int getCategory() {
        return this.category;
    }

    public ArrayList<HeJiData> getChildList() {
        return this.childList;
    }

    public String getCid() {
        return this.cid;
    }

    public String getCircleGroupIds() {
        return this.circleGroupIds;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getCreaterPic() {
        return this.createrPic;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getDeptIds() {
        return this.deptIds;
    }

    public int getDisplayable() {
        return this.displayable;
    }

    public int getEditStatus() {
        return this.editStatus;
    }

    public String getFriendsGroupIds() {
        return this.friendsGroupIds;
    }

    public String getGroupInfos() {
        return this.groupInfos;
    }

    public int getHejiLevel() {
        return this.hejiLevel;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public int getIsCooperate() {
        return this.isCooperate;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getLevel() {
        return this.level;
    }

    public List<String> getListFriendsGroupId() {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106867s(this.friendsGroupIds)) {
            for (String str : this.friendsGroupIds.split(",")) {
                if (!C26117w.m106867s(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public int getNote_count() {
        return this.note_count;
    }

    public int getNumCount() {
        return this.numCount;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public int getOperable() {
        return this.operable;
    }

    public NoteBook getParent() {
        return this.parent;
    }

    public String getPcid() {
        return this.pcid;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getS_readcount() {
        return this.s_readcount;
    }

    public String getS_replycount() {
        return this.s_replycount;
    }

    public double getSort() {
        return this.sort;
    }

    public int getSubNoteBookCount() {
        return this.subNoteBookCount;
    }

    public String getTag() {
        return this.tag;
    }

    public int getTop() {
        return this.f152685top;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUsersGroupId() {
        return this.usersGroupId;
    }

    public int getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.pcid;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.introduce;
        int iHashCode4 = ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.openedState) * 31) + this.f152685top;
        long jDoubleToLongBits = Double.doubleToLongBits(this.sort);
        int i11 = ((((iHashCode4 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.level) * 31;
        String str5 = this.friendsGroupIds;
        int iHashCode5 = (i11 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.circleGroupIds;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.usersGroupId;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.deptIds;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.logo;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.authorName;
        return ((iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.category;
    }

    public boolean isExpend() {
        return this.isExpend;
    }

    public boolean isShowIcon() {
        return this.showIcon;
    }

    public boolean isShowPraiseCount() {
        if (TextUtils.isEmpty(this.s_praisecount)) {
            return false;
        }
        return !TextUtils.equals(this.s_praisecount, "0");
    }

    public boolean isShowReadCount() {
        if (TextUtils.isEmpty(this.s_readcount)) {
            return false;
        }
        return !TextUtils.equals(this.s_readcount, "0");
    }

    public boolean isShowReplyCount() {
        if (TextUtils.isEmpty(this.s_replycount)) {
            return false;
        }
        return !TextUtils.equals(this.s_replycount, "0");
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setCanSync(int canSync) {
        this.canSync = canSync;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public void setChildList(ArrayList<HeJiData> childList) {
        this.childList = childList;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setCircleGroupIds(String circleGroupIds) {
        this.circleGroupIds = circleGroupIds;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPic(String createrPic) {
        this.createrPic = createrPic;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setDeptIds(String deptIds) {
        this.deptIds = deptIds;
    }

    public void setDisplayable(int displayable) {
        this.displayable = displayable;
    }

    public void setEditStatus(int editStatus) {
        this.editStatus = editStatus;
    }

    public void setExpend(boolean expend) {
        this.isExpend = expend;
    }

    public void setFriendsGroupIds(String friendsGroupIds) {
        this.friendsGroupIds = friendsGroupIds;
    }

    public void setGroupInfos(String groupInfos) {
        this.groupInfos = groupInfos;
    }

    public void setHejiLevel(int hejiLevel) {
        this.hejiLevel = hejiLevel;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setIsCooperate(int isCooperate) {
        this.isCooperate = isCooperate;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setListFriendsGroupId(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.friendsGroupIds = "";
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        this.friendsGroupIds = sb2.toString();
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNote_count(int note_count) {
        this.note_count = note_count;
    }

    public void setNumCount(int numCount) {
        this.numCount = numCount;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    public void setOperable(int operable) {
        this.operable = operable;
    }

    public void setParent(NoteBook parent) {
        this.parent = parent;
    }

    public void setPcid(String pcid) {
        this.pcid = pcid;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public void setReplyCount(int replyCount) {
        this.replyCount = replyCount;
    }

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setS_readcount(String s_readcount) {
        this.s_readcount = s_readcount;
    }

    public void setS_replycount(String s_replycount) {
        this.s_replycount = s_replycount;
    }

    public void setShowIcon(boolean showIcon) {
        this.showIcon = showIcon;
    }

    public void setSort(double sort) {
        this.sort = sort;
    }

    public void setSubNoteBookCount(int subNoteBookCount) {
        this.subNoteBookCount = subNoteBookCount;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setTop(int top2) {
        this.f152685top = top2;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUsersGroupId(String usersGroupId) {
        this.usersGroupId = usersGroupId;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int sortExcludeTop(NoteBook another) {
        double d11 = this.sort;
        double d12 = another.sort;
        if (d11 != d12) {
            return d11 > d12 ? 1 : -1;
        }
        long j11 = this.updateTime;
        long j12 = another.updateTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 > j12 ? -1 : 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cid);
        parcel.writeString(this.pcid);
        parcel.writeString(this.name);
        parcel.writeString(this.introduce);
        parcel.writeInt(this.numCount);
        parcel.writeInt(this.version);
        parcel.writeInt(this.editStatus);
        parcel.writeInt(this.openedState);
        parcel.writeInt(this.f152685top);
        parcel.writeDouble(this.sort);
        parcel.writeInt(this.level);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.updateTime);
        parcel.writeString(this.friendsGroupIds);
        parcel.writeString(this.circleGroupIds);
        parcel.writeString(this.groupInfos);
        parcel.writeByte(this.showIcon ? (byte) 1 : (byte) 0);
        parcel.writeString(this.createrPuid);
        parcel.writeInt(this.deleted);
        parcel.writeString(this.usersGroupId);
        parcel.writeString(this.deptIds);
        parcel.writeString(this.tag);
        parcel.writeInt(this.canSync);
        parcel.writeInt(this.displayable);
        parcel.writeInt(this.operable);
        parcel.writeString(this.logo);
        parcel.writeString(this.authorName);
        parcel.writeInt(this.category);
        parcel.writeString(this.createrName);
        parcel.writeString(this.createrPic);
        parcel.writeInt(this.readCount);
        parcel.writeInt(this.replyCount);
        parcel.writeInt(this.praiseCount);
        parcel.writeString(this.s_readcount);
        parcel.writeString(this.s_replycount);
        parcel.writeString(this.s_praisecount);
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.hejiLevel);
        parcel.writeTypedList(this.childList);
        parcel.writeParcelable(this.parent, i11);
        parcel.writeInt(this.isCooperate);
    }

    public NoteBook(Parcel in2) {
        this.editStatus = 0;
        this.openedState = 0;
        this.f152685top = 0;
        this.level = 1;
        this.showIcon = true;
        this.tagType = -2;
        this.operable = 1;
        this.displayable = 1;
        this.hejiLevel = 1;
        this.isExpend = true;
        this.cid = in2.readString();
        this.pcid = in2.readString();
        this.name = in2.readString();
        this.introduce = in2.readString();
        this.numCount = in2.readInt();
        this.version = in2.readInt();
        this.editStatus = in2.readInt();
        this.openedState = in2.readInt();
        this.f152685top = in2.readInt();
        this.sort = in2.readDouble();
        this.level = in2.readInt();
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.friendsGroupIds = in2.readString();
        this.circleGroupIds = in2.readString();
        this.groupInfos = in2.readString();
        this.showIcon = in2.readByte() != 0;
        this.createrPuid = in2.readString();
        this.deleted = in2.readInt();
        this.usersGroupId = in2.readString();
        this.deptIds = in2.readString();
        this.tag = in2.readString();
        this.canSync = in2.readInt();
        this.displayable = in2.readInt();
        this.operable = in2.readInt();
        this.logo = in2.readString();
        this.authorName = in2.readString();
        this.category = in2.readInt();
        this.createrName = in2.readString();
        this.createrPic = in2.readString();
        this.readCount = in2.readInt();
        this.replyCount = in2.readInt();
        this.praiseCount = in2.readInt();
        this.s_readcount = in2.readString();
        this.s_replycount = in2.readString();
        this.s_praisecount = in2.readString();
        this.isPraise = in2.readInt();
        this.hejiLevel = in2.readInt();
        this.childList = in2.createTypedArrayList(HeJiData.CREATOR);
        this.parent = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.isCooperate = in2.readInt();
    }
}
