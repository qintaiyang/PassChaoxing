package com.chaoxing.mobile.chat;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC8612c {
    /* renamed from: A7 */
    boolean mo32469A7();

    /* renamed from: B5 */
    void mo32470B5(String msgId);

    /* renamed from: D2 */
    void mo32471D2(View anchor, final EMMessage emMessage, final Attachment attachment);

    /* renamed from: G2 */
    HashMap<String, String> mo32472G2(EMMessage emMessage, String url);

    /* renamed from: I6 */
    boolean mo32473I6(final EMMessage message, boolean original);

    /* renamed from: M5 */
    void mo32474M5();

    /* renamed from: P4 */
    void mo32475P4(ContactPersonInfo personInfo);

    /* renamed from: Q5 */
    boolean mo32476Q5();

    /* renamed from: R1 */
    void mo32477R1(String msgId);

    /* renamed from: R4 */
    void mo32478R4();

    /* renamed from: T2 */
    Activity mo32479T2();

    /* renamed from: Y4 */
    void mo32480Y4(Object data);

    /* renamed from: Y7 */
    void mo32481Y7(EMMessage emMessage);

    /* renamed from: Z2 */
    void mo32482Z2(int type, String messageDragonId, String dragonPreviewUrl);

    /* renamed from: a8 */
    void mo32483a8(String uid, InterfaceC24199o loadPersonListener);

    /* renamed from: b4 */
    void mo32484b4(Uri uri, EMMessage emMessage, boolean isOriginal);

    /* renamed from: c3 */
    void mo32485c3(String msgId);

    /* renamed from: e3 */
    String mo32486e3();

    /* renamed from: g4 */
    void mo32487g4();

    /* renamed from: j8 */
    void mo32488j8(String userId);

    /* renamed from: n4 */
    void mo32489n4();

    /* renamed from: n8 */
    void mo32490n8(String uid);

    void notifyDataSetChanged();

    /* renamed from: o3 */
    void mo32491o3(List<C8559a> tempListMessage);

    /* renamed from: o5 */
    ChatRecordManager mo32492o5();

    /* renamed from: r4 */
    EMConversation mo32493r4();

    /* renamed from: t4 */
    String mo32494t4(EMMessage emMessage);

    /* renamed from: t7 */
    void mo32495t7(EMMessage emMessage, AnswerInfoBean.AnswerItemBean bean);

    /* renamed from: u8 */
    void mo32496u8(final EMMessage curMessage, boolean edit, boolean isReplay);

    /* renamed from: x4 */
    void mo32497x4(View anchor, EMMessage emMessage, final String text);

    /* renamed from: z1 */
    void mo32498z1(boolean isEmpty);
}
