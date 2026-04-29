package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Attachment implements Parcelable {
    public static final Parcelable.Creator<Attachment> CREATOR = new C23967a();
    public static final int TYPE_LIVE = 66;
    public static final int TYPE_NOTE = 2;
    public static final int TYPE_NOTICE = 8;
    public static final int TYPE_TOPIC = 1;
    private LiveParams att_live;
    private AttNote att_note;
    private NoticeInfo att_notice;
    private AttTopic att_topic;
    private int attachmentType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.Attachment$a */
    public class C23967a implements Parcelable.Creator<Attachment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Attachment createFromParcel(Parcel parcel) {
            return new Attachment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Attachment[] newArray(int i11) {
            return new Attachment[i11];
        }
    }

    public Attachment() {
    }

    public static Attachment getAttachmentFromJson(String str) {
        try {
            return getAttachmentFromJson(new JSONObject(str));
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Attachment(Parcel parcel) {
        this.attachmentType = parcel.readInt();
        this.att_topic = (AttTopic) parcel.readParcelable(AttTopic.class.getClassLoader());
        this.att_note = (AttNote) parcel.readParcelable(AttNote.class.getClassLoader());
        this.att_notice = (NoticeInfo) parcel.readParcelable(NoticeInfo.class.getClassLoader());
        this.att_live = (LiveParams) parcel.readParcelable(LiveParams.class.getClassLoader());
    }

    public LiveParams getAtt_live() {
        return this.att_live;
    }

    public AttNote getAtt_note() {
        return this.att_note;
    }

    public NoticeInfo getAtt_notice() {
        return this.att_notice;
    }

    public AttTopic getAtt_topic() {
        return this.att_topic;
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public void setAtt_live(LiveParams liveParams) {
        this.att_live = liveParams;
    }

    public void setAtt_note(AttNote attNote) {
        this.att_note = attNote;
    }

    public void setAtt_notice(NoticeInfo noticeInfo) {
        this.att_notice = noticeInfo;
    }

    public void setAtt_topic(AttTopic attTopic) {
        this.att_topic = attTopic;
    }

    public void setAttachmentType(int i11) {
        this.attachmentType = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.attachmentType);
        parcel.writeParcelable(this.att_topic, i11);
        parcel.writeParcelable(this.att_note, i11);
        parcel.writeParcelable(this.att_notice, i11);
        parcel.writeParcelable(this.att_live, i11);
    }

    public static Attachment getAttachmentFromJson(JSONObject jSONObject) {
        Attachment attachment = null;
        try {
            Attachment attachment2 = new Attachment();
            try {
                attachment2.setAttachmentType(jSONObject.optInt("attachmentType"));
                if (jSONObject.has("description")) {
                    attachment2.setAttachmentType(66);
                }
                Gson gson = new Gson();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("att_topic");
                if (jSONObjectOptJSONObject != null) {
                    attachment2.setAtt_topic((AttTopic) gson.m107935r(jSONObjectOptJSONObject.toString(), AttTopic.class));
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("att_note");
                if (jSONObjectOptJSONObject2 != null) {
                    attachment2.setAtt_note((AttNote) gson.m107935r(jSONObjectOptJSONObject2.toString(), AttNote.class));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("att_notice");
                if (jSONObjectOptJSONObject3 != null) {
                    attachment2.setAtt_notice((NoticeInfo) gson.m107935r(jSONObjectOptJSONObject3.toString(), NoticeInfo.class));
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("description");
                if (jSONObjectOptJSONObject4 != null) {
                    attachment2.setAtt_live((LiveParams) gson.m107935r(jSONObjectOptJSONObject4.toString(), LiveParams.class));
                }
                return attachment2;
            } catch (Exception e11) {
                e = e11;
                attachment = attachment2;
                e.printStackTrace();
                return attachment;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }
}
