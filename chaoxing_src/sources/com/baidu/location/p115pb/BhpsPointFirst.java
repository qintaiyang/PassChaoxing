package com.baidu.location.p115pb;

import com.baidu.entity.p099pb.PoiResult;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import p179d1.InterfaceC5687r;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BhpsPointFirst extends c {
    public static final int ALTITUDE_FIELD_NUMBER = 12;
    public static final int DRIVER_STATE_FIELD_NUMBER = 9;
    public static final int GPS_ANGLE_FIELD_NUMBER = 4;
    public static final int GPS_SPEED_FIELD_NUMBER = 3;
    public static final int GPS_STAT_FIELD_NUMBER = 6;
    public static final int GPS_TIME_FIELD_NUMBER = 5;
    public static final int HEIGHT_FIELD_NUMBER = 11;
    public static final int LATITUDE_FIELD_NUMBER = 2;
    public static final int LOCATION_RADIUS_FIELD_NUMBER = 10;
    public static final int LONGITUDE_FIELD_NUMBER = 1;
    public static final int TURN_DIR_FIELD_NUMBER = 7;
    public static final int TURN_DIST_FIELD_NUMBER = 8;
    public static final int WALKING_STATE_FIELD_NUMBER = 13;
    private boolean hasAltitude;
    private boolean hasDriverState;
    private boolean hasGpsAngle;
    private boolean hasGpsSpeed;
    private boolean hasGpsStat;
    private boolean hasGpsTime;
    private boolean hasHeight;
    private boolean hasLatitude;
    private boolean hasLocationRadius;
    private boolean hasLongitude;
    private boolean hasTurnDir;
    private boolean hasTurnDist;
    private boolean hasWalkingState;
    private String longitude_ = "";
    private String latitude_ = "";
    private double gpsSpeed_ = 0.0d;
    private double gpsAngle_ = 0.0d;
    private long gpsTime_ = 0;
    private int gpsStat_ = 0;
    private int turnDir_ = 0;
    private int turnDist_ = 0;
    private int driverState_ = 0;
    private int locationRadius_ = 0;
    private int height_ = 0;
    private int altitude_ = 0;
    private int walkingState_ = 0;
    private int cachedSize = -1;

    public static BhpsPointFirst parseFrom(b bVar) throws IOException {
        return new BhpsPointFirst().m26985mergeFrom(bVar);
    }

    public BhpsPointFirst clearAltitude() {
        this.hasAltitude = false;
        this.altitude_ = 0;
        return this;
    }

    public BhpsPointFirst clearDriverState() {
        this.hasDriverState = false;
        this.driverState_ = 0;
        return this;
    }

    public BhpsPointFirst clearGpsAngle() {
        this.hasGpsAngle = false;
        this.gpsAngle_ = 0.0d;
        return this;
    }

    public BhpsPointFirst clearGpsSpeed() {
        this.hasGpsSpeed = false;
        this.gpsSpeed_ = 0.0d;
        return this;
    }

    public BhpsPointFirst clearGpsStat() {
        this.hasGpsStat = false;
        this.gpsStat_ = 0;
        return this;
    }

    public BhpsPointFirst clearGpsTime() {
        this.hasGpsTime = false;
        this.gpsTime_ = 0L;
        return this;
    }

    public BhpsPointFirst clearHeight() {
        this.hasHeight = false;
        this.height_ = 0;
        return this;
    }

    public BhpsPointFirst clearLatitude() {
        this.hasLatitude = false;
        this.latitude_ = "";
        return this;
    }

    public BhpsPointFirst clearLocationRadius() {
        this.hasLocationRadius = false;
        this.locationRadius_ = 0;
        return this;
    }

    public BhpsPointFirst clearLongitude() {
        this.hasLongitude = false;
        this.longitude_ = "";
        return this;
    }

    public BhpsPointFirst clearTurnDir() {
        this.hasTurnDir = false;
        this.turnDir_ = 0;
        return this;
    }

    public BhpsPointFirst clearTurnDist() {
        this.hasTurnDist = false;
        this.turnDist_ = 0;
        return this;
    }

    public BhpsPointFirst clearWalkingState() {
        this.hasWalkingState = false;
        this.walkingState_ = 0;
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public BhpsPointFirst m26985mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            switch (iH) {
                case 0:
                    break;
                case 10:
                    setLongitude(bVar.G());
                    break;
                case 18:
                    setLatitude(bVar.G());
                    break;
                case 25:
                    setGpsSpeed(bVar.m());
                    break;
                case 33:
                    setGpsAngle(bVar.m());
                    break;
                case 40:
                    setGpsTime(bVar.J());
                    break;
                case 48:
                    setGpsStat(bVar.I());
                    break;
                case 56:
                    setTurnDir(bVar.I());
                    break;
                case 64:
                    setTurnDist(bVar.I());
                    break;
                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                    setDriverState(bVar.I());
                    break;
                case 80:
                    setLocationRadius(bVar.I());
                    break;
                case 88:
                    setHeight(bVar.I());
                    break;
                case InterfaceC5687r.f17513T /* 96 */:
                    setAltitude(bVar.s());
                    break;
                case 104:
                    setWalkingState(bVar.s());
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

    public BhpsPointFirst setAltitude(int i9) {
        this.hasAltitude = true;
        this.altitude_ = i9;
        return this;
    }

    public BhpsPointFirst setDriverState(int i9) {
        this.hasDriverState = true;
        this.driverState_ = i9;
        return this;
    }

    public BhpsPointFirst setGpsAngle(double d10) {
        this.hasGpsAngle = true;
        this.gpsAngle_ = d10;
        return this;
    }

    public BhpsPointFirst setGpsSpeed(double d10) {
        this.hasGpsSpeed = true;
        this.gpsSpeed_ = d10;
        return this;
    }

    public BhpsPointFirst setGpsStat(int i9) {
        this.hasGpsStat = true;
        this.gpsStat_ = i9;
        return this;
    }

    public BhpsPointFirst setGpsTime(long j9) {
        this.hasGpsTime = true;
        this.gpsTime_ = j9;
        return this;
    }

    public BhpsPointFirst setHeight(int i9) {
        this.hasHeight = true;
        this.height_ = i9;
        return this;
    }

    public BhpsPointFirst setLatitude(String str) {
        this.hasLatitude = true;
        this.latitude_ = str;
        return this;
    }

    public BhpsPointFirst setLocationRadius(int i9) {
        this.hasLocationRadius = true;
        this.locationRadius_ = i9;
        return this;
    }

    public BhpsPointFirst setLongitude(String str) {
        this.hasLongitude = true;
        this.longitude_ = str;
        return this;
    }

    public BhpsPointFirst setTurnDir(int i9) {
        this.hasTurnDir = true;
        this.turnDir_ = i9;
        return this;
    }

    public BhpsPointFirst setTurnDist(int i9) {
        this.hasTurnDist = true;
        this.turnDist_ = i9;
        return this;
    }

    public BhpsPointFirst setWalkingState(int i9) {
        this.hasWalkingState = true;
        this.walkingState_ = i9;
        return this;
    }

    public static BhpsPointFirst parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (BhpsPointFirst) new BhpsPointFirst().mergeFrom(bArr);
    }

    public int getAltitude() {
        return this.altitude_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getDriverState() {
        return this.driverState_;
    }

    public double getGpsAngle() {
        return this.gpsAngle_;
    }

    public double getGpsSpeed() {
        return this.gpsSpeed_;
    }

    public int getGpsStat() {
        return this.gpsStat_;
    }

    public long getGpsTime() {
        return this.gpsTime_;
    }

    public int getHeight() {
        return this.height_;
    }

    public String getLatitude() {
        return this.latitude_;
    }

    public int getLocationRadius() {
        return this.locationRadius_;
    }

    public String getLongitude() {
        return this.longitude_;
    }

    public int getTurnDir() {
        return this.turnDir_;
    }

    public int getTurnDist() {
        return this.turnDist_;
    }

    public int getWalkingState() {
        return this.walkingState_;
    }

    public boolean hasAltitude() {
        return this.hasAltitude;
    }

    public boolean hasDriverState() {
        return this.hasDriverState;
    }

    public boolean hasGpsAngle() {
        return this.hasGpsAngle;
    }

    public boolean hasGpsSpeed() {
        return this.hasGpsSpeed;
    }

    public boolean hasGpsStat() {
        return this.hasGpsStat;
    }

    public boolean hasGpsTime() {
        return this.hasGpsTime;
    }

    public boolean hasHeight() {
        return this.hasHeight;
    }

    public boolean hasLatitude() {
        return this.hasLatitude;
    }

    public boolean hasLocationRadius() {
        return this.hasLocationRadius;
    }

    public boolean hasLongitude() {
        return this.hasLongitude;
    }

    public boolean hasTurnDir() {
        return this.hasTurnDir;
    }

    public boolean hasTurnDist() {
        return this.hasTurnDist;
    }

    public boolean hasWalkingState() {
        return this.hasWalkingState;
    }

    public final boolean isInitialized() {
        return this.hasLongitude && this.hasLatitude && this.hasGpsTime && this.hasGpsStat && this.hasHeight;
    }

    public final BhpsPointFirst clear() {
        clearLongitude();
        clearLatitude();
        clearGpsSpeed();
        clearGpsAngle();
        clearGpsTime();
        clearGpsStat();
        clearTurnDir();
        clearTurnDist();
        clearDriverState();
        clearLocationRadius();
        clearHeight();
        clearAltitude();
        clearWalkingState();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasLongitude()) {
            iT = CodedOutputStreamMicro.J(1, getLongitude());
        } else {
            iT = 0;
        }
        if (hasLatitude()) {
            iT += CodedOutputStreamMicro.J(2, getLatitude());
        }
        if (hasGpsSpeed()) {
            iT += CodedOutputStreamMicro.h(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            iT += CodedOutputStreamMicro.h(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            iT += CodedOutputStreamMicro.O(5, getGpsTime());
        }
        if (hasGpsStat()) {
            iT += CodedOutputStreamMicro.M(6, getGpsStat());
        }
        if (hasTurnDir()) {
            iT += CodedOutputStreamMicro.M(7, getTurnDir());
        }
        if (hasTurnDist()) {
            iT += CodedOutputStreamMicro.M(8, getTurnDist());
        }
        if (hasDriverState()) {
            iT += CodedOutputStreamMicro.M(9, getDriverState());
        }
        if (hasLocationRadius()) {
            iT += CodedOutputStreamMicro.M(10, getLocationRadius());
        }
        if (hasHeight()) {
            iT += CodedOutputStreamMicro.M(11, getHeight());
        }
        if (hasAltitude()) {
            iT += CodedOutputStreamMicro.t(12, getAltitude());
        }
        if (hasWalkingState()) {
            iT += CodedOutputStreamMicro.t(13, getWalkingState());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasLongitude()) {
            codedOutputStreamMicro.N0(1, getLongitude());
        }
        if (hasLatitude()) {
            codedOutputStreamMicro.N0(2, getLatitude());
        }
        if (hasGpsSpeed()) {
            codedOutputStreamMicro.f0(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            codedOutputStreamMicro.f0(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            codedOutputStreamMicro.S0(5, getGpsTime());
        }
        if (hasGpsStat()) {
            codedOutputStreamMicro.Q0(6, getGpsStat());
        }
        if (hasTurnDir()) {
            codedOutputStreamMicro.Q0(7, getTurnDir());
        }
        if (hasTurnDist()) {
            codedOutputStreamMicro.Q0(8, getTurnDist());
        }
        if (hasDriverState()) {
            codedOutputStreamMicro.Q0(9, getDriverState());
        }
        if (hasLocationRadius()) {
            codedOutputStreamMicro.Q0(10, getLocationRadius());
        }
        if (hasHeight()) {
            codedOutputStreamMicro.Q0(11, getHeight());
        }
        if (hasAltitude()) {
            codedOutputStreamMicro.r0(12, getAltitude());
        }
        if (hasWalkingState()) {
            codedOutputStreamMicro.r0(13, getWalkingState());
        }
    }
}
