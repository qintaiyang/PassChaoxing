package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8766q;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsFragmentNew;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.notify.p239ui.SelMyCoursesActivity;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import java.util.ArrayList;
import java.util.List;
import p990uj.InterfaceC40522e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16365e implements InterfaceC40522e {
    @Override // p990uj.InterfaceC40522e
    /* renamed from: b */
    public void mo63241b(Context context, Bundle args) {
        Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: d */
    public void mo63243d(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (fragment != null) {
            C8107h.m31050e(fragment, MyChatGroupsFragmentNew.class, args, requestCode);
        } else {
            C8107h.m31048c(activity, MyChatGroupsFragmentNew.class, args, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: e */
    public void mo63244e(Activity context, Bundle args, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: h */
    public void mo63247h(Context context, SelPersonInfo selPersonInfo, String imGroupId, boolean classChat, List<String> selectedMessages, InterfaceC26057a listener) {
        C8709e2 c8709e2 = new C8709e2(context, selPersonInfo, listener);
        if (TextUtils.isEmpty(imGroupId)) {
            c8709e2.m33066D();
        } else {
            c8709e2.m33098z(imGroupId, selectedMessages, classChat);
        }
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: l */
    public void mo63251l(Context context, Bundle args) {
        Intent intent = new Intent(context, (Class<?>) CreateChatOrAddMemberActivity.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: a */
    public void mo63240a(Context context) {
        C8717g0.m33312u0(context).m33363q1();
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: c */
    public boolean mo63242c() {
        return VoiceCallManager.m32820i0();
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: f */
    public int mo63245f(String chatId) {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(chatId, EMConversation.EMConversationType.GroupChat);
        if (conversation != null) {
            return conversation.getUnreadMsgCount();
        }
        return 0;
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: g */
    public void mo63246g(Context context, List<ContactPersonInfo> listPerson) {
        C8768q1.m33733O0(context).m33906t2(listPerson);
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: i */
    public List<ContactPersonInfo> mo63248i(Context context, String kw2) {
        return C8768q1.m33733O0(context).m33888j2(kw2);
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: j */
    public boolean mo63249j() {
        int iM66322f = C17116d.m66319d().m66322f();
        if (iM66322f == 1 || iM66322f == 2 || iM66322f == 5) {
            return true;
        }
        return false;
    }

    @Override // p990uj.InterfaceC40522e
    /* renamed from: k */
    public ArrayList<ContactPersonInfo> mo63250k(Bundle args) {
        return C8766q.m33719a(args);
    }
}
