package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRemindInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeRemindInfo> CREATOR = new C19043a();
    private long send_app_time;
    private long send_app_time_self;
    private long send_email_time;
    private long send_email_time_self;
    private int send_msg_app;
    private int send_msg_app_self;
    private int send_msg_email;
    private int send_msg_email_self;
    private int send_msg_sms;
    private int send_msg_sms_self;
    private long send_msg_time;
    private long send_msg_time_self;
    private int send_msg_voice;
    private int send_msg_voice_self;
    private int send_msg_wx;
    private int send_msg_wx_self;
    private long send_voice_time;
    private long send_voice_time_self;
    private long send_wx_time;
    private long send_wx_time_self;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeRemindInfo$a */
    public class C19043a implements Parcelable.Creator<NoticeRemindInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeRemindInfo createFromParcel(Parcel in2) {
            return new NoticeRemindInfo(in2, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeRemindInfo[] newArray(int size) {
            return new NoticeRemindInfo[size];
        }
    }

    public /* synthetic */ NoticeRemindInfo(Parcel parcel, C19043a c19043a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeRemindInfo() {
    }

    public long getSend_app_time() {
        return this.send_app_time;
    }

    public long getSend_app_time_self() {
        return this.send_app_time_self;
    }

    public long getSend_email_time() {
        return this.send_email_time;
    }

    public long getSend_email_time_self() {
        return this.send_email_time_self;
    }

    public int getSend_msg_app() {
        return this.send_msg_app;
    }

    public int getSend_msg_app_self() {
        return this.send_msg_app_self;
    }

    public int getSend_msg_email() {
        return this.send_msg_email;
    }

    public int getSend_msg_email_self() {
        return this.send_msg_email_self;
    }

    public int getSend_msg_sms() {
        return this.send_msg_sms;
    }

    public int getSend_msg_sms_self() {
        return this.send_msg_sms_self;
    }

    public long getSend_msg_time() {
        return this.send_msg_time;
    }

    public long getSend_msg_time_self() {
        return this.send_msg_time_self;
    }

    public int getSend_msg_voice() {
        return this.send_msg_voice;
    }

    public int getSend_msg_voice_self() {
        return this.send_msg_voice_self;
    }

    public int getSend_msg_wx() {
        return this.send_msg_wx;
    }

    public int getSend_msg_wx_self() {
        return this.send_msg_wx_self;
    }

    public long getSend_voice_time() {
        return this.send_voice_time;
    }

    public long getSend_voice_time_self() {
        return this.send_voice_time_self;
    }

    public long getSend_wx_time() {
        return this.send_wx_time;
    }

    public long getSend_wx_time_self() {
        return this.send_wx_time_self;
    }

    public void setSend_app_time(long send_app_time) {
        this.send_app_time = send_app_time;
    }

    public void setSend_app_time_self(long send_app_time_self) {
        this.send_app_time_self = send_app_time_self;
    }

    public void setSend_email_time(long send_email_time) {
        this.send_email_time = send_email_time;
    }

    public void setSend_email_time_self(long send_email_time_self) {
        this.send_email_time_self = send_email_time_self;
    }

    public void setSend_msg_app(int send_msg_app) {
        this.send_msg_app = send_msg_app;
    }

    public void setSend_msg_app_self(int send_msg_app_self) {
        this.send_msg_app_self = send_msg_app_self;
    }

    public void setSend_msg_email(int send_msg_email) {
        this.send_msg_email = send_msg_email;
    }

    public void setSend_msg_email_self(int send_msg_email_self) {
        this.send_msg_email_self = send_msg_email_self;
    }

    public void setSend_msg_sms(int send_msg_sms) {
        this.send_msg_sms = send_msg_sms;
    }

    public void setSend_msg_sms_self(int send_msg_sms_self) {
        this.send_msg_sms_self = send_msg_sms_self;
    }

    public void setSend_msg_time(long send_msg_time) {
        this.send_msg_time = send_msg_time;
    }

    public void setSend_msg_time_self(long send_msg_time_self) {
        this.send_msg_time_self = send_msg_time_self;
    }

    public void setSend_msg_voice(int send_msg_voice) {
        this.send_msg_voice = send_msg_voice;
    }

    public void setSend_msg_voice_self(int send_msg_voice_self) {
        this.send_msg_voice_self = send_msg_voice_self;
    }

    public void setSend_msg_wx(int send_msg_wx) {
        this.send_msg_wx = send_msg_wx;
    }

    public void setSend_msg_wx_self(int send_msg_wx_self) {
        this.send_msg_wx_self = send_msg_wx_self;
    }

    public void setSend_voice_time(long send_voice_time) {
        this.send_voice_time = send_voice_time;
    }

    public void setSend_voice_time_self(long send_voice_time_self) {
        this.send_voice_time_self = send_voice_time_self;
    }

    public void setSend_wx_time(long send_wx_time) {
        this.send_wx_time = send_wx_time;
    }

    public void setSend_wx_time_self(long send_wx_time_self) {
        this.send_wx_time_self = send_wx_time_self;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.send_msg_sms);
        dest.writeInt(this.send_msg_email);
        dest.writeInt(this.send_msg_voice);
        dest.writeInt(this.send_msg_app);
        dest.writeInt(this.send_msg_wx);
        dest.writeLong(this.send_msg_time);
        dest.writeLong(this.send_email_time);
        dest.writeLong(this.send_voice_time);
        dest.writeLong(this.send_app_time);
        dest.writeLong(this.send_wx_time);
        dest.writeInt(this.send_msg_sms_self);
        dest.writeInt(this.send_msg_email_self);
        dest.writeInt(this.send_msg_voice_self);
        dest.writeInt(this.send_msg_app_self);
        dest.writeInt(this.send_msg_wx_self);
        dest.writeLong(this.send_msg_time_self);
        dest.writeLong(this.send_email_time_self);
        dest.writeLong(this.send_voice_time_self);
        dest.writeLong(this.send_app_time_self);
        dest.writeLong(this.send_wx_time_self);
    }

    private NoticeRemindInfo(Parcel in2) {
        this.send_msg_sms = in2.readInt();
        this.send_msg_email = in2.readInt();
        this.send_msg_voice = in2.readInt();
        this.send_msg_app = in2.readInt();
        this.send_msg_wx = in2.readInt();
        this.send_msg_time = in2.readLong();
        this.send_email_time = in2.readLong();
        this.send_voice_time = in2.readLong();
        this.send_app_time = in2.readLong();
        this.send_wx_time = in2.readLong();
        this.send_msg_sms_self = in2.readInt();
        this.send_msg_email_self = in2.readInt();
        this.send_msg_voice_self = in2.readInt();
        this.send_msg_app_self = in2.readInt();
        this.send_msg_wx_self = in2.readInt();
        this.send_msg_time_self = in2.readLong();
        this.send_email_time_self = in2.readLong();
        this.send_voice_time_self = in2.readLong();
        this.send_app_time_self = in2.readLong();
        this.send_wx_time_self = in2.readLong();
    }
}
