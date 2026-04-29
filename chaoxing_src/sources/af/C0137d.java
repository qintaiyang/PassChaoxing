package af;

import com.chaoxing.mobile.chat.bean.ChatRecordSearchByPicItemBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0137d {

    /* renamed from: a */
    public String f414a;

    /* renamed from: b */
    public long f415b;

    /* renamed from: c */
    public long f416c;

    /* renamed from: d */
    public List<ChatRecordSearchByPicItemBean> f417d = new ArrayList();

    /* renamed from: b */
    public long m673b() {
        return this.f416c;
    }

    /* renamed from: c */
    public String m674c() {
        return this.f414a;
    }

    /* renamed from: d */
    public List<ChatRecordSearchByPicItemBean> m675d() {
        return this.f417d;
    }

    /* renamed from: e */
    public long m676e() {
        return this.f415b;
    }

    /* renamed from: f */
    public void m677f(long endTime) {
        this.f416c = endTime;
    }

    /* renamed from: g */
    public void m678g(String label) {
        this.f414a = label;
    }

    /* renamed from: h */
    public void m679h(List<ChatRecordSearchByPicItemBean> list) {
        this.f417d = list;
    }

    /* renamed from: i */
    public void m680i(long startTime) {
        this.f415b = startTime;
    }

    /* renamed from: a */
    public boolean m672a(ChatRecordSearchByPicItemBean itemBean) {
        long jM32379h = itemBean.m32379h();
        if (jM32379h >= this.f415b && jM32379h < this.f416c) {
            this.f417d.add(itemBean);
            return true;
        }
        return false;
    }
}
