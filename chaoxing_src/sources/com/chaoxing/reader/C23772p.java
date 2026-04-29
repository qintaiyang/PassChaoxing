package com.chaoxing.reader;

import android.view.View;
import com.chaoxing.reader.C23719g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23772p extends C23507b {
    protected View mPopubView;

    public void changeBackground(int readMode) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m96780x(readMode);
        }
    }

    public void setActionPopListerner(C23719g.c listerner) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m95831f(listerner);
        }
    }

    @Override // com.chaoxing.reader.C23507b
    public void setAnimStyle(int style) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m96778v(style);
        }
    }

    public C23772p(View anchor, View popupView) {
        this.mPopubView = popupView;
        this.mQAWindow = new C23865q(anchor, popupView);
    }

    public void initViews() {
    }
}
