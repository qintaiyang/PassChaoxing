package com.nostra13.universalimageloader.core.assist;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlushedInputStream extends FilterInputStream {
    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long j12 = 0;
        while (j12 < j11) {
            long jSkip = ((FilterInputStream) this).in.skip(j11 - j12);
            if (jSkip == 0) {
                if (read() < 0) {
                    break;
                }
                jSkip = 1;
            }
            j12 += jSkip;
        }
        return j12;
    }

    public FlushedInputStream(InputStream inputStream) {
        super(inputStream);
    }
}
