package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AnswerInfoBean implements Parcelable {
    public static final Parcelable.Creator<AnswerInfoBean> CREATOR = new C8563a();
    private String answer;
    private String answerType;
    private List<AnswerItemBean> items;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AnswerItemBean implements Parcelable {
        public static final Parcelable.Creator<AnswerItemBean> CREATOR = new C8562a();
        private String content;

        /* renamed from: id */
        private String f28134id;
        private RobotInfoBean robot;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class RobotInfoBean implements Parcelable {
            public static final Parcelable.Creator<RobotInfoBean> CREATOR = new C8561a();
            private String payload;
            private String scene;
            private String spage;
            private String subject;
            private String type;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.chat.bean.AnswerInfoBean$AnswerItemBean$RobotInfoBean$a */
            public class C8561a implements Parcelable.Creator<RobotInfoBean> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public RobotInfoBean createFromParcel(Parcel in2) {
                    return new RobotInfoBean(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public RobotInfoBean[] newArray(int size) {
                    return new RobotInfoBean[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String getPayload() {
                return this.payload;
            }

            public String getScene() {
                return this.scene;
            }

            public String getSpage() {
                return this.spage;
            }

            public String getSubject() {
                return this.subject;
            }

            public String getType() {
                return this.type;
            }

            public String toString() {
                return "{payload:'" + this.payload + "', scene:'" + this.scene + "', spage:'" + this.spage + "', subject:'" + this.subject + "', type:'" + this.type + "'}";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.payload);
                dest.writeString(this.scene);
                dest.writeString(this.spage);
                dest.writeString(this.subject);
                dest.writeString(this.type);
            }

            public RobotInfoBean(Parcel in2) {
                this.payload = in2.readString();
                this.scene = in2.readString();
                this.spage = in2.readString();
                this.subject = in2.readString();
                this.type = in2.readString();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.bean.AnswerInfoBean$AnswerItemBean$a */
        public class C8562a implements Parcelable.Creator<AnswerItemBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AnswerItemBean createFromParcel(Parcel in2) {
                return new AnswerItemBean(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AnswerItemBean[] newArray(int size) {
                return new AnswerItemBean[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getContent() {
            return this.content;
        }

        public String getId() {
            return this.f28134id;
        }

        public RobotInfoBean getRobot() {
            return this.robot;
        }

        public String getUrl() {
            return this.url;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setId(String id2) {
            this.f28134id = id2;
        }

        public void setRobot(RobotInfoBean robot) {
            this.robot = robot;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String toString() {
            return "{content:'" + this.content + "', id:'" + this.f28134id + "', robot:" + this.robot.toString() + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.content);
            dest.writeString(this.f28134id);
            dest.writeString(this.url);
        }

        public AnswerItemBean(Parcel in2) {
            this.content = in2.readString();
            this.f28134id = in2.readString();
            this.url = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.AnswerInfoBean$a */
    public class C8563a implements Parcelable.Creator<AnswerInfoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnswerInfoBean createFromParcel(Parcel in2) {
            return new AnswerInfoBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnswerInfoBean[] newArray(int size) {
            return new AnswerInfoBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnswer() {
        return this.answer;
    }

    public String getAnswerType() {
        return this.answerType;
    }

    public List<AnswerItemBean> getItems() {
        return this.items;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setAnswerType(String answerType) {
        this.answerType = answerType;
    }

    public void setItems(List<AnswerItemBean> items) {
        this.items = items;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.answer);
        dest.writeString(this.answerType);
    }

    public AnswerInfoBean(Parcel in2) {
        this.answer = in2.readString();
        this.answerType = in2.readString();
    }
}
