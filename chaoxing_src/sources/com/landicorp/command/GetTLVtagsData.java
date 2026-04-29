package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;
import com.landicorp.util.BERTLV;
import java.io.PrintStream;
import java.util.Hashtable;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class GetTLVtagsData extends BaseCommandCell {
    public BasicReaderListeners.GetTlvTagDataListener listener;
    public Set<Integer> tags;

    public GetTLVtagsData() {
        super("FB01");
        this.listener = null;
        this.tags = null;
        this.ucP1 = (byte) 1;
        this.ucP2 = (byte) 2;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        if (this.listener != null) {
            Hashtable<String, BERTLV> respDataToMap = parseRespDataToMap();
            Hashtable hashtable = new Hashtable();
            for (String str : respDataToMap.keySet()) {
                System.out.println("key= " + str + " Value = " + StringUtil.byte2HexStr(respDataToMap.get(str).getValueBytes()));
                hashtable.put(Integer.valueOf(Integer.parseInt(str, 16)), respDataToMap.get(str).getValueBytes());
            }
            this.listener.onGetTlvTagDataSucc(hashtable);
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        Set<Integer> set = this.tags;
        if (set != null) {
            String str = "";
            for (Integer num : set) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder("key= ");
                num.intValue();
                sb2.append(String.format("%04x", num));
                printStream.println(sb2.toString());
                str = String.valueOf(str) + String.format("%04x", num);
            }
            this.map.put(BaseCommandCell.TAG_RAW_SEND_DATA, str);
        }
        return super.toBytes();
    }
}
