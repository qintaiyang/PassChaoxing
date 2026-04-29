package com.fanzhou.task;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.task.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26062f extends MyAsyncTask<Void, Void, Void> {

    /* renamed from: h */
    public a f100090h;

    /* renamed from: i */
    public InterfaceC26057a f100091i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.f$a */
    public interface a {
        void run();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f100091i;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f100091i = asyncTaskListener;
    }

    /* renamed from: v */
    public a m106474v() {
        return this.f100090h;
    }

    /* renamed from: x */
    public void m106476x(a runCallBack) {
        this.f100090h = runCallBack;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM106473u = m106473u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM106473u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f100091i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public Void m106473u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = this.f100090h;
        if (aVar != null) {
            aVar.run();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f100091i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f100090h = null;
        this.f100091i = null;
    }
}
