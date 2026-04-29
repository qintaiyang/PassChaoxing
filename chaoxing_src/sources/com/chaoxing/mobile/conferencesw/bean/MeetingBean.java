package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetingBean implements Parcelable {
    public static final Parcelable.Creator<MeetingBean> CREATOR = new C11265b();
    public ActiveLink activeLink;
    public AutoRecordTime autoRecordTime;
    public int bind;
    public String checkConUuid;
    public int compareChosenMemLimit;
    public int compareMemLimit;
    public String createrName;
    public String feedbackUrl;
    public int filterVolume;
    public MeetForward forwardCon;
    public MeetGroupInfo groupInfo;
    public String groupSetting;
    public int hosterLimit;

    /* renamed from: id */
    public int f38093id;
    public String idCode;
    public int imgCheckHZ;
    public String jobUrl;
    public boolean joinMeetNeedEnterPwd;
    public boolean jumpMiddlePage;
    public MeetAuth meetAuth;
    public MeetClass meetClass;
    public MeetExtend meetExtend;
    public String meetNoteCid;
    public String puid;
    public String qrcode;
    public String qrcode_url;
    public String realCourseId;
    public RecordData recordData;
    public List<VECItem> resolution;
    public int sdkType;
    public int setAllowShowMembers;
    public int sharePointerInterval;
    public String sharePointerURL;
    public String shortLink;
    public String showQrcode;
    public int statInterval;
    public String statPointerURL;
    public int statTalkInterval;
    public String statTalkPointerURL;
    public String title;
    public String tokens;
    public int type;
    public String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetingBean$a */
    public class C11264a extends C2815a<HashMap<String, GroupSettingBean>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetingBean$b */
    public class C11265b implements Parcelable.Creator<MeetingBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetingBean createFromParcel(Parcel in2) {
            return new MeetingBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetingBean[] newArray(int size) {
            return new MeetingBean[size];
        }
    }

    public MeetingBean() {
        this.statInterval = 60;
        this.statTalkInterval = 10;
        this.sharePointerInterval = 5;
        this.hosterLimit = 10000;
        this.compareMemLimit = 500;
        this.compareChosenMemLimit = 500;
        this.imgCheckHZ = 10;
        this.setAllowShowMembers = 0;
        this.filterVolume = 20;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static synchronized Map<String, GroupSettingBean> getGroupSettingMap(String groupSetting) {
        HashMap map;
        map = new HashMap();
        if (!TextUtils.isEmpty(groupSetting)) {
            try {
                map.putAll((HashMap) C41243d.m166798a().m107936s(groupSetting, new C11264a().m2969g()));
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(MeetingBean.class.getSimpleName(), "getGroupSettingMap", e11);
            }
            C6335d.m22919d().m23008u().mo22909i(MeetingBean.class.getSimpleName(), "getGroupSettingMap = " + map.size());
        }
        return map;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.puid);
        parcel.writeString(this.qrcode_url);
        parcel.writeString(this.qrcode);
        parcel.writeString(this.title);
        parcel.writeString(this.createrName);
        parcel.writeString(this.uuid);
        parcel.writeInt(this.statInterval);
        parcel.writeInt(this.statTalkInterval);
        parcel.writeInt(this.sharePointerInterval);
        parcel.writeInt(this.f38093id);
        parcel.writeInt(this.hosterLimit);
        parcel.writeInt(this.compareMemLimit);
        parcel.writeInt(this.compareChosenMemLimit);
        parcel.writeInt(this.imgCheckHZ);
        parcel.writeString(this.checkConUuid);
        parcel.writeString(this.statPointerURL);
        parcel.writeString(this.statTalkPointerURL);
        parcel.writeString(this.sharePointerURL);
        parcel.writeString(this.feedbackUrl);
        parcel.writeParcelable(this.meetClass, i11);
        parcel.writeParcelable(this.meetExtend, i11);
        parcel.writeParcelable(this.activeLink, i11);
        parcel.writeParcelable(this.forwardCon, i11);
        parcel.writeParcelable(this.meetAuth, i11);
        parcel.writeString(this.tokens);
        parcel.writeString(this.showQrcode);
        parcel.writeString(this.groupSetting);
        parcel.writeInt(this.sdkType);
        parcel.writeInt(this.setAllowShowMembers);
        parcel.writeParcelable(this.groupInfo, i11);
        parcel.writeParcelable(this.recordData, i11);
        parcel.writeInt(this.filterVolume);
        parcel.writeInt(this.bind);
        parcel.writeString(this.jobUrl);
        parcel.writeByte(this.jumpMiddlePage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shortLink);
        parcel.writeString(this.idCode);
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.resolution);
        parcel.writeString(this.realCourseId);
        parcel.writeString(this.meetNoteCid);
        parcel.writeByte(this.joinMeetNeedEnterPwd ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.autoRecordTime, i11);
    }

    public MeetingBean(Parcel in2) {
        this.statInterval = 60;
        this.statTalkInterval = 10;
        this.sharePointerInterval = 5;
        this.hosterLimit = 10000;
        this.compareMemLimit = 500;
        this.compareChosenMemLimit = 500;
        this.imgCheckHZ = 10;
        this.setAllowShowMembers = 0;
        this.filterVolume = 20;
        this.puid = in2.readString();
        this.qrcode_url = in2.readString();
        this.qrcode = in2.readString();
        this.title = in2.readString();
        this.createrName = in2.readString();
        this.uuid = in2.readString();
        this.statInterval = in2.readInt();
        this.statTalkInterval = in2.readInt();
        this.sharePointerInterval = in2.readInt();
        this.f38093id = in2.readInt();
        this.hosterLimit = in2.readInt();
        this.compareMemLimit = in2.readInt();
        this.compareChosenMemLimit = in2.readInt();
        this.imgCheckHZ = in2.readInt();
        this.checkConUuid = in2.readString();
        this.statPointerURL = in2.readString();
        this.statTalkPointerURL = in2.readString();
        this.sharePointerURL = in2.readString();
        this.feedbackUrl = in2.readString();
        this.meetClass = (MeetClass) in2.readParcelable(MeetClass.class.getClassLoader());
        this.meetExtend = (MeetExtend) in2.readParcelable(MeetExtend.class.getClassLoader());
        this.activeLink = (ActiveLink) in2.readParcelable(ActiveLink.class.getClassLoader());
        this.forwardCon = (MeetForward) in2.readParcelable(MeetForward.class.getClassLoader());
        this.meetAuth = (MeetAuth) in2.readParcelable(MeetAuth.class.getClassLoader());
        this.tokens = in2.readString();
        this.setAllowShowMembers = in2.readInt();
        this.sdkType = in2.readInt();
        this.groupInfo = (MeetGroupInfo) in2.readParcelable(MeetGroupInfo.class.getClassLoader());
        this.recordData = (RecordData) in2.readParcelable(RecordData.class.getClassLoader());
        this.filterVolume = in2.readInt();
        this.bind = in2.readInt();
        this.jobUrl = in2.readString();
        this.jumpMiddlePage = in2.readByte() != 0;
        this.shortLink = in2.readString();
        this.idCode = in2.readString();
        this.showQrcode = in2.readString();
        this.groupSetting = in2.readString();
        this.type = in2.readInt();
        this.resolution = in2.createTypedArrayList(VECItem.CREATOR);
        this.realCourseId = in2.readString();
        this.meetNoteCid = in2.readString();
        this.joinMeetNeedEnterPwd = in2.readByte() != 0;
        this.autoRecordTime = (AutoRecordTime) in2.readParcelable(AutoRecordTime.class.getClassLoader());
    }
}
