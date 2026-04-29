package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2989d;
import p1017vh.C40749l;
import p1017vh.C40753p;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CREATE_TOPIC")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23051c extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85111k = 1;

    /* renamed from: H */
    public final void m92512H(JSONObject jsonObject) {
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateTopicActivityNew.class);
        String strOptString = jsonObject.optString("chapterId");
        String strOptString2 = jsonObject.optString("bbsid");
        String strOptString3 = jsonObject.optString("courseId");
        String strOptString4 = jsonObject.optString("classId");
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("attachment");
        C2989d.m4505b().m4507c(new MirrorConfig(jsonObject.optString("fid"), jsonObject.optInt("isMirror"), ""), strOptString2);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                arrayList.add(C37914j.m156010b(jSONArrayOptJSONArray.optJSONObject(i11)));
            }
        }
        ForwardParams forwardParams = new ForwardParams();
        forwardParams.setSourceType(17);
        forwardParams.setForwardMode(1);
        forwardParams.setAttachmentList(arrayList);
        Group group = new Group();
        group.setBbsid(strOptString2);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        arrayList2.add(group);
        CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
        courseGroupClassItem.setCourseId(strOptString3);
        if (strOptString4 != null) {
            courseGroupClassItem.setClassId(strOptString4);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("courseGroupClassInfo", courseGroupClassItem);
        bundle.putParcelable("forwardParams", forwardParams);
        bundle.putParcelableArrayList("selectedGroups", arrayList2);
        if (!C26117w.m106867s(strOptString)) {
            ChapterDiscuss chapterDiscuss = new ChapterDiscuss();
            chapterDiscuss.setChapterId(strOptString);
            bundle.putParcelable(CreateTopicActivityNew.f51322m1, chapterDiscuss);
        }
        bundle.putInt("from", C10883e.f36861j);
        intent.putExtra("args", bundle);
        intent.putExtras(bundle);
        this.f84530a.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            if (C26117w.m106867s(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            if (!C26117w.m106867s(jSONObject.optString("attachment"))) {
                m92512H(jSONObject);
                return;
            }
            if (!C26117w.m106867s(jSONObject.optString("courseId"))) {
                m92511G(jSONObject);
                return;
            }
            String strOptString = jSONObject.optString("folderId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CreateTopicActivityNew.f51311b1);
            int iOptInt = jSONObject.optInt("source", 0);
            String strOptString2 = jSONObject.optString("headTitle");
            Group group = (Group) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), Group.class);
            MirrorConfig mirrorConfig = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror"), "");
            if (group != null) {
                C2989d.m4505b().m4507c(mirrorConfig, group.getBbsid());
                C2989d.m4505b().m4507c(mirrorConfig, group.getId());
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
            if (!C26117w.m106867s(strOptString)) {
                TopicFolder topicFolder = new TopicFolder();
                topicFolder.setId(Integer.valueOf(strOptString).intValue());
                bundle.putParcelable("folder", topicFolder);
            }
            bundle.putString("createTopicHeadTitle", strOptString2);
            bundle.putInt("source", iOptInt);
            intent.putExtra("args", bundle);
            this.f84530a.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe
    public void loadTopicListData(C40753p event) {
        if (C26119y.m106919e0(this.f84530a)) {
            return;
        }
        this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
    }

    @Subscribe
    public void postTopicInfo(C40749l event) {
        if (C26119y.m106919e0(this.f84530a)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("topicId", event.f148404a);
            jSONObject.put("uuid", event.f148405b);
            this.f84533d.m106555y("CLIENT_OPEN_CREATE_TOPIC", jSONObject.toString());
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public C23051c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        EventBus.getDefault().register(this);
    }

    /* renamed from: G */
    public final void m92511G(JSONObject jsonObject) {
        C6335d.m22919d().mo22909i("CreateNewTopicJs", "forward2Discuss ...");
        String strOptString = jsonObject.optString("bbsid");
        String strOptString2 = jsonObject.optString("courseId");
        String strOptString3 = jsonObject.optString("classId");
        String strOptString4 = jsonObject.optString("title");
        String strOptString5 = jsonObject.optString("content");
        C2989d.m4505b().m4507c(new MirrorConfig(jsonObject.optString("fid"), jsonObject.optInt("isMirror"), ""), strOptString);
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateTopicActivityNew.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupBBSId", strOptString);
        bundle.putInt("from", C10883e.f36826J);
        bundle.putString("editorDataTitle", Uri.decode(strOptString4));
        bundle.putString("editorDataContent", Uri.decode(strOptString5));
        CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
        courseGroupClassItem.setClassId(strOptString3);
        courseGroupClassItem.setClassBbsid(strOptString);
        courseGroupClassItem.setCourseId(strOptString2);
        bundle.putParcelable("courseGroupClassInfo", courseGroupClassItem);
        intent.putExtra("args", bundle);
        this.f84530a.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        EventBus.getDefault().unregister(this);
        super.destory();
    }
}
