package com.chaoxing.reader;

import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23507b {
    protected C23865q mQAWindow;

    public void dismiss() {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m95827b();
        }
    }

    public void setAnimStyle(int style) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m96778v(style);
        }
    }

    public void setMode(int md2) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m95836k(md2);
        }
    }

    public void setOffsetY(int oy2) {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m95837l(oy2);
        }
    }

    public void show() {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m96781y();
        }
    }

    public void showLeftAnimation() {
        C23865q c23865q = this.mQAWindow;
        if (c23865q != null) {
            c23865q.m96778v(C25727R.anim.slide_in_left);
        }
        this.mQAWindow.m96781y();
    }
}
