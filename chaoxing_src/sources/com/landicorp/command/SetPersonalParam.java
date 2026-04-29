package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.bandBase.PersonalParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SetPersonalParam extends BaseCommandCell {
    public PersonalParams personalParams;
    public BasicReaderListeners.SetPersonalParamListener setPersonalParamListener;

    public SetPersonalParam() {
        super("FB01");
        this.personalParams = null;
        this.setPersonalParamListener = null;
        this.ucP1 = (byte) 0;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.SetPersonalParamListener setPersonalParamListener = this.setPersonalParamListener;
        if (setPersonalParamListener != null) {
            setPersonalParamListener.onSetPersonalParam();
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        PersonalParams personalParams = this.personalParams;
        if (personalParams != null) {
            int i11 = personalParams.sex == 0 ? 0 : 1;
            this.map.put(MPosTag.TAG_B_PERSON_HEIGHT, String.format("%02X", Integer.valueOf(personalParams.height)));
            this.map.put(MPosTag.TAG_B_PERSON_WEIGHT, String.format("%02X", Integer.valueOf(this.personalParams.weight)));
            this.map.put(MPosTag.TAG_B_PERSON_SEX, String.format("%02X", Integer.valueOf(i11)));
            String str = this.personalParams.birthDay;
            if (str != null && str.length() > 0) {
                this.map.put(MPosTag.TAG_B_PERSON_BIRTHDAY, this.personalParams.birthDay);
            }
        }
        return super.toBytes();
    }
}
