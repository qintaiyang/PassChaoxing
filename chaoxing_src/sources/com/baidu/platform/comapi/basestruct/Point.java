package com.baidu.platform.comapi.basestruct;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Point implements Serializable {
    public double doubleX;
    public double doubleY;

    /* renamed from: x */
    public int f14604x;

    /* renamed from: y */
    public int f14605y;

    public Point() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return getDoubleX() == point.getDoubleX() && getIntX() == point.getIntX() && getDoubleY() == point.getDoubleY() && getIntY() == point.getIntY() && getDoubleY() == point.getDoubleY();
    }

    public void setTo(double d11, double d12) {
        setDoubleX(d11);
        setDoubleY(d12);
    }

    public Point(int i11, int i12) {
        this.f14604x = i11;
        this.f14605y = i12;
        this.doubleX = i11;
        this.doubleY = i12;
    }

    public double getDoubleX() {
        return this.doubleX;
    }

    public double getDoubleY() {
        return this.doubleY;
    }

    public int getIntX() {
        return this.f14604x;
    }

    public int getIntY() {
        return this.f14605y;
    }

    public int getmPtx() {
        return this.f14604x;
    }

    public int getmPty() {
        return this.f14605y;
    }

    public void setDoubleX(double d11) {
        this.doubleX = d11;
    }

    public void setDoubleY(double d11) {
        this.doubleY = d11;
    }

    public void setIntX(int i11) {
        this.f14604x = i11;
    }

    public void setIntY(int i11) {
        this.f14605y = i11;
    }

    public void setmPtx(int i11) {
        this.f14604x = i11;
    }

    public void setmPty(int i11) {
        this.f14605y = i11;
    }

    public String toString() {
        return "Point [x=" + getDoubleX() + ", y=" + getDoubleY() + "]";
    }

    public int hashCode() {
        return ((getIntX() + 31) * 31) + getIntY();
    }

    public void setTo(Point point) {
        if (point != null) {
            setDoubleX(point.getDoubleX());
            setDoubleY(point.getDoubleY());
        }
    }

    public String toQuery() {
        return String.format("(%d,%d)", Integer.valueOf(getIntX()), Integer.valueOf(getIntY()));
    }

    public Point(double d11, double d12) {
        this.f14604x = (int) d11;
        this.f14605y = (int) d12;
        this.doubleX = d11;
        this.doubleY = d12;
    }

    public Point(Point point) {
        if (point != null) {
            this.doubleX = point.getDoubleX();
            this.doubleY = point.getDoubleY();
            this.f14604x = point.getIntX();
            this.f14605y = point.getIntY();
        }
    }
}
