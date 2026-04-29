package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupCounts implements Parcelable {
    public static final Parcelable.Creator<GroupCounts> CREATOR = new C13520a();

    /* renamed from: id */
    private String f46481id;

    /* renamed from: mc */
    private int f46482mc;
    private int ord;
    private int rnc;
    private String s_memcount;
    private String s_topiccount;
    private int showMemberCount;
    private int showTopicCount;

    /* renamed from: tc */
    private int f46483tc;
    private int tnc;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupCounts$a */
    public class C13520a implements Parcelable.Creator<GroupCounts> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupCounts createFromParcel(Parcel in2) {
            return new GroupCounts(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupCounts[] newArray(int size) {
            return new GroupCounts[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f46481id;
    }

    public int getMc() {
        return this.f46482mc;
    }

    public int getOrd() {
        return this.ord;
    }

    public int getRnc() {
        return this.rnc;
    }

    public String getS_memcount() {
        return this.s_memcount;
    }

    public String getS_topiccount() {
        return this.s_topiccount;
    }

    public int getShowMemberCount() {
        return this.showMemberCount;
    }

    public int getShowTopicCount() {
        return this.showTopicCount;
    }

    public int getTc() {
        return this.f46483tc;
    }

    public int getTnc() {
        return this.tnc;
    }

    public void setId(String id2) {
        this.f46481id = id2;
    }

    public void setMc(int mc2) {
        this.f46482mc = mc2;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    public void setRnc(int rnc) {
        this.rnc = rnc;
    }

    public void setS_memcount(String s_memcount) {
        this.s_memcount = s_memcount;
    }

    public void setS_topiccount(String s_topiccount) {
        this.s_topiccount = s_topiccount;
    }

    public void setShowMemberCount(int showMemberCount) {
        this.showMemberCount = showMemberCount;
    }

    public void setShowTopicCount(int showTopicCount) {
        this.showTopicCount = showTopicCount;
    }

    public void setTc(int tc2) {
        this.f46483tc = tc2;
    }

    public void setTnc(int tnc) {
        this.tnc = tnc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f46481id);
        dest.writeInt(this.ord);
        dest.writeInt(this.f46482mc);
        dest.writeInt(this.f46483tc);
        dest.writeInt(this.tnc);
        dest.writeInt(this.rnc);
        dest.writeString(this.s_memcount);
        dest.writeString(this.s_topiccount);
        dest.writeInt(this.showTopicCount);
        dest.writeInt(this.showMemberCount);
    }

    public GroupCounts(Parcel in2) {
        this.showTopicCount = 1;
        this.showMemberCount = 1;
        this.f46481id = in2.readString();
        this.ord = in2.readInt();
        this.f46482mc = in2.readInt();
        this.f46483tc = in2.readInt();
        this.tnc = in2.readInt();
        this.rnc = in2.readInt();
        this.s_memcount = in2.readString();
        this.s_topiccount = in2.readString();
        this.showTopicCount = in2.readInt();
        this.showMemberCount = in2.readInt();
    }
}
