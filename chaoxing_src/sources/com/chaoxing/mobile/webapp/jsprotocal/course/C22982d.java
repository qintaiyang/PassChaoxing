package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rklive.C21704d;
import com.chaoxing.mobile.rklive.C21707e;
import com.chaoxing.mobile.rklive.C21760v1;
import com.chaoxing.mobile.rklive.RkChapterEntity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CLASSICAL_COURSE_DOWNLOADED")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22982d extends AbstractC22898a {

    /* renamed from: k */
    public Activity f84844k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        String str;
        if (this.f84533d == null) {
            return;
        }
        try {
            List<RkChapterEntity> listM85985m = C21704d.m85979l(this.f84844k).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + new JSONObject(value).getInt("courseId") + " and " + C21760v1.f80272n + "=2");
            StringBuilder sb2 = new StringBuilder();
            if (listM85985m != null && listM85985m.size() > 0) {
                Iterator<RkChapterEntity> it = listM85985m.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().getId());
                    sb2.append(",");
                }
            }
            if (sb2.length() > 0) {
                str = "{\"chapterId\":[" + sb2.substring(0, sb2.length() - 1) + "]}";
            } else {
                str = "{\"chapterId\":[]}";
            }
            this.f84533d.m106555y(this.f84532c, str);
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
    }

    public C22982d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84844k = activity;
        this.f84532c = "CLIENT_CLASSICAL_COURSE_DOWNLOADED";
    }
}
