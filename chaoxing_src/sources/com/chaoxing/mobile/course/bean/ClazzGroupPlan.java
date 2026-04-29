package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzGroupPlan implements Parcelable {
    public static final Parcelable.Creator<ClazzGroupPlan> CREATOR = new C11520a();
    private String cancelDefaultPlan;
    private String copyGroupPlan;
    private String defaultPlan;
    private String deleteGroupPlan;
    private String groupPlanId;
    private String groupPlanName;
    private String renameGroupPlan;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.ClazzGroupPlan$a */
    public class C11520a implements Parcelable.Creator<ClazzGroupPlan> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClazzGroupPlan createFromParcel(Parcel in2) {
            return new ClazzGroupPlan(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClazzGroupPlan[] newArray(int size) {
            return new ClazzGroupPlan[size];
        }
    }

    public ClazzGroupPlan() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof ClazzGroupPlan)) {
            return false;
        }
        ClazzGroupPlan clazzGroupPlan = (ClazzGroupPlan) o11;
        return Objects.equals(this.copyGroupPlan, clazzGroupPlan.copyGroupPlan) && Objects.equals(this.cancelDefaultPlan, clazzGroupPlan.cancelDefaultPlan) && Objects.equals(this.deleteGroupPlan, clazzGroupPlan.deleteGroupPlan) && Objects.equals(this.groupPlanName, clazzGroupPlan.groupPlanName) && Objects.equals(this.groupPlanId, clazzGroupPlan.groupPlanId) && Objects.equals(this.defaultPlan, clazzGroupPlan.defaultPlan) && Objects.equals(this.renameGroupPlan, clazzGroupPlan.renameGroupPlan);
    }

    public ClazzGroupPlan(Parcel in2) {
        this.copyGroupPlan = in2.readString();
        this.cancelDefaultPlan = in2.readString();
        this.deleteGroupPlan = in2.readString();
        this.groupPlanName = in2.readString();
        this.groupPlanId = in2.readString();
        this.defaultPlan = in2.readString();
        this.renameGroupPlan = in2.readString();
    }

    public String getCancelDefaultPlan() {
        return this.cancelDefaultPlan;
    }

    public String getCopyGroupPlan() {
        return this.copyGroupPlan;
    }

    public String getDefaultPlan() {
        return this.defaultPlan;
    }

    public String getDeleteGroupPlan() {
        return this.deleteGroupPlan;
    }

    public String getGroupPlanId() {
        return this.groupPlanId;
    }

    public String getGroupPlanName() {
        return this.groupPlanName;
    }

    public String getRenameGroupPlan() {
        return this.renameGroupPlan;
    }

    public int hashCode() {
        return Objects.hash(this.copyGroupPlan, this.cancelDefaultPlan, this.deleteGroupPlan, this.groupPlanName, this.groupPlanId, this.defaultPlan, this.renameGroupPlan);
    }

    public void setCancelDefaultPlan(String cancelDefaultPlan) {
        this.cancelDefaultPlan = cancelDefaultPlan;
    }

    public void setCopyGroupPlan(String copyGroupPlan) {
        this.copyGroupPlan = copyGroupPlan;
    }

    public void setDefaultPlan(String defaultPlan) {
        this.defaultPlan = defaultPlan;
    }

    public void setDeleteGroupPlan(String deleteGroupPlan) {
        this.deleteGroupPlan = deleteGroupPlan;
    }

    public void setGroupPlanId(String groupPlanId) {
        this.groupPlanId = groupPlanId;
    }

    public void setGroupPlanName(String groupPlanName) {
        this.groupPlanName = groupPlanName;
    }

    public void setRenameGroupPlan(String renameGroupPlan) {
        this.renameGroupPlan = renameGroupPlan;
    }

    public String toString() {
        return "ClazzGroupPlan{copyGroupPlan='" + this.copyGroupPlan + "', cancelDefaultPlan='" + this.cancelDefaultPlan + "', deleteGroupPlan='" + this.deleteGroupPlan + "', groupPlanName='" + this.groupPlanName + "', groupPlanId='" + this.groupPlanId + "', defaultPlan='" + this.defaultPlan + "', renameGroupPlan='" + this.renameGroupPlan + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.copyGroupPlan);
        dest.writeString(this.cancelDefaultPlan);
        dest.writeString(this.deleteGroupPlan);
        dest.writeString(this.groupPlanName);
        dest.writeString(this.groupPlanId);
        dest.writeString(this.defaultPlan);
        dest.writeString(this.renameGroupPlan);
    }
}
