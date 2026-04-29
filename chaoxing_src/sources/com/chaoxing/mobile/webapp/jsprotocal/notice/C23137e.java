package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_SEND_NOTICE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23137e extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        JSONObject jSONObject;
        int iOptInt;
        int i11;
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateNoticeEditorActivity.class);
        try {
            jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("cparams");
            iOptInt = jSONObject.optInt("showType");
            intent.putExtra(Constants.KEY_SEND_TYPE, jSONObject.optInt(Constants.KEY_SEND_TYPE));
            intent.putExtra("cparams", strOptString);
        } catch (Exception e11) {
            e = e11;
        }
        if (iOptInt == 1) {
            Intent intent2 = new Intent(this.f84530a, (Class<?>) NoticeListActivity.class);
            try {
                intent2.putExtra(C10883e.f36843a, C10883e.f36826J);
                intent2.putExtra("showType", 1);
                intent2.putExtra(Constants.KEY_SEND_TYPE, 0);
                this.f84530a.startActivity(intent2);
                return;
            } catch (Exception e12) {
                e = e12;
                intent = intent2;
                e.printStackTrace();
                intent.putExtra(C10883e.f36843a, C10883e.f36826J);
                this.f84530a.startActivity(intent);
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uids");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setUid(jSONObjectOptJSONObject.optString("uid"));
                contactPersonInfo.setName(jSONObjectOptJSONObject.optString("name"));
                contactPersonInfo.setPuid(jSONObjectOptJSONObject.optString("puid"));
                selPersonInfo.addItem(contactPersonInfo);
            }
            intent.putExtra(C33665n.f128666z, selPersonInfo);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("subject");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i13);
                ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
                contactPersonInfo2.setUid(jSONObjectOptJSONObject2.optString("id"));
                contactPersonInfo2.setName(jSONObjectOptJSONObject2.optString("name"));
                arrayList.add(contactPersonInfo2);
            }
            intent.putParcelableArrayListExtra("selSubjectItems", arrayList);
        }
        String strOptString2 = jSONObject.optString("courseId");
        if (!C26117w.m106867s(strOptString2)) {
            String strOptString3 = jSONObject.optString("courseName");
            Course course = new Course();
            course.f23564id = strOptString2;
            course.name = strOptString3;
            Bundle bundle = new Bundle();
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("classList");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                ArrayList<Clazz> arrayList2 = new ArrayList<>();
                for (i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i11);
                    Clazz clazz = new Clazz();
                    clazz.f23564id = jSONObjectOptJSONObject3.optString("id");
                    clazz.name = jSONObjectOptJSONObject3.optString("name");
                    clazz.course = course;
                    arrayList2.add(clazz);
                }
                course.clazzList = arrayList2;
            }
            C12265d.m47318b().m47322e("course", course);
            bundle.putString("other", jSONObject.optString("other"));
            bundle.putInt("mFrom", 1);
            intent.putExtra("args", bundle);
        }
        intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        this.f84530a.startActivity(intent);
    }

    public C23137e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
