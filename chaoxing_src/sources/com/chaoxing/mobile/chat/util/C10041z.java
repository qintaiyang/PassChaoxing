package com.chaoxing.mobile.chat.util;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.C8560b;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10041z {

    /* renamed from: a */
    public static final String f33584a = "init_message";

    /* renamed from: c */
    public static boolean m38348c(EMMessage emMessage) {
        if (emMessage == null) {
            return false;
        }
        return emMessage.getBooleanAttribute(f33584a, false);
    }

    /* renamed from: d */
    public static boolean m38349d(EMMessage emMessage) {
        return (emMessage == null || TextUtils.isEmpty(emMessage.getStringAttribute(C8560b.f28090a, null))) ? false : true;
    }

    /* renamed from: a */
    public static EMMessage m38346a() {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("欢迎"));
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.setAttribute(f33584a, true);
        return eMMessageCreateSendMessage;
    }

    /* renamed from: b */
    public static EMMessage m38347b() {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("欢迎"));
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setAttribute(f33584a, true);
        return eMMessageCreateSendMessage;
    }
}
