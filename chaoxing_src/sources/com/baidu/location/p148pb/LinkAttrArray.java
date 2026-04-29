package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LinkAttrArray extends AbstractC32311c {
    public static final int GEO_ENCODE_FLAG_FIELD_NUMBER = 1;
    public static final int LINK_ATTRS_FIELD_NUMBER = 2;
    private boolean hasGeoEncodeFlag;
    private int geoEncodeFlag_ = 0;
    private List<LinkAttrt> linkAttrs_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static LinkAttrArray parseFrom(C32310b c32310b) throws IOException {
        return new LinkAttrArray().mergeFrom(c32310b);
    }

    public LinkAttrArray clearGeoEncodeFlag() {
        this.hasGeoEncodeFlag = false;
        this.geoEncodeFlag_ = 0;
        return this;
    }

    @Override // cx.AbstractC32311c
    public LinkAttrArray mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setGeoEncodeFlag(c32310b.m131699I());
            } else if (iM131698H == 18) {
                LinkAttrt linkAttrt = new LinkAttrt();
                c32310b.m131724u(linkAttrt);
                addLinkAttrs(linkAttrt);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public LinkAttrArray setGeoEncodeFlag(int i11) {
        this.hasGeoEncodeFlag = true;
        this.geoEncodeFlag_ = i11;
        return this;
    }

    public static LinkAttrArray parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (LinkAttrArray) new LinkAttrArray().mergeFrom(bArr);
    }

    public LinkAttrArray addLinkAttrs(LinkAttrt linkAttrt) {
        if (linkAttrt == null) {
            return this;
        }
        if (this.linkAttrs_.isEmpty()) {
            this.linkAttrs_ = new ArrayList();
        }
        this.linkAttrs_.add(linkAttrt);
        return this;
    }

    public LinkAttrArray clearLinkAttrs() {
        this.linkAttrs_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getGeoEncodeFlag() {
        return this.geoEncodeFlag_;
    }

    public LinkAttrt getLinkAttrs(int i11) {
        return this.linkAttrs_.get(i11);
    }

    public int getLinkAttrsCount() {
        return this.linkAttrs_.size();
    }

    public List<LinkAttrt> getLinkAttrsList() {
        return this.linkAttrs_;
    }

    public boolean hasGeoEncodeFlag() {
        return this.hasGeoEncodeFlag;
    }

    public LinkAttrArray setLinkAttrs(int i11, LinkAttrt linkAttrt) {
        if (linkAttrt == null) {
            return this;
        }
        this.linkAttrs_.set(i11, linkAttrt);
        return this;
    }

    public final LinkAttrArray clear() {
        clearGeoEncodeFlag();
        clearLinkAttrs();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasGeoEncodeFlag()) {
            iM108328x = CodedOutputStreamMicro.m108296M(1, getGeoEncodeFlag());
        } else {
            iM108328x = 0;
        }
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(2, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    public final boolean isInitialized() {
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGeoEncodeFlag()) {
            codedOutputStreamMicro.m108347Q0(1, getGeoEncodeFlag());
        }
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(2, it.next());
        }
    }
}
