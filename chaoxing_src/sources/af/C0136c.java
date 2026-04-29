package af;

import com.chaoxing.mobile.chat.bean.ChatRecordSearchByAttachmentBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0136c {

    /* renamed from: a */
    public String f410a;

    /* renamed from: b */
    public long f411b;

    /* renamed from: c */
    public long f412c;

    /* renamed from: d */
    public List<ChatRecordSearchByAttachmentBean> f413d = new ArrayList();

    /* renamed from: b */
    public long m664b() {
        return this.f412c;
    }

    /* renamed from: c */
    public String m665c() {
        return this.f410a;
    }

    /* renamed from: d */
    public List<ChatRecordSearchByAttachmentBean> m666d() {
        return this.f413d;
    }

    /* renamed from: e */
    public long m667e() {
        return this.f411b;
    }

    /* renamed from: f */
    public void m668f(long endTime) {
        this.f412c = endTime;
    }

    /* renamed from: g */
    public void m669g(String label) {
        this.f410a = label;
    }

    /* renamed from: h */
    public void m670h(List<ChatRecordSearchByAttachmentBean> list) {
        this.f413d = list;
    }

    /* renamed from: i */
    public void m671i(long startTime) {
        this.f411b = startTime;
    }

    /* renamed from: a */
    public boolean m663a(ChatRecordSearchByAttachmentBean itemBean) {
        long jM32364h = itemBean.m32364h();
        if (jM32364h >= this.f411b && jM32364h < this.f412c) {
            this.f413d.add(itemBean);
            return true;
        }
        return false;
    }
}
