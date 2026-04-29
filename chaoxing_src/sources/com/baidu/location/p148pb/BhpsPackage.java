package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BhpsPackage extends AbstractC32311c {
    public static final int AK_FIELD_NUMBER = 15;
    public static final int ANDROID_VERSION_FIELD_NUMBER = 13;
    public static final int APP_NAME_FIELD_NUMBER = 17;
    public static final int CUID_FIELD_NUMBER = 3;
    public static final int EVENT_BRAND_FIELD_NUMBER = 11;
    public static final int FROM_FIELD_NUMBER = 8;
    public static final int GPS_FIRST_FIELD_NUMBER = 4;
    public static final int GPS_POINT_DELAT_FIELD_NUMBER = 7;
    public static final int GPS_POINT_NUM_FIELD_NUMBER = 1;
    public static final int NAVI_START_OR_END_FLAG_FIELD_NUMBER = 10;
    public static final int PHONE_TYPE_FIELD_NUMBER = 16;
    public static final int RTK_SDK_VERSION_FIELD_NUMBER = 12;
    public static final int SERVICE_VERSION_FIELD_NUMBER = 14;
    public static final int SUB_FROM_FIELD_NUMBER = 9;
    public static final int VERSION_FIELD_NUMBER = 2;
    private List<String> ak_;
    private String androidVersion_;
    private List<String> appName_;
    private int cachedSize;
    private int eventBrand_;
    private int from_;
    private List<BhpsPointDelta> gpsPointDelat_;
    private boolean hasAndroidVersion;
    private boolean hasCuid;
    private boolean hasEventBrand;
    private boolean hasFrom;
    private boolean hasGpsFirst;
    private boolean hasGpsPointNum;
    private boolean hasNaviStartOrEndFlag;
    private boolean hasPhoneType;
    private boolean hasRtkSdkVersion;
    private boolean hasServiceVersion;
    private boolean hasSubFrom;
    private boolean hasVersion;
    private int naviStartOrEndFlag_;
    private String phoneType_;
    private String rtkSdkVersion_;
    private String serviceVersion_;
    private String subFrom_;
    private int gpsPointNum_ = 0;
    private String version_ = "";
    private C32309a cuid_ = C32309a.f124847c;
    private BhpsPointFirst gpsFirst_ = null;

    public static BhpsPackage parseFrom(C32310b c32310b) throws IOException {
        return new BhpsPackage().mergeFrom(c32310b);
    }

    public BhpsPackage clearAndroidVersion() {
        this.hasAndroidVersion = false;
        this.androidVersion_ = "";
        return this;
    }

    public BhpsPackage clearCuid() {
        this.hasCuid = false;
        this.cuid_ = C32309a.f124847c;
        return this;
    }

    public BhpsPackage clearEventBrand() {
        this.hasEventBrand = false;
        this.eventBrand_ = 0;
        return this;
    }

    public BhpsPackage clearFrom() {
        this.hasFrom = false;
        this.from_ = 0;
        return this;
    }

    public BhpsPackage clearGpsFirst() {
        this.hasGpsFirst = false;
        this.gpsFirst_ = null;
        return this;
    }

    public BhpsPackage clearGpsPointNum() {
        this.hasGpsPointNum = false;
        this.gpsPointNum_ = 0;
        return this;
    }

    public BhpsPackage clearNaviStartOrEndFlag() {
        this.hasNaviStartOrEndFlag = false;
        this.naviStartOrEndFlag_ = 0;
        return this;
    }

    public BhpsPackage clearPhoneType() {
        this.hasPhoneType = false;
        this.phoneType_ = "";
        return this;
    }

    public BhpsPackage clearRtkSdkVersion() {
        this.hasRtkSdkVersion = false;
        this.rtkSdkVersion_ = "";
        return this;
    }

    public BhpsPackage clearServiceVersion() {
        this.hasServiceVersion = false;
        this.serviceVersion_ = "";
        return this;
    }

    public BhpsPackage clearSubFrom() {
        this.hasSubFrom = false;
        this.subFrom_ = "";
        return this;
    }

    public BhpsPackage clearVersion() {
        this.hasVersion = false;
        this.version_ = "";
        return this;
    }

    @Override // cx.AbstractC32311c
    public BhpsPackage mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            switch (iM131698H) {
                case 0:
                    break;
                case 8:
                    setGpsPointNum(c32310b.m131699I());
                    break;
                case 18:
                    setVersion(c32310b.m131697G());
                    break;
                case 26:
                    setCuid(c32310b.m131715l());
                    break;
                case 34:
                    BhpsPointFirst bhpsPointFirst = new BhpsPointFirst();
                    c32310b.m131724u(bhpsPointFirst);
                    setGpsFirst(bhpsPointFirst);
                    break;
                case 58:
                    BhpsPointDelta bhpsPointDelta = new BhpsPointDelta();
                    c32310b.m131724u(bhpsPointDelta);
                    addGpsPointDelat(bhpsPointDelta);
                    break;
                case 64:
                    setFrom(c32310b.m131699I());
                    break;
                case 74:
                    setSubFrom(c32310b.m131697G());
                    break;
                case 80:
                    setNaviStartOrEndFlag(c32310b.m131699I());
                    break;
                case 88:
                    setEventBrand(c32310b.m131699I());
                    break;
                case 98:
                    setRtkSdkVersion(c32310b.m131697G());
                    break;
                case 106:
                    setAndroidVersion(c32310b.m131697G());
                    break;
                case 114:
                    setServiceVersion(c32310b.m131697G());
                    break;
                case 122:
                    addAk(c32310b.m131697G());
                    break;
                case 130:
                    setPhoneType(c32310b.m131697G());
                    break;
                case 138:
                    addAppName(c32310b.m131697G());
                    break;
                default:
                    if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    public BhpsPackage setAndroidVersion(String str) {
        this.hasAndroidVersion = true;
        this.androidVersion_ = str;
        return this;
    }

    public BhpsPackage setCuid(C32309a c32309a) {
        this.hasCuid = true;
        this.cuid_ = c32309a;
        return this;
    }

    public BhpsPackage setEventBrand(int i11) {
        this.hasEventBrand = true;
        this.eventBrand_ = i11;
        return this;
    }

    public BhpsPackage setFrom(int i11) {
        this.hasFrom = true;
        this.from_ = i11;
        return this;
    }

    public BhpsPackage setGpsPointNum(int i11) {
        this.hasGpsPointNum = true;
        this.gpsPointNum_ = i11;
        return this;
    }

    public BhpsPackage setNaviStartOrEndFlag(int i11) {
        this.hasNaviStartOrEndFlag = true;
        this.naviStartOrEndFlag_ = i11;
        return this;
    }

    public BhpsPackage setPhoneType(String str) {
        this.hasPhoneType = true;
        this.phoneType_ = str;
        return this;
    }

    public BhpsPackage setRtkSdkVersion(String str) {
        this.hasRtkSdkVersion = true;
        this.rtkSdkVersion_ = str;
        return this;
    }

    public BhpsPackage setServiceVersion(String str) {
        this.hasServiceVersion = true;
        this.serviceVersion_ = str;
        return this;
    }

    public BhpsPackage setSubFrom(String str) {
        this.hasSubFrom = true;
        this.subFrom_ = str;
        return this;
    }

    public BhpsPackage setVersion(String str) {
        this.hasVersion = true;
        this.version_ = str;
        return this;
    }

    public static BhpsPackage parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (BhpsPackage) new BhpsPackage().mergeFrom(bArr);
    }

    public BhpsPackage addGpsPointDelat(BhpsPointDelta bhpsPointDelta) {
        if (bhpsPointDelta == null) {
            return this;
        }
        if (this.gpsPointDelat_.isEmpty()) {
            this.gpsPointDelat_ = new ArrayList();
        }
        this.gpsPointDelat_.add(bhpsPointDelta);
        return this;
    }

    public BhpsPackage clearAk() {
        this.ak_ = Collections.EMPTY_LIST;
        return this;
    }

    public BhpsPackage clearAppName() {
        this.appName_ = Collections.EMPTY_LIST;
        return this;
    }

    public BhpsPackage clearGpsPointDelat() {
        this.gpsPointDelat_ = Collections.EMPTY_LIST;
        return this;
    }

    public String getAk(int i11) {
        return this.ak_.get(i11);
    }

    public int getAkCount() {
        return this.ak_.size();
    }

    public List<String> getAkList() {
        return this.ak_;
    }

    public String getAndroidVersion() {
        return this.androidVersion_;
    }

    public String getAppName(int i11) {
        return this.appName_.get(i11);
    }

    public int getAppNameCount() {
        return this.appName_.size();
    }

    public List<String> getAppNameList() {
        return this.appName_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getCuid() {
        return this.cuid_;
    }

    public int getEventBrand() {
        return this.eventBrand_;
    }

    public int getFrom() {
        return this.from_;
    }

    public BhpsPointFirst getGpsFirst() {
        return this.gpsFirst_;
    }

    public BhpsPointDelta getGpsPointDelat(int i11) {
        return this.gpsPointDelat_.get(i11);
    }

    public int getGpsPointDelatCount() {
        return this.gpsPointDelat_.size();
    }

    public List<BhpsPointDelta> getGpsPointDelatList() {
        return this.gpsPointDelat_;
    }

    public int getGpsPointNum() {
        return this.gpsPointNum_;
    }

    public int getNaviStartOrEndFlag() {
        return this.naviStartOrEndFlag_;
    }

    public String getPhoneType() {
        return this.phoneType_;
    }

    public String getRtkSdkVersion() {
        return this.rtkSdkVersion_;
    }

    public String getServiceVersion() {
        return this.serviceVersion_;
    }

    public String getSubFrom() {
        return this.subFrom_;
    }

    public String getVersion() {
        return this.version_;
    }

    public boolean hasAndroidVersion() {
        return this.hasAndroidVersion;
    }

    public boolean hasCuid() {
        return this.hasCuid;
    }

    public boolean hasEventBrand() {
        return this.hasEventBrand;
    }

    public boolean hasFrom() {
        return this.hasFrom;
    }

    public boolean hasGpsFirst() {
        return this.hasGpsFirst;
    }

    public boolean hasGpsPointNum() {
        return this.hasGpsPointNum;
    }

    public boolean hasNaviStartOrEndFlag() {
        return this.hasNaviStartOrEndFlag;
    }

    public boolean hasPhoneType() {
        return this.hasPhoneType;
    }

    public boolean hasRtkSdkVersion() {
        return this.hasRtkSdkVersion;
    }

    public boolean hasServiceVersion() {
        return this.hasServiceVersion;
    }

    public boolean hasSubFrom() {
        return this.hasSubFrom;
    }

    public boolean hasVersion() {
        return this.hasVersion;
    }

    public final boolean isInitialized() {
        if (!this.hasGpsPointNum || !this.hasVersion || !this.hasCuid || !this.hasGpsFirst || !this.hasFrom || !this.hasSubFrom || !getGpsFirst().isInitialized()) {
            return false;
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public BhpsPackage setGpsFirst(BhpsPointFirst bhpsPointFirst) {
        if (bhpsPointFirst == null) {
            return clearGpsFirst();
        }
        this.hasGpsFirst = true;
        this.gpsFirst_ = bhpsPointFirst;
        return this;
    }

    public BhpsPackage setGpsPointDelat(int i11, BhpsPointDelta bhpsPointDelta) {
        if (bhpsPointDelta == null) {
            return this;
        }
        this.gpsPointDelat_.set(i11, bhpsPointDelta);
        return this;
    }

    public BhpsPackage() {
        List list = Collections.EMPTY_LIST;
        this.gpsPointDelat_ = list;
        this.from_ = 0;
        this.subFrom_ = "";
        this.naviStartOrEndFlag_ = 0;
        this.eventBrand_ = 0;
        this.rtkSdkVersion_ = "";
        this.androidVersion_ = "";
        this.serviceVersion_ = "";
        this.ak_ = list;
        this.phoneType_ = "";
        this.appName_ = list;
        this.cachedSize = -1;
    }

    public BhpsPackage addAk(String str) {
        str.getClass();
        if (this.ak_.isEmpty()) {
            this.ak_ = new ArrayList();
        }
        this.ak_.add(str);
        return this;
    }

    public BhpsPackage addAppName(String str) {
        str.getClass();
        if (this.appName_.isEmpty()) {
            this.appName_ = new ArrayList();
        }
        this.appName_.add(str);
        return this;
    }

    public final BhpsPackage clear() {
        clearGpsPointNum();
        clearVersion();
        clearCuid();
        clearGpsFirst();
        clearGpsPointDelat();
        clearFrom();
        clearSubFrom();
        clearNaviStartOrEndFlag();
        clearEventBrand();
        clearRtkSdkVersion();
        clearAndroidVersion();
        clearServiceVersion();
        clearAk();
        clearPhoneType();
        clearAppName();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108293J;
        int iM108294K = 0;
        if (hasGpsPointNum()) {
            iM108293J = CodedOutputStreamMicro.m108296M(1, getGpsPointNum());
        } else {
            iM108293J = 0;
        }
        if (hasVersion()) {
            iM108293J += CodedOutputStreamMicro.m108293J(2, getVersion());
        }
        if (hasCuid()) {
            iM108293J += CodedOutputStreamMicro.m108310f(3, getCuid());
        }
        if (hasGpsFirst()) {
            iM108293J += CodedOutputStreamMicro.m108328x(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            iM108293J += CodedOutputStreamMicro.m108328x(7, it.next());
        }
        if (hasFrom()) {
            iM108293J += CodedOutputStreamMicro.m108296M(8, getFrom());
        }
        if (hasSubFrom()) {
            iM108293J += CodedOutputStreamMicro.m108293J(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            iM108293J += CodedOutputStreamMicro.m108296M(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            iM108293J += CodedOutputStreamMicro.m108296M(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            iM108293J += CodedOutputStreamMicro.m108293J(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            iM108293J += CodedOutputStreamMicro.m108293J(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            iM108293J += CodedOutputStreamMicro.m108293J(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        int iM108294K2 = 0;
        while (it2.hasNext()) {
            iM108294K2 += CodedOutputStreamMicro.m108294K(it2.next());
        }
        int size = iM108293J + iM108294K2 + getAkList().size();
        if (hasPhoneType()) {
            size += CodedOutputStreamMicro.m108293J(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            iM108294K += CodedOutputStreamMicro.m108294K(it3.next());
        }
        int size2 = size + iM108294K + (getAppNameList().size() * 2);
        this.cachedSize = size2;
        return size2;
    }

    public BhpsPackage setAk(int i11, String str) {
        str.getClass();
        this.ak_.set(i11, str);
        return this;
    }

    public BhpsPackage setAppName(int i11, String str) {
        str.getClass();
        this.appName_.set(i11, str);
        return this;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGpsPointNum()) {
            codedOutputStreamMicro.m108347Q0(1, getGpsPointNum());
        }
        if (hasVersion()) {
            codedOutputStreamMicro.m108344N0(2, getVersion());
        }
        if (hasCuid()) {
            codedOutputStreamMicro.m108359d0(3, getCuid());
        }
        if (hasGpsFirst()) {
            codedOutputStreamMicro.m108377v0(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(7, it.next());
        }
        if (hasFrom()) {
            codedOutputStreamMicro.m108347Q0(8, getFrom());
        }
        if (hasSubFrom()) {
            codedOutputStreamMicro.m108344N0(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            codedOutputStreamMicro.m108347Q0(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            codedOutputStreamMicro.m108347Q0(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            codedOutputStreamMicro.m108344N0(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            codedOutputStreamMicro.m108344N0(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            codedOutputStreamMicro.m108344N0(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.m108344N0(15, it2.next());
        }
        if (hasPhoneType()) {
            codedOutputStreamMicro.m108344N0(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            codedOutputStreamMicro.m108344N0(17, it3.next());
        }
    }
}
