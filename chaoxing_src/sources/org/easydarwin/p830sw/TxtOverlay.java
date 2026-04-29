package org.easydarwin.p830sw;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TxtOverlay {
    private final Context context;
    private long ctx;

    private static native void txtOverlay(long ctx, byte[] data, String txt);

    private static native long txtOverlayInit(int width, int height, String fonts);

    private static native void txtOverlayRelease(long ctx);

    static {
        System.loadLibrary("TxtOverlay");
    }

    public void overlay(byte[] data, String txt) {
        long j11 = this.ctx;
        if (j11 == 0) {
            return;
        }
        txtOverlay(j11, data, txt);
    }

    public void release() {
        long j11 = this.ctx;
        if (j11 == 0) {
            return;
        }
        txtOverlayRelease(j11);
        this.ctx = 0L;
    }

    public TxtOverlay(Context context) {
        this.context = context;
    }

    public void init(int width, int height, String fonts) {
        if (!TextUtils.isEmpty(fonts)) {
            if (new File(fonts).exists()) {
                this.ctx = txtOverlayInit(width, height, fonts);
                return;
            }
            throw new IllegalArgumentException("the font file must be exists!");
        }
        throw new IllegalArgumentException("the font file must be valid!");
    }
}
