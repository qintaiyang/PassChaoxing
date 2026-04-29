package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.note.bean.VideoDirBean;
import java.util.List;
import p878q9.C39258a;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17379u extends C10880b {

    /* renamed from: d */
    public static C17379u f62323d;

    /* renamed from: b */
    public List<VideoDirBean> f62324b;

    /* renamed from: c */
    public C17378t f62325c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.u$a */
    public class a implements InterfaceC40499d<List<VideoDirBean>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62326a;

        public a(final InterfaceC40499d val$jobCallback) {
            this.f62326a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<VideoDirBean> videoDirBeans) {
            C17379u.this.f62324b = videoDirBeans;
            InterfaceC40499d interfaceC40499d = this.f62326a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(C17379u.this.f62324b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f62326a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* renamed from: c */
    public static C17379u m67657c(Context mContext) {
        if (f62323d == null) {
            f62323d = new C17379u(mContext.getApplicationContext());
        }
        return f62323d;
    }

    /* renamed from: d */
    public void m67658d(InterfaceC40499d<List<VideoDirBean>> jobCallback) {
        if (jobCallback != null) {
            List<VideoDirBean> list = this.f62324b;
            if (list != null) {
                jobCallback.onComplete(list);
            } else {
                m67660f(jobCallback);
            }
        }
    }

    /* renamed from: e */
    public VideoDirBean m67659e(String dirPath) {
        if (this.f62324b != null && !TextUtils.isEmpty(dirPath)) {
            for (VideoDirBean videoDirBean : this.f62324b) {
                if (TextUtils.equals(dirPath, videoDirBean.getDir().getPath())) {
                    return videoDirBean;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m67660f(InterfaceC40499d<List<VideoDirBean>> jobCallback) {
        C17378t c17378t = this.f62325c;
        if (c17378t == null || !c17378t.m67649d()) {
            this.f62325c = new C17378t();
        }
        this.f62325c.m67651f(C39258a.m159706h(this.f36805a).getDirectory(), new a(jobCallback));
    }

    public C17379u(Context mContext) {
        super(mContext);
    }
}
