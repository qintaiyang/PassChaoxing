package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.IaskInfo;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.PushClientConstants;
import org.json.JSONObject;
import p047bk.C2989d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_TOPIC")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23068t extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85144k = 65433;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.t$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23068t.this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: H */
    public final CourseGroupClassItem m92547H(JSONObject jo2) {
        JSONObject jSONObjectOptJSONObject = jo2.optJSONObject("classInfo");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
        courseGroupClassItem.setClassId(jSONObjectOptJSONObject.optString("classId"));
        courseGroupClassItem.setChatId(jSONObjectOptJSONObject.optString("classChatid"));
        courseGroupClassItem.setClassBbsid(jSONObjectOptJSONObject.optString("classBbsid"));
        courseGroupClassItem.setCourseId(jSONObjectOptJSONObject.optString("courseId"));
        int i11 = 0;
        int iOptInt = jSONObjectOptJSONObject.optInt("role", 0);
        if (iOptInt != 4 && iOptInt != 0) {
            i11 = iOptInt;
        }
        courseGroupClassItem.setRule(i11);
        courseGroupClassItem.setName(jSONObjectOptJSONObject.optString(PushClientConstants.TAG_CLASS_NAME));
        courseGroupClassItem.setbName(jSONObjectOptJSONObject.optString(PushClientConstants.TAG_CLASS_NAME));
        return courseGroupClassItem;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        IaskInfo iaskInfo;
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("GroupId");
            String strOptString2 = jSONObject.optString("Groupbbsid");
            long jOptLong = jSONObject.optLong("TopicId");
            int iOptInt = jSONObject.optInt("source");
            MirrorConfig mirrorConfig = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror"), "");
            C2989d.m4505b().m4507c(mirrorConfig, strOptString2);
            C2989d.m4505b().m4507c(mirrorConfig, strOptString);
            String strOptString3 = jSONObject.optString("GroupName");
            String strOptString4 = jSONObject.optString("tipMsg");
            String strOptString5 = jSONObject.optString("replyPlaceholder");
            String strOptString6 = jSONObject.optString("headTitle");
            if (iOptInt == 4) {
                iaskInfo = new IaskInfo();
                iaskInfo.setTitleName(strOptString3);
                iaskInfo.setTipMsg(strOptString4);
                iaskInfo.setReplyPlaceholder(strOptString5);
                iaskInfo.setHeadTitle(strOptString6);
            } else {
                iaskInfo = null;
            }
            String strOptString7 = jSONObject.optString("uuid");
            Topic topic = new Topic();
            topic.setId(jOptLong);
            Group group = new Group();
            group.setId(strOptString);
            group.setBbsid(strOptString2);
            TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 4);
            if (iOptInt == 2) {
                topicArgsBean.setFrom(8);
            }
            C14108f0.m54197h().m54217p(m91909j(), topicArgsBean);
            Intent intent = new Intent(this.f84530a, (Class<?>) TopicBodyActivity.class);
            Bundle bundle = new Bundle();
            if (iOptInt == 2) {
                bundle.putInt("from", 8);
            } else if (iOptInt != 1 && iOptInt == 100) {
                bundle.putInt("from", 2);
                CourseGroupClassItem courseGroupClassItemM92547H = m92547H(jSONObject);
                if (courseGroupClassItemM92547H != null) {
                    bundle.putParcelable("courseGroupClassInfo", courseGroupClassItemM92547H);
                }
            } else {
                bundle.putInt("from", 4);
            }
            bundle.putString("groupId", strOptString);
            bundle.putString("groupBBSId", strOptString2);
            bundle.putLong("topicId", jOptLong);
            if (!TextUtils.isEmpty(strOptString7)) {
                bundle.putString("uuid", strOptString7);
            }
            if (iaskInfo != null) {
                bundle.putParcelable("iaskBean", iaskInfo);
            }
            intent.putExtra("args", bundle);
            m91910k().startActivityForResult(intent, 65433);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23068t(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 65433 && data != null && data.getBooleanExtra("canRefresh", false)) {
            new Handler().postDelayed(new a(), 350L);
        }
    }
}
