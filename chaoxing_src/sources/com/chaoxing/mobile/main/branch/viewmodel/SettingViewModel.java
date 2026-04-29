package com.chaoxing.mobile.main.branch.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.chaoxing.mobile.settings.loader.SetPwdResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import mm.C37784b;
import p860pj.C38998b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SettingViewModel extends ViewModel {

    /* renamed from: a */
    public C38998b f60329a = new C38998b();

    /* renamed from: a */
    public final LiveData<SetPwdResult> m65676a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        SetPwdResult setPwdResult = new SetPwdResult();
        setPwdResult.setResult(false);
        mutableLiveData.setValue(setPwdResult);
        return mutableLiveData;
    }

    /* renamed from: b */
    public LiveData<SetPwdResult> m65677b(String oldPwd, String newPwd) {
        String fid;
        String str;
        String studentcode;
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (!AccountManager.m97946E().m98012c0() && accountM97969F != null) {
            String uname = "";
            if (!C26117w.m106865q(accountM97969F.getPhone())) {
                studentcode = accountM97969F.getPhone();
            } else if (!C26117w.m106865q(accountM97969F.getEmail())) {
                studentcode = accountM97969F.getEmail();
            } else if (!C26117w.m106865q(accountM97969F.getStudentcode())) {
                studentcode = accountM97969F.getStudentcode();
            } else {
                if (C33960f.m137137m(accountM97969F.getUname())) {
                    uname = accountM97969F.getUname();
                }
                fid = accountM97969F.getFid();
                str = uname;
                return this.f60329a.m159032f(str, newPwd, oldPwd, C37784b.m155438d(), fid);
            }
            str = studentcode;
            fid = "";
            return this.f60329a.m159032f(str, newPwd, oldPwd, C37784b.m155438d(), fid);
        }
        return m65676a();
    }
}
