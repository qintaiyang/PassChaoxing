package com.chaoxing.mobile.intelligentclassroom;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.intelligentclassroom.C16134k;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
enum ContentScreenFloatManager {
    INSTANCE;

    private C16134k mFloatView;
    private final Object mLock = new Object();
    private PushParams mPushParams;

    /* renamed from: a */
    public static /* synthetic */ void m62289a(ContentScreenFloatManager contentScreenFloatManager, PushParams pushParams) {
        contentScreenFloatManager.mFloatView.m62471c();
        Intent intent = new Intent(contentScreenFloatManager.mFloatView.getContext(), (Class<?>) ContentScreenFinishActivity.class);
        intent.putExtra("push_params", pushParams);
        contentScreenFloatManager.mFloatView.getContext().startActivity(intent);
    }

    public PushParams getPushParams() {
        synchronized (this.mLock) {
            try {
                if (this.mPushParams == null) {
                    return null;
                }
                return new PushParams(this.mPushParams);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void hideFloatView() {
        C16134k c16134k = this.mFloatView;
        if (c16134k != null) {
            c16134k.m62471c();
        }
    }

    public void initFloatView(Context context, final PushParams pushParams) {
        if (this.mFloatView == null) {
            if (pushParams != null) {
                synchronized (this.mLock) {
                    this.mPushParams = new PushParams(pushParams);
                }
            }
            C16134k c16134k = new C16134k(context);
            this.mFloatView = c16134k;
            c16134k.m62475g(new C16134k.a() { // from class: com.chaoxing.mobile.intelligentclassroom.h
                @Override // com.chaoxing.mobile.intelligentclassroom.C16134k.a
                public final void onFinish() {
                    ContentScreenFloatManager.m62289a(this.f57698a, pushParams);
                }
            });
        }
        this.mFloatView.m62472d();
    }

    public boolean isScreening() {
        return this.mFloatView != null;
    }

    public void releaseFloatView() {
        C16134k c16134k = this.mFloatView;
        if (c16134k != null) {
            c16134k.m62475g(null);
            this.mFloatView.m62474f();
            this.mFloatView = null;
            synchronized (this.mLock) {
                this.mPushParams = null;
            }
        }
    }

    public void showFloatView() {
        C16134k c16134k = this.mFloatView;
        if (c16134k != null) {
            c16134k.m62476h();
        }
    }

    ContentScreenFloatManager() {
    }
}
