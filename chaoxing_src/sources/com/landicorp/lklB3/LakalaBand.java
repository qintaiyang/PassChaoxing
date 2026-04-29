package com.landicorp.lklB3;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.landicorp.bandBase.BasicBand;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.bandBase.PersonalParams;
import com.landicorp.command.BandCapability;
import com.landicorp.command.BandDeviceInfo;
import com.landicorp.lklB3.customer.LandiCustomer;
import com.landicorp.mpos.updata.IUpdataCallback;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.robert.comm.api.DeviceInfo;
import com.landicorp.robert.comm.util.StringUtil;
import com.landicorp.smartband.updata.UpdataControl;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import l30.C37316a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"UseSparseArrays"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LakalaBand {
    public static final String DEF_LIB_VERSION = "LakalaB3_V1.1.10_20170906";
    private static LakalaBand mBasicSimpleReader;
    private LandiCustomer basicBand;
    private Context context;
    private boolean flag = false;
    private String macAddress = null;
    private GetDeviceInfo devInfo = null;
    private HeathDataChangeListener healthDataChangeListener = null;
    String atrString = null;
    byte[] apduRlt = null;
    byte[] selData = null;
    String dateTimeStr = null;
    Map<Integer, byte[]> tagValues = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class HeathDataBroadCast extends BroadcastReceiver {
        public HeathDataBroadCast() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("HeathDataBroadCast", StringUtil.byte2HexStr(intent.getByteArrayExtra("heathData")));
            byte[] byteArrayExtra = intent.getByteArrayExtra("heathData");
            if (byteArrayExtra == null || byteArrayExtra.length < 3 || LakalaBand.this.healthDataChangeListener == null) {
                return;
            }
            LakalaBand.this.healthDataChangeListener.onStepChange((byteArrayExtra[1] & 255) + ((byteArrayExtra[2] & 255) * 256));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ReceiveBroadCast extends BroadcastReceiver {
        public ReceiveBroadCast() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("LakalaBand", "BandDisconnect 设备断开了连接");
        }
    }

    private boolean readFile(byte b11, boolean z11, byte[] bArr, final ByteArrayOutputStream byteArrayOutputStream) throws InterruptedException {
        this.flag = false;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.readFileOrRecords(b11, z11, bArr, new BasicReaderListeners.ReadFilesOrRecordsListener() { // from class: com.landicorp.lklB3.LakalaBand.17
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.ReadFilesOrRecordsListener
            public void onReadSucc(byte[] bArr2) throws IOException {
                try {
                    byteArrayOutputStream.write(bArr2);
                    countDownLatch.countDown();
                } catch (IOException e11) {
                    e11.printStackTrace();
                    countDownLatch.countDown();
                }
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.ReadFilesOrRecordsListener
            public void onReadSuccNeedGoOn(byte[] bArr2) throws IOException {
                try {
                    byteArrayOutputStream.write(bArr2);
                    LakalaBand.this.flag = true;
                    countDownLatch.countDown();
                } catch (IOException e11) {
                    e11.printStackTrace();
                    countDownLatch.countDown();
                }
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public synchronized void changeBTName(String str) {
        if (str != null) {
            if (str.length() != 0) {
                try {
                    setTLVData(LakalaB3TagDef.btname_tag, str.getBytes("gbk"));
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public synchronized byte[] communication(ICCardSlot iCCardSlot, byte[] bArr) {
        this.apduRlt = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.sendAPDU((byte) 5, bArr, new BasicReaderListeners.SendAPDUListener() { // from class: com.landicorp.lklB3.LakalaBand.6
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.SendAPDUListener
            public void onSendAPDUSucc(byte[] bArr2) {
                LakalaBand.this.apduRlt = bArr2;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.apduRlt;
    }

    public void connectDevice(final String str, final BluetoothConnectListener bluetoothConnectListener) {
        Log.e("LakalaBand", "lib Ver = " + getLibVersion());
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setIdentifier(str);
        this.basicBand.openDevice(deviceInfo, new BasicReaderListeners.OpenDeviceListener() { // from class: com.landicorp.lklB3.LakalaBand.1
            @Override // com.landicorp.bandBase.BasicReaderListeners.OpenDeviceListener
            public void openFail() {
                bluetoothConnectListener.isConnected(false, -1);
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.OpenDeviceListener
            public void openSucc() {
                LakalaBand.this.macAddress = str;
                bluetoothConnectListener.isConnected(true, 0);
            }
        });
    }

    public boolean connectDeviceSync(String str) {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setIdentifier(str);
        return this.basicBand.openDeviceSync(deviceInfo);
    }

    public synchronized boolean deviceBinding(byte[] bArr) {
        this.flag = false;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.bindBand(bArr, new BasicReaderListeners.BindBandListener() { // from class: com.landicorp.lklB3.LakalaBand.10
            @Override // com.landicorp.bandBase.BasicReaderListeners.BindBandListener
            public void onBindBandSucc() {
                LakalaBand.this.flag = true;
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public synchronized void findBracelet(byte[] bArr) {
        setTLVData(LakalaB3TagDef.findbracelet, bArr);
    }

    public synchronized void flushBalance(byte[] bArr) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.flushBalance(bArr, new BasicReaderListeners.FlushBalanceListener() { // from class: com.landicorp.lklB3.LakalaBand.9
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.FlushBalanceListener
            public void onFlushBalanceSucc() {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    public synchronized int getCurrentCalorie() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.calorie_tag);
        if (tLVData == null || tLVData.length != 4) {
            return 0;
        }
        return (tLVData[3] & 255) | ((tLVData[0] & 255) << 24) | ((tLVData[1] & 255) << 16) | ((tLVData[2] & 255) << 8);
    }

    public synchronized int getCurrentDistance() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.distance_tag);
        if (tLVData == null || tLVData.length != 4) {
            return 0;
        }
        return (tLVData[3] & 255) | ((tLVData[0] & 255) << 24) | ((tLVData[1] & 255) << 16) | ((tLVData[2] & 255) << 8);
    }

    public synchronized int getCurrentSteps() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.currentSteps_tag);
        if (tLVData == null) {
            return 0;
        }
        return ((tLVData[0] & 255) * 256) + (tLVData[1] & 255);
    }

    public GetDeviceInfo getDeviceInfo() throws InterruptedException {
        this.devInfo = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.getDeviceInfo(new BasicReaderListeners.GetDeviceInfoListener() { // from class: com.landicorp.lklB3.LakalaBand.15
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.GetDeviceInfoListener
            public void onGetDeviceInfoSucc(BandDeviceInfo bandDeviceInfo) {
                LakalaBand.this.devInfo = new GetDeviceInfo();
                LakalaBand.this.devInfo.bandCap = new BandCapability(new byte[4]);
                LakalaBand.this.devInfo.lakalasn = bandDeviceInfo.clientSN;
                LakalaBand.this.devInfo.ksn = bandDeviceInfo.pinpadSN;
                LakalaBand.this.devInfo.f108353sn = bandDeviceInfo.terminalSn;
                LakalaBand.this.devInfo.firmwareVersion = bandDeviceInfo.userSoftVer;
                LakalaBand.this.devInfo.cardScirptVer = bandDeviceInfo.cardScriptVersion;
                String str = bandDeviceInfo.bandAllocation;
                if (str == null || str.length() <= 0) {
                    LakalaBand.this.devInfo.bandAllocation = "Lakala_BJ";
                } else {
                    LakalaBand.this.devInfo.bandAllocation = bandDeviceInfo.bandAllocation;
                }
                String str2 = bandDeviceInfo.customDevType;
                if (str2 == null || str2.length() <= 0) {
                    LakalaBand.this.devInfo.bandType = "LakalaB3";
                } else {
                    LakalaBand.this.devInfo.bandType = bandDeviceInfo.customDevType;
                }
                LakalaBand.this.devInfo.bandCap = bandDeviceInfo.bandCapability;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.devInfo;
    }

    public synchronized int getHandUpBackLightTime() {
        byte[] tLVData = getTLVData(65298);
        if (tLVData == null) {
            return 0;
        }
        return ((tLVData[0] & 255) * 256) + (tLVData[1] & 255);
    }

    public synchronized int getHearRate() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.heartRate_tag);
        if (tLVData == null) {
            return 0;
        }
        return ((tLVData[0] & 255) * 256) + (tLVData[1] & 255);
    }

    public synchronized int getHeartRateWarningValue() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.heartratewarningvalue_tag);
        if (tLVData == null || tLVData.length != 1) {
            return 0;
        }
        return tLVData[0] & 255;
    }

    @SuppressLint({"SimpleDateFormat"})
    public synchronized Date getSysTime() {
        this.dateTimeStr = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.getDateTime(new BasicReaderListeners.GetDateTimeListener() { // from class: com.landicorp.lklB3.LakalaBand.12
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.GetDateTimeListener
            public void onGetDateTimeSucc(String str) {
                LakalaBand.this.dateTimeStr = str;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        if (this.dateTimeStr == null) {
            return null;
        }
        try {
            return new SimpleDateFormat(C37316a.f137891a).parse(this.dateTimeStr);
        } catch (ParseException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public synchronized Map<Integer, byte[]> getTLVtagsData(Set<Integer> set) {
        this.tagValues = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.getTLVtagsData(set, new BasicReaderListeners.GetTlvTagDataListener() { // from class: com.landicorp.lklB3.LakalaBand.14
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.GetTlvTagDataListener
            public void onGetTlvTagDataSucc(Map<Integer, byte[]> map) {
                LakalaBand.this.tagValues = map;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.tagValues;
    }

    public synchronized int getTouchBackLightTime() {
        byte[] tLVData = getTLVData(65296);
        if (tLVData == null) {
            return 0;
        }
        return ((tLVData[0] & 255) * 256) + (tLVData[1] & 255);
    }

    public synchronized byte[] powerOn(ICCardSlot iCCardSlot) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.atrString = null;
        this.basicBand.powerUpICCard((byte) 5, new BasicReaderListeners.PowerUpICCardListener() { // from class: com.landicorp.lklB3.LakalaBand.5
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                Log.e("powerOn", i11 + str);
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.PowerUpICCardListener
            public void onPowerUpICCardSucc(String str) {
                LakalaBand.this.atrString = str;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        String str = this.atrString;
        if (str == null) {
            return null;
        }
        return StringUtil.hexStr2Bytes(str);
    }

    public synchronized void poweroff(ICCardSlot iCCardSlot) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.powerDownICCard((byte) 5, new BasicReaderListeners.PowerDownICCardListener() { // from class: com.landicorp.lklB3.LakalaBand.4
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.PowerDownICCardListener
            public void onPowerDownICCardSucc() {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    public synchronized byte[] sel78Read(byte b11) {
        this.selData = null;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.sel78ReadPage(b11, new BasicReaderListeners.ReadSEL78PageListener() { // from class: com.landicorp.lklB3.LakalaBand.7
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.ReadSEL78PageListener
            public void onReadSel78PageSucc(byte[] bArr) {
                LakalaBand.this.selData = bArr;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.selData;
    }

    public synchronized boolean sel78Write(byte b11, byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        this.flag = false;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.sel78WritePage(b11, bArr, new BasicReaderListeners.WriteSEL78PageListener() { // from class: com.landicorp.lklB3.LakalaBand.8
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.WriteSEL78PageListener
            public void onWriteSel78PageSucc() {
                LakalaBand.this.flag = true;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public void setBTSpeedRate(byte b11) {
        setTLVData(LakalaB3TagDef.timedisplayformat_tag, new byte[]{b11});
    }

    public void setBlueToothSpeed(byte b11) {
        setTLVData(LakalaB3TagDef.btspeedrate_tag, new byte[]{b11});
    }

    public void setDisplayFlag(byte b11) {
        setTLVData(LakalaB3TagDef.displayFlag_tag, new byte[]{b11});
    }

    public synchronized void setHandUpBackLightTime(int i11) {
        setTLVData(65298, new byte[]{(byte) ((i11 >> 8) & 255), (byte) (i11 & 255)});
    }

    public synchronized boolean setHeartRateWarningValue(byte b11) {
        return setTLVData(LakalaB3TagDef.heartratewarningvalue_tag, new byte[]{b11});
    }

    public void setHistorySleepRecord(int i11) {
        setTLVData(i11, null);
    }

    public void setHistorySportRecord(int i11) {
        setTLVData(i11, null);
    }

    public synchronized void setPersonalParams(PersonalParams personalParams) {
        if (personalParams == null) {
            return;
        }
        HashMap map = new HashMap();
        byte[] bArr = {(byte) (personalParams.height & 255)};
        byte[] bArr2 = {(byte) (personalParams.weight & 255)};
        int i11 = personalParams.sex == 0 ? 0 : 1;
        map.put(Integer.valueOf(LakalaB3TagDef.height_tag), bArr);
        map.put(Integer.valueOf(LakalaB3TagDef.weight_tag), bArr2);
        map.put(Integer.valueOf(LakalaB3TagDef.sex_tag), new byte[]{(byte) i11});
        map.put(Integer.valueOf(LakalaB3TagDef.birthday_tag), StringUtil.hexStr2Bytes(personalParams.birthDay));
        setTLVtagsData(map);
    }

    public void setRunningDisplayFlag(byte b11) {
        setTLVData(LakalaB3TagDef.runningdisplayFlag_tag, new byte[]{b11});
    }

    public synchronized void setStepLenght(StepLenght stepLenght) {
        if (stepLenght == null) {
            return;
        }
        HashMap map = new HashMap();
        byte[] bArr = {(byte) (stepLenght.run & 255)};
        byte[] bArr2 = {(byte) (stepLenght.walk & 255)};
        map.put(Integer.valueOf(LakalaB3TagDef.runsteplength_tag), bArr);
        map.put(Integer.valueOf(LakalaB3TagDef.walksteplength_tag), bArr2);
        setTLVtagsData(map);
    }

    @SuppressLint({"SimpleDateFormat"})
    public synchronized boolean setSysTime(Date date) {
        if (date == null) {
            return false;
        }
        this.flag = false;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.setDateTime(new SimpleDateFormat(C37316a.f137891a).format(date), new BasicReaderListeners.SetDateTimeListener() { // from class: com.landicorp.lklB3.LakalaBand.11
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.SetDateTimeListener
            public void onSetDateTimeSucc() {
                LakalaBand.this.flag = true;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public synchronized boolean setTLVtagsData(Map<Integer, byte[]> map) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.flag = false;
        this.basicBand.setTLVtagsData(map, new BasicReaderListeners.SetTlvTagDataListener() { // from class: com.landicorp.lklB3.LakalaBand.13
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.SetTlvTagDataListener
            public void onSetTlvTagDataSucc() {
                LakalaBand.this.flag = true;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public void setTimeDisplayFormat(byte b11) {
        setTLVData(LakalaB3TagDef.timedisplayformat_tag, new byte[]{b11});
    }

    public synchronized void setTouchBackLightTime(int i11) {
        setTLVData(65296, new byte[]{(byte) ((i11 >> 8) & 255), (byte) (i11 & 255)});
    }

    public synchronized boolean startRealTimeHeartRate() {
        return setTLVData(LakalaB3TagDef.realtimeheartrate_tag, new byte[]{1});
    }

    public synchronized boolean stopRealTimeHeartRate() {
        return setTLVData(LakalaB3TagDef.realtimeheartrate_tag, new byte[1]);
    }

    public void writeFile(FileType fileType, String str) throws Throwable {
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (fileType != FileType.CARD_SCIRPT) {
                if (fileType == FileType.POWERUP_LOGO && (bArr = getfileBytes(str)) != null) {
                    byteArrayOutputStream.write(bArr);
                }
                return;
            }
            String str2 = "4C414E44492D554E53000000000000002A710100000100000000000000000000000000000000000000000000000000000000000027060000000000000000000030312D30312D303100000000000000000000000000000000000000000000000000000000000000000000000000000000323031362D31322D32302030323A3336A00000008705000062696E00020000000000000000000000000000000000000057442D483153312D555343464720202030312D30312D30312020202020202020323031362D31312D3131202020202020303030202020202020202020202020200D0A";
            byte[] bArr2 = getfileBytes(str);
            if (bArr2 == null) {
                return;
            }
            int length = bArr2.length + 66;
            byte[] bArrHexStr2Bytes = StringUtil.hexStr2Bytes(str2);
            byte[] bArrHexStr2Bytes2 = StringUtil.hexStr2Bytes(String.format("%08x", Integer.valueOf(length)));
            bArrHexStr2Bytes[132] = bArrHexStr2Bytes2[3];
            bArrHexStr2Bytes[133] = bArrHexStr2Bytes2[2];
            bArrHexStr2Bytes[134] = bArrHexStr2Bytes2[1];
            bArrHexStr2Bytes[135] = bArrHexStr2Bytes2[0];
            Log.e("Uns file Info", StringUtil.byte2HexStr(bArrHexStr2Bytes));
            byteArrayOutputStream.write(bArrHexStr2Bytes);
            byteArrayOutputStream.write(bArr2);
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RAW);
            deviceInfo.setIdentifier(this.macAddress);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            UpdataControl.m170500getInstance().LaunchUpdataFirmware(mBasicSimpleReader.context, byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.toByteArray().length, deviceInfo, new IUpdataCallback() { // from class: com.landicorp.lklB3.LakalaBand.19
                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updataComplete() {
                    countDownLatch.countDown();
                }

                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updataError(int i11) {
                    countDownLatch.countDown();
                }

                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updateProgress(float f11) {
                }
            }, false, false, null, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
            try {
                countDownLatch.await();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    public static long getCalorie(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return (long) (z11 ? (((((i15 * 40) * i12) * i11) / 170) / 60) + ((((((i14 * 1.3d) * 40.0d) * i12) * i11) / 170.0d) / 60.0d) : ((((((i15 * 40) * i12) * i11) / 160) / 60) + ((((((i14 * 1.3d) * 40.0d) * i12) * i11) / 160.0d) / 60.0d)) * 0.9d);
    }

    public static synchronized LakalaBand getInstance(Context context) {
        LakalaBand lakalaBand = mBasicSimpleReader;
        if (lakalaBand != null) {
            return lakalaBand;
        }
        try {
            LakalaBand lakalaBand2 = new LakalaBand(context);
            mBasicSimpleReader = lakalaBand2;
            lakalaBand2.context = context;
        } catch (Exception unused) {
            mBasicSimpleReader = null;
        }
        return mBasicSimpleReader;
    }

    public static String getLibVersion() {
        return "LakalaB3_V1.1.10_20170906_" + BasicBand.getLibVersion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static byte[] getfileBytes(String str) throws Throwable {
        File file = new File(str);
        ?? Exists = file.exists();
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            if (Exists == 0) {
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) channel.size());
                    while (channel.read(byteBufferAllocate) > 0) {
                    }
                    byte[] bArrArray = byteBufferAllocate.array();
                    try {
                        channel.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return bArrArray;
                } catch (IOException e13) {
                    e = e13;
                    e.printStackTrace();
                    throw e;
                }
            } catch (IOException e14) {
                e = e14;
            } catch (Throwable th2) {
                th = th2;
                Exists = 0;
                try {
                    abstractInterruptibleChannel.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
                try {
                    Exists.close();
                    throw th;
                } catch (IOException e16) {
                    e16.printStackTrace();
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static synchronized LakalaBand shareInstance() {
        return mBasicSimpleReader;
    }

    public void breakOpenProcess() {
        this.basicBand.breakOpenProcess();
    }

    public void cancelCommand() {
        this.basicBand.cancelExchange();
    }

    public byte[] cycleTest(byte[] bArr) throws InterruptedException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.cycleDataTest(bArr, new BasicReaderListeners.CycleDataTestListener() { // from class: com.landicorp.lklB3.LakalaBand.3
            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.CycleDataTestListener
            public void onRevDataSucc(byte[] bArr2) throws IOException {
                try {
                    byteArrayOutputStream.write(bArr2);
                } catch (IOException e11) {
                    e11.printStackTrace();
                    countDownLatch.countDown();
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean delFilesOrRecords(FileType fileType) throws InterruptedException {
        byte b11;
        if (fileType != FileType.CARD_SCIRPT) {
            b11 = fileType == FileType.HEART_RECORD ? (byte) 3 : fileType == FileType.TRADE_RECORD ? (byte) 4 : fileType == FileType.RUNNING_RECORD ? (byte) 5 : (byte) 1;
        }
        this.flag = false;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.basicBand.delFileOrRecords(b11, new BasicReaderListeners.DelFilesOrRecordsListener() { // from class: com.landicorp.lklB3.LakalaBand.16
            @Override // com.landicorp.bandBase.BasicReaderListeners.DelFilesOrRecordsListener
            public void onDelSucc() {
                LakalaBand.this.flag = true;
                countDownLatch.countDown();
            }

            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.flag;
    }

    public void disconnectLink() {
        Log.e("LakalaBand", "disconnectLink");
        this.basicBand.disconnectLink();
    }

    public boolean isConnected() {
        return this.basicBand.isConnected();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] readFilesOrRecords(FileType fileType, byte[] bArr) {
        byte b11;
        if (fileType != FileType.CARD_SCIRPT) {
            b11 = fileType == FileType.HEART_RECORD ? (byte) 3 : fileType == FileType.TRADE_RECORD ? (byte) 4 : fileType == FileType.RUNNING_RECORD ? (byte) 5 : (byte) 1;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (readFile(b11, true, bArr, byteArrayOutputStream)) {
            while (readFile(b11, false, bArr, byteArrayOutputStream)) {
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public void searchDevice(CommunicationManagerBase.DeviceSearchListener deviceSearchListener, long j11) {
        this.basicBand.searchDevice(deviceSearchListener, false, true, j11);
    }

    public void sendRawExchangeData(byte[] bArr, BasicReaderListeners.SendRawDataListener sendRawDataListener) {
        this.basicBand.sendRawCommand(bArr, sendRawDataListener);
    }

    public void setAppData(String str) {
        if (str == null) {
            return;
        }
        try {
            setTLVData(LakalaB3TagDef.merchant_number, str.getBytes("gbk"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    public void setBatchNum(String str) {
        if (str == null) {
            return;
        }
        try {
            setTLVData(65305, str.getBytes("gbk"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    public void setHeathDataChangeListener(HeathDataChangeListener heathDataChangeListener) {
        this.healthDataChangeListener = heathDataChangeListener;
    }

    public void setLoglevel(int i11) {
        this.basicBand.setLogLevel(i11);
    }

    public void setMerchantName(String str) {
        if (str == null) {
            return;
        }
        try {
            setTLVData(LakalaB3TagDef.merchant_name, str.getBytes("gbk"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    public void setSysDormantTime(int i11, int i12, int i13) {
        HashMap map = new HashMap();
        map.put(65296, new byte[]{(byte) ((i11 >> 8) & 255), (byte) (i11 & 255)});
        map.put(65297, new byte[]{(byte) ((i12 >> 8) & 255), (byte) (i12 & 255)});
        map.put(65298, new byte[]{(byte) ((i13 >> 8) & 255), (byte) (i13 & 255)});
        setTLVtagsData(map);
    }

    public void systemPowerManage(SystemPowerManageType systemPowerManageType) {
        this.basicBand.setSystempPower(systemPowerManageType == SystemPowerManageType.POWER_DOWN ? (byte) 1 : systemPowerManageType == SystemPowerManageType.POWER_SAVE_MODE ? (byte) 2 : systemPowerManageType == SystemPowerManageType.POWER_REBOOT ? (byte) 3 : (byte) 0, new BasicReaderListeners.SystemPowerManagerListener() { // from class: com.landicorp.lklB3.LakalaBand.18
            @Override // com.landicorp.bandBase.BasicReaderListeners.SystemPowerManagerListener
            public void onSystemPowerManagerSucc() {
            }

            @Override // com.landicorp.bandBase.OnErrorListener
            public void onError(int i11, String str) {
            }
        });
    }

    private LakalaBand(Context context) {
        this.basicBand = null;
        this.basicBand = new LandiCustomer(context);
        context.registerReceiver(new ReceiveBroadCast(), new IntentFilter("com.landicorp.bleBroadcast"));
        context.registerReceiver(new HeathDataBroadCast(), new IntentFilter("com.landicorp.healthDataBroadcast"));
    }

    public void clearSleepRecords() {
        setTLVData(LakalaB3TagDef.effectivesleeprecord_tag, null);
    }

    public void clearSportRecords() {
        setTLVData(LakalaB3TagDef.effectivesportrecord_tag, null);
    }

    public byte[] effectiveSleepTaglist() {
        return getTLVData(LakalaB3TagDef.effectivesleeprecord_tag);
    }

    public byte[] effectiveSprotTaglist() {
        return getTLVData(LakalaB3TagDef.effectivesportrecord_tag);
    }

    public byte[] getAlarmClock(int i11) {
        return getTLVData(i11);
    }

    public String getAppData() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.merchant_number);
        if (tLVData != null) {
            try {
                return new String(tLVData, "gbk");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }

    public byte[] getBalanceRemind() {
        return getTLVData(LakalaB3TagDef.balanceremind);
    }

    public String getBatchNum() {
        byte[] tLVData = getTLVData(65305);
        if (tLVData != null) {
            try {
                return new String(tLVData, "gbk");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }

    public Integer getBattery() {
        byte[] tLVData = getTLVData(65290);
        if (tLVData != null) {
            return Integer.valueOf(tLVData[0] & 255);
        }
        return 0;
    }

    public byte[] getCurrentSleepRecord() {
        return getTLVData(LakalaB3TagDef.currentsleeprecord_tag);
    }

    public byte[] getCurrentSleepTarget() {
        return getTLVData(LakalaB3TagDef.currentsleeptarget_tag);
    }

    public byte[] getCurrentSportRecord() {
        return getTLVData(57120);
    }

    public byte[] getCurrentSportTarget() {
        return getTLVData(LakalaB3TagDef.currentsporttarget_tag);
    }

    public byte getDisplayFlag() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.displayFlag_tag);
        if (tLVData == null) {
            return (byte) 0;
        }
        return tLVData[0];
    }

    public byte[] getHandUpCtrl() {
        return getTLVData(LakalaB3TagDef.handupctrl_tag);
    }

    public byte[] getHistorySleepRecord(int i11) {
        return getTLVData(i11);
    }

    public byte[] getHistorySportRecord(int i11) {
        return getTLVData(i11);
    }

    public String getMerchantName() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.merchant_name);
        if (tLVData != null) {
            try {
                return new String(tLVData, "gbk");
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return null;
    }

    public byte[] getNoonBreak() {
        return getTLVData(LakalaB3TagDef.noonbreakset_tag);
    }

    public synchronized PersonalParams getPersonalParams() {
        Integer numValueOf = Integer.valueOf(LakalaB3TagDef.birthday_tag);
        Integer numValueOf2 = Integer.valueOf(LakalaB3TagDef.sex_tag);
        Integer numValueOf3 = Integer.valueOf(LakalaB3TagDef.weight_tag);
        Integer numValueOf4 = Integer.valueOf(LakalaB3TagDef.height_tag);
        synchronized (this) {
            try {
                HashSet hashSet = new HashSet();
                hashSet.add(numValueOf4);
                hashSet.add(numValueOf3);
                hashSet.add(numValueOf2);
                hashSet.add(numValueOf);
                Map<Integer, byte[]> tLVtagsData = getTLVtagsData(hashSet);
                if (tLVtagsData != null) {
                    PersonalParams personalParams = new PersonalParams();
                    byte[] bArr = tLVtagsData.get(numValueOf4);
                    byte[] bArr2 = tLVtagsData.get(numValueOf3);
                    byte[] bArr3 = tLVtagsData.get(numValueOf2);
                    byte[] bArr4 = tLVtagsData.get(numValueOf);
                    if (bArr != null) {
                        personalParams.height = bArr[0] & 255;
                    }
                    if (bArr2 != null) {
                        personalParams.weight = bArr2[0] & 255;
                    }
                    if (bArr3 != null) {
                        personalParams.sex = bArr3[0] & 255;
                    }
                    if (bArr4 != null) {
                        personalParams.birthDay = StringUtil.byte2HexStr(bArr4);
                    }
                    return personalParams;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public byte[] getRemind() {
        return getTLVData(LakalaB3TagDef.setremind);
    }

    public byte getRunningDisplayFlag() {
        byte[] tLVData = getTLVData(LakalaB3TagDef.runningdisplayFlag_tag);
        if (tLVData == null) {
            return (byte) 0;
        }
        return tLVData[0];
    }

    public byte[] getSitRemind() {
        return getTLVData(LakalaB3TagDef.sittingremind_tag);
    }

    public byte[] getSittingRemind() {
        return getTLVData(LakalaB3TagDef.sittingremind_tag);
    }

    public synchronized StepLenght getStepLenght() {
        Integer numValueOf = Integer.valueOf(LakalaB3TagDef.walksteplength_tag);
        Integer numValueOf2 = Integer.valueOf(LakalaB3TagDef.runsteplength_tag);
        synchronized (this) {
            HashSet hashSet = new HashSet();
            hashSet.add(numValueOf2);
            hashSet.add(numValueOf);
            Map<Integer, byte[]> tLVtagsData = getTLVtagsData(hashSet);
            if (tLVtagsData == null) {
                return null;
            }
            byte[] bArr = tLVtagsData.get(numValueOf2);
            byte[] bArr2 = tLVtagsData.get(numValueOf);
            if (bArr != null && bArr2 != null) {
                StepLenght stepLenght = new StepLenght();
                stepLenght.run = bArr[0] & 255;
                stepLenght.walk = bArr2[0] & 255;
                return stepLenght;
            }
            return null;
        }
    }

    public byte[] getTLVData(int i11) {
        if (i11 > 65535) {
            return null;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(i11));
        Map<Integer, byte[]> tLVtagsData = getTLVtagsData(hashSet);
        if (tLVtagsData == null) {
            return null;
        }
        return tLVtagsData.get(Integer.valueOf(i11));
    }

    public void restoreFactory(byte[] bArr) {
        setTLVData(65299, bArr);
    }

    public void setAlarmClock(int i11, byte[] bArr) {
        setTLVData(i11, bArr);
    }

    public void setBalanceRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.balanceremind, bArr);
    }

    public void setCallRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.setcallremind, bArr);
    }

    public void setCurrentSleepRecord() {
        setTLVData(LakalaB3TagDef.currentsleeprecord_tag, null);
    }

    public void setCurrentSleepTarget(byte[] bArr) {
        setTLVData(LakalaB3TagDef.currentsleeptarget_tag, bArr);
    }

    public void setCurrentSportRecord() {
        setTLVData(57120, null);
    }

    public void setCurrentSportTarget(byte[] bArr) {
        setTLVData(LakalaB3TagDef.currentsporttarget_tag, bArr);
    }

    public void setHandUpCtrl(byte[] bArr) {
        setTLVData(LakalaB3TagDef.handupctrl_tag, bArr);
    }

    public void setNoonBreak(byte[] bArr) {
        setTLVData(LakalaB3TagDef.noonbreakset_tag, bArr);
    }

    public void setRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.setremind, bArr);
    }

    public void setShortMsgRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.setshortmsgremind, bArr);
    }

    public void setSitRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.sittingremind_tag, bArr);
    }

    public void setSittingRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.sittingremind_tag, bArr);
    }

    public void setSocialRemind(byte[] bArr) {
        setTLVData(LakalaB3TagDef.setsocialremind, bArr);
    }

    public boolean setTLVData(int i11, byte[] bArr) {
        if (i11 > 65535) {
            return false;
        }
        HashMap map = new HashMap();
        map.put(Integer.valueOf(i11), bArr);
        return setTLVtagsData(map);
    }

    public boolean connectDeviceSync(String str, int i11, int i12) {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setIdentifier(str);
        return this.basicBand.openDeviceSync(deviceInfo, i11, i12);
    }

    public void connectDevice(final String str, int i11, int i12, final BluetoothConnectListener bluetoothConnectListener) throws Throwable {
        Log.e("LakalaBand", "lib Ver = " + getLibVersion());
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setIdentifier(str);
        this.basicBand.openDevice(deviceInfo, i11, i12, new BasicReaderListeners.OpenDeviceListener() { // from class: com.landicorp.lklB3.LakalaBand.2
            @Override // com.landicorp.bandBase.BasicReaderListeners.OpenDeviceListener
            public void openFail() {
                bluetoothConnectListener.isConnected(false, -1);
            }

            @Override // com.landicorp.bandBase.BasicReaderListeners.OpenDeviceListener
            public void openSucc() {
                LakalaBand.this.macAddress = str;
                bluetoothConnectListener.isConnected(true, 0);
            }
        });
    }

    public void writeFile(FileType fileType, byte[] bArr) throws InterruptedException, IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (fileType == FileType.CARD_SCIRPT) {
                int length = bArr.length + 66;
                byte[] bArrHexStr2Bytes = StringUtil.hexStr2Bytes("4C414E44492D554E53000000000000002A710100000100000000000000000000000000000000000000000000000000000000000027060000000000000000000030312D30312D303100000000000000000000000000000000000000000000000000000000000000000000000000000000323031362D31322D32302030323A3336A00000008705000062696E00020000000000000000000000000000000000000057442D483153312D555343464720202030312D30312D30312020202020202020323031362D31312D3131202020202020303030202020202020202020202020200D0A");
                byte[] bArrHexStr2Bytes2 = StringUtil.hexStr2Bytes(String.format("%08x", Integer.valueOf(length)));
                bArrHexStr2Bytes[132] = bArrHexStr2Bytes2[3];
                bArrHexStr2Bytes[133] = bArrHexStr2Bytes2[2];
                bArrHexStr2Bytes[134] = bArrHexStr2Bytes2[1];
                bArrHexStr2Bytes[135] = bArrHexStr2Bytes2[0];
                Log.e("Uns file Info", StringUtil.byte2HexStr(bArrHexStr2Bytes));
                byteArrayOutputStream.write(bArrHexStr2Bytes);
            } else if (fileType != FileType.POWERUP_LOGO) {
                return;
            }
            byteArrayOutputStream.write(bArr);
            Log.e("file Info", StringUtil.byte2HexStr(byteArrayOutputStream.toByteArray()));
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel.BLUETOOTH_LOW_ENERGY_RAW);
            deviceInfo.setIdentifier(this.macAddress);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            UpdataControl.m170500getInstance().LaunchUpdataFirmware(mBasicSimpleReader.context, byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.toByteArray().length, deviceInfo, new IUpdataCallback() { // from class: com.landicorp.lklB3.LakalaBand.20
                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updataComplete() {
                    countDownLatch.countDown();
                }

                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updataError(int i11) {
                    countDownLatch.countDown();
                }

                @Override // com.landicorp.mpos.updata.IUpdataCallback
                public void updateProgress(float f11) {
                }
            }, false, false, null, CommunicationManagerBase.CommunicationMode.MODE_DUPLEX);
            try {
                countDownLatch.await();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }
}
