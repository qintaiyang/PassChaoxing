package com.chaoxing.mobile.note.util;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.activity.C8251b;
import com.chaoxing.mobile.activity.NoteConfig;
import com.chaoxing.mobile.activity.PromotionData;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18586d {
    /* renamed from: a */
    public static boolean m73062a() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo != null && 1385 == unitConfigInfo.getFid()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m73063b(String fid) {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo != null) {
                    if (TextUtils.equals(unitConfigInfo.getFid() + "", fid)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m73064c(Context context) {
        NoteConfig noteConfig;
        String[] strArrSplit;
        PromotionData promotionDataM31637a = C8251b.m31637a(context);
        if (promotionDataM31637a != null && (noteConfig = promotionDataM31637a.getNoteConfig()) != null && noteConfig.getUseNewNote() == 1) {
            String newNoteFids = noteConfig.getNewNoteFids();
            if (TextUtils.isEmpty(newNoteFids)) {
                return true;
            }
            if (newNoteFids.contains(",")) {
                strArrSplit = newNoteFids.split(",");
            } else {
                strArrSplit = new String[]{newNoteFids};
            }
            if (strArrSplit.length <= 0) {
                return true;
            }
            for (String str : strArrSplit) {
                if (TextUtils.equals(str, AccountManager.m97946E().m97969F().getFid())) {
                    return true;
                }
            }
        }
        return false;
    }
}
