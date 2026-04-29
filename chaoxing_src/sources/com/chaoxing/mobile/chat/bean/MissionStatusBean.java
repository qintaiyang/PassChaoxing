package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MissionStatusBean implements Parcelable {
    public static final Parcelable.Creator<MissionStatusBean> CREATOR = new C8597a();
    private List<MissionItem> data;
    private int finishCount;
    private String message;
    private int page;
    private int status;
    private int totalCount;
    private int underWayCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MissionItem implements Parcelable {
        public static final Parcelable.Creator<MissionItem> CREATOR = new C8596a();
        private int activeType;
        private int attendNum;
        private HashMap description;
        private String extraInfo;
        private int groupId;

        /* renamed from: id */
        private int f28164id;
        private int isLook;
        private String nameOne;
        private String nameThree;
        private String nameTwo;
        private String picUrl;
        private int releaseNum;
        private long startTime;
        private int status;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.bean.MissionStatusBean$MissionItem$a */
        public class C8596a implements Parcelable.Creator<MissionItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MissionItem createFromParcel(Parcel in2) {
                return new MissionItem(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MissionItem[] newArray(int size) {
                return new MissionItem[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getActiveType() {
            return this.activeType;
        }

        public int getAttendNum() {
            return this.attendNum;
        }

        public HashMap getDescription() {
            return this.description;
        }

        public String getExtraInfo() {
            return this.extraInfo;
        }

        public int getGroupId() {
            return this.groupId;
        }

        public int getId() {
            return this.f28164id;
        }

        public int getIsLook() {
            return this.isLook;
        }

        public String getNameOne() {
            return this.nameOne;
        }

        public String getNameThree() {
            return this.nameThree;
        }

        public String getNameTwo() {
            return this.nameTwo;
        }

        public String getPicUrl() {
            return this.picUrl;
        }

        public int getReleaseNum() {
            return this.releaseNum;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public int getStatus() {
            return this.status;
        }

        public String getUrl() {
            return this.url;
        }

        public void setActiveType(int activeType) {
            this.activeType = activeType;
        }

        public void setAttendNum(int attendNum) {
            this.attendNum = attendNum;
        }

        public void setDescription(HashMap description) {
            this.description = description;
        }

        public void setExtraInfo(String extraInfo) {
            this.extraInfo = extraInfo;
        }

        public void setGroupId(int groupId) {
            this.groupId = groupId;
        }

        public void setId(int id2) {
            this.f28164id = id2;
        }

        public void setIsLook(int isLook) {
            this.isLook = isLook;
        }

        public void setNameOne(String nameOne) {
            this.nameOne = nameOne;
        }

        public void setNameThree(String nameThree) {
            this.nameThree = nameThree;
        }

        public void setNameTwo(String nameTwo) {
            this.nameTwo = nameTwo;
        }

        public void setPicUrl(String picUrl) {
            this.picUrl = picUrl;
        }

        public void setReleaseNum(int releaseNum) {
            this.releaseNum = releaseNum;
        }

        public void setStartTime(long startTime) {
            this.startTime = startTime;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.attendNum);
            dest.writeString(this.picUrl);
            dest.writeInt(this.activeType);
            dest.writeInt(this.status);
            dest.writeString(this.nameOne);
            dest.writeString(this.url);
            dest.writeInt(this.f28164id);
            dest.writeLong(this.startTime);
            dest.writeInt(this.groupId);
            dest.writeInt(this.releaseNum);
            dest.writeInt(this.isLook);
            dest.writeString(this.nameThree);
            dest.writeString(this.nameTwo);
            dest.writeString(this.extraInfo);
            dest.writeSerializable(this.description);
        }

        public MissionItem(Parcel in2) {
            this.attendNum = in2.readInt();
            this.picUrl = in2.readString();
            this.activeType = in2.readInt();
            this.status = in2.readInt();
            this.nameOne = in2.readString();
            this.url = in2.readString();
            this.f28164id = in2.readInt();
            this.startTime = in2.readLong();
            this.groupId = in2.readInt();
            this.releaseNum = in2.readInt();
            this.isLook = in2.readInt();
            this.nameThree = in2.readString();
            this.nameTwo = in2.readString();
            this.extraInfo = in2.readString();
            this.description = (HashMap) in2.readSerializable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MissionStatusBean$a */
    public class C8597a implements Parcelable.Creator<MissionStatusBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MissionStatusBean createFromParcel(Parcel in2) {
            return new MissionStatusBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MissionStatusBean[] newArray(int size) {
            return new MissionStatusBean[size];
        }
    }

    public MissionStatusBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MissionStatusBean(Parcel in2) {
        this.message = in2.readString();
        this.page = in2.readInt();
        this.underWayCount = in2.readInt();
        this.totalCount = in2.readInt();
        this.finishCount = in2.readInt();
        this.status = in2.readInt();
        this.data = in2.createTypedArrayList(MissionItem.CREATOR);
    }

    public List<MissionItem> getData() {
        return this.data;
    }

    public int getFinishCount() {
        return this.finishCount;
    }

    public String getMessage() {
        return this.message;
    }

    public int getPage() {
        return this.page;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public int getUnderWayCount() {
        return this.underWayCount;
    }

    public void setData(List<MissionItem> data) {
        this.data = data;
    }

    public void setFinishCount(int finishCount) {
        this.finishCount = finishCount;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void setUnderWayCount(int underWayCount) {
        this.underWayCount = underWayCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.message);
        dest.writeInt(this.page);
        dest.writeInt(this.underWayCount);
        dest.writeInt(this.totalCount);
        dest.writeInt(this.finishCount);
        dest.writeInt(this.status);
        dest.writeTypedList(this.data);
    }
}
