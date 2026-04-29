package com.chaoxing.study.account;

import com.chaoxing.study.account.model.Account;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24108t implements InterfaceC24103s {

    /* renamed from: a */
    public InterfaceC24103s f90709a;

    /* renamed from: f */
    public void m98162f(Account account) {
        this.f90709a = null;
        AccountManager.m97946E().m97968E0(account);
    }

    @Override // com.chaoxing.study.account.InterfaceC24103s
    /* renamed from: b */
    public void mo66599b(String str) {
        InterfaceC24103s interfaceC24103s = this.f90709a;
        if (interfaceC24103s != null) {
            interfaceC24103s.mo66599b(str);
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24103s
    /* renamed from: d */
    public void mo66600d() {
        InterfaceC24103s interfaceC24103s = this.f90709a;
        if (interfaceC24103s != null) {
            interfaceC24103s.mo66600d();
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24103s
    /* renamed from: e */
    public void mo66601e(String str, String str2) {
        InterfaceC24103s interfaceC24103s = this.f90709a;
        if (interfaceC24103s != null) {
            interfaceC24103s.mo66601e(str, str2);
        }
    }

    /* renamed from: i */
    public void m98165i(InterfaceC24103s interfaceC24103s) {
        this.f90709a = interfaceC24103s;
    }

    @Override // com.chaoxing.study.account.InterfaceC24103s
    /* renamed from: a */
    public void mo31514a() {
        AccountManager.m97946E().m97994R0(false);
        AccountManager.m97946E().m98043x();
        AccountManager.m97946E().m97964C();
        InterfaceC24103s interfaceC24103s = this.f90709a;
        if (interfaceC24103s != null) {
            interfaceC24103s.mo31514a();
        }
        this.f90709a = null;
    }

    @Override // com.chaoxing.study.account.InterfaceC24103s
    /* renamed from: c */
    public void mo31515c(String str) {
        AccountManager.m97946E().m97994R0(false);
        AccountManager.m97946E().m98043x();
        AccountManager.m97946E().m97964C();
        InterfaceC24103s interfaceC24103s = this.f90709a;
        if (interfaceC24103s != null) {
            interfaceC24103s.mo31515c(str);
        }
        this.f90709a = null;
    }

    /* renamed from: g */
    public void m98163g(PassportResult passportResult) {
        AccountManager.m97946E().m98034s0(passportResult);
    }

    /* renamed from: h */
    public void m98164h(String str, String str2) {
        InterfaceC24059b interfaceC24059bM97979K = AccountManager.m97946E().m97979K();
        if (interfaceC24059bM97979K != null) {
            interfaceC24059bM97979K.mo88063j(str, str2);
        }
    }
}
