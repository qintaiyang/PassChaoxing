package p1092xn;

import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xn.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41443n {

    /* renamed from: a */
    public static final String f150717a = "id_record_divider_common";

    /* renamed from: b */
    public static final String f150718b = "id_record_divider_recent";

    /* renamed from: c */
    public static final String f150719c = "id_record_divider_record_recommend";

    /* renamed from: d */
    public static final String f150720d = "id_record_divider_record_group";

    /* renamed from: e */
    public static final String f150721e = "id_record_button_edit";

    /* renamed from: f */
    public static final String f150722f = "id_record_button_more";

    /* renamed from: g */
    public static final String f150723g = "id_record_banner";

    /* renamed from: h */
    public static final String f150724h = "key_record_button_more_common";

    /* renamed from: i */
    public static final String f150725i = "key_record_button_more_recent";

    /* renamed from: a */
    public static ResourceLog m167747a(List<BannerBean> bannerList) {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150723g);
        resourceLog.setParams(bannerList);
        return resourceLog;
    }

    /* renamed from: b */
    public static ResourceLog m167748b() {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150721e);
        return resourceLog;
    }

    /* renamed from: c */
    public static ResourceLog m167749c() {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150722f);
        resourceLog.setKey(f150724h);
        return resourceLog;
    }

    /* renamed from: d */
    public static ResourceLog m167750d() {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150722f);
        resourceLog.setKey(f150725i);
        return resourceLog;
    }

    /* renamed from: e */
    public static ResourceLog m167751e() {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150717a);
        return resourceLog;
    }

    /* renamed from: f */
    public static ResourceLog m167752f(boolean showDivider) {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150720d);
        resourceLog.setParams(Boolean.valueOf(showDivider));
        return resourceLog;
    }

    /* renamed from: g */
    public static ResourceLog m167753g(boolean showDivider) {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150718b);
        resourceLog.setParams(Boolean.valueOf(showDivider));
        return resourceLog;
    }

    /* renamed from: h */
    public static ResourceLog m167754h() {
        ResourceLog resourceLog = new ResourceLog();
        resourceLog.setCataid(f150719c);
        return resourceLog;
    }

    /* renamed from: j */
    public static boolean m167756j(String cataId) {
        return f150723g.equals(cataId);
    }

    /* renamed from: l */
    public static boolean m167758l(String cateId) {
        return f150722f.equals(cateId);
    }

    /* renamed from: m */
    public static boolean m167759m(String cateId) {
        return f150721e.equals(cateId);
    }

    /* renamed from: o */
    public static boolean m167761o(String cateId) {
        return f150717a.equals(cateId);
    }

    /* renamed from: p */
    public static boolean m167762p(String cateId) {
        return f150720d.equals(cateId);
    }

    /* renamed from: q */
    public static boolean m167763q(String cateId) {
        return f150718b.equals(cateId);
    }

    /* renamed from: r */
    public static boolean m167764r(String cateId) {
        return f150719c.equals(cateId);
    }

    /* renamed from: i */
    public static boolean m167755i(ResourceLog resourceLog) {
        return m167756j(resourceLog.getCataid());
    }

    /* renamed from: k */
    public static boolean m167757k(ResourceLog resourceLog) {
        String cataid = resourceLog.getCataid();
        if (!m167759m(cataid) && !m167758l(cataid)) {
            return false;
        }
        return true;
    }

    /* renamed from: n */
    public static boolean m167760n(ResourceLog resourceLog) {
        String cataid = resourceLog.getCataid();
        if (!m167761o(cataid) && !m167763q(cataid) && !m167764r(cataid) && !m167762p(cataid)) {
            return false;
        }
        return true;
    }

    /* renamed from: s */
    public static boolean m167765s(ResourceLog resourceLog) {
        if (!m167760n(resourceLog) && !m167757k(resourceLog)) {
            return true;
        }
        return false;
    }
}
