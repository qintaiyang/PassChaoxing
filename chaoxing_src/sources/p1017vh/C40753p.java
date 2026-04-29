package p1017vh;

import com.chaoxing.mobile.group.Topic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vh.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40753p {

    /* renamed from: f */
    public static final String f148407f = "all";

    /* renamed from: g */
    public static final String f148408g = "topic_and_folder";

    /* renamed from: h */
    public static final String f148409h = "topic_list";

    /* renamed from: i */
    public static final String f148410i = "recycle_list";

    /* renamed from: j */
    public static final String f148411j = "Topic_check_list";

    /* renamed from: a */
    public String f148412a;

    /* renamed from: b */
    public int f148413b;

    /* renamed from: c */
    public int f148414c;

    /* renamed from: d */
    public Topic f148415d;

    /* renamed from: e */
    public String f148416e;

    public C40753p() {
        this.f148412a = "all";
        this.f148413b = 0;
        this.f148414c = 0;
        this.f148416e = "-1";
    }

    /* renamed from: a */
    public String m165598a() {
        return this.f148412a;
    }

    /* renamed from: b */
    public String m165599b() {
        return this.f148416e;
    }

    /* renamed from: c */
    public int m165600c() {
        return this.f148414c;
    }

    /* renamed from: d */
    public Topic m165601d() {
        return this.f148415d;
    }

    /* renamed from: e */
    public int m165602e() {
        return this.f148413b;
    }

    /* renamed from: f */
    public void m165603f(String aid) {
        this.f148412a = aid;
    }

    /* renamed from: g */
    public void m165604g(String pLabelId) {
        this.f148416e = pLabelId;
    }

    /* renamed from: h */
    public void m165605h(int pRecycleCount) {
        this.f148414c = pRecycleCount;
    }

    /* renamed from: i */
    public void m165606i(Topic pTopic) {
        this.f148415d = pTopic;
    }

    /* renamed from: j */
    public void m165607j(int topicSort) {
        this.f148413b = topicSort;
    }

    public C40753p(String aid) {
        this.f148413b = 0;
        this.f148414c = 0;
        this.f148416e = "-1";
        this.f148412a = aid;
    }

    public C40753p(String aid, int tSort) {
        this.f148414c = 0;
        this.f148416e = "-1";
        this.f148412a = aid;
        this.f148413b = tSort;
    }

    public C40753p(String aid, int tSort, int pRecycleCount) {
        this.f148416e = "-1";
        this.f148412a = aid;
        this.f148413b = tSort;
        this.f148414c = pRecycleCount;
    }

    public C40753p(Topic pTopic, String aid) {
        this.f148413b = 0;
        this.f148414c = 0;
        this.f148416e = "-1";
        this.f148415d = pTopic;
        this.f148412a = aid;
    }
}
