package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import bf.C2954g;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.ChatFromInfo;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10883e;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8761p extends C10880b {

    /* renamed from: b */
    public static C8761p f29089b;

    /* renamed from: b */
    public static synchronized C8761p m33716b(Context mContext) {
        try {
            if (f29089b == null) {
                f29089b = new C8761p(mContext.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f29089b;
    }

    public C8761p(Context mContext) {
        super(mContext);
    }

    /* renamed from: a */
    public ChatCourseInfo m33717a(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ChatCourseInfo chatCourseInfoM153793e = C8756o.m33713g().m153793e(uid);
        if (chatCourseInfoM153793e == null) {
            ChatFromInfo chatFromInfoM4255i = C2954g.m4251j(this.f36805a).m4255i(uid);
            if (chatFromInfoM4255i == null) {
                chatCourseInfoM153793e = new ChatCourseInfo();
            } else {
                chatCourseInfoM153793e = (ChatCourseInfo) C41243d.m166798a().m107935r(chatFromInfoM4255i.getDataInfo(), ChatCourseInfo.class);
            }
            C8756o.m33713g().mo38185a(uid, chatCourseInfoM153793e);
        }
        if (chatCourseInfoM153793e.classid == null) {
            return null;
        }
        return chatCourseInfoM153793e;
    }

    /* renamed from: c */
    public void m33718c(String uid, String puid, ChatCourseInfo chatCourseInfo) {
        if (!TextUtils.isEmpty(uid)) {
            ChatCourseInfo chatCourseInfoM33717a = m33717a(uid);
            if (chatCourseInfoM33717a != null && TextUtils.equals(chatCourseInfoM33717a.getClassid(), chatCourseInfo.getClassid()) && TextUtils.equals(chatCourseInfoM33717a.getClazzName(), chatCourseInfo.getClazzName())) {
                return;
            }
            C8756o.m33713g().mo38185a(uid, chatCourseInfo);
            ChatFromInfo chatFromInfo = new ChatFromInfo();
            chatFromInfo.setUid(uid);
            chatFromInfo.setPuid(puid);
            chatFromInfo.setType(C10883e.f36854f0);
            chatFromInfo.setDataInfo(C41243d.m166798a().m107913D(chatCourseInfo));
            C2954g.m4251j(this.f36805a).m4258n(chatFromInfo);
        }
    }
}
