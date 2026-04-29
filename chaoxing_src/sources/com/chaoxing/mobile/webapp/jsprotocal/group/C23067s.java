package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicListInFolderActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_TOPIC_FOLDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23067s extends AbstractC22898a {

    /* renamed from: l */
    public static final int f85142l = 4068;

    /* renamed from: k */
    public ArrayList<TopicFolder> f85143k;

    public C23067s(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85143k = new ArrayList<>();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 4068 && resultCode == -1) {
            m91909j().setResult(-1);
            m91909j().finish();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("bbsid");
            String strOptString2 = jSONObject.optString("name");
            String strOptString3 = jSONObject.optString("folder_uuid");
            Intent intent = new Intent(m91909j(), (Class<?>) TopicListInFolderActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("group_choiceModel", false);
            Group group = new Group();
            group.setName(strOptString2);
            group.setBbsid(strOptString);
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
            TopicFolder topicFolder = new TopicFolder();
            topicFolder.setFolder_uuid(strOptString3);
            bundle.putParcelable("folder", topicFolder);
            this.f85143k.add(topicFolder);
            bundle.putParcelableArrayList("folderlist", this.f85143k);
            intent.putExtras(bundle);
            m91904D(intent, 4068);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
