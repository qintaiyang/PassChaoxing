package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;
import java.io.PrintStream;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SetTLVtagsData extends BaseCommandCell {
    public BasicReaderListeners.SetTlvTagDataListener listener;
    public Map<Integer, byte[]> tagAndValue;

    public SetTLVtagsData() {
        super("FB01");
        this.listener = null;
        this.tagAndValue = null;
        this.ucP1 = (byte) 0;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.SetTlvTagDataListener setTlvTagDataListener = this.listener;
        if (setTlvTagDataListener != null) {
            setTlvTagDataListener.onSetTlvTagDataSucc();
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        Map<Integer, byte[]> map = this.tagAndValue;
        if (map != null) {
            for (Integer num : map.keySet()) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder("key= ");
                num.intValue();
                sb2.append(String.format("%04x", num));
                sb2.append(" and value= ");
                sb2.append(this.tagAndValue.get(num));
                printStream.println(sb2.toString());
                this.map.put(String.format("%04x", num), StringUtil.byte2HexStr(this.tagAndValue.get(num)));
            }
        }
        return super.toBytes();
    }
}
