package com.chaoxing.mobile.study.home.mainpage2.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroRecordData implements Parcelable {
    public static final Parcelable.Creator<MicroRecordData> CREATOR = new C22429a();
    private List<MicroRecord> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MicroRecord implements Parcelable {
        public static final Parcelable.Creator<MicroRecord> CREATOR = new C22428a();
        private List<Resource> appList;
        private String classifyId;
        private String classifyName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.bean.MicroRecordData$MicroRecord$a */
        public class C22428a implements Parcelable.Creator<MicroRecord> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MicroRecord createFromParcel(Parcel in2) {
                return new MicroRecord(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MicroRecord[] newArray(int size) {
                return new MicroRecord[size];
            }
        }

        public MicroRecord() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MicroRecord(Parcel in2) {
            this.classifyName = in2.readString();
            this.classifyId = in2.readString();
            this.appList = in2.createTypedArrayList(Resource.CREATOR);
        }

        public List<Resource> getAppList() {
            return this.appList;
        }

        public String getClassifyId() {
            return this.classifyId;
        }

        public String getClassifyName() {
            return this.classifyName;
        }

        public void setAppList(List<Resource> appList) {
            this.appList = appList;
        }

        public void setClassifyId(String classifyId) {
            this.classifyId = classifyId;
        }

        public void setClassifyName(String classifyName) {
            this.classifyName = classifyName;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.classifyName);
            dest.writeString(this.classifyId);
            dest.writeTypedList(this.appList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.bean.MicroRecordData$a */
    public class C22429a implements Parcelable.Creator<MicroRecordData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MicroRecordData createFromParcel(Parcel in2) {
            return new MicroRecordData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MicroRecordData[] newArray(int size) {
            return new MicroRecordData[size];
        }
    }

    public MicroRecordData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MicroRecordData(Parcel in2) {
        this.list = in2.createTypedArrayList(MicroRecord.CREATOR);
    }

    public List<MicroRecord> getList() {
        return this.list;
    }

    public void setList(List<MicroRecord> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
