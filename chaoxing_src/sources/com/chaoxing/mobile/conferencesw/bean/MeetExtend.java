package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetExtend implements Parcelable {
    public static final Parcelable.Creator<MeetExtend> CREATOR = new C11257a();
    public int autoOpenMic;
    public int autoOpenRequestNum;
    public int autoOpenVideo;
    public String customWaterMarkImgUrl;
    public int customWaterMarkSwitch;
    public String customWaterMarkText;
    public int dynamicWaterMark;
    public String groupSetting;
    public int isAllowExitChat;
    public int isAllowScreenSelf;
    public int isAllowStudentHandsUpShare;
    public int isAllowStudentHandsUpSpeak;
    public int isAllowStudentHandsUpVideo;
    public int isAllowStudentJoinBeforeTeacher;
    public int isAllowStudentShare;
    public int isAllowTeacherEndMeet;
    public int isAllowToLeave;
    public int isAllowUnmuteSelf;
    public int isAllowVideoSelf;
    public int isCloseScreenAll;
    public int isCloseVideoAll;
    public int isLockMeet;
    public int isMuteAll;
    public int memberIntoMute;
    public int onWaitRoom;
    public List<MeetRoomBg> roomBgList;
    public String roomBgNow;
    public String roomBgNowForMobile;
    public int setAllowShowMembers;
    public int unableStopRecording;
    public int waterMark;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetExtend$a */
    public class C11257a implements Parcelable.Creator<MeetExtend> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetExtend createFromParcel(Parcel in2) {
            return new MeetExtend(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetExtend[] newArray(int size) {
            return new MeetExtend[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.isAllowToLeave);
        dest.writeInt(this.isAllowUnmuteSelf);
        dest.writeInt(this.isLockMeet);
        dest.writeInt(this.isMuteAll);
        dest.writeInt(this.isAllowExitChat);
        dest.writeInt(this.isCloseVideoAll);
        dest.writeInt(this.isAllowVideoSelf);
        dest.writeInt(this.isCloseScreenAll);
        dest.writeInt(this.isAllowScreenSelf);
        dest.writeInt(this.waterMark);
        dest.writeInt(this.dynamicWaterMark);
        dest.writeString(this.roomBgNow);
        dest.writeString(this.groupSetting);
        dest.writeTypedList(this.roomBgList);
        dest.writeInt(this.onWaitRoom);
        dest.writeInt(this.isAllowStudentHandsUpSpeak);
        dest.writeInt(this.isAllowStudentHandsUpVideo);
        dest.writeInt(this.isAllowStudentHandsUpShare);
        dest.writeInt(this.isAllowStudentShare);
        dest.writeInt(this.memberIntoMute);
        dest.writeInt(this.isAllowStudentJoinBeforeTeacher);
        dest.writeInt(this.isAllowTeacherEndMeet);
        dest.writeString(this.customWaterMarkText);
        dest.writeString(this.roomBgNowForMobile);
        dest.writeInt(this.setAllowShowMembers);
        dest.writeInt(this.unableStopRecording);
        dest.writeInt(this.autoOpenVideo);
        dest.writeInt(this.autoOpenMic);
        dest.writeInt(this.autoOpenRequestNum);
    }

    public MeetExtend(Parcel in2) {
        this.isAllowScreenSelf = 1;
        this.isAllowStudentShare = 1;
        this.memberIntoMute = 1;
        this.isAllowStudentJoinBeforeTeacher = 1;
        this.isAllowTeacherEndMeet = 1;
        this.setAllowShowMembers = 0;
        this.isAllowToLeave = in2.readInt();
        this.isAllowUnmuteSelf = in2.readInt();
        this.isLockMeet = in2.readInt();
        this.isMuteAll = in2.readInt();
        this.isAllowExitChat = in2.readInt();
        this.isCloseVideoAll = in2.readInt();
        this.isAllowVideoSelf = in2.readInt();
        this.isCloseScreenAll = in2.readInt();
        this.isAllowScreenSelf = in2.readInt();
        this.waterMark = in2.readInt();
        this.dynamicWaterMark = in2.readInt();
        this.roomBgNow = in2.readString();
        this.roomBgList = in2.createTypedArrayList(MeetRoomBg.CREATOR);
        this.onWaitRoom = in2.readInt();
        this.isAllowStudentHandsUpSpeak = in2.readInt();
        this.isAllowStudentHandsUpVideo = in2.readInt();
        this.isAllowStudentHandsUpShare = in2.readInt();
        this.isAllowStudentShare = in2.readInt();
        this.memberIntoMute = in2.readInt();
        this.isAllowStudentJoinBeforeTeacher = in2.readInt();
        this.isAllowTeacherEndMeet = in2.readInt();
        this.customWaterMarkText = in2.readString();
        this.roomBgNowForMobile = in2.readString();
        this.setAllowShowMembers = in2.readInt();
        this.groupSetting = in2.readString();
        this.unableStopRecording = in2.readInt();
        this.autoOpenVideo = in2.readInt();
        this.autoOpenMic = in2.readInt();
        this.autoOpenRequestNum = in2.readInt();
    }
}
