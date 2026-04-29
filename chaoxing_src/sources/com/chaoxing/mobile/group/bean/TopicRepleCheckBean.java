package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRepleCheckBean implements Parcelable {
    public static final Parcelable.Creator<TopicRepleCheckBean> CREATOR = new C13725a();
    private C13726b bbsInvitation;
    private String circleName;
    private String content;
    private String pic;
    private String title;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.TopicRepleCheckBean$a */
    public class C13725a implements Parcelable.Creator<TopicRepleCheckBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicRepleCheckBean createFromParcel(Parcel source) {
            return new TopicRepleCheckBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicRepleCheckBean[] newArray(int size) {
            return new TopicRepleCheckBean[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.TopicRepleCheckBean$b */
    public class C13726b {

        /* renamed from: a */
        public String f46953a;

        /* renamed from: b */
        public String f46954b;

        /* renamed from: c */
        public String f46955c;

        /* renamed from: d */
        public String f46956d;

        /* renamed from: e */
        public long f46957e;

        /* renamed from: f */
        public long f46958f;

        public C13726b() {
        }

        /* renamed from: a */
        public String m52691a() {
            return this.f46953a;
        }

        /* renamed from: b */
        public String m52692b() {
            return this.f46954b;
        }

        /* renamed from: c */
        public String m52693c() {
            return this.f46955c;
        }

        /* renamed from: d */
        public String m52694d() {
            return this.f46956d;
        }

        /* renamed from: e */
        public long m52695e() {
            return this.f46957e;
        }

        /* renamed from: f */
        public long m52696f() {
            return this.f46958f;
        }
    }

    public TopicRepleCheckBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicRepleCheckBean(Parcel in2) {
        this.bbsInvitation = (C13726b) in2.readParcelable(C13726b.class.getClassLoader());
        this.circleName = in2.readString();
        this.pic = in2.readString();
        this.title = in2.readString();
        this.uuid = in2.readString();
        this.content = in2.readString();
    }

    public C13726b getBbsInvitation() {
        return this.bbsInvitation;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public String getContent() {
        return this.content;
    }

    public String getPic() {
        return this.pic;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void readFromParcel(Parcel source) {
        this.bbsInvitation = (C13726b) source.readParcelable(C13726b.class.getClassLoader());
        this.circleName = source.readString();
        this.pic = source.readString();
        this.title = source.readString();
        this.uuid = source.readString();
        this.content = source.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable((Parcelable) this.bbsInvitation, flags);
        dest.writeString(this.circleName);
        dest.writeString(this.pic);
        dest.writeString(this.title);
        dest.writeString(this.uuid);
        dest.writeString(this.content);
    }
}
