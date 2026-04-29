package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.intelligentclassroomfeitu.C16298k;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
enum ContentScreenFloatManager {
    INSTANCE;

    private C16298k mFloatView;
    private final Object mLock = new Object();
    private PushParams mPushParams;

    /* renamed from: a */
    public static /* synthetic */ void m62542a(ContentScreenFloatManager contentScreenFloatManager, PushParams pushParams) {
        contentScreenFloatManager.mFloatView.m63048c();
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
        C16298k c16298k = this.mFloatView;
        if (c16298k != null) {
            c16298k.m63048c();
        }
    }

    public void initFloatView(Context context, final PushParams pushParams) {
        if (this.mFloatView == null) {
            if (pushParams != null) {
                synchronized (this.mLock) {
                    this.mPushParams = new PushParams(pushParams);
                }
            }
            C16298k c16298k = new C16298k(context);
            this.mFloatView = c16298k;
            c16298k.m63052g(new C16298k.a() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.h
                @Override // com.chaoxing.mobile.intelligentclassroomfeitu.C16298k.a
                public final void onFinish() {
                    ContentScreenFloatManager.m62542a(this.f58274a, pushParams);
                }
            });
        }
        this.mFloatView.m63049d();
    }

    public boolean isScreening() {
        return this.mFloatView != null;
    }

    public void releaseFloatView() {
        C16298k c16298k = this.mFloatView;
        if (c16298k != null) {
            c16298k.m63052g(null);
            this.mFloatView.m63051f();
            this.mFloatView = null;
            synchronized (this.mLock) {
                this.mPushParams = null;
            }
        }
    }

    public void showFloatView() {
        C16298k c16298k = this.mFloatView;
        if (c16298k != null) {
            c16298k.m63053h();
        }
    }

    ContentScreenFloatManager() {
    }
}
