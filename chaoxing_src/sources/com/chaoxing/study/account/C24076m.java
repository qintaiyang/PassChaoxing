package com.chaoxing.study.account;

import com.chaoxing.study.account.model.Account;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24076m implements InterfaceC24075l {
    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: a */
    public void mo98067a(String str) {
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K != null) {
            interfaceC24059bM97979K.mo98067a(str);
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: d */
    public boolean mo88059d() {
        InterfaceC24059b interfaceC24059bM97979K;
        InterfaceC24075l interfaceC24075lM97983M = AccountManager.m97946E().m97983M();
        if ((interfaceC24075lM97983M != null && interfaceC24075lM97983M.mo88059d()) || (interfaceC24059bM97979K = AccountManager.m97946E().m97979K()) == null) {
            return true;
        }
        return interfaceC24059bM97979K.mo88059d();
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: e */
    public boolean mo88060e(String str, boolean z11) {
        AccountManager.m97946E().m97994R0(false);
        AccountManager.m97946E().m98043x();
        AccountManager.m97946E().m97964C();
        InterfaceC24075l interfaceC24075lM97983M = AccountManager.m97946E().m97983M();
        if (interfaceC24075lM97983M != null && interfaceC24075lM97983M.mo88060e(str, z11)) {
            return true;
        }
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K == null) {
            return false;
        }
        return interfaceC24059bM97979K.mo88060e(str, z11);
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: f */
    public boolean mo88061f() {
        AccountManager.m97946E().m97994R0(false);
        AccountManager.m97946E().m98043x();
        AccountManager.m97946E().m97964C();
        InterfaceC24075l interfaceC24075lM97983M = AccountManager.m97946E().m97983M();
        if (interfaceC24075lM97983M != null && interfaceC24075lM97983M.mo88061f()) {
            return true;
        }
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K == null) {
            return false;
        }
        return interfaceC24059bM97979K.mo88061f();
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: g */
    public boolean mo88062g(String str, boolean z11) {
        AccountManager.m97946E().m97994R0(false);
        AccountManager.m97946E().m98043x();
        AccountManager.m97946E().m97964C();
        InterfaceC24075l interfaceC24075lM97983M = AccountManager.m97946E().m97983M();
        if (interfaceC24075lM97983M != null && interfaceC24075lM97983M.mo88062g(str, z11)) {
            return true;
        }
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K == null) {
            return false;
        }
        return interfaceC24059bM97979K.mo88062g(str, z11);
    }

    /* renamed from: j */
    public void m98106j(String str, String str2) {
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K != null) {
            interfaceC24059bM97979K.mo88063j(str, str2);
        }
    }

    /* renamed from: n */
    public void m98107n(Account account) {
        AccountManager.m97946E().m97967D0(account);
    }

    /* renamed from: o */
    public void m98108o(Account account) {
        AccountManager.m97946E().m97968E0(account);
    }
}
