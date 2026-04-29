package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NextPlayerVideo implements Parcelable {
    public static final Parcelable.Creator<NextPlayerVideo> CREATOR = new C20566a();
    private CourseVideo courseVideo;
    private String msg;
    private int nextvideo;
    private String videoObject;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.NextPlayerVideo$a */
    public class C20566a implements Parcelable.Creator<NextPlayerVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NextPlayerVideo createFromParcel(Parcel in2) {
            return new NextPlayerVideo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NextPlayerVideo[] newArray(int size) {
            return new NextPlayerVideo[size];
        }
    }

    public NextPlayerVideo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NextPlayerVideo(Parcel in2) {
        this.nextvideo = in2.readInt();
        this.msg = in2.readString();
        this.videoObject = in2.readString();
    }

    public CourseVideo getCourseVideo() {
        if (C33960f.m137137m(this.videoObject)) {
            this.courseVideo = C20572d.m81456c(this.videoObject, "");
        }
        return this.courseVideo;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getNextvideo() {
        return this.nextvideo;
    }

    public String getVideoObject() {
        return this.videoObject;
    }

    public void setCourseVideo(CourseVideo courseVideo) {
        this.courseVideo = courseVideo;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setNextvideo(int nextvideo) {
        this.nextvideo = nextvideo;
    }

    public void setVideoObject(String videoObject) {
        this.videoObject = videoObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.nextvideo);
        dest.writeString(this.msg);
        dest.writeString(this.videoObject);
    }
}
