package p514df;

import com.chaoxing.mobile.chat.ChatCourseInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: df.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32572r {

    /* renamed from: a */
    public ChatCourseInfo f125928a;

    /* renamed from: a */
    public ChatCourseInfo m132475a() {
        return this.f125928a;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ExitCourseChatEvent{info=");
        if (this.f125928a == null) {
            str = "null";
        } else {
            str = "courseid:" + this.f125928a.courseid + " ;classid:" + this.f125928a.classid;
        }
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }

    public C32572r(ChatCourseInfo info) {
        this.f125928a = info;
    }
}
