package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Knowledge2 implements Parcelable, Comparable<Knowledge2> {
    public static final Parcelable.Creator<Knowledge2> CREATOR = new C6955a();
    public long begintime;
    public List<KnowledgeCard> cardList;
    public List<Knowledge2> childList;
    public int clickcount;
    public long createtime;
    public long endtime;
    public int finishcount;

    /* renamed from: id */
    public String f21929id;
    public int indexorder;
    public String label;
    public long lastmodifytime;
    public int layer;
    public int listPosition;
    public String name;
    public int newchapterrule;
    public int openlock;
    public int optype;
    public Knowledge2 parentChapter;
    public String parentnodeid;
    public KnowledgeShowStatus showStatus;
    public String status;
    public int unfinishcount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.Knowledge2$a */
    public class C6955a implements Parcelable.Creator<Knowledge2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Knowledge2 createFromParcel(Parcel in2) {
            return new Knowledge2(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Knowledge2[] newArray(int size) {
            return new Knowledge2[size];
        }
    }

    public Knowledge2() {
        this.optype = -1;
        this.showStatus = KnowledgeShowStatus.LOCK;
        this.childList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Knowledge2 rhs) {
        int i11 = this.indexorder;
        int i12 = rhs.indexorder;
        if (i11 == i12) {
            return 0;
        }
        return i11 > i12 ? 1 : -1;
    }

    public KnowledgeShowStatus getShowStatus() {
        return this.showStatus;
    }

    public void setShowStatus(KnowledgeShowStatus status) {
        this.showStatus = status;
    }

    public String swapTime(long time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C17202j.f61501f);
        return simpleDateFormat.format(new Date()).equals(simpleDateFormat.format(new Date(time))) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)) : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f21929id);
        dest.writeString(this.parentnodeid);
        dest.writeInt(this.indexorder);
        dest.writeString(this.label);
        dest.writeInt(this.layer);
        dest.writeString(this.name);
        dest.writeTypedList(this.cardList);
        dest.writeLong(this.begintime);
        dest.writeLong(this.createtime);
        dest.writeLong(this.lastmodifytime);
        dest.writeString(this.status);
        dest.writeInt(this.clickcount);
        dest.writeInt(this.openlock);
        dest.writeInt(this.optype);
        dest.writeInt(this.listPosition);
        dest.writeParcelable(this.parentChapter, flags);
        dest.writeTypedList(this.childList);
        dest.writeInt(this.finishcount);
        dest.writeInt(this.unfinishcount);
        dest.writeInt(this.newchapterrule);
    }

    public Knowledge2(Parcel in2) {
        this.optype = -1;
        this.showStatus = KnowledgeShowStatus.LOCK;
        this.childList = new ArrayList();
        this.f21929id = in2.readString();
        this.parentnodeid = in2.readString();
        this.indexorder = in2.readInt();
        this.label = in2.readString();
        this.layer = in2.readInt();
        this.name = in2.readString();
        this.cardList = in2.createTypedArrayList(KnowledgeCard.CREATOR);
        this.begintime = in2.readLong();
        this.createtime = in2.readLong();
        this.lastmodifytime = in2.readLong();
        this.status = in2.readString();
        this.clickcount = in2.readInt();
        this.openlock = in2.readInt();
        this.optype = in2.readInt();
        this.listPosition = in2.readInt();
        this.parentChapter = (Knowledge2) in2.readParcelable(Knowledge2.class.getClassLoader());
        this.childList = in2.createTypedArrayList(CREATOR);
        this.finishcount = in2.readInt();
        this.unfinishcount = in2.readInt();
        this.newchapterrule = in2.readInt();
    }
}
