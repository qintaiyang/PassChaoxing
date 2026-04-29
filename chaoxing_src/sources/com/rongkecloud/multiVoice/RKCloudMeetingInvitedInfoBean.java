package com.rongkecloud.multiVoice;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudMeetingInvitedInfoBean implements Parcelable {
    public static final Parcelable.Creator<RKCloudMeetingInvitedInfoBean> CREATOR = new Parcelable.Creator<RKCloudMeetingInvitedInfoBean>() { // from class: com.rongkecloud.multiVoice.RKCloudMeetingInvitedInfoBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudMeetingInvitedInfoBean createFromParcel(Parcel parcel) {
            RKCloudMeetingInvitedInfoBean rKCloudMeetingInvitedInfoBean = new RKCloudMeetingInvitedInfoBean();
            rKCloudMeetingInvitedInfoBean.meetingId = parcel.readString();
            rKCloudMeetingInvitedInfoBean.srcAccount = parcel.readString();
            rKCloudMeetingInvitedInfoBean.extension = parcel.readString();
            rKCloudMeetingInvitedInfoBean.time = parcel.readLong();
            return rKCloudMeetingInvitedInfoBean;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudMeetingInvitedInfoBean[] newArray(int i11) {
            return new RKCloudMeetingInvitedInfoBean[i11];
        }
    };
    String extension;
    String meetingId;
    String srcAccount;
    long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getInvitorAccount() {
        return this.srcAccount;
    }

    public String getMeetingId() {
        return this.meetingId;
    }

    public long getTime() {
        return this.time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.meetingId);
        parcel.writeString(this.srcAccount);
        parcel.writeString(this.extension);
        parcel.writeLong(this.time);
    }

    public static RKCloudMeetingInvitedInfoBean parseJson(String str) {
        long jCurrentTimeMillis;
        try {
            JSONObject jSONObject = new JSONObject(str);
            RKCloudMeetingInvitedInfoBean rKCloudMeetingInvitedInfoBean = new RKCloudMeetingInvitedInfoBean();
            rKCloudMeetingInvitedInfoBean.meetingId = jSONObject.getString("meetingid");
            rKCloudMeetingInvitedInfoBean.srcAccount = jSONObject.getString("srcname");
            rKCloudMeetingInvitedInfoBean.extension = jSONObject.getString("extension");
            if (jSONObject.has("time")) {
                jCurrentTimeMillis = jSONObject.getLong("time");
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
            rKCloudMeetingInvitedInfoBean.time = jCurrentTimeMillis;
            return rKCloudMeetingInvitedInfoBean;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("meetingid", this.meetingId);
            jSONObject.put("srcname", this.srcAccount);
            jSONObject.put("srcname", this.srcAccount);
            jSONObject.put("extension", this.extension);
            jSONObject.put("time", this.time);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
