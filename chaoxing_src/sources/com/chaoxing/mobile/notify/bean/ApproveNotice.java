package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApproveNotice implements Parcelable {
    public static final Parcelable.Creator<ApproveNotice> CREATOR = new C19022a();
    private String code_content;
    private String code_title;
    private long completeTime;
    private String content;
    private int count_all;
    private int count_read;
    private int createrId;
    private String createrName;
    private int createrPuid;

    /* renamed from: id */
    private int f69641id;
    private long insertTime;
    private int msg_show;
    private int proposer;
    private ArrayList<NoticePersonnelInfo> receiver;
    private int source;
    private int sourceType;
    private int status;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ApproveNotice$a */
    public class C19022a implements Parcelable.Creator<ApproveNotice> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApproveNotice createFromParcel(Parcel in2) {
            return new ApproveNotice(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApproveNotice[] newArray(int size) {
            return new ApproveNotice[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCode_content() {
        return this.code_content;
    }

    public String getCode_title() {
        return this.code_title;
    }

    public long getCompleteTime() {
        return this.completeTime;
    }

    public String getContent() {
        return this.content;
    }

    public int getCount_all() {
        return this.count_all;
    }

    public int getCount_read() {
        return this.count_read;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getId() {
        return this.f69641id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getMsg_show() {
        return this.msg_show;
    }

    public int getProposer() {
        return this.proposer;
    }

    public ArrayList<NoticePersonnelInfo> getReceiver() {
        return this.receiver;
    }

    public int getSource() {
        return this.source;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCode_content(String code_content) {
        this.code_content = code_content;
    }

    public void setCode_title(String code_title) {
        this.code_title = code_title;
    }

    public void setCompleteTime(long completeTime) {
        this.completeTime = completeTime;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCount_all(int count_all) {
        this.count_all = count_all;
    }

    public void setCount_read(int count_read) {
        this.count_read = count_read;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setId(int id2) {
        this.f69641id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setMsg_show(int msg_show) {
        this.msg_show = msg_show;
    }

    public void setProposer(int proposer) {
        this.proposer = proposer;
    }

    public void setReceiver(ArrayList<NoticePersonnelInfo> receiver) {
        this.receiver = receiver;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.code_content);
        parcel.writeString(this.code_title);
        parcel.writeLong(this.completeTime);
        parcel.writeString(this.content);
        parcel.writeInt(this.count_all);
        parcel.writeInt(this.count_read);
        parcel.writeInt(this.createrId);
        parcel.writeString(this.createrName);
        parcel.writeInt(this.createrPuid);
        parcel.writeInt(this.f69641id);
        parcel.writeLong(this.insertTime);
        parcel.writeInt(this.msg_show);
        parcel.writeInt(this.proposer);
        parcel.writeTypedList(this.receiver);
        parcel.writeInt(this.source);
        parcel.writeInt(this.sourceType);
        parcel.writeInt(this.status);
        parcel.writeString(this.title);
    }

    public ApproveNotice(Parcel in2) {
        this.code_content = in2.readString();
        this.code_title = in2.readString();
        this.completeTime = in2.readLong();
        this.content = in2.readString();
        this.count_all = in2.readInt();
        this.count_read = in2.readInt();
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.createrPuid = in2.readInt();
        this.f69641id = in2.readInt();
        this.insertTime = in2.readLong();
        this.msg_show = in2.readInt();
        this.proposer = in2.readInt();
        this.receiver = in2.createTypedArrayList(NoticePersonnelInfo.CREATOR);
        this.source = in2.readInt();
        this.sourceType = in2.readInt();
        this.status = in2.readInt();
        this.title = in2.readString();
    }
}
