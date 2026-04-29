package io.agora.rtc2.video;

import android.graphics.Rect;
import android.view.View;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoCanvas {
    public static final int RENDER_MODE_ADAPTIVE = 3;
    public static final int RENDER_MODE_FIT = 2;
    public static final int RENDER_MODE_HIDDEN = 1;
    public static final int VIEW_SETUP_MODE_ADD = 1;
    public static final int VIEW_SETUP_MODE_REMOVE = 2;
    public static final int VIEW_SETUP_MODE_REPLACE = 0;
    public boolean enableAlphaMask;
    public int mediaPlayerId;
    public int mirrorMode;
    public Rect rect;
    public int renderMode;
    public int setupMode;
    public int sourceType;
    public int subviewUid;
    public int uid;
    public View view;

    public VideoCanvas(View view) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = 1;
    }

    public VideoCanvas(View view, int renderMode) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = renderMode;
        this.uid = 0;
    }

    public VideoCanvas(View view, int renderMode, int uid) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = renderMode;
        this.uid = uid;
    }

    public VideoCanvas(View view, int renderMode, int mirrorMode, int uid) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = renderMode;
        this.mirrorMode = mirrorMode;
        this.uid = uid;
    }

    public VideoCanvas(View view, int renderMode, int mirrorMode, int sourceType, int uid) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = renderMode;
        this.mirrorMode = mirrorMode;
        this.sourceType = sourceType;
        this.uid = uid;
    }

    public VideoCanvas(View view, int renderMode, int mirrorMode, int sourceType, int mediaPlayerId, int uid) {
        this.setupMode = 0;
        this.view = view;
        this.renderMode = renderMode;
        this.mirrorMode = mirrorMode;
        this.sourceType = sourceType;
        this.mediaPlayerId = mediaPlayerId;
        this.uid = uid;
    }

    public VideoCanvas(View view, int renderMode, int mirrorMode, int sourceType, int mediaPlayerId, int uid, Rect rect, int setupMode) {
        this.view = view;
        this.renderMode = renderMode;
        this.mirrorMode = mirrorMode;
        this.sourceType = sourceType;
        this.mediaPlayerId = mediaPlayerId;
        this.uid = uid;
        this.rect = rect;
        this.setupMode = setupMode;
    }
}
