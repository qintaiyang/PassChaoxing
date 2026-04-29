package com.landicorp.android.band.openmobileapi;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.internal.ByteArrayConverter;
import com.landicorp.android.band.openmobileapi.internal.DerTlvCoder;
import com.landicorp.android.band.openmobileapi.internal.DerTlvParser;
import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.landicorp.android.band.openmobileapi.internal.OidParser;
import com.landicorp.android.band.openmobileapi.internal.TlvEntryWrapper;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p865pv.C39136a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PKCS15Provider extends Provider {
    private static final int FID_EF_DIR = 12032;
    private static final int FID_EF_ODF = 20529;
    private static final int FID_EF_TOKEN_INFO = 20530;
    private FileViewProvider mFileViewProvider;
    private byte[] mOdfContent;
    private byte[] mTokenInfoContent;
    public static final byte[] AID_PKCS15 = {ISO7816.INS_SEARCH_BINARY_A0, 0, 0, 0, ISO7816.SW1_63, 80, 75, 67, 83, 45, 49, 53};
    private static final byte[] TLV_TAG_PKCS15_APP_TEMPLATE = {ASN1.TAG_ApplTemplate};
    private static final byte[] TLV_TAG_PKCS15_PATH = {ASN1.TAG_ApplPath};
    private static final byte[] TLV_TAG_OID = {6};
    private static final byte[] TLV_TAG_SEQUENCE = {48};
    private static final byte[] TLV_TAG_PRIVATE_KEY = {ISO7816.INS_SEARCH_BINARY_A0};
    private static final byte[] TLV_TAG_PUBLIC_KEY = {ISO7816.INS_SEARCH_BINARY_A1};
    private static final byte[] TLV_TAG_PUBLIC_KEY_TRUSTED = {ISO7816.INS_SEARCH_RECORD};
    private static final byte[] TLV_TAG_SECRET_KEY = {InterfaceC3877j.a.f7833h};
    private static final byte[] TLV_TAG_CERTIFICATE = {-92};
    private static final byte[] TLV_TAG_CERTIFICATE_TRUSTED = {-91};
    private static final byte[] TLV_TAG_CERTIFICATE_USEFUL = {InterfaceC3877j.a.f7839k};
    private static final byte[] TLV_TAG_DATA_OBJECT = {InterfaceC3877j.a.f7841l};
    private static final byte[] TLV_TAG_AUTHENTICATE_OBJECT = {InterfaceC3877j.a.f7843m};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Path {
        public static final int VALUE_UNDEFINED = -1;
        private Integer mIndex;
        private Integer mLength;
        private byte[] mPath;

        public Path(byte[] bArr) throws IllegalArgumentException {
            if (bArr == null) {
                throw new IllegalArgumentException(ErrorStrings.paramNull("path"));
            }
            byte[] bArr2 = new byte[bArr.length];
            this.mPath = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.mIndex = null;
            this.mLength = null;
        }

        public byte[] encode() throws IllegalArgumentException {
            byte[] bArrEncodeInteger;
            byte[] bArrEncodeInteger2;
            byte[] bArrEncodeOctetString = DerTlvCoder.encodeOctetString(this.mPath);
            if (hasIndexLength()) {
                bArrEncodeInteger = DerTlvCoder.encodeInteger(this.mIndex.intValue());
                bArrEncodeInteger2 = DerTlvCoder.encodeInteger(this.mLength.intValue());
            } else {
                bArrEncodeInteger = new byte[0];
                bArrEncodeInteger2 = new byte[0];
            }
            byte[] bArr = new byte[bArrEncodeOctetString.length + bArrEncodeInteger.length + bArrEncodeInteger2.length];
            System.arraycopy(bArrEncodeOctetString, 0, bArr, 0, bArrEncodeOctetString.length);
            System.arraycopy(bArrEncodeInteger, 0, bArr, bArrEncodeOctetString.length, bArrEncodeInteger.length);
            System.arraycopy(bArrEncodeInteger2, 0, bArr, bArrEncodeOctetString.length + bArrEncodeInteger.length, bArrEncodeInteger2.length);
            return DerTlvCoder.encodeSequence(bArr);
        }

        public byte[] getPath() {
            return this.mPath;
        }

        public boolean hasIndexLength() {
            return (this.mIndex == null || this.mLength == null) ? false : true;
        }

        public int getIndex() {
            if (hasIndexLength()) {
                return this.mIndex.intValue();
            }
            return -1;
        }

        public int getLength() {
            if (hasIndexLength()) {
                return this.mLength.intValue();
            }
            return -1;
        }

        public Path(byte[] bArr, int i11, int i12) throws IllegalArgumentException {
            if (bArr == null) {
                throw new IllegalArgumentException(ErrorStrings.paramNull("path"));
            }
            if (i11 < 1) {
                throw new IllegalArgumentException(ErrorStrings.paramInvalidValue("index"));
            }
            if (i12 >= 1) {
                byte[] bArr2 = new byte[bArr.length];
                this.mPath = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.mIndex = Integer.valueOf(i11);
                this.mLength = Integer.valueOf(i12);
                return;
            }
            throw new IllegalArgumentException(ErrorStrings.paramInvalidValue(C39136a.f142301d));
        }
    }

    public PKCS15Provider(Channel channel) throws IllegalStateException, IOException {
        super(channel);
        this.mFileViewProvider = new FileViewProvider(channel);
        if (currentDirIsPkcs15FileStructure()) {
            this.mOdfContent = readOdf();
            this.mTokenInfoContent = readTokenInfo();
            return;
        }
        try {
            int numberOfRecords = this.mFileViewProvider.selectByPath(Integer.toHexString(FID_EF_DIR), false).getNumberOfRecords();
            int i11 = 0;
            while (i11 < numberOfRecords) {
                i11++;
                if (recordContainsValidPath(this.mFileViewProvider.readRecord(0, i11).getData())) {
                    this.mOdfContent = readOdf();
                    this.mTokenInfoContent = readTokenInfo();
                    return;
                }
            }
            throw new IOException(ErrorStrings.PKCS15_NO_FS);
        } catch (IllegalArgumentException unused) {
            throw new IOException(ErrorStrings.PKCS15_NO_FS);
        }
    }

    private boolean currentDirIsPkcs15FileStructure() throws IllegalStateException {
        try {
            this.mFileViewProvider.selectByFID(FID_EF_ODF);
            this.mFileViewProvider.selectByFID(FID_EF_TOKEN_INFO);
            return true;
        } catch (IllegalStateException e11) {
            throw e11;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isAuthenticationObjectTag(byte[] bArr) {
        return Arrays.equals(bArr, TLV_TAG_AUTHENTICATE_OBJECT);
    }

    private boolean isCertificateTag(byte[] bArr) {
        return Arrays.equals(bArr, TLV_TAG_CERTIFICATE) || Arrays.equals(bArr, TLV_TAG_CERTIFICATE_TRUSTED) || Arrays.equals(bArr, TLV_TAG_CERTIFICATE_USEFUL);
    }

    private boolean isDataObjectTag(byte[] bArr) {
        return Arrays.equals(bArr, TLV_TAG_DATA_OBJECT);
    }

    private boolean isPrivateKeyTag(byte[] bArr) {
        return Arrays.equals(bArr, TLV_TAG_PRIVATE_KEY);
    }

    private boolean isPublicKeyTag(byte[] bArr) {
        return Arrays.equals(bArr, TLV_TAG_PUBLIC_KEY) || Arrays.equals(bArr, TLV_TAG_PUBLIC_KEY_TRUSTED);
    }

    private byte[] readOdf() throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        this.mFileViewProvider.selectByFID(FID_EF_ODF);
        byte[] binary = this.mFileViewProvider.readBinary(0, 0, 0);
        if (binary != null) {
            return binary;
        }
        throw new IOException("Error reading EF(ODF): returned null.");
    }

    private byte[] readTokenInfo() throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        this.mFileViewProvider.selectByFID(FID_EF_TOKEN_INFO);
        byte[] binary = this.mFileViewProvider.readBinary(0, 0, 0);
        if (binary != null) {
            return binary;
        }
        throw new IOException("Error reading EF(TokenInfo): returned null.");
    }

    private boolean recordContainsValidPath(byte[] bArr) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        DerTlvParser derTlvParser = new DerTlvParser();
        try {
            int iSearchTag = derTlvParser.searchTag(bArr, TLV_TAG_PKCS15_APP_TEMPLATE, 0);
            byte[] value = new TlvEntryWrapper(bArr, iSearchTag, derTlvParser).getValue();
            this.mFileViewProvider.selectByPath(ByteArrayConverter.byteArrayToPathString(new TlvEntryWrapper(value, derTlvParser.searchTag(value, TLV_TAG_PKCS15_PATH, iSearchTag), derTlvParser).getValue()), false);
            return currentDirIsPkcs15FileStructure();
        } catch (IllegalArgumentException | Exception unused) {
            return false;
        }
    }

    public Path decodePath(byte[] bArr) throws IllegalArgumentException {
        DerTlvParser derTlvParser = new DerTlvParser();
        TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(bArr, 0, derTlvParser);
        if (!Arrays.equals(tlvEntryWrapper.getTag(), DerTlvCoder.TAG_SEQUENCE)) {
            throw new IllegalArgumentException(ErrorStrings.TLV_TAG_UNEXPECTED);
        }
        byte[] value = tlvEntryWrapper.getValue();
        TlvEntryWrapper tlvEntryWrapper2 = new TlvEntryWrapper(value, 0, derTlvParser);
        if (!Arrays.equals(tlvEntryWrapper2.getTag(), DerTlvCoder.TAG_OCTET_STRING)) {
            throw new IllegalArgumentException(ErrorStrings.TLV_TAG_UNEXPECTED);
        }
        int totalLength = tlvEntryWrapper2.getTotalLength();
        if (totalLength >= value.length) {
            return new Path(tlvEntryWrapper2.getValue());
        }
        TlvEntryWrapper tlvEntryWrapper3 = new TlvEntryWrapper(value, totalLength, derTlvParser);
        byte[] tag = tlvEntryWrapper3.getTag();
        byte[] bArr2 = DerTlvCoder.TAG_INTEGER;
        if (!Arrays.equals(tag, bArr2)) {
            throw new IllegalArgumentException(ErrorStrings.TLV_TAG_UNEXPECTED);
        }
        int iByteArrayToInt = ByteArrayConverter.byteArrayToInt(tlvEntryWrapper3.getValue());
        TlvEntryWrapper tlvEntryWrapper4 = new TlvEntryWrapper(value, totalLength + tlvEntryWrapper3.getTotalLength(), derTlvParser);
        if (!Arrays.equals(tlvEntryWrapper4.getTag(), bArr2)) {
            throw new IllegalArgumentException(ErrorStrings.TLV_TAG_UNEXPECTED);
        }
        return new Path(tlvEntryWrapper2.getValue(), iByteArrayToInt, ByteArrayConverter.byteArrayToInt(tlvEntryWrapper4.getValue()));
    }

    public Path[] getAuthObjPaths() {
        ArrayList arrayList = new ArrayList();
        DerTlvParser derTlvParser = new DerTlvParser();
        byte[] validTlvData = derTlvParser.getValidTlvData(getODF());
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, derTlvParser);
            if (isAuthenticationObjectTag(tlvEntryWrapper.getTag())) {
                try {
                    arrayList.add(decodePath(tlvEntryWrapper.getValue()));
                } catch (IllegalArgumentException unused) {
                }
            }
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        if (arrayList.size() > 0) {
            return (Path[]) arrayList.toArray(new Path[arrayList.size()]);
        }
        return null;
    }

    public Path[] getCertificatePaths() {
        ArrayList arrayList = new ArrayList();
        DerTlvParser derTlvParser = new DerTlvParser();
        byte[] validTlvData = derTlvParser.getValidTlvData(getODF());
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, derTlvParser);
            if (isCertificateTag(tlvEntryWrapper.getTag())) {
                try {
                    arrayList.add(decodePath(tlvEntryWrapper.getValue()));
                } catch (IllegalArgumentException unused) {
                }
            }
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        if (arrayList.size() > 0) {
            return (Path[]) arrayList.toArray(new Path[arrayList.size()]);
        }
        return null;
    }

    public Path[] getDataObjPaths() {
        ArrayList arrayList = new ArrayList();
        DerTlvParser derTlvParser = new DerTlvParser();
        byte[] validTlvData = derTlvParser.getValidTlvData(getODF());
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, derTlvParser);
            if (isDataObjectTag(tlvEntryWrapper.getTag())) {
                try {
                    arrayList.add(decodePath(tlvEntryWrapper.getValue()));
                } catch (IllegalArgumentException unused) {
                }
            }
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        if (arrayList.size() > 0) {
            return (Path[]) arrayList.toArray(new Path[arrayList.size()]);
        }
        return null;
    }

    public byte[] getODF() throws IllegalStateException {
        return this.mOdfContent;
    }

    public Path[] getPrivateKeyPaths() {
        ArrayList arrayList = new ArrayList();
        DerTlvParser derTlvParser = new DerTlvParser();
        byte[] validTlvData = derTlvParser.getValidTlvData(getODF());
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, derTlvParser);
            if (isPrivateKeyTag(tlvEntryWrapper.getTag())) {
                try {
                    arrayList.add(decodePath(tlvEntryWrapper.getValue()));
                } catch (IllegalArgumentException unused) {
                }
            }
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        if (arrayList.size() > 0) {
            return (Path[]) arrayList.toArray(new Path[arrayList.size()]);
        }
        return null;
    }

    public Path[] getPublicKeyPaths() {
        ArrayList arrayList = new ArrayList();
        DerTlvParser derTlvParser = new DerTlvParser();
        byte[] validTlvData = derTlvParser.getValidTlvData(getODF());
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, derTlvParser);
            if (isPublicKeyTag(tlvEntryWrapper.getTag())) {
                try {
                    arrayList.add(decodePath(tlvEntryWrapper.getValue()));
                } catch (IllegalArgumentException unused) {
                }
            }
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        if (arrayList.size() > 0) {
            return (Path[]) arrayList.toArray(new Path[arrayList.size()]);
        }
        return null;
    }

    public byte[] getTokenInfo() {
        return this.mTokenInfoContent;
    }

    public byte[] readFile(Path path) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, IllegalArgumentException {
        int length;
        int index;
        FileViewProvider.FCP fcpSelectByPath = this.mFileViewProvider.selectByPath(ByteArrayConverter.byteArrayToPathString(path.getPath()), true);
        if (fcpSelectByPath.getFileType() != 1) {
            throw new IllegalArgumentException("Could not read file: not an EF.");
        }
        if (fcpSelectByPath.getFileStructure() != 1) {
            if (path.hasIndexLength()) {
                return this.mFileViewProvider.readRecord(0, path.getIndex()).getData();
            }
            throw new IllegalArgumentException("Could not read file: index not specified in a record-based file.");
        }
        if (path.hasIndexLength()) {
            index = path.getIndex();
            length = path.getLength();
        } else {
            length = 0;
            index = 0;
        }
        return this.mFileViewProvider.readBinary(0, index, length);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] searchOID(byte[] bArr, String str) throws UnsupportedOperationException, IllegalArgumentException {
        int totalLength;
        byte[] bArrEncodeOid = OidParser.encodeOid(str);
        DerTlvParser derTlvParser = new DerTlvParser();
        try {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(bArr, 0, derTlvParser);
            if (!Arrays.equals(tlvEntryWrapper.getTag(), TLV_TAG_DATA_OBJECT)) {
                return null;
            }
            byte[] value = tlvEntryWrapper.getValue();
            int i11 = 0;
            while (i11 < value.length) {
                TlvEntryWrapper tlvEntryWrapper2 = new TlvEntryWrapper(value, i11, derTlvParser);
                if (Arrays.equals(tlvEntryWrapper2.getTag(), TLV_TAG_SEQUENCE)) {
                    byte[] value2 = tlvEntryWrapper2.getValue();
                    try {
                        TlvEntryWrapper tlvEntryWrapper3 = new TlvEntryWrapper(value2, 0, derTlvParser);
                        if (Arrays.equals(tlvEntryWrapper3.getTag(), TLV_TAG_OID) && Arrays.equals(bArrEncodeOid, tlvEntryWrapper3.getValue())) {
                            try {
                                return new TlvEntryWrapper(value2, tlvEntryWrapper3.getTotalLength(), derTlvParser).getValue();
                            } catch (Exception unused) {
                                totalLength = tlvEntryWrapper2.getTotalLength();
                            }
                        } else {
                            totalLength = tlvEntryWrapper2.getTotalLength();
                        }
                    } catch (Exception unused2) {
                        totalLength = tlvEntryWrapper2.getTotalLength();
                    }
                }
                i11 += totalLength;
            }
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }
}
