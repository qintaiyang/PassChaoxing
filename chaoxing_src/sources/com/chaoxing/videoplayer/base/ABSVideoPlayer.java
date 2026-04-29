package com.chaoxing.videoplayer.base;

import android.content.Context;
import android.util.AttributeSet;
import com.chaoxing.videoplayer.playermanager.C25003e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class ABSVideoPlayer extends ABSBaseVideoPlayer {
    public ABSVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
    }

    public ABSVideoPlayer(Context context) {
        super(context);
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    public int getFullId() {
        return C25003e.f95355z;
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    public int getSmallId() {
        return C25003e.f95354y;
    }

    public ABSVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: A */
    public boolean mo102295A(Context context) {
        return C25003e.m102580a0(context);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: b0 */
    public void mo102296b0() {
        C25003e.m102587h0();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    public InterfaceC24967a getVideoManager() {
        C25003e.m102582c0().m102550P(getContext().getApplicationContext());
        return C25003e.m102582c0();
    }

    public ABSVideoPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
