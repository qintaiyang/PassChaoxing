package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelActivity;
import com.chaoxing.mobile.study.home.mainpage2.microread.history.MicroReadHistoryActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import ie.C33960f;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22303e {
    /* renamed from: b */
    public static void m88773b(Context context) {
        Intent intent = new Intent(context, (Class<?>) MicroReadChannelActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m88774c(Context context) {
        Intent intent = new Intent(context, (Class<?>) MicroReadHistoryActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static void m88775d(Context context, RecommendData data) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        ResNote resNote = (ResNote) ResourceClassBridge.m82675A(data.getResource());
        Intent intent = new Intent(context, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("uId", resNote.getCreaterId());
        intent.putExtra("noteId", resNote.getCid());
        intent.putExtra("enterMarkType", 1);
        intent.putExtra("isShowRecommend", true);
        intent.putExtra("isScrollToReply", true);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m88772a(Context context, RecommendData data) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        Resource resource = data.getResource();
        SourceData sourceData = new SourceData();
        Attachment attachmentM51860u = C13449m.m51860u(resource, accountM97969F);
        sourceData.setSourceType(attachmentM51860u.getAttachmentType());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM51860u);
        C13449m.m51820J(context, 1, sourceData, arrayList);
    }
}
