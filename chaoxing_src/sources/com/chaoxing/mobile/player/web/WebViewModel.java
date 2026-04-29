package com.chaoxing.mobile.player.web;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.fanzhou.loader.Result;
import ge.InterfaceC33345h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WebViewModel extends ViewModel {

    /* renamed from: b */
    public MutableLiveData<String> f76028b = new MutableLiveData<>();

    /* renamed from: a */
    public C20702c f76027a = new C20702c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebViewModel$a */
    public class C20699a implements InterfaceC33345h<Result> {
        public C20699a() {
        }

        @Override // ge.InterfaceC33345h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(Result result) {
            if (result.getStatus() == 1) {
                WebViewModel.this.f76028b.setValue((String) result.getData());
            }
        }

        @Override // ge.InterfaceC33345h
        public void onFailure(Throwable throwable) {
        }
    }

    /* renamed from: b */
    public LiveData<String> m81839b() {
        if (this.f76028b == null) {
            this.f76028b = new MutableLiveData<>();
        }
        return this.f76028b;
    }

    /* renamed from: c */
    public void m81840c(Context context, String url) {
        this.f76027a.m81850b(context, url, new C20699a());
    }
}
