package com.chaoxing.mobile.conferencesw;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PageViewData extends ArrayList<UserStatusData> {
    public boolean isChangeUser(PageViewData pageViewData2) {
        if (pageViewData2 == null || size() != pageViewData2.size()) {
            return true;
        }
        for (int i11 = 0; i11 < size(); i11++) {
            UserStatusData userStatusData = get(i11);
            UserStatusData userStatusData2 = pageViewData2.get(i11);
            if (userStatusData == null || userStatusData2 == null || userStatusData.getUid() != userStatusData2.getUid() || userStatusData.mView != userStatusData2.mView) {
                return true;
            }
            if (userStatusData2.isVideoStatusChanged() && !C11350s1.m43560d0(userStatusData2.mUid)) {
                userStatusData2.setVideoStatusChanged(false);
                return true;
            }
        }
        return false;
    }
}
