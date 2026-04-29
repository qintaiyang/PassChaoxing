package com.chaoxing.mobile.study.home.mainpage.p253ui;

import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.fanzhou.p294to.TData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22299a implements C15864e2.e, C15859d2.b {
    /* renamed from: f */
    public abstract void mo59953f(String msg);

    /* renamed from: g */
    public abstract void mo59954g();

    /* renamed from: h */
    public abstract void mo59955h(String msg);

    /* renamed from: i */
    public abstract void mo59956i(Group group, String msg);

    @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
    /* renamed from: b */
    public void mo53605b(String failedMessage) {
        mo59953f(failedMessage);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
    /* renamed from: d */
    public void mo53608d(Group group, String msg) {
        mo59956i(group, msg);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
    /* renamed from: e */
    public void mo53609e(String failedMessage) {
        mo59955h(failedMessage);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
    public void onSuccess() {
        mo59954g();
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
    /* renamed from: a */
    public void mo53606a(TData<String> data) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
    /* renamed from: c */
    public void mo53607c() {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
    public void onFinish() {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
    public void onRequestStart() {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
    public void onStart() {
    }
}
