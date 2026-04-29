package com.chaoxing.mobile.chat.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.bean.ChatAppBean;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import p544ef.C32810a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChattingViewModel extends AndroidViewModel {

    /* renamed from: a */
    public String f33585a;

    /* renamed from: b */
    public ContactPersonInfo f33586b;

    /* renamed from: e */
    public void m38354e(String uid, ContactPersonInfo info) {
        this.f33585a = uid;
        this.f33586b = info;
    }

    public ChattingViewModel(@NonNull Application application) {
        super(application);
        this.f33585a = "";
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m38350a(String openai, String imUsername) {
        return C32810a.m133397e().m133398a(openai, imUsername);
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m38351b(String openai, String imUsername, String chatId, String chatType, String msgId, String msgType, String ext) {
        return C32810a.m133397e().m133399b(openai, imUsername, chatId, chatType, msgId, msgType, ext);
    }

    /* renamed from: c */
    public LiveData<C32518b<TDataList<ChatAppBean>>> m38352c(String groupId) {
        C6335d.m22919d().mo22935D("getChatApp");
        return C32810a.m133397e().m133400c(groupId);
    }

    /* renamed from: d */
    public LiveData<ContactPersonInfo> m38353d(String uid) {
        if (!TextUtils.isEmpty(uid) && TextUtils.equals(uid, this.f33585a)) {
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.setValue(this.f33586b);
            return mediatorLiveData;
        }
        return C32810a.m133397e().m133401d(getApplication(), uid);
    }
}
