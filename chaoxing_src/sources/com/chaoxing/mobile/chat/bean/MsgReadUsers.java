package com.chaoxing.mobile.chat.bean;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgReadUsers extends ArrayList<MsgReadUserInfo> {
    public int getReadUserCount() {
        int i11 = 0;
        for (int i12 = 0; i12 < size(); i12++) {
            if (get(i12).getTime() > 0) {
                i11++;
            }
        }
        return i11;
    }

    public int getUnReadUserCount() {
        int i11 = 0;
        for (int i12 = 0; i12 < size(); i12++) {
            if (get(i12).getTime() <= 0) {
                i11++;
            }
        }
        return i11;
    }

    public ArrayList<MsgReadUserInfo> getReadUsers() {
        ArrayList<MsgReadUserInfo> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < size(); i11++) {
            MsgReadUserInfo msgReadUserInfo = get(i11);
            if (msgReadUserInfo.getTime() > 0) {
                arrayList.add(msgReadUserInfo);
            }
        }
        return arrayList;
    }

    public ArrayList<String> getUnReadUserIds() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < size(); i11++) {
            MsgReadUserInfo msgReadUserInfo = get(i11);
            if (msgReadUserInfo.getTime() <= 0) {
                arrayList.add(msgReadUserInfo.getFromUid());
            }
        }
        return arrayList;
    }
}
