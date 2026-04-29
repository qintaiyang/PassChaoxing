package com.landicorp.android.band.services;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.landicorp.android.band.bean.LDAIDEntry;
import com.landicorp.android.band.bean.LDAlarmClockRecord;
import com.landicorp.android.band.bean.LDCalCalorieParameter;
import com.landicorp.android.band.bean.LDCardScriptFile;
import com.landicorp.android.band.bean.LDConsumeRecord;
import com.landicorp.android.band.bean.LDDeviceInfo;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;
import com.landicorp.android.band.bean.LDHeartRateRecord;
import com.landicorp.android.band.bean.LDLongSitReminder;
import com.landicorp.android.band.bean.LDPersonalInfo;
import com.landicorp.android.band.bean.LDReminderSwitch;
import com.landicorp.android.band.bean.LDRunningRecord;
import com.landicorp.android.band.bean.LDSimpleSportData;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import com.landicorp.android.band.bean.LDSleepRecord;
import com.landicorp.android.band.bean.LDSportDayEnum;
import com.landicorp.android.band.bean.LDSportRecord;
import com.landicorp.android.band.bean.LDStepSize;
import com.landicorp.android.band.interfaces.BandBtStateListener;
import com.landicorp.android.band.interfaces.LDUpdateFirmwareListener;
import com.landicorp.android.band.utils.ArraysUtils;
import com.landicorp.android.band.utils.ByteUtils;
import com.landicorp.bandBase.PersonalParams;
import com.landicorp.lklB3.BluetoothConnectListener;
import com.landicorp.lklB3.FileType;
import com.landicorp.lklB3.GetDeviceInfo;
import com.landicorp.lklB3.HeathDataChangeListener;
import com.landicorp.lklB3.ICCardSlot;
import com.landicorp.lklB3.LakalaB3TagDef;
import com.landicorp.lklB3.LakalaBand;
import com.landicorp.lklB3.StepLenght;
import com.landicorp.mpos.updata.IUpdataCallback;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.smartband.updata.UpdataControl;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"UseSparseArrays"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDBandControllerRemote implements LDBandControllerInterface {
    private Context mContext;
    private LakalaBand mLandiBand;
    private IUpdataCallback mUpdateCallback;
    private final String TAG = getClass().getSimpleName();
    private Object mLock = new Object();
    private int mSEPowerCount = 0;

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void connectBand(String str, final BandBtStateListener bandBtStateListener) {
        Log.e(this.TAG, "connect" + str);
        this.mLandiBand.connectDevice(str, new BluetoothConnectListener() { // from class: com.landicorp.android.band.services.LDBandControllerRemote.1
            @Override // com.landicorp.lklB3.BluetoothConnectListener
            public void isConnected(boolean z11, int i11) {
                if (z11) {
                    bandBtStateListener.onConnectBandSucc();
                } else {
                    bandBtStateListener.onConnectBandFail();
                }
            }
        });
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void flushBalance() {
        this.mLandiBand.flushBalance(null);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public List<LDAlarmClockRecord> getAllAlarmClocks() {
        return null;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void restoreFactorySettings() {
        this.mLandiBand.restoreFactory(new byte[]{-1, -1, -1, -1});
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSportGoals(int i11) {
        this.mLandiBand.setCurrentSportTarget(ByteUtils.shortToByteArray((short) i11));
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean bindBand() {
        return this.mLandiBand.deviceBinding(new byte[1]);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void cancelCommand() {
        LakalaBand lakalaBand = this.mLandiBand;
        if (lakalaBand != null) {
            lakalaBand.cancelCommand();
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean clearHeartRateRecord() {
        return this.mLandiBand.delFilesOrRecords(FileType.HEART_RECORD);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean clearRunningRecord() {
        return this.mLandiBand.delFilesOrRecords(FileType.RUNNING_RECORD);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean connectBandSync(String str) {
        return this.mLandiBand.connectDeviceSync(str);
    }

    public boolean connectDeviceSync(String str, int i11, int i12) {
        return this.mLandiBand.connectDeviceSync(str, i11, i12);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void delSleepRecord(List<LDSleepDayEnum> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        Iterator<LDSleepDayEnum> it = list.iterator();
        while (it.hasNext()) {
            map.put(Integer.valueOf(it.next().value()), null);
        }
        this.mLandiBand.setTLVtagsData(map);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void delSportRecord(List<LDSportDayEnum> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        Iterator<LDSportDayEnum> it = list.iterator();
        while (it.hasNext()) {
            map.put(Integer.valueOf(it.next().value()), null);
        }
        this.mLandiBand.setTLVtagsData(map);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void deleteLocalConsumeRecords() throws InterruptedException {
        this.mLandiBand.delFilesOrRecords(FileType.TRADE_RECORD);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void disconnectBand() {
        this.mLandiBand.disconnectLink();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] execApdu(ICCardSlot iCCardSlot, byte[] bArr) {
        byte[] bArrCommunication = this.mLandiBand.communication(iCCardSlot, bArr);
        if (bArrCommunication == null) {
            Log.e(this.TAG, "response apdu is null");
        }
        return bArrCommunication;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void findBand() {
        this.mLandiBand.findBracelet(new byte[1]);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void flushBalance(List<LDAIDEntry> list) {
        Iterator<LDAIDEntry> it = list.iterator();
        byte[] bArrMergeByteArray = null;
        while (it.hasNext()) {
            byte[] landiBytes = it.next().toLandiBytes();
            bArrMergeByteArray = bArrMergeByteArray != null ? ArraysUtils.mergeByteArray(bArrMergeByteArray, landiBytes) : landiBytes;
        }
        this.mLandiBand.flushBalance(bArrMergeByteArray);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDAlarmClockRecord getAlarmClock(LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum) {
        byte[] alarmClock = this.mLandiBand.getAlarmClock(lDAlarmIdEnum.value());
        LDAlarmClockRecord lDAlarmClockRecord = new LDAlarmClockRecord();
        try {
            lDAlarmClockRecord.generateFromLandiBytes(alarmClock);
            return lDAlarmClockRecord;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public String getAppData() {
        LakalaBand lakalaBand = this.mLandiBand;
        if (lakalaBand == null) {
            return null;
        }
        return lakalaBand.getAppData();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] getBalanceRemind() {
        return this.mLandiBand.getBalanceRemind();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public String getBatchNum() {
        return this.mLandiBand.getBatchNum();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getBattery() {
        return this.mLandiBand.getBattery().intValue();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDDeviceInfo getDeviceInfo() throws InterruptedException {
        GetDeviceInfo deviceInfo = this.mLandiBand.getDeviceInfo();
        if (deviceInfo == null) {
            return null;
        }
        LDDeviceInfo lDDeviceInfo = new LDDeviceInfo();
        lDDeviceInfo.setSn(deviceInfo.f108353sn);
        lDDeviceInfo.setAppVersion(deviceInfo.appVersion);
        lDDeviceInfo.setProdAllocation(deviceInfo.prodAllocation);
        lDDeviceInfo.setFirmwareVersion(deviceInfo.firmwareVersion);
        lDDeviceInfo.setKsn(deviceInfo.ksn);
        lDDeviceInfo.setCsn(deviceInfo.lakalasn);
        lDDeviceInfo.setBandAllocation(deviceInfo.bandAllocation);
        lDDeviceInfo.setBandType(deviceInfo.bandType);
        lDDeviceInfo.setCardScriptVersion(deviceInfo.cardScirptVer);
        if (deviceInfo.bandCap != null) {
            LDDeviceInfo.LDDeviceCapability lDDeviceCapability = new LDDeviceInfo.LDDeviceCapability();
            lDDeviceCapability.setSupportBlueTooth(deviceInfo.bandCap.isSupportBlueTooth);
            lDDeviceCapability.setSupportUSB(deviceInfo.bandCap.isSupportUSB);
            lDDeviceCapability.setSupportSE(deviceInfo.bandCap.isSupportSE);
            lDDeviceCapability.setSupportLCD(deviceInfo.bandCap.isSupportLCD);
            lDDeviceCapability.setSupportGsensor(deviceInfo.bandCap.isSupportGsensor);
            lDDeviceCapability.setSupportHeart(deviceInfo.bandCap.isSupportHeart);
            lDDeviceCapability.setSupportLongSitRemind(deviceInfo.bandCap.isSupportLongSitRemind);
            lDDeviceCapability.setSupportCallInRemind(deviceInfo.bandCap.isSupportCallInRemind);
            lDDeviceCapability.setSupportMsgInRemind(deviceInfo.bandCap.isSupportMsgInRemind);
            lDDeviceCapability.setSupportHandUpRemind(deviceInfo.bandCap.isSupportHandUpRemind);
            lDDeviceCapability.setSupportLostRemind(deviceInfo.bandCap.isSupportLostRemind);
            lDDeviceCapability.setSupportWeChatSport(deviceInfo.bandCap.isSupportWeChatSport);
            lDDeviceCapability.setSupportDoubleNums(deviceInfo.bandCap.isSupportDoubleNums);
            lDDeviceCapability.setSupportRunningMode(deviceInfo.bandCap.isSupportRunningMode);
            lDDeviceInfo.setDeviceCapability(lDDeviceCapability);
        }
        return lDDeviceInfo;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDDisplayOptionSwitch getDisplayOptionSwitch() {
        return LDDisplayOptionSwitch.fromByte(this.mLandiBand.getDisplayFlag(), this.mLandiBand.getRunningDisplayFlag());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public List<LDSleepDayEnum> getEffectiveSleepTagIndexs() {
        byte[] tLVData = this.mLandiBand.getTLVData(LakalaB3TagDef.effectivesleeprecord_tag);
        if (tLVData == null || tLVData.length == 0 || tLVData.length % 2 != 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[2];
        for (int i11 = 0; i11 < tLVData.length; i11 += 2) {
            System.arraycopy(tLVData, i11, bArr, 0, 2);
            arrayList.add(LDSleepDayEnum.fromValue(((bArr[0] & 255) << 8) | (bArr[1] & 255)));
        }
        return arrayList;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public List<LDSportDayEnum> getEffectiveSportTagIndexs() {
        byte[] tLVData = this.mLandiBand.getTLVData(LakalaB3TagDef.effectivesportrecord_tag);
        if (tLVData == null || tLVData.length == 0 || tLVData.length % 2 != 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[2];
        for (int i11 = 0; i11 < tLVData.length; i11 += 2) {
            System.arraycopy(tLVData, i11, bArr, 0, 2);
            arrayList.add(LDSportDayEnum.fromValue(((bArr[0] & 255) << 8) | (bArr[1] & 255)));
        }
        return arrayList;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] getHandUpCtrl() {
        return this.mLandiBand.getHandUpCtrl();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getHandUpCtrlLightTime() {
        return this.mLandiBand.getHandUpBackLightTime();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getHeartRate() {
        return this.mLandiBand.getHearRate();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getHeartRateWarningValue() {
        LakalaBand lakalaBand = this.mLandiBand;
        if (lakalaBand != null) {
            return lakalaBand.getHeartRateWarningValue();
        }
        return 0;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public List<LDConsumeRecord> getLocalConsumeRecords() {
        try {
            return LDConsumeRecord.generateRecordsFromLandiBytes(this.mLandiBand.readFilesOrRecords(FileType.TRADE_RECORD, null));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public ArrayList<LDHeartRateRecord> getLocalHeartRateRecord() {
        try {
            return LDHeartRateRecord.generateRecordsFromLandiBytes(this.mLandiBand.readFilesOrRecords(FileType.HEART_RECORD, null));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public ArrayList<LDRunningRecord> getLocalRunningRecord() {
        return LDRunningRecord.parseRecordList(this.mLandiBand.readFilesOrRecords(FileType.RUNNING_RECORD, null));
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] getNoonBreak() {
        return this.mLandiBand.getNoonBreak();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDPersonalInfo getPersonalInfo() {
        LDPersonalInfo lDPersonalInfo = new LDPersonalInfo();
        PersonalParams personalParams = this.mLandiBand.getPersonalParams();
        lDPersonalInfo.setHeight(personalParams.height);
        lDPersonalInfo.setWeight(personalParams.weight);
        if (personalParams.sex == 0) {
            lDPersonalInfo.setSex(LDPersonalInfo.SEX.FEMALE);
        } else {
            lDPersonalInfo.setSex(LDPersonalInfo.SEX.MALE);
        }
        lDPersonalInfo.setBirthday(personalParams.birthDay);
        return lDPersonalInfo;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDReminderSwitch getRemind() {
        return LDReminderSwitch.fromBytes(this.mLandiBand.getRemind());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDSimpleSportData getSimpleSportData() {
        HashSet hashSet = new HashSet();
        Integer numValueOf = Integer.valueOf(LakalaB3TagDef.currentSteps_tag);
        hashSet.add(numValueOf);
        Integer numValueOf2 = Integer.valueOf(LakalaB3TagDef.calorie_tag);
        hashSet.add(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(LakalaB3TagDef.distance_tag);
        hashSet.add(numValueOf3);
        Map<Integer, byte[]> tLVtagsData = this.mLandiBand.getTLVtagsData(hashSet);
        if (tLVtagsData == null) {
            return null;
        }
        LDSimpleSportData lDSimpleSportData = new LDSimpleSportData();
        byte[] bArr = tLVtagsData.get(numValueOf);
        byte[] bArr2 = tLVtagsData.get(numValueOf2);
        byte[] bArr3 = tLVtagsData.get(numValueOf3);
        lDSimpleSportData.setSteps((bArr[1] & 255) | ((bArr[0] & 255) << 8));
        lDSimpleSportData.setDistance((bArr3[3] & 255) | ((bArr3[0] & 255) << 24) | ((bArr3[1] & 255) << 16) | ((bArr3[2] & 255) << 8));
        lDSimpleSportData.setCalorie(((bArr2[0] & 255) << 24) | (bArr2[1] << 16) | ((bArr2[2] & 255) << 8) | (bArr2[3] & 255));
        return lDSimpleSportData;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDLongSitReminder getSittingRemind() {
        return LDLongSitReminder.fromBytes(this.mLandiBand.getSittingRemind(), this.mLandiBand.getNoonBreak());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDSleepRecord getSleepRecord(LDSleepDayEnum lDSleepDayEnum) {
        byte[] tLVData = this.mLandiBand.getTLVData(lDSleepDayEnum.value());
        LDSleepRecord lDSleepRecord = new LDSleepRecord();
        try {
            lDSleepRecord.generateFromLandiBytes(tLVData);
            return lDSleepRecord;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getSportGoals() {
        byte[] currentSportTarget = this.mLandiBand.getCurrentSportTarget();
        if (currentSportTarget == null) {
            return 10000;
        }
        return ByteUtils.bytesToInt(currentSportTarget);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDSportRecord getSportRecord(LDSportDayEnum lDSportDayEnum) {
        byte[] tLVData = this.mLandiBand.getTLVData(lDSportDayEnum.value());
        LDSportRecord lDSportRecord = new LDSportRecord();
        try {
            lDSportRecord.generateFromLandiBytes(tLVData);
            return lDSportRecord;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDStepSize getStepLength() {
        StepLenght stepLenght = this.mLandiBand.getStepLenght();
        if (stepLenght == null) {
            return null;
        }
        LDStepSize lDStepSize = new LDStepSize();
        lDStepSize.setWalkStep(stepLenght.walk);
        lDStepSize.setRunStep(stepLenght.run);
        return lDStepSize;
    }

    public Map<Integer, byte[]> getTLVtagsData(Set<Integer> set) {
        return this.mLandiBand.getTLVtagsData(set);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getTouchBackLightTime() {
        return this.mLandiBand.getTouchBackLightTime();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean isDeviceConnect() {
        return this.mLandiBand.isConnected();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void powerOff(ICCardSlot iCCardSlot) {
        synchronized (this.mLock) {
            this.mSEPowerCount--;
            this.mLandiBand.poweroff(iCCardSlot);
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] powerOn(ICCardSlot iCCardSlot) {
        byte[] bArrPowerOn;
        synchronized (this.mLock) {
            this.mSEPowerCount++;
            bArrPowerOn = this.mLandiBand.powerOn(iCCardSlot);
        }
        return bArrPowerOn;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public LDCardScriptFile readCardScriptConfigFile() {
        byte[] filesOrRecords = this.mLandiBand.readFilesOrRecords(FileType.CARD_SCIRPT, null);
        LDCardScriptFile lDCardScriptFile = new LDCardScriptFile();
        try {
            lDCardScriptFile.generateFromLandiBytes(filesOrRecords);
            return lDCardScriptFile;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public byte[] readSEL7816(byte b11) {
        return this.mLandiBand.sel78Read(b11);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setAppData(String str) {
        this.mLandiBand.setAppData(str);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setBTSpeed(byte b11) {
        this.mLandiBand.setBlueToothSpeed(b11);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setBalanceRemind(byte[] bArr) {
        this.mLandiBand.setBalanceRemind(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setBatchNum(String str) {
        this.mLandiBand.setBatchNum(str);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setCallRemind(byte[] bArr) {
        this.mLandiBand.setCallRemind(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setDisplayOptionSwitch(LDDisplayOptionSwitch lDDisplayOptionSwitch) {
        this.mLandiBand.setDisplayFlag(lDDisplayOptionSwitch.normalScreen2Byte());
        this.mLandiBand.setRunningDisplayFlag(lDDisplayOptionSwitch.runScreen2Byte());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setHandUpCtrl(byte[] bArr) {
        this.mLandiBand.setHandUpCtrl(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setHandUpCtrlLightTime(int i11) {
        this.mLandiBand.setHandUpBackLightTime(i11);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean setHeartRateWarningValue(byte b11) {
        LakalaBand lakalaBand = this.mLandiBand;
        if (lakalaBand != null) {
            return lakalaBand.setHeartRateWarningValue(b11);
        }
        return false;
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setHeathDataChangeListener(HeathDataChangeListener heathDataChangeListener) {
        LakalaBand lakalaBand = this.mLandiBand;
        if (lakalaBand == null) {
            return;
        }
        lakalaBand.setHeathDataChangeListener(heathDataChangeListener);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setMerchantName(String str) {
        this.mLandiBand.setMerchantName(str);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setNoonBreak(byte[] bArr) {
        this.mLandiBand.setNoonBreak(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setPersonalInfo(LDPersonalInfo lDPersonalInfo) {
        PersonalParams personalParams = new PersonalParams();
        personalParams.height = lDPersonalInfo.getHeight();
        personalParams.weight = lDPersonalInfo.getWeight();
        if (lDPersonalInfo.getSex() == LDPersonalInfo.SEX.MALE) {
            personalParams.sex = 0;
        } else {
            personalParams.sex = 1;
        }
        String birthday = lDPersonalInfo.getBirthday();
        if (birthday != null) {
            personalParams.birthDay = birthday;
        } else {
            personalParams.birthDay = "";
        }
        this.mLandiBand.setPersonalParams(personalParams);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setRemind(LDReminderSwitch lDReminderSwitch) {
        this.mLandiBand.setRemind(lDReminderSwitch.toBytes());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSMSRemind(byte[] bArr) {
        this.mLandiBand.setShortMsgRemind(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSittingRemind(LDLongSitReminder lDLongSitReminder) {
        this.mLandiBand.setSittingRemind(lDLongSitReminder.longSitStu2Bytes());
        this.mLandiBand.setNoonBreak(lDLongSitReminder.noonbreak2Bytes());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSocialRemind(byte[] bArr) {
        this.mLandiBand.setSocialRemind(bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSysDormantTime(int i11, int i12, int i13) {
        this.mLandiBand.setSysDormantTime(i11, i12, i13);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setSysTime(Date date) {
        this.mLandiBand.setSysTime(date);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setTouchBackLightTime(int i11) {
        this.mLandiBand.setTouchBackLightTime(i11);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean startRealTimeHeartRate() {
        return this.mLandiBand.startRealTimeHeartRate();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean stopRealTimeHeartRate() {
        return this.mLandiBand.stopRealTimeHeartRate();
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void writeBootLogoData(byte[] bArr) throws InterruptedException, IOException {
        this.mLandiBand.writeFile(FileType.POWERUP_LOGO, bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void writeBootLogoFile(String str) throws Throwable {
        this.mLandiBand.writeFile(FileType.POWERUP_LOGO, str);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void writeCardScriptData(byte[] bArr) throws InterruptedException, IOException {
        this.mLandiBand.writeFile(FileType.CARD_SCIRPT, bArr);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void writeCardScriptFile(String str) throws Throwable {
        this.mLandiBand.writeFile(FileType.CARD_SCIRPT, str);
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public boolean writeSEL7816(byte b11, byte[] bArr) {
        return this.mLandiBand.sel78Write(b11, bArr);
    }

    public LDBandControllerRemote(Context context) {
        this.mContext = context;
        this.mLandiBand = LakalaBand.getInstance(context);
    }

    public void connectBand(String str, int i11, int i12, final BandBtStateListener bandBtStateListener) throws Throwable {
        Log.e(this.TAG, "connect" + str + "timeout:" + i11 + "retryTimes+" + i12);
        this.mLandiBand.connectDevice(str, i11, i12, new BluetoothConnectListener() { // from class: com.landicorp.android.band.services.LDBandControllerRemote.2
            @Override // com.landicorp.lklB3.BluetoothConnectListener
            public void isConnected(boolean z11, int i13) {
                if (z11) {
                    bandBtStateListener.onConnectBandSucc();
                } else {
                    bandBtStateListener.onConnectBandFail();
                }
            }
        });
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public int getCalorie(LDCalCalorieParameter lDCalCalorieParameter) {
        return (int) LakalaBand.getCalorie(lDCalCalorieParameter.isFemale(), lDCalCalorieParameter.getHeight(), lDCalCalorieParameter.getWeight(), lDCalCalorieParameter.getAge(), lDCalCalorieParameter.getRunsteps(), lDCalCalorieParameter.getWalksteps());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void setAlarmClock(LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum, LDAlarmClockRecord lDAlarmClockRecord) throws UnsupportedEncodingException {
        this.mLandiBand.setAlarmClock(lDAlarmIdEnum.value(), lDAlarmClockRecord.toLandiBytes());
    }

    @Override // com.landicorp.android.band.services.LDBandControllerInterface
    public void updateFirmware(String str, String str2, final LDUpdateFirmwareListener lDUpdateFirmwareListener) {
        UpdataControl updataControlM170500getInstance = UpdataControl.m170500getInstance();
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_VENDOR_RAW);
        deviceInfo.setIdentifier(str);
        IUpdataCallback iUpdataCallback = new IUpdataCallback() { // from class: com.landicorp.android.band.services.LDBandControllerRemote.3
            @Override // com.landicorp.mpos.updata.IUpdataCallback
            public void updataComplete() {
                Log.e(LDBandControllerRemote.this.TAG, "Update Success:");
                LDBandControllerRemote.this.mUpdateCallback = null;
                lDUpdateFirmwareListener.updateComplete();
            }

            @Override // com.landicorp.mpos.updata.IUpdataCallback
            public void updataError(int i11) {
                Log.e(LDBandControllerRemote.this.TAG, "Update Error:" + i11);
                LDBandControllerRemote.this.mUpdateCallback = null;
                lDUpdateFirmwareListener.updateError(i11);
            }

            @Override // com.landicorp.mpos.updata.IUpdataCallback
            public void updateProgress(float f11) {
                Log.e(LDBandControllerRemote.this.TAG, "Update Progress:" + f11);
                lDUpdateFirmwareListener.updateProgress((int) (f11 * 100.0f));
            }
        };
        this.mUpdateCallback = iUpdataCallback;
        updataControlM170500getInstance.LaunchUpdataFirmware(this.mContext, str2, deviceInfo, iUpdataCallback, true, true, null, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
    }
}
