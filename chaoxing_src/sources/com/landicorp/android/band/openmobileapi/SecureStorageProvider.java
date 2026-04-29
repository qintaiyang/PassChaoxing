package com.landicorp.android.band.openmobileapi;

import com.landicorp.android.band.openmobileapi.internal.ByteArrayConverter;
import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.landicorp.android.band.openmobileapi.util.CommandApdu;
import com.landicorp.android.band.openmobileapi.util.ResponseApdu;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureStorageProvider extends Provider {

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$GetDataP1 */
    private static /* synthetic */ int[] f108333xd3bf857e = null;

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$PutDataP1 */
    private static /* synthetic */ int[] f108334x883a3a77 = null;

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$SelectP1 */
    private static /* synthetic */ int[] f108335x977d60c0 = null;
    public static final byte INS_CREATE_SS_ENTRY = -32;
    public static final byte INS_DELETE_ALL_SS_ENTRIES = -27;
    public static final byte INS_DELETE_SS_ENTRY = -28;
    public static final byte INS_GET_SS_ENTRY_DATA = -54;
    public static final byte INS_GET_SS_ENTRY_ID = -78;
    public static final byte INS_PING_SS_APPLET = -86;
    public static final byte INS_PUT_SS_ENTRY_DATA = -38;
    public static final byte INS_SELECT_SS_ENTRY = -91;
    public static final int MAX_TITLE_LENGTH = 60;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum GetDataP1 {
        Size,
        First,
        Next;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static GetDataP1[] valuesCustom() {
            GetDataP1[] getDataP1ArrValuesCustom = values();
            int length = getDataP1ArrValuesCustom.length;
            GetDataP1[] getDataP1Arr = new GetDataP1[length];
            System.arraycopy(getDataP1ArrValuesCustom, 0, getDataP1Arr, 0, length);
            return getDataP1Arr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ProcessingException extends Exception {
        private int mSwValue;

        private ProcessingException(int i11) {
            this.mSwValue = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getSwValue() {
            return this.mSwValue;
        }

        public /* synthetic */ ProcessingException(SecureStorageProvider secureStorageProvider, int i11, ProcessingException processingException) {
            this(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PutDataP1 {
        Size,
        First,
        Next;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static PutDataP1[] valuesCustom() {
            PutDataP1[] putDataP1ArrValuesCustom = values();
            int length = putDataP1ArrValuesCustom.length;
            PutDataP1[] putDataP1Arr = new PutDataP1[length];
            System.arraycopy(putDataP1ArrValuesCustom, 0, putDataP1Arr, 0, length);
            return putDataP1Arr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SelectP1 {
        Id,
        First,
        Next;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static SelectP1[] valuesCustom() {
            SelectP1[] selectP1ArrValuesCustom = values();
            int length = selectP1ArrValuesCustom.length;
            SelectP1[] selectP1Arr = new SelectP1[length];
            System.arraycopy(selectP1ArrValuesCustom, 0, selectP1Arr, 0, length);
            return selectP1Arr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void sendPutDataCommand(PutDataP1 putDataP1, byte[] bArr) throws ProcessingException, IOException {
        byte b11;
        int i11 = m114691x883a3a77()[putDataP1.ordinal()];
        if (i11 == 1) {
            b11 = 0;
        } else if (i11 == 2) {
            b11 = 1;
        } else if (i11 == 3) {
            b11 = 2;
        }
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, (byte) -38, b11, (byte) 0, bArr).toByteArray())).getSwValue();
        if (swValue != 36864) {
            throw new ProcessingException(this, swValue, null);
        }
    }

    private String sendSelectCommand(SelectP1 selectP1, int i11) throws ProcessingException, IOException {
        CommandApdu commandApdu;
        int i12 = m114692x977d60c0()[selectP1.ordinal()];
        ProcessingException processingException = null;
        if (i12 != 1) {
            commandApdu = i12 != 2 ? i12 != 3 ? null : new CommandApdu(Byte.MIN_VALUE, (byte) -91, (byte) 2, (byte) 0, 0) : new CommandApdu(Byte.MIN_VALUE, (byte) -91, (byte) 1, (byte) 0, 0);
        } else {
            byte[] bArr = new byte[2];
            System.arraycopy(ByteArrayConverter.intToByteArray(i11), 2, bArr, 0, 2);
            commandApdu = new CommandApdu(Byte.MIN_VALUE, (byte) -91, (byte) 0, (byte) 0, bArr, 0);
        }
        ResponseApdu responseApdu = new ResponseApdu(getChannel().transmit(commandApdu.toByteArray()));
        int swValue = responseApdu.getSwValue();
        if (swValue == 36864) {
            return new String(responseApdu.getData(), "UTF-8");
        }
        throw new ProcessingException(this, swValue, processingException);
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$GetDataP1 */
    public static /* synthetic */ int[] m114690xd3bf857e() {
        int[] iArr = f108333xd3bf857e;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[GetDataP1.valuesCustom().length];
        try {
            iArr2[GetDataP1.First.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[GetDataP1.Next.ordinal()] = 3;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[GetDataP1.Size.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        f108333xd3bf857e = iArr2;
        return iArr2;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$PutDataP1 */
    public static /* synthetic */ int[] m114691x883a3a77() {
        int[] iArr = f108334x883a3a77;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[PutDataP1.valuesCustom().length];
        try {
            iArr2[PutDataP1.First.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[PutDataP1.Next.ordinal()] = 3;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[PutDataP1.Size.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        f108334x883a3a77 = iArr2;
        return iArr2;
    }

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$openmobileapi$SecureStorageProvider$SelectP1 */
    public static /* synthetic */ int[] m114692x977d60c0() {
        int[] iArr = f108335x977d60c0;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[SelectP1.valuesCustom().length];
        try {
            iArr2[SelectP1.First.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[SelectP1.Id.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[SelectP1.Next.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f108335x977d60c0 = iArr2;
        return iArr2;
    }

    private int sendGetIdCommand(String str) throws ProcessingException, IOException {
        ResponseApdu responseApdu = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, (byte) -78, (byte) 0, (byte) 0, str.getBytes(), 2).toByteArray()));
        int swValue = responseApdu.getSwValue();
        if (swValue == 36864) {
            return ByteArrayConverter.byteArrayToInt(responseApdu.getData());
        }
        throw new ProcessingException(this, swValue, null);
    }

    private boolean sendPingCommand() {
        return new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, (byte) -86, (byte) 0, (byte) 0).toByteArray())).getSwValue() == 36864;
    }

    public void create(String str, byte[] bArr) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("title"));
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException(ErrorStrings.SES_EMPTY_TITLE);
        }
        if (str.length() > 60) {
            throw new IllegalArgumentException(ErrorStrings.SES_LONG_TITLE);
        }
        try {
            int iSendCreateEntryCommand = sendCreateEntryCommand(str);
            if (bArr == null || bArr.length == 0) {
                return;
            }
            try {
                sendSelectCommand(iSendCreateEntryCommand);
                try {
                    sendPutDataCommand(bArr.length);
                    int i11 = 0;
                    while (i11 < bArr.length) {
                        int length = bArr.length - i11;
                        if (length >= 255) {
                            length = 255;
                        }
                        byte[] bArr2 = new byte[length];
                        System.arraycopy(bArr, i11, bArr2, 0, length);
                        try {
                            sendPutDataCommand(i11 == 0 ? PutDataP1.First : PutDataP1.Next, bArr2);
                            i11 += length;
                        } catch (ProcessingException e11) {
                            try {
                                sendDeleteEntryCommand(iSendCreateEntryCommand);
                            } catch (ProcessingException unused) {
                            }
                            if (e11.getSwValue() == 25985) {
                                throw new IllegalArgumentException(ErrorStrings.SES_CREATE_FAILED_MEMORY);
                            }
                            if (e11.getSwValue() == 27268) {
                                throw new IllegalArgumentException(ErrorStrings.SES_NOT_ENOUGH_MEMORY);
                            }
                            throw new IOException("Create process failed. Put data operation failed: " + ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
                        } catch (IOException e12) {
                            try {
                                sendDeleteEntryCommand(iSendCreateEntryCommand);
                            } catch (ProcessingException unused2) {
                            }
                            throw e12;
                        }
                    }
                } catch (ProcessingException e13) {
                    try {
                        sendDeleteEntryCommand(iSendCreateEntryCommand);
                    } catch (ProcessingException unused3) {
                    }
                    if (e13.getSwValue() == 25985) {
                        throw new IllegalArgumentException(ErrorStrings.SES_CREATE_FAILED_MEMORY);
                    }
                    throw new IOException("Create process failed. Put data operation failed: " + ErrorStrings.unexpectedStatusWord(e13.getSwValue()));
                } catch (IOException e14) {
                    try {
                        sendDeleteEntryCommand(iSendCreateEntryCommand);
                    } catch (ProcessingException unused4) {
                    }
                    throw e14;
                }
            } catch (ProcessingException e15) {
                try {
                    sendDeleteEntryCommand(iSendCreateEntryCommand);
                } catch (ProcessingException unused5) {
                }
                throw new IOException("Create process failed. Select operation failed: " + ErrorStrings.unexpectedStatusWord(e15.getSwValue()));
            } catch (IOException e16) {
                try {
                    sendDeleteEntryCommand(iSendCreateEntryCommand);
                } catch (ProcessingException unused6) {
                }
                throw e16;
            }
        } catch (ProcessingException e17) {
            int swValue = e17.getSwValue();
            if (swValue == 25985) {
                throw new IOException(ErrorStrings.SES_CREATE_FAILED_MEMORY);
            }
            if (swValue != 27010) {
                if (swValue == 27264) {
                    throw new IllegalArgumentException(ErrorStrings.SES_TITLE_EXISTS);
                }
                if (swValue != 27266) {
                    if (swValue == 27268) {
                        throw new IOException(ErrorStrings.SES_NOT_ENOUGH_MEMORY);
                    }
                    throw new IOException(ErrorStrings.unexpectedStatusWord(e17.getSwValue()));
                }
            }
            throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
        }
    }

    public boolean delete(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("title"));
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException(ErrorStrings.SES_EMPTY_TITLE);
        }
        if (str.length() > 60) {
            throw new IllegalArgumentException(ErrorStrings.SES_LONG_TITLE);
        }
        try {
            try {
                return sendDeleteEntryCommand(sendGetIdCommand(str));
            } catch (ProcessingException e11) {
                int swValue = e11.getSwValue();
                if (swValue == 25985) {
                    throw new IOException(ErrorStrings.MEMORY_FAILURE);
                }
                if (swValue != 27010) {
                    throw new IOException(ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
                }
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
        } catch (ProcessingException e12) {
            int swValue2 = e12.getSwValue();
            if (swValue2 == 27010 || swValue2 == 27266) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue2 == 27272) {
                return false;
            }
            throw new IOException(ErrorStrings.unexpectedStatusWord(e12.getSwValue()));
        }
    }

    public void deleteAll() throws IllegalStateException, IOException, SecurityException {
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, INS_DELETE_ALL_SS_ENTRIES, (byte) 0, (byte) 0).toByteArray())).getSwValue();
        if (swValue == 25985) {
            throw new IOException(ErrorStrings.MEMORY_FAILURE);
        }
        if (swValue == 27010 || swValue == 27266) {
            throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
        }
        if (swValue != 36864) {
            throw new IOException(ErrorStrings.unexpectedStatusWord(swValue));
        }
    }

    public boolean exist(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("title"));
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException(ErrorStrings.SES_EMPTY_TITLE);
        }
        if (str.length() > 60) {
            throw new IllegalArgumentException(ErrorStrings.SES_LONG_TITLE);
        }
        try {
            sendGetIdCommand(str);
            return true;
        } catch (ProcessingException e11) {
            int swValue = e11.getSwValue();
            if (swValue == 27010 || swValue == 27266) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue == 27272) {
                return false;
            }
            throw new IOException(ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0026, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] list() throws IllegalStateException, IOException, SecurityException {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(sendSelectCommand(SelectP1.First));
            z11 = false;
        } catch (ProcessingException e11) {
            int swValue = e11.getSwValue();
            if (swValue == 27010 || swValue == 27266) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue != 27272) {
                throw new IOException(ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
            }
            z11 = true;
        }
        while (!z11) {
            try {
                arrayList.add(sendSelectCommand(SelectP1.Next));
            } catch (ProcessingException e12) {
                int swValue2 = e12.getSwValue();
                if (swValue2 == 27010) {
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                }
                if (swValue2 != 27272) {
                    throw new IOException(ErrorStrings.unexpectedStatusWord(e12.getSwValue()));
                }
                z11 = true;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public byte[] read(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("title"));
        }
        if (str.length() == 0 || str.length() > 60) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("title"));
        }
        try {
            try {
                sendSelectCommand(sendGetIdCommand(str));
                try {
                    int iByteArrayToInt = ByteArrayConverter.byteArrayToInt(sendGetDataCommand(GetDataP1.Size));
                    byte[] bArr = new byte[iByteArrayToInt];
                    int length = 0;
                    while (length < iByteArrayToInt) {
                        try {
                            byte[] bArrSendGetDataCommand = sendGetDataCommand(length == 0 ? GetDataP1.First : GetDataP1.Next);
                            System.arraycopy(bArrSendGetDataCommand, 0, bArr, length, bArrSendGetDataCommand.length);
                            length += bArrSendGetDataCommand.length;
                        } catch (ProcessingException e11) {
                            if (e11.getSwValue() != 27010) {
                                throw new IOException(ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
                            }
                            throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                        }
                    }
                    return bArr;
                } catch (ProcessingException e12) {
                    if (e12.getSwValue() != 27010) {
                        throw new IOException(ErrorStrings.unexpectedStatusWord(e12.getSwValue()));
                    }
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                }
            } catch (ProcessingException e13) {
                if (e13.getSwValue() != 27010) {
                    throw new IOException(ErrorStrings.unexpectedStatusWord(e13.getSwValue()));
                }
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
        } catch (ProcessingException e14) {
            int swValue = e14.getSwValue();
            if (swValue == 27010 || swValue == 27266) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue == 27272) {
                return new byte[0];
            }
            throw new IOException(ErrorStrings.unexpectedStatusWord(e14.getSwValue()));
        }
    }

    public void update(String str, byte[] bArr) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull("title"));
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException(ErrorStrings.SES_EMPTY_TITLE);
        }
        if (str.length() > 60) {
            throw new IllegalArgumentException(ErrorStrings.SES_LONG_TITLE);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        try {
            int iSendGetIdCommand = sendGetIdCommand(str);
            try {
                sendSelectCommand(iSendGetIdCommand);
                byte[] bArr2 = read(str);
                try {
                    sendPutDataCommand(bArr.length);
                    int length = 0;
                    while (length < bArr.length) {
                        int length2 = bArr.length - length;
                        byte[] bArr3 = length2 < 65535 ? new byte[length2] : new byte[length2];
                        System.arraycopy(bArr, length, bArr3, 0, bArr3.length);
                        try {
                            sendPutDataCommand(length == 0 ? PutDataP1.First : PutDataP1.Next, bArr3);
                            length += bArr3.length;
                        } catch (ProcessingException e11) {
                            try {
                                sendDeleteEntryCommand(iSendGetIdCommand);
                                create(str, bArr2);
                            } catch (ProcessingException unused) {
                            }
                            if (e11.getSwValue() == 25985) {
                                throw new IllegalArgumentException(ErrorStrings.SES_CREATE_FAILED_MEMORY);
                            }
                            if (e11.getSwValue() == 27268) {
                                throw new IllegalArgumentException(ErrorStrings.SES_NOT_ENOUGH_MEMORY);
                            }
                            throw new IOException("Update process failed. Put data operation failed: " + ErrorStrings.unexpectedStatusWord(e11.getSwValue()));
                        } catch (IOException e12) {
                            try {
                                sendDeleteEntryCommand(iSendGetIdCommand);
                                create(str, bArr2);
                            } catch (ProcessingException unused2) {
                            }
                            throw e12;
                        }
                    }
                } catch (ProcessingException e13) {
                    int swValue = e13.getSwValue();
                    if (swValue == 25985) {
                        throw new IllegalArgumentException(ErrorStrings.SES_CREATE_FAILED_MEMORY);
                    }
                    if (swValue == 27268) {
                        throw new IllegalArgumentException(ErrorStrings.SES_NOT_ENOUGH_MEMORY);
                    }
                    throw new IOException(ErrorStrings.unexpectedStatusWord(e13.getSwValue()));
                }
            } catch (ProcessingException e14) {
                if (e14.getSwValue() == 27010) {
                    throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
                }
                throw new IOException(ErrorStrings.unexpectedStatusWord(e14.getSwValue()));
            }
        } catch (ProcessingException e15) {
            int swValue2 = e15.getSwValue();
            if (swValue2 == 27010 || swValue2 == 27266) {
                throw new SecurityException(ErrorStrings.SECURITY_STATUS_NOT_SATISFIED);
            }
            if (swValue2 == 27272) {
                throw new IllegalArgumentException(ErrorStrings.SES_NO_ENTRY_SELECTED);
            }
            throw new IOException(ErrorStrings.unexpectedStatusWord(e15.getSwValue()));
        }
    }

    public SecureStorageProvider(Channel channel) throws IllegalStateException {
        super(channel);
        if (sendPingCommand()) {
        } else {
            throw new IllegalStateException(ErrorStrings.SES_APP_NOT_PRESENT);
        }
    }

    private int sendCreateEntryCommand(String str) throws ProcessingException, IOException {
        ResponseApdu responseApdu = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, INS_CREATE_SS_ENTRY, (byte) 0, (byte) 0, str.getBytes(), 2).toByteArray()));
        int swValue = responseApdu.getSwValue();
        if (swValue == 36864) {
            return ByteArrayConverter.byteArrayToInt(responseApdu.getData());
        }
        throw new ProcessingException(this, swValue, null);
    }

    private boolean sendDeleteEntryCommand(int i11) throws ProcessingException, IOException {
        byte[] bArrIntToByteArray = ByteArrayConverter.intToByteArray(i11);
        int swValue = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, INS_DELETE_SS_ENTRY, bArrIntToByteArray[2], bArrIntToByteArray[3]).toByteArray())).getSwValue();
        if (swValue == 36864) {
            return true;
        }
        if (swValue == 27272) {
            return false;
        }
        throw new ProcessingException(this, swValue, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] sendGetDataCommand(GetDataP1 getDataP1) throws ProcessingException, IOException {
        byte b11;
        int i11 = m114690xd3bf857e()[getDataP1.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    b11 = 2;
                }
            } else {
                b11 = 1;
            }
        } else {
            b11 = 0;
        }
        ResponseApdu responseApdu = new ResponseApdu(getChannel().transmit(new CommandApdu(Byte.MIN_VALUE, (byte) -54, b11, (byte) 0, 0).toByteArray()));
        int swValue = responseApdu.getSwValue();
        if (swValue == 36864) {
            return responseApdu.getData();
        }
        throw new ProcessingException(this, swValue, null);
    }

    private void sendPutDataCommand(int i11) throws ProcessingException, IOException {
        byte[] bArr = new byte[2];
        System.arraycopy(ByteArrayConverter.intToByteArray(i11), 2, bArr, 0, 2);
        sendPutDataCommand(PutDataP1.Size, bArr);
    }

    private String sendSelectCommand(SelectP1 selectP1) throws IOException, ProcessingException, IllegalArgumentException {
        if (selectP1 != SelectP1.Id) {
            return sendSelectCommand(selectP1, 0);
        }
        throw new IllegalArgumentException();
    }

    private String sendSelectCommand(int i11) throws IOException, ProcessingException {
        return sendSelectCommand(SelectP1.Id, i11);
    }
}
