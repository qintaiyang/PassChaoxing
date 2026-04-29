package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import hk.C33666o;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ExtendParam implements Parcelable {
    public static final Parcelable.Creator<ExtendParam> CREATOR = new C19026a();
    private String cparams;
    private int nonRecCanReadAttachment;
    private int showComments;
    private int showRead;
    private int visible;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ExtendParam$a */
    public class C19026a implements Parcelable.Creator<ExtendParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExtendParam createFromParcel(Parcel source) {
            return new ExtendParam(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtendParam[] newArray(int size) {
            return new ExtendParam[size];
        }
    }

    public ExtendParam() {
        this.visible = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCourseId() {
        JSONObject jSONObjectOptJSONObject;
        if (C33960f.m137127c(this.cparams)) {
            return "";
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(this.cparams).optJSONObject("funConfig");
            if (jSONObjectOptJSONObject2.optInt(CreateCourseActivity.f78417G) == 1 && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("content")) != null && jSONObjectOptJSONObject.has("courseId")) {
                return jSONObjectOptJSONObject.optString("courseId");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "";
    }

    public String getCparams() {
        return this.cparams;
    }

    public int getNonRecCanReadAttachment() {
        return this.nonRecCanReadAttachment;
    }

    public int getRawType() {
        if (C33960f.m137127c(this.cparams)) {
            return 0;
        }
        try {
            return new JSONObject(this.cparams).optInt(C33666o.f128693a0, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public int getShowComments() {
        return this.showComments;
    }

    public int getShowRead() {
        return this.showRead;
    }

    public int getVisible() {
        return this.visible;
    }

    public void setCparams(String cparams) {
        this.cparams = cparams;
    }

    public void setNonRecCanReadAttachment(int nonRecCanReadAttachment) {
        this.nonRecCanReadAttachment = nonRecCanReadAttachment;
    }

    public void setShowComments(int showComments) {
        this.showComments = showComments;
    }

    public void setShowRead(int showRead) {
        this.showRead = showRead;
    }

    public void setVisible(int visible) {
        this.visible = visible;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showRead);
        dest.writeString(this.cparams);
        dest.writeInt(this.showComments);
        dest.writeInt(this.nonRecCanReadAttachment);
        dest.writeInt(this.visible);
    }

    public ExtendParam(Parcel in2) {
        this.visible = 0;
        this.showRead = in2.readInt();
        this.cparams = in2.readString();
        this.showComments = in2.readInt();
        this.nonRecCanReadAttachment = in2.readInt();
        this.visible = in2.readInt();
    }
}
