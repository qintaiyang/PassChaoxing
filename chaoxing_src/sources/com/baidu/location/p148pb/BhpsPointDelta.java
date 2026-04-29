package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BhpsPointDelta extends AbstractC32311c {
    public static final int ALTITUDE_FIELD_NUMBER = 12;
    public static final int DELTA_LATITUDE_FIELD_NUMBER = 2;
    public static final int DELTA_LONGITUDE_FIELD_NUMBER = 1;
    public static final int DRIVER_STATE_FIELD_NUMBER = 9;
    public static final int GPS_ANGLE_FIELD_NUMBER = 4;
    public static final int GPS_SPEED_FIELD_NUMBER = 3;
    public static final int GPS_STAT_FIELD_NUMBER = 6;
    public static final int GPS_TIME_FIELD_NUMBER = 5;
    public static final int HEIGHT_FIELD_NUMBER = 11;
    public static final int LOCATION_RADIUS_FIELD_NUMBER = 10;
    public static final int TURN_DIR_FIELD_NUMBER = 7;
    public static final int TURN_DIST_FIELD_NUMBER = 8;
    public static final int WALKING_STATE_FIELD_NUMBER = 13;
    private boolean hasAltitude;
    private boolean hasDeltaLatitude;
    private boolean hasDeltaLongitude;
    private boolean hasDriverState;
    private boolean hasGpsAngle;
    private boolean hasGpsSpeed;
    private boolean hasGpsStat;
    private boolean hasGpsTime;
    private boolean hasHeight;
    private boolean hasLocationRadius;
    private boolean hasTurnDir;
    private boolean hasTurnDist;
    private boolean hasWalkingState;
    private double deltaLongitude_ = 0.0d;
    private double deltaLatitude_ = 0.0d;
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

    public static BhpsPointDelta parseFrom(C32310b c32310b) throws IOException {
        return new BhpsPointDelta().mergeFrom(c32310b);
    }

    public BhpsPointDelta clearAltitude() {
        this.hasAltitude = false;
        this.altitude_ = 0;
        return this;
    }

    public BhpsPointDelta clearDeltaLatitude() {
        this.hasDeltaLatitude = false;
        this.deltaLatitude_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearDeltaLongitude() {
        this.hasDeltaLongitude = false;
        this.deltaLongitude_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearDriverState() {
        this.hasDriverState = false;
        this.driverState_ = 0;
        return this;
    }

    public BhpsPointDelta clearGpsAngle() {
        this.hasGpsAngle = false;
        this.gpsAngle_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearGpsSpeed() {
        this.hasGpsSpeed = false;
        this.gpsSpeed_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearGpsStat() {
        this.hasGpsStat = false;
        this.gpsStat_ = 0;
        return this;
    }

    public BhpsPointDelta clearGpsTime() {
        this.hasGpsTime = false;
        this.gpsTime_ = 0L;
        return this;
    }

    public BhpsPointDelta clearHeight() {
        this.hasHeight = false;
        this.height_ = 0;
        return this;
    }

    public BhpsPointDelta clearLocationRadius() {
        this.hasLocationRadius = false;
        this.locationRadius_ = 0;
        return this;
    }

    public BhpsPointDelta clearTurnDir() {
        this.hasTurnDir = false;
        this.turnDir_ = 0;
        return this;
    }

    public BhpsPointDelta clearTurnDist() {
        this.hasTurnDist = false;
        this.turnDist_ = 0;
        return this;
    }

    public BhpsPointDelta clearWalkingState() {
        this.hasWalkingState = false;
        this.walkingState_ = 0;
        return this;
    }

    @Override // cx.AbstractC32311c
    public BhpsPointDelta mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            switch (iM131698H) {
                case 0:
                    break;
                case 9:
                    setDeltaLongitude(c32310b.m131716m());
                    break;
                case 17:
                    setDeltaLatitude(c32310b.m131716m());
                    break;
                case 25:
                    setGpsSpeed(c32310b.m131716m());
                    break;
                case 33:
                    setGpsAngle(c32310b.m131716m());
                    break;
                case 40:
                    setGpsTime(c32310b.m131700J());
                    break;
                case 48:
                    setGpsStat(c32310b.m131699I());
                    break;
                case 56:
                    setTurnDir(c32310b.m131699I());
                    break;
                case 64:
                    setTurnDist(c32310b.m131699I());
                    break;
                case 72:
                    setDriverState(c32310b.m131699I());
                    break;
                case 80:
                    setLocationRadius(c32310b.m131699I());
                    break;
                case 88:
                    setHeight(c32310b.m131699I());
                    break;
                case 96:
                    setAltitude(c32310b.m131722s());
                    break;
                case 104:
                    setWalkingState(c32310b.m131722s());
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

    public BhpsPointDelta setAltitude(int i11) {
        this.hasAltitude = true;
        this.altitude_ = i11;
        return this;
    }

    public BhpsPointDelta setDeltaLatitude(double d11) {
        this.hasDeltaLatitude = true;
        this.deltaLatitude_ = d11;
        return this;
    }

    public BhpsPointDelta setDeltaLongitude(double d11) {
        this.hasDeltaLongitude = true;
        this.deltaLongitude_ = d11;
        return this;
    }

    public BhpsPointDelta setDriverState(int i11) {
        this.hasDriverState = true;
        this.driverState_ = i11;
        return this;
    }

    public BhpsPointDelta setGpsAngle(double d11) {
        this.hasGpsAngle = true;
        this.gpsAngle_ = d11;
        return this;
    }

    public BhpsPointDelta setGpsSpeed(double d11) {
        this.hasGpsSpeed = true;
        this.gpsSpeed_ = d11;
        return this;
    }

    public BhpsPointDelta setGpsStat(int i11) {
        this.hasGpsStat = true;
        this.gpsStat_ = i11;
        return this;
    }

    public BhpsPointDelta setGpsTime(long j11) {
        this.hasGpsTime = true;
        this.gpsTime_ = j11;
        return this;
    }

    public BhpsPointDelta setHeight(int i11) {
        this.hasHeight = true;
        this.height_ = i11;
        return this;
    }

    public BhpsPointDelta setLocationRadius(int i11) {
        this.hasLocationRadius = true;
        this.locationRadius_ = i11;
        return this;
    }

    public BhpsPointDelta setTurnDir(int i11) {
        this.hasTurnDir = true;
        this.turnDir_ = i11;
        return this;
    }

    public BhpsPointDelta setTurnDist(int i11) {
        this.hasTurnDist = true;
        this.turnDist_ = i11;
        return this;
    }

    public BhpsPointDelta setWalkingState(int i11) {
        this.hasWalkingState = true;
        this.walkingState_ = i11;
        return this;
    }

    public static BhpsPointDelta parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (BhpsPointDelta) new BhpsPointDelta().mergeFrom(bArr);
    }

    public int getAltitude() {
        return this.altitude_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public double getDeltaLatitude() {
        return this.deltaLatitude_;
    }

    public double getDeltaLongitude() {
        return this.deltaLongitude_;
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

    public int getLocationRadius() {
        return this.locationRadius_;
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

    public boolean hasDeltaLatitude() {
        return this.hasDeltaLatitude;
    }

    public boolean hasDeltaLongitude() {
        return this.hasDeltaLongitude;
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

    public boolean hasLocationRadius() {
        return this.hasLocationRadius;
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
        return this.hasDeltaLongitude && this.hasDeltaLatitude && this.hasGpsTime && this.hasGpsStat && this.hasHeight;
    }

    public final BhpsPointDelta clear() {
        clearDeltaLongitude();
        clearDeltaLatitude();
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasDeltaLongitude()) {
            iM108324t = CodedOutputStreamMicro.m108312h(1, getDeltaLongitude());
        } else {
            iM108324t = 0;
        }
        if (hasDeltaLatitude()) {
            iM108324t += CodedOutputStreamMicro.m108312h(2, getDeltaLatitude());
        }
        if (hasGpsSpeed()) {
            iM108324t += CodedOutputStreamMicro.m108312h(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            iM108324t += CodedOutputStreamMicro.m108312h(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            iM108324t += CodedOutputStreamMicro.m108298O(5, getGpsTime());
        }
        if (hasGpsStat()) {
            iM108324t += CodedOutputStreamMicro.m108296M(6, getGpsStat());
        }
        if (hasTurnDir()) {
            iM108324t += CodedOutputStreamMicro.m108296M(7, getTurnDir());
        }
        if (hasTurnDist()) {
            iM108324t += CodedOutputStreamMicro.m108296M(8, getTurnDist());
        }
        if (hasDriverState()) {
            iM108324t += CodedOutputStreamMicro.m108296M(9, getDriverState());
        }
        if (hasLocationRadius()) {
            iM108324t += CodedOutputStreamMicro.m108296M(10, getLocationRadius());
        }
        if (hasHeight()) {
            iM108324t += CodedOutputStreamMicro.m108296M(11, getHeight());
        }
        if (hasAltitude()) {
            iM108324t += CodedOutputStreamMicro.m108324t(12, getAltitude());
        }
        if (hasWalkingState()) {
            iM108324t += CodedOutputStreamMicro.m108324t(13, getWalkingState());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasDeltaLongitude()) {
            codedOutputStreamMicro.m108361f0(1, getDeltaLongitude());
        }
        if (hasDeltaLatitude()) {
            codedOutputStreamMicro.m108361f0(2, getDeltaLatitude());
        }
        if (hasGpsSpeed()) {
            codedOutputStreamMicro.m108361f0(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            codedOutputStreamMicro.m108361f0(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            codedOutputStreamMicro.m108350S0(5, getGpsTime());
        }
        if (hasGpsStat()) {
            codedOutputStreamMicro.m108347Q0(6, getGpsStat());
        }
        if (hasTurnDir()) {
            codedOutputStreamMicro.m108347Q0(7, getTurnDir());
        }
        if (hasTurnDist()) {
            codedOutputStreamMicro.m108347Q0(8, getTurnDist());
        }
        if (hasDriverState()) {
            codedOutputStreamMicro.m108347Q0(9, getDriverState());
        }
        if (hasLocationRadius()) {
            codedOutputStreamMicro.m108347Q0(10, getLocationRadius());
        }
        if (hasHeight()) {
            codedOutputStreamMicro.m108347Q0(11, getHeight());
        }
        if (hasAltitude()) {
            codedOutputStreamMicro.m108373r0(12, getAltitude());
        }
        if (hasWalkingState()) {
            codedOutputStreamMicro.m108373r0(13, getWalkingState());
        }
    }
}
