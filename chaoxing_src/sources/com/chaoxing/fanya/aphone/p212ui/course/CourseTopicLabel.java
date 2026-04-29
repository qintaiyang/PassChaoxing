package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.branch.TopicList;
import com.fanzhou.util.C26117w;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseTopicLabel extends LinearLayout {

    /* renamed from: a */
    public View f22475a;

    /* renamed from: b */
    public View f22476b;

    /* renamed from: c */
    public TextView f22477c;

    /* renamed from: d */
    public TextView f22478d;

    /* renamed from: e */
    public TextView f22479e;

    /* renamed from: f */
    public TextView f22480f;

    /* renamed from: g */
    public InterfaceC7099b f22481g;

    /* renamed from: h */
    public RoundedImageView f22482h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class GroupRecentData implements Parcelable {
        public static final Parcelable.Creator<GroupRecentData> CREATOR = new C7097a();
        public int count;
        public LastTopic lastTopic;
        public int newcount;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class LastTopic implements Parcelable {
            public static final Parcelable.Creator<LastTopic> CREATOR = new C7096a();
            public String createrName;
            public String createrPuid;
            public String topicContent;
            public String topicTitle;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseTopicLabel$GroupRecentData$LastTopic$a */
            public class C7096a implements Parcelable.Creator<LastTopic> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public LastTopic createFromParcel(Parcel in2) {
                    return new LastTopic(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public LastTopic[] newArray(int size) {
                    return new LastTopic[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.createrPuid);
                dest.writeString(this.topicContent);
                dest.writeString(this.topicTitle);
                dest.writeString(this.createrName);
            }

            public LastTopic(Parcel in2) {
                this.createrPuid = in2.readString();
                this.topicContent = in2.readString();
                this.topicTitle = in2.readString();
                this.createrName = in2.readString();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseTopicLabel$GroupRecentData$a */
        public class C7097a implements Parcelable.Creator<GroupRecentData> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public GroupRecentData createFromParcel(Parcel in2) {
                return new GroupRecentData(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public GroupRecentData[] newArray(int size) {
                return new GroupRecentData[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.count);
            dest.writeInt(this.newcount);
            dest.writeParcelable(this.lastTopic, flags);
        }

        public GroupRecentData(Parcel in2) {
            this.count = in2.readInt();
            this.newcount = in2.readInt();
            this.lastTopic = (LastTopic) in2.readParcelable(LastTopic.class.getClassLoader());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseTopicLabel$a */
    public class ViewOnClickListenerC7098a implements View.OnClickListener {
        public ViewOnClickListenerC7098a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseTopicLabel.this.f22481g != null) {
                CourseTopicLabel.this.f22481g.mo26262a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseTopicLabel$b */
    public interface InterfaceC7099b {
        /* renamed from: a */
        void mo26262a();
    }

    public CourseTopicLabel(Context context) {
        this(context, null);
    }

    public CourseTopicLabel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m26253b() {
        this.f22476b.setVisibility(8);
    }

    /* renamed from: d */
    public void m26255d() {
        this.f22476b.setVisibility(0);
    }

    /* renamed from: e */
    public void m26256e(GroupRecentData data) {
        String str;
        if (data.newcount > 0) {
            str = "[" + data.newcount + "条新话题]";
        } else {
            str = "";
        }
        if (C26117w.m106865q(str)) {
            this.f22478d.setVisibility(8);
            this.f22478d.setText("");
        } else {
            this.f22478d.setVisibility(0);
            this.f22478d.setText(str);
        }
        if (data.count > 0) {
            this.f22480f.setText("");
            this.f22479e.setVisibility(8);
        } else {
            this.f22479e.setVisibility(8);
            this.f22480f.setText("");
        }
        GroupRecentData.LastTopic lastTopic = data.lastTopic;
        if (lastTopic != null) {
            if (C26117w.m106865q(lastTopic.topicTitle)) {
                this.f22479e.setVisibility(8);
                this.f22479e.setText("");
                return;
            }
            String str2 = lastTopic.createrName;
            if (C26117w.m106867s(str2)) {
                this.f22479e.setText(lastTopic.topicTitle);
            } else {
                this.f22479e.setText(str2 + Constants.COLON_SEPARATOR + lastTopic.topicTitle);
            }
            this.f22479e.setVisibility(0);
        }
    }

    /* renamed from: f */
    public void m26257f(TopicList topicList) {
        if (topicList == null) {
            this.f22479e.setVisibility(8);
            return;
        }
        this.f22479e.setVisibility(0);
        if (topicList.getList() == null || topicList.getList().isEmpty() || topicList.getList().get(0) == null) {
            return;
        }
        String title = topicList.getList().get(0).getTitle();
        if (C26117w.m106865q(title)) {
            title = topicList.getList().get(0).getContent();
        }
        if (C26117w.m106865q(title)) {
            this.f22479e.setVisibility(8);
        } else {
            this.f22479e.setText(title);
            this.f22479e.setVisibility(0);
        }
    }

    public void setLogo(int resId) {
        this.f22482h.setImageResource(resId);
    }

    public void setOnClickListener(InterfaceC7099b onClickListener) {
        this.f22481g = onClickListener;
    }

    public void setTvLabel(String label) {
        this.f22477c.setText(label);
    }

    public CourseTopicLabel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26254c();
    }

    /* renamed from: c */
    public final void m26254c() {
        this.f22475a = View.inflate(getContext(), C8207R.layout.student_topic_label, this);
        this.f22476b = findViewById(C8207R.id.rootView);
        this.f22477c = (TextView) findViewById(C8207R.id.tv_label);
        this.f22478d = (TextView) findViewById(C8207R.id.tv_class_new_topic);
        TextView textView = (TextView) findViewById(C8207R.id.tv_content);
        this.f22479e = textView;
        textView.setVisibility(8);
        this.f22480f = (TextView) findViewById(C8207R.id.tv_count);
        this.f22475a.setOnClickListener(new ViewOnClickListenerC7098a());
        this.f22482h = (RoundedImageView) findViewById(C8207R.id.iv_left);
    }
}
