package com.chaoxing.facedetection;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceLog implements Parcelable {
    public static final Parcelable.Creator<FaceLog> CREATOR = new C6867a();
    private int a_eye;
    private transient String a_img;
    private String a_objectId;
    private float a_score;
    private transient int actionStartState;
    private transient long end_time;
    private String f_extra;
    private transient boolean isLive;
    private transient String path;
    private int ret;
    private transient String s_img;
    private String s_objectId;
    private float s_score;
    private transient long start_time;
    private transient String states;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.FaceLog$a */
    public class C6867a implements Parcelable.Creator<FaceLog> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceLog createFromParcel(Parcel parcel) {
            return new FaceLog(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceLog[] newArray(int i11) {
            return new FaceLog[i11];
        }
    }

    public FaceLog() {
        this.ret = -1;
        this.s_score = -1.0f;
        this.a_score = -1.0f;
        this.a_eye = -1;
        this.s_img = "";
        this.a_img = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void reset() {
        this.ret = -1;
        this.s_score = -1.0f;
        this.a_score = -1.0f;
        this.a_eye = -1;
        this.s_img = "";
        this.a_img = "";
        this.isLive = false;
        this.actionStartState = 0;
        this.path = "";
        this.start_time = 0L;
        this.end_time = 0L;
        this.f_extra = "";
    }

    public int getA_eye() {
        return this.a_eye;
    }

    public String getA_img() {
        return this.a_img;
    }

    public String getA_objectId() {
        return this.a_objectId;
    }

    public float getA_score() {
        return this.a_score;
    }

    public int getActionStartState() {
        return this.actionStartState;
    }

    public long getEnd_time() {
        return this.end_time;
    }

    public String getF_extra() {
        return this.f_extra;
    }

    public String getPath() {
        return this.path;
    }

    public int getRet() {
        return this.ret;
    }

    public String getS_img() {
        return this.s_img;
    }

    public String getS_objectId() {
        return this.s_objectId;
    }

    public float getS_score() {
        return this.s_score;
    }

    public long getStart_time() {
        return this.start_time;
    }

    public String getStates() {
        return this.states;
    }

    public boolean isLive() {
        return this.isLive;
    }

    public FaceLog renew() {
        FaceLog faceLog = new FaceLog();
        faceLog.setRet(this.ret);
        faceLog.setS_score(this.s_score);
        faceLog.setS_img(this.s_img);
        faceLog.setA_score(this.a_score);
        faceLog.setA_eye(this.a_eye);
        faceLog.setA_img(this.a_img);
        faceLog.setLive(this.isLive);
        faceLog.setPath(this.path);
        faceLog.setF_extra(this.f_extra);
        return faceLog;
    }

    public void setA_eye(int i11) {
        this.a_eye = i11;
    }

    public void setA_img(String str) {
        this.a_img = str;
    }

    public void setA_objectId(String str) {
        this.a_objectId = str;
    }

    public void setA_score(float f11) {
        this.a_score = f11;
    }

    public void setActionStartState(int i11) {
        this.actionStartState = i11;
    }

    public void setEnd_time(long j11) {
        this.end_time = j11;
    }

    public void setF_extra(String str) {
        this.f_extra = str;
    }

    public void setLive(boolean z11) {
        this.isLive = z11;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setRet(int i11) {
        this.ret = i11;
    }

    public void setS_img(String str) {
        this.s_img = str;
    }

    public void setS_objectId(String str) {
        this.s_objectId = str;
    }

    public void setS_score(float f11) {
        this.s_score = f11;
    }

    public void setStart_time(long j11) {
        this.start_time = j11;
    }

    public void setStates(String str) {
        this.states = str;
    }

    public String toString() {
        return "FaceLog{ret=" + this.ret + ", s_score=" + this.s_score + ", s_objectId='" + this.s_objectId + "', a_score=" + this.a_score + ", a_eye=" + this.a_eye + ", a_objectId='" + this.a_objectId + "', f_extra='" + this.f_extra + "', s_img='" + this.s_img + "', a_img='" + this.a_img + "', isLive=" + this.isLive + ", actionStartState=" + this.actionStartState + ", path='" + this.path + "', start_time=" + this.start_time + ", end_time=" + this.end_time + ", states='" + this.states + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.ret);
        parcel.writeFloat(this.s_score);
        parcel.writeString(this.s_objectId);
        parcel.writeFloat(this.a_score);
        parcel.writeInt(this.a_eye);
        parcel.writeString(this.a_objectId);
        parcel.writeString(this.f_extra);
    }

    public FaceLog(Parcel parcel) {
        this.ret = -1;
        this.s_score = -1.0f;
        this.a_score = -1.0f;
        this.a_eye = -1;
        this.s_img = "";
        this.a_img = "";
        this.ret = parcel.readInt();
        this.s_score = parcel.readFloat();
        this.s_objectId = parcel.readString();
        this.a_score = parcel.readFloat();
        this.a_eye = parcel.readInt();
        this.a_objectId = parcel.readString();
        this.f_extra = parcel.readString();
    }
}
