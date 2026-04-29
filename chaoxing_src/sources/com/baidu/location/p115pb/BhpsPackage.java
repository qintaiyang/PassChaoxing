package com.baidu.location.p115pb;

import com.baidu.entity.p099pb.PoiResult;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p179d1.InterfaceC5687r;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BhpsPackage extends c {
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
    private a cuid_ = a.c;
    private BhpsPointFirst gpsFirst_ = null;

    public static BhpsPackage parseFrom(b bVar) throws IOException {
        return new BhpsPackage().m26983mergeFrom(bVar);
    }

    public BhpsPackage clearAndroidVersion() {
        this.hasAndroidVersion = false;
        this.androidVersion_ = "";
        return this;
    }

    public BhpsPackage clearCuid() {
        this.hasCuid = false;
        this.cuid_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public BhpsPackage m26983mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            switch (iH) {
                case 0:
                    break;
                case 8:
                    setGpsPointNum(bVar.I());
                    break;
                case 18:
                    setVersion(bVar.G());
                    break;
                case 26:
                    setCuid(bVar.l());
                    break;
                case 34:
                    BhpsPointFirst bhpsPointFirst = new BhpsPointFirst();
                    bVar.u(bhpsPointFirst);
                    setGpsFirst(bhpsPointFirst);
                    break;
                case 58:
                    BhpsPointDelta bhpsPointDelta = new BhpsPointDelta();
                    bVar.u(bhpsPointDelta);
                    addGpsPointDelat(bhpsPointDelta);
                    break;
                case 64:
                    setFrom(bVar.I());
                    break;
                case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                    setSubFrom(bVar.G());
                    break;
                case 80:
                    setNaviStartOrEndFlag(bVar.I());
                    break;
                case 88:
                    setEventBrand(bVar.I());
                    break;
                case 98:
                    setRtkSdkVersion(bVar.G());
                    break;
                case 106:
                    setAndroidVersion(bVar.G());
                    break;
                case 114:
                    setServiceVersion(bVar.G());
                    break;
                case 122:
                    addAk(bVar.G());
                    break;
                case InterfaceC5687r.f17579r0 /* 130 */:
                    setPhoneType(bVar.G());
                    break;
                case 138:
                    addAppName(bVar.G());
                    break;
                default:
                    if (!parseUnknownField(bVar, iH)) {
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

    public BhpsPackage setCuid(a aVar) {
        this.hasCuid = true;
        this.cuid_ = aVar;
        return this;
    }

    public BhpsPackage setEventBrand(int i9) {
        this.hasEventBrand = true;
        this.eventBrand_ = i9;
        return this;
    }

    public BhpsPackage setFrom(int i9) {
        this.hasFrom = true;
        this.from_ = i9;
        return this;
    }

    public BhpsPackage setGpsPointNum(int i9) {
        this.hasGpsPointNum = true;
        this.gpsPointNum_ = i9;
        return this;
    }

    public BhpsPackage setNaviStartOrEndFlag(int i9) {
        this.hasNaviStartOrEndFlag = true;
        this.naviStartOrEndFlag_ = i9;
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

    public String getAk(int i9) {
        return this.ak_.get(i9);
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

    public String getAppName(int i9) {
        return this.appName_.get(i9);
    }

    public int getAppNameCount() {
        return this.appName_.size();
    }

    public List<String> getAppNameList() {
        return this.appName_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getCuid() {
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

    public BhpsPointDelta getGpsPointDelat(int i9) {
        return this.gpsPointDelat_.get(i9);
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

    public BhpsPackage setGpsPointDelat(int i9, BhpsPointDelta bhpsPointDelta) {
        if (bhpsPointDelta == null) {
            return this;
        }
        this.gpsPointDelat_.set(i9, bhpsPointDelta);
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

    public int getSerializedSize() {
        int iJ;
        int iK = 0;
        if (hasGpsPointNum()) {
            iJ = CodedOutputStreamMicro.M(1, getGpsPointNum());
        } else {
            iJ = 0;
        }
        if (hasVersion()) {
            iJ += CodedOutputStreamMicro.J(2, getVersion());
        }
        if (hasCuid()) {
            iJ += CodedOutputStreamMicro.f(3, getCuid());
        }
        if (hasGpsFirst()) {
            iJ += CodedOutputStreamMicro.x(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            iJ += CodedOutputStreamMicro.x(7, it.next());
        }
        if (hasFrom()) {
            iJ += CodedOutputStreamMicro.M(8, getFrom());
        }
        if (hasSubFrom()) {
            iJ += CodedOutputStreamMicro.J(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            iJ += CodedOutputStreamMicro.M(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            iJ += CodedOutputStreamMicro.M(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            iJ += CodedOutputStreamMicro.J(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            iJ += CodedOutputStreamMicro.J(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            iJ += CodedOutputStreamMicro.J(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        int iK2 = 0;
        while (it2.hasNext()) {
            iK2 += CodedOutputStreamMicro.K(it2.next());
        }
        int size = iJ + iK2 + getAkList().size();
        if (hasPhoneType()) {
            size += CodedOutputStreamMicro.J(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            iK += CodedOutputStreamMicro.K(it3.next());
        }
        int size2 = size + iK + (getAppNameList().size() * 2);
        this.cachedSize = size2;
        return size2;
    }

    public BhpsPackage setAk(int i9, String str) {
        str.getClass();
        this.ak_.set(i9, str);
        return this;
    }

    public BhpsPackage setAppName(int i9, String str) {
        str.getClass();
        this.appName_.set(i9, str);
        return this;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGpsPointNum()) {
            codedOutputStreamMicro.Q0(1, getGpsPointNum());
        }
        if (hasVersion()) {
            codedOutputStreamMicro.N0(2, getVersion());
        }
        if (hasCuid()) {
            codedOutputStreamMicro.d0(3, getCuid());
        }
        if (hasGpsFirst()) {
            codedOutputStreamMicro.v0(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(7, it.next());
        }
        if (hasFrom()) {
            codedOutputStreamMicro.Q0(8, getFrom());
        }
        if (hasSubFrom()) {
            codedOutputStreamMicro.N0(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            codedOutputStreamMicro.Q0(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            codedOutputStreamMicro.Q0(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            codedOutputStreamMicro.N0(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            codedOutputStreamMicro.N0(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            codedOutputStreamMicro.N0(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.N0(15, it2.next());
        }
        if (hasPhoneType()) {
            codedOutputStreamMicro.N0(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            codedOutputStreamMicro.N0(17, it3.next());
        }
    }
}
