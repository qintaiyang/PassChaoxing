package com.landicorp.bandBase;

import com.landicorp.command.BandDeviceInfo;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface BasicReaderListeners {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AddAidListener extends OnErrorListener {
        void onAddAidSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AddPubKeyCipherListener extends OnErrorListener {
        void onAddPubKeyCipherSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AddPubKeyListener extends OnErrorListener {
        void onAddPubKeySucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BackLightOffListener extends OnErrorListener {
        void onBackLightOffSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BackLightOnListener extends OnErrorListener {
        void onBackLightOnSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BindBandListener extends OnErrorListener {
        void onBindBandSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CancelTradeListener extends OnErrorListener {
        void onCancelTradeSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CardType {
        MAGNETIC_CARD,
        IC_CARD,
        RF_CARD;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CardType[] valuesCustom() {
            CardType[] cardTypeArrValuesCustom = values();
            int length = cardTypeArrValuesCustom.length;
            CardType[] cardTypeArr = new CardType[length];
            System.arraycopy(cardTypeArrValuesCustom, 0, cardTypeArr, 0, length);
            return cardTypeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CheckICCardOnListener extends OnErrorListener {
        void onCheckICCardOnSucc(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ClearAidsListener extends OnErrorListener {
        void onClearAidsSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ClearReversalListener extends OnErrorListener {
        void onClearReversalSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ClearScreenAndBackLightOffListener extends OnErrorListener {
        void onClearScreenAndBackLightOffSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ClearScreenListener extends OnErrorListener {
        void onClearScreenSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CloseDeviceListener {
        void closeSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CryptType {
        CRYPT_A,
        CRYPT_B;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static CryptType[] valuesCustom() {
            CryptType[] cryptTypeArrValuesCustom = values();
            int length = cryptTypeArrValuesCustom.length;
            CryptType[] cryptTypeArr = new CryptType[length];
            System.arraycopy(cryptTypeArrValuesCustom, 0, cryptTypeArr, 0, length);
            return cryptTypeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CycleDataTestListener extends OnErrorListener {
        void onRevDataSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DelFilesOrRecordsListener extends OnErrorListener {
        void onDelSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DeleteAidListener extends OnErrorListener {
        void onDeleteAidSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DestroyDeviceListener {
        void destroySucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DeviceElectricity {
        BAD_BATTERY,
        NEED_CHARGE,
        LOW_BATTERY,
        NORMAL_BATTERY,
        HIGH_BATTERY,
        FULL_BATTERY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static DeviceElectricity[] valuesCustom() {
            DeviceElectricity[] deviceElectricityArrValuesCustom = values();
            int length = deviceElectricityArrValuesCustom.length;
            DeviceElectricity[] deviceElectricityArr = new DeviceElectricity[length];
            System.arraycopy(deviceElectricityArrValuesCustom, 0, deviceElectricityArr, 0, length);
            return deviceElectricityArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DisplayLinesListener extends OnErrorListener {
        void onDisplayLinesSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface EnterFirmwareUpdateModeListener extends OnErrorListener {
        void onEnterFirmwareUpdateModeSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface FlushBalanceListener extends OnErrorListener {
        void onFlushBalanceSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetDateTimeListener extends OnErrorListener {
        void onGetDateTimeSucc(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetDeviceElectricityListener extends OnErrorListener {
        void onGetDeviceElectricitySucc(DeviceElectricity deviceElectricity);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetDeviceInfoListener extends OnErrorListener {
        void onGetDeviceInfoSucc(BandDeviceInfo bandDeviceInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetPersonalParamListener extends OnErrorListener {
        void onGetPersonalParam(PersonalParams personalParams);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetPrintStateListener extends OnErrorListener {
        void onGetPrintStateSucc(PrintState printState);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface GetTlvTagDataListener extends OnErrorListener {
        void onGetTlvTagDataSucc(Map<Integer, byte[]> map);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KeyType {
        MASTER_KEY,
        PIN_KEY,
        MAC_KEY,
        TDK_KEY,
        Session_KEY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static KeyType[] valuesCustom() {
            KeyType[] keyTypeArrValuesCustom = values();
            int length = keyTypeArrValuesCustom.length;
            KeyType[] keyTypeArr = new KeyType[length];
            System.arraycopy(keyTypeArrValuesCustom, 0, keyTypeArr, 0, length);
            return keyTypeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LightOffListener extends OnErrorListener {
        void onLightOffSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LightOnListener extends OnErrorListener {
        void onLightOnSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LoadMasterKeyListener extends OnErrorListener {
        void onLoadMasterKeySucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LoadX509CrtListener extends OnErrorListener {
        void onLoadX509CrtSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OpenDeviceListener {
        void openFail();

        void openSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PowerDownICCardListener extends OnErrorListener {
        void onPowerDownICCardSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PowerUpICCardListener extends OnErrorListener {
        void onPowerUpICCardSucc(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PrintListener extends OnErrorListener {
        void onPrintSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PrintState {
        PRINT_NORMAL,
        OUT_OF_PAPER,
        PRINT_BUSY,
        NOT_RESPONSE,
        PRINT_ERROR,
        LOW_BATTERY,
        NO_BATTERY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static PrintState[] valuesCustom() {
            PrintState[] printStateArrValuesCustom = values();
            int length = printStateArrValuesCustom.length;
            PrintState[] printStateArr = new PrintState[length];
            System.arraycopy(printStateArrValuesCustom, 0, printStateArr, 0, length);
            return printStateArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum QpbocStartTrade {
        OFFLINE_APPROVE,
        OFFLINE_REFUSE,
        TURN_ONLINE,
        TURN_PAYOFF,
        FAILURE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static QpbocStartTrade[] valuesCustom() {
            QpbocStartTrade[] qpbocStartTradeArrValuesCustom = values();
            int length = qpbocStartTradeArrValuesCustom.length;
            QpbocStartTrade[] qpbocStartTradeArr = new QpbocStartTrade[length];
            System.arraycopy(qpbocStartTradeArrValuesCustom, 0, qpbocStartTradeArr, 0, length);
            return qpbocStartTradeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum QuerryMasterKeyResult {
        HAS_MATERKEY,
        NO_MASTERKEY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static QuerryMasterKeyResult[] valuesCustom() {
            QuerryMasterKeyResult[] querryMasterKeyResultArrValuesCustom = values();
            int length = querryMasterKeyResultArrValuesCustom.length;
            QuerryMasterKeyResult[] querryMasterKeyResultArr = new QuerryMasterKeyResult[length];
            System.arraycopy(querryMasterKeyResultArrValuesCustom, 0, querryMasterKeyResultArr, 0, length);
            return querryMasterKeyResultArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ReadFilesOrRecordsListener extends OnErrorListener {
        void onReadSucc(byte[] bArr);

        void onReadSuccNeedGoOn(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ReadReversalListener extends OnErrorListener {
        void onReadReversalSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ReadSEL78PageListener extends OnErrorListener {
        void onReadSel78PageSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ReadX509CrtListener extends OnErrorListener {
        void onReadX509CrtSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RequestRSAPinListener extends OnErrorListener {
        void onRequestRSAPinSucc(byte[] bArr, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SendAPDUListener extends OnErrorListener {
        void onSendAPDUSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SendListener {
        void sendFail(int i11);

        void sendSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SendRawDataListener extends OnErrorListener {
        void onSendRawDataSucc(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetAidVersionListener extends OnErrorListener {
        void onSetAidVersionSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetBackLightLevelListener extends OnErrorListener {
        void onSetBackLightLevelSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetDateTimeListener extends OnErrorListener {
        void onSetDateTimeSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetPersonalParamListener extends OnErrorListener {
        void onSetPersonalParam();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetPubKeyVersionListener extends OnErrorListener {
        void onSetPubKeyVersionSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetStepLengthListener extends OnErrorListener {
        void onSetStepLength();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetTerminalInfoListener extends OnErrorListener {
        void onSetTerminalInfoSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SetTlvTagDataListener extends OnErrorListener {
        void onSetTlvTagDataSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SystemPowerManagerListener extends OnErrorListener {
        void onSystemPowerManagerSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface TestCommunicationLinkListener extends OnErrorListener {
        void onTestCommunicationLinkSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum WaitCardType {
        MAGNETIC_CARD,
        IC_CARD,
        MAGNETIC_IC_CARD,
        RF_CARD,
        MAGNETIC_IC_CARD_RFCARD;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static WaitCardType[] valuesCustom() {
            WaitCardType[] waitCardTypeArrValuesCustom = values();
            int length = waitCardTypeArrValuesCustom.length;
            WaitCardType[] waitCardTypeArr = new WaitCardType[length];
            System.arraycopy(waitCardTypeArrValuesCustom, 0, waitCardTypeArr, 0, length);
            return waitCardTypeArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface WaitingCardListener extends OnErrorListener {
        void onProgressMsg(String str);

        void onWaitingCardSucc(CardType cardType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface WaitingCardUnplugListener extends OnErrorListener {
        void onWaitingCardUnplugSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface WriteReversalListener extends OnErrorListener {
        void onWriteReversalSucc();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface WriteSEL78PageListener extends OnErrorListener {
        void onWriteSel78PageSucc();
    }
}
