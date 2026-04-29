package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BindBand extends BaseCommandCell {
    public byte[] data;
    public BasicReaderListeners.BindBandListener onBindBandListener;

    public BindBand() {
        super(MPosTag.TAG_SOFTWARE_VER_USER);
        this.onBindBandListener = null;
        this.data = null;
        this.ucP1 = (byte) 0;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.BindBandListener bindBandListener = this.onBindBandListener;
        if (bindBandListener != null) {
            bindBandListener.onBindBandSucc();
        }
    }
}
