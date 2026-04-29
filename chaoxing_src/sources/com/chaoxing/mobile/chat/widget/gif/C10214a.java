package com.chaoxing.mobile.chat.widget.gif;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import com.chaoxing.mobile.chat.widget.gif.GifDatas;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.gif.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10214a extends AnimationDrawable {
    private int mCurrentIndex = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.gif.a$a */
    public interface a {
        /* renamed from: a */
        void m39009a();
    }

    public Drawable getDrawable() {
        return getFrame(this.mCurrentIndex);
    }

    public int getFrameDuration() {
        return getDuration(this.mCurrentIndex);
    }

    public void nextFrame() {
        this.mCurrentIndex = (this.mCurrentIndex + 1) % getNumberOfFrames();
    }

    public C10214a(GifDatas gifDatas) {
        for (int i11 = 0; i11 < gifDatas.size(); i11++) {
            GifDatas.C10213a c10213a = gifDatas.get(i11);
            addFrame(c10213a.m39008b(), c10213a.m39007a());
            if (i11 == 0) {
                setBounds(0, 0, c10213a.m39008b().getBitmap().getWidth(), c10213a.m39008b().getBitmap().getHeight());
            }
        }
    }
}
