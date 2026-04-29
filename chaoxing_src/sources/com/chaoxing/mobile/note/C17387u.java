package com.chaoxing.mobile.note;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.p238ui.ShareCommonLogListActivity;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18599q;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17387u {

    /* renamed from: a */
    public static String f62346a = "https://rizhi.chaoxing.com/interface/addnote?proIdStr=%s";

    /* renamed from: b */
    public static String f62347b = "https://rizhi.chaoxing.com/interface/backnoteids?proIdStr=%s";

    /* renamed from: c */
    public static String f62348c = "https://rizhi.chaoxing.com/usercontact/touserpage?proId=1&proIdStr=%s";

    /* renamed from: d */
    public static int f62349d = 9;

    /* renamed from: e */
    public static int f62350e = 23;

    /* renamed from: a */
    public static void m67739a(Context context, int resultCode, int noteBookType, String proIdStr) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSaveDraft", true);
        bundle.putBoolean("isShowSaveDraftPmt", true);
        bundle.putBoolean("showNoteDetail", true);
        bundle.putString("proIdStr", proIdStr);
        if (C18586d.m73064c(context)) {
            bundle.putBoolean(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        bundle.putString("noteSyncUrl", String.format(f62346a, proIdStr));
        bundle.putBoolean("useNewEditor", true);
        bundle.putInt(C10883e.f36843a, C10883e.f36846b0);
        C18599q.m73233v(context, null, noteBookType, null, bundle, resultCode);
    }

    /* renamed from: b */
    public static void m67740b(Context context, String proIdStr, int noteBookType) {
        CommonLogList commonLogList = new CommonLogList();
        commonLogList.setLogListMethod(String.format(f62347b, proIdStr));
        commonLogList.setManagerMethod(String.format(f62348c, proIdStr));
        commonLogList.setNoteSyncMethod(String.format(f62346a, proIdStr));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonLog("全部", "1"));
        arrayList.add(new CommonLog("我的", "2"));
        arrayList.add(new CommonLog("我能看的", "3"));
        commonLogList.setGroupList(arrayList);
        commonLogList.setProIdStr(proIdStr);
        commonLogList.setType(noteBookType);
        Intent intent = new Intent(context, (Class<?>) ShareCommonLogListActivity.class);
        intent.putExtra("commonLogList", commonLogList);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
