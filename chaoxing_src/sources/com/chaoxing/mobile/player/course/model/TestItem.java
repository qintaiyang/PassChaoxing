package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TestItem implements Parcelable {
    public static final Parcelable.Creator<TestItem> CREATOR = new C20567a();
    public boolean answered;
    public String description;
    public int endTime;
    private int errorBack;
    private int errorBackTime;
    public String errorReportUrl;
    private boolean finished;

    /* renamed from: fp */
    private int f75641fp;
    private int itemType;
    public String memberinfo;
    public List<TestOptionItem> options;
    private int orientation;
    public String questionType;
    public int resourceId;
    public int startTime;
    private String style;
    private int toolbarType;
    private String url;
    public String validationUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum STYLE {
        QUIZ,
        PPT,
        IMG,
        ANNOTATION,
        FACE,
        WEB
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.TestItem$a */
    public class C20567a implements Parcelable.Creator<TestItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TestItem createFromParcel(Parcel source) {
            return new TestItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TestItem[] newArray(int size) {
            return new TestItem[size];
        }
    }

    public TestItem() {
        this.f75641fp = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.description;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public int getErrorBack() {
        return this.errorBack;
    }

    public int getErrorBackTime() {
        return this.errorBackTime;
    }

    public String getErrorReportUrl() {
        return this.errorReportUrl;
    }

    public int getFp() {
        return this.f75641fp;
    }

    public int getItemType() {
        return this.itemType;
    }

    public String getMemberinfo() {
        return this.memberinfo;
    }

    public List<TestOptionItem> getOptions() {
        return this.options;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getQuestionType() {
        return this.questionType;
    }

    public int getResourceId() {
        return this.resourceId;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public String getStyle() {
        return this.style;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public String getValidationUrl() {
        return this.validationUrl;
    }

    public boolean isAnswered() {
        return this.answered;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void setAnswered(boolean answered) {
        this.answered = answered;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setEndTime(int endTime) {
        this.endTime = endTime;
    }

    public void setErrorBack(int errorBack) {
        this.errorBack = errorBack;
    }

    public void setErrorBackTime(int errorBackTime) {
        this.errorBackTime = errorBackTime;
    }

    public void setErrorReportUrl(String errorReportUrl) {
        this.errorReportUrl = errorReportUrl;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void setFp(int fp2) {
        this.f75641fp = fp2;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setMemberinfo(String memberinfo) {
        this.memberinfo = memberinfo;
    }

    public void setOptions(List<TestOptionItem> options) {
        this.options = options;
    }

    public void setOrientation(int orientation) {
        this.orientation = orientation;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setValidationUrl(String validationUrl) {
        this.validationUrl = validationUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.startTime);
        parcel.writeInt(this.resourceId);
        parcel.writeString(this.description);
        parcel.writeString(this.questionType);
        parcel.writeInt(this.endTime);
        parcel.writeString(this.validationUrl);
        parcel.writeByte(this.answered ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.options);
        parcel.writeString(this.errorReportUrl);
        parcel.writeString(this.memberinfo);
        parcel.writeInt(this.errorBack);
        parcel.writeInt(this.errorBackTime);
        parcel.writeString(this.url);
        parcel.writeInt(this.orientation);
        parcel.writeInt(this.toolbarType);
        parcel.writeString(this.style);
        parcel.writeByte(this.finished ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.itemType);
        parcel.writeInt(this.f75641fp);
    }

    public TestItem(Parcel in2) {
        this.f75641fp = -1;
        this.startTime = in2.readInt();
        this.resourceId = in2.readInt();
        this.description = in2.readString();
        this.questionType = in2.readString();
        this.endTime = in2.readInt();
        this.validationUrl = in2.readString();
        this.answered = in2.readByte() != 0;
        this.options = in2.createTypedArrayList(TestOptionItem.CREATOR);
        this.errorReportUrl = in2.readString();
        this.memberinfo = in2.readString();
        this.errorBack = in2.readInt();
        this.errorBackTime = in2.readInt();
        this.url = in2.readString();
        this.orientation = in2.readInt();
        this.toolbarType = in2.readInt();
        this.style = in2.readString();
        this.finished = in2.readByte() != 0;
        this.itemType = in2.readInt();
        this.f75641fp = in2.readInt();
    }
}
