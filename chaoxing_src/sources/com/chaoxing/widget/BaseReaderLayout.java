package com.chaoxing.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BaseReaderLayout extends LinearLayout {
    protected InterfaceC23517j mActionListener;
    protected C23512e mBookReaderInfo;
    protected Context mContext;

    public BaseReaderLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public void initData() {
        this.mBookReaderInfo = this.mActionListener.m94802b();
    }

    public void showView(final View v11, boolean isShow, int showFrom) {
        if (isShow) {
            if (v11.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, showFrom, 1, 0.0f);
                translateAnimation.setDuration(150L);
                translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.chaoxing.widget.BaseReaderLayout.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        v11.setVisibility(0);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                v11.startAnimation(translateAnimation);
                return;
            }
            return;
        }
        if (v11.getVisibility() == 0) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, showFrom);
            translateAnimation2.setDuration(150L);
            translateAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.chaoxing.widget.BaseReaderLayout.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    v11.setVisibility(4);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            v11.startAnimation(translateAnimation2);
        }
    }

    public BaseReaderLayout(Context context) {
        super(context);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void init() {
        Context context = getContext();
        this.mContext = context;
        if (context instanceof InterfaceC23517j) {
            this.mActionListener = (InterfaceC23517j) context;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.onFinishInflate();
        C6784m.m24767c(this, this.mContext);
    }

    public void changeReadMode() {
    }

    public void hidden() {
    }

    public void show() {
    }
}
