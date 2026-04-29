package bi;

import android.text.TextUtils;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.bean.ReportLink;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2981f {

    /* renamed from: d */
    public static C2981f f3167d = new C2981f();

    /* renamed from: a */
    public LinkedHashMap<String, ReportLink> f3168a = new LinkedHashMap<>();

    /* renamed from: b */
    public String f3169b = "";

    /* renamed from: c */
    public ReportLink f3170c;

    /* renamed from: a */
    public void m4423a(String currentAdrr, HashMap<String, String> param, String id2, int pageType, String fromAddr) {
        m4424b(currentAdrr, param, id2, pageType, fromAddr, true);
    }

    /* renamed from: c */
    public void m4425c() {
        this.f3170c = null;
        this.f3169b = "";
        this.f3168a.clear();
    }

    /* renamed from: h */
    public void m4429h(String currentAdrr) {
        this.f3170c = null;
        this.f3168a.remove(currentAdrr);
    }

    /* renamed from: e */
    public static C2981f m4422e() {
        return f3167d;
    }

    /* renamed from: b */
    public void m4424b(String currentAdrr, HashMap<String, String> param, String id2, int pageType, String fromAddr, boolean clearNext) {
        if (clearNext) {
            this.f3170c = null;
        }
        if (TextUtils.isEmpty(currentAdrr)) {
            return;
        }
        this.f3169b = currentAdrr;
        if (this.f3168a.containsKey(currentAdrr)) {
            this.f3168a.remove(currentAdrr);
        }
        this.f3168a.put(currentAdrr, new ReportLink(currentAdrr, param, id2, pageType, fromAddr));
    }

    /* renamed from: g */
    public void m4428g(String id2, int pageType, String fromAddr) {
        this.f3170c = new ReportLink("", null, id2, pageType, fromAddr);
    }

    /* renamed from: i */
    public void m4430i(String currentAdrr, String id2) {
        ReportLink reportLink = this.f3170c;
        if (reportLink != null) {
            if (!TextUtils.equals(reportLink.f46951id, id2)) {
                this.f3170c = null;
                return;
            }
            this.f3170c.setContextAddr(currentAdrr);
            if (this.f3168a.containsKey(currentAdrr)) {
                this.f3168a.remove(currentAdrr);
            }
            this.f3168a.put(currentAdrr, this.f3170c);
        }
    }

    /* renamed from: d */
    public String m4426d(CloudDiskFile1 cloudDiskFile1) {
        String resid = cloudDiskFile1.getResid();
        if (TextUtils.isEmpty(resid)) {
            return cloudDiskFile1.getObjectId();
        }
        return resid;
    }

    /* renamed from: f */
    public HashMap<String, String> m4427f(String currentAdrr) {
        if (TextUtils.isEmpty(currentAdrr)) {
            return null;
        }
        while (!TextUtils.isEmpty(currentAdrr) && this.f3168a.containsKey(currentAdrr)) {
            ReportLink reportLink = this.f3168a.get(currentAdrr);
            if (reportLink != null && reportLink.getParam() != null) {
                return reportLink.getParam();
            }
            if (reportLink != null && (reportLink.getPageType() == 1 || reportLink.getPageType() == 2 || reportLink.getPageType() == 3 || reportLink.getPageType() == 4)) {
                return reportLink.getParam();
            }
            currentAdrr = reportLink.fromAddr;
        }
        return null;
    }
}
