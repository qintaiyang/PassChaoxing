package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36224b;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36226d;
import kotlin.reflect.jvm.internal.impl.protobuf.C36227e;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import kotlin.reflect.jvm.internal.impl.protobuf.C36230h;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;
import l60.InterfaceC37336a;
import l60.InterfaceC37337b;
import l60.InterfaceC37338c;
import l60.InterfaceC37339d;
import l60.InterfaceC37340e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JvmProtoBuf {

    /* renamed from: a */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Constructor, JvmMethodSignature> f135244a;

    /* renamed from: b */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Function, JvmMethodSignature> f135245b;

    /* renamed from: c */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Function, Integer> f135246c;

    /* renamed from: d */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Property, JvmPropertySignature> f135247d;

    /* renamed from: e */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Property, Integer> f135248e;

    /* renamed from: f */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Type, List<ProtoBuf.Annotation>> f135249f;

    /* renamed from: g */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Type, Boolean> f135250g;

    /* renamed from: h */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> f135251h;

    /* renamed from: i */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Class, Integer> f135252i;

    /* renamed from: j */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Class, List<ProtoBuf.Property>> f135253j;

    /* renamed from: k */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Class, Integer> f135254k;

    /* renamed from: l */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Class, Integer> f135255l;

    /* renamed from: m */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Package, Integer> f135256m;

    /* renamed from: n */
    public static final GeneratedMessageLite.C36217f<ProtoBuf.Package, List<ProtoBuf.Property>> f135257n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JvmFieldSignature extends GeneratedMessageLite implements InterfaceC37336a {
        public static InterfaceC36238p<JvmFieldSignature> PARSER = new C36189a();
        private static final JvmFieldSignature defaultInstance;
        private int bitField0_;
        private int desc_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature$a */
        public static class C36189a extends AbstractC36224b<JvmFieldSignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new JvmFieldSignature(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature$b */
        public static final class C36190b extends GeneratedMessageLite.AbstractC36213b<JvmFieldSignature, C36190b> implements InterfaceC37336a {

            /* renamed from: b */
            public int f135258b;

            /* renamed from: c */
            public int f135259c;

            /* renamed from: d */
            public int f135260d;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36190b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                JvmFieldSignature jvmFieldSignature = null;
                try {
                    try {
                        JvmFieldSignature jvmFieldSignatureMo146696d = JvmFieldSignature.PARSER.mo146696d(c36227e, c36228f);
                        if (jvmFieldSignatureMo146696d != null) {
                            mo146712g(jvmFieldSignatureMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        JvmFieldSignature jvmFieldSignature2 = (JvmFieldSignature) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            jvmFieldSignature = jvmFieldSignature2;
                            if (jvmFieldSignature != null) {
                                mo146712g(jvmFieldSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (jvmFieldSignature != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36190b m147223o() {
                return new C36190b();
            }

            /* renamed from: m */
            public JvmFieldSignature m147226m() {
                JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(this);
                int i11 = this.f135258b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                jvmFieldSignature.name_ = this.f135259c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                jvmFieldSignature.desc_ = this.f135260d;
                jvmFieldSignature.bitField0_ = i12;
                return jvmFieldSignature;
            }

            /* renamed from: t */
            public C36190b m147231t(int i11) {
                this.f135258b |= 2;
                this.f135260d = i11;
                return this;
            }

            /* renamed from: u */
            public C36190b m147232u(int i11) {
                this.f135258b |= 1;
                this.f135259c = i11;
                return this;
            }

            public C36190b() {
                m147224q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature build() {
                JvmFieldSignature jvmFieldSignatureM147226m = m147226m();
                if (jvmFieldSignatureM147226m.isInitialized()) {
                    return jvmFieldSignatureM147226m;
                }
                throw AbstractC36223a.a.m147482c(jvmFieldSignatureM147226m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36190b mo146800m() {
                return m147223o().mo146712g(m147226m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature getDefaultInstanceForType() {
                return JvmFieldSignature.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public C36190b mo146712g(JvmFieldSignature jvmFieldSignature) {
                if (jvmFieldSignature == JvmFieldSignature.getDefaultInstance()) {
                    return this;
                }
                if (jvmFieldSignature.hasName()) {
                    m147232u(jvmFieldSignature.getName());
                }
                if (jvmFieldSignature.hasDesc()) {
                    m147231t(jvmFieldSignature.getDesc());
                }
                m147460j(m147459f().m147508c(jvmFieldSignature.unknownFields));
                return this;
            }

            /* renamed from: q */
            private void m147224q() {
            }
        }

        private void initFields() {
            this.name_ = 0;
            this.desc_ = 0;
        }

        public static C36190b newBuilder() {
            return C36190b.m147223o();
        }

        static {
            JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(true);
            defaultInstance = jvmFieldSignature;
            jvmFieldSignature.initFields();
        }

        public static JvmFieldSignature getDefaultInstance() {
            return defaultInstance;
        }

        public static C36190b newBuilder(JvmFieldSignature jvmFieldSignature) {
            return newBuilder().mo146712g(jvmFieldSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public JvmFieldSignature getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getDesc() {
            return this.desc_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<JvmFieldSignature> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.name_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.desc_);
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasDesc() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36190b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36190b toBuilder() {
            return newBuilder(this);
        }

        private JvmFieldSignature(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.desc_);
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private JvmFieldSignature(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private JvmFieldSignature(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.name_ = c36227e.m147563s();
                            } else if (iM147539K != 16) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.desc_ = c36227e.m147563s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JvmMethodSignature extends GeneratedMessageLite implements InterfaceC37337b {
        public static InterfaceC36238p<JvmMethodSignature> PARSER = new C36191a();
        private static final JvmMethodSignature defaultInstance;
        private int bitField0_;
        private int desc_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature$a */
        public static class C36191a extends AbstractC36224b<JvmMethodSignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new JvmMethodSignature(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature$b */
        public static final class C36192b extends GeneratedMessageLite.AbstractC36213b<JvmMethodSignature, C36192b> implements InterfaceC37337b {

            /* renamed from: b */
            public int f135261b;

            /* renamed from: c */
            public int f135262c;

            /* renamed from: d */
            public int f135263d;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36192b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                JvmMethodSignature jvmMethodSignature = null;
                try {
                    try {
                        JvmMethodSignature jvmMethodSignatureMo146696d = JvmMethodSignature.PARSER.mo146696d(c36227e, c36228f);
                        if (jvmMethodSignatureMo146696d != null) {
                            mo146712g(jvmMethodSignatureMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            jvmMethodSignature = jvmMethodSignature2;
                            if (jvmMethodSignature != null) {
                                mo146712g(jvmMethodSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (jvmMethodSignature != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36192b m147235o() {
                return new C36192b();
            }

            /* renamed from: m */
            public JvmMethodSignature m147238m() {
                JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(this);
                int i11 = this.f135261b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                jvmMethodSignature.name_ = this.f135262c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                jvmMethodSignature.desc_ = this.f135263d;
                jvmMethodSignature.bitField0_ = i12;
                return jvmMethodSignature;
            }

            /* renamed from: t */
            public C36192b m147243t(int i11) {
                this.f135261b |= 2;
                this.f135263d = i11;
                return this;
            }

            /* renamed from: u */
            public C36192b m147244u(int i11) {
                this.f135261b |= 1;
                this.f135262c = i11;
                return this;
            }

            public C36192b() {
                m147236q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature build() {
                JvmMethodSignature jvmMethodSignatureM147238m = m147238m();
                if (jvmMethodSignatureM147238m.isInitialized()) {
                    return jvmMethodSignatureM147238m;
                }
                throw AbstractC36223a.a.m147482c(jvmMethodSignatureM147238m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36192b mo146800m() {
                return m147235o().mo146712g(m147238m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature getDefaultInstanceForType() {
                return JvmMethodSignature.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public C36192b mo146712g(JvmMethodSignature jvmMethodSignature) {
                if (jvmMethodSignature == JvmMethodSignature.getDefaultInstance()) {
                    return this;
                }
                if (jvmMethodSignature.hasName()) {
                    m147244u(jvmMethodSignature.getName());
                }
                if (jvmMethodSignature.hasDesc()) {
                    m147243t(jvmMethodSignature.getDesc());
                }
                m147460j(m147459f().m147508c(jvmMethodSignature.unknownFields));
                return this;
            }

            /* renamed from: q */
            private void m147236q() {
            }
        }

        private void initFields() {
            this.name_ = 0;
            this.desc_ = 0;
        }

        public static C36192b newBuilder() {
            return C36192b.m147235o();
        }

        static {
            JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(true);
            defaultInstance = jvmMethodSignature;
            jvmMethodSignature.initFields();
        }

        public static JvmMethodSignature getDefaultInstance() {
            return defaultInstance;
        }

        public static C36192b newBuilder(JvmMethodSignature jvmMethodSignature) {
            return newBuilder().mo146712g(jvmMethodSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public JvmMethodSignature getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getDesc() {
            return this.desc_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<JvmMethodSignature> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.name_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147403o += CodedOutputStream.m147403o(2, this.desc_);
            }
            int size = iM147403o + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasDesc() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36192b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36192b toBuilder() {
            return newBuilder(this);
        }

        private JvmMethodSignature(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147432a0(1, this.name_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147432a0(2, this.desc_);
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private JvmMethodSignature(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private JvmMethodSignature(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 8) {
                                this.bitField0_ |= 1;
                                this.name_ = c36227e.m147563s();
                            } else if (iM147539K != 16) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.desc_ = c36227e.m147563s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JvmPropertySignature extends GeneratedMessageLite implements InterfaceC37338c {
        public static InterfaceC36238p<JvmPropertySignature> PARSER = new C36193a();
        private static final JvmPropertySignature defaultInstance;
        private int bitField0_;
        private JvmMethodSignature delegateMethod_;
        private JvmFieldSignature field_;
        private JvmMethodSignature getter_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private JvmMethodSignature setter_;
        private JvmMethodSignature syntheticMethod_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature$a */
        public static class C36193a extends AbstractC36224b<JvmPropertySignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new JvmPropertySignature(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature$b */
        public static final class C36194b extends GeneratedMessageLite.AbstractC36213b<JvmPropertySignature, C36194b> implements InterfaceC37338c {

            /* renamed from: b */
            public int f135264b;

            /* renamed from: c */
            public JvmFieldSignature f135265c = JvmFieldSignature.getDefaultInstance();

            /* renamed from: d */
            public JvmMethodSignature f135266d = JvmMethodSignature.getDefaultInstance();

            /* renamed from: e */
            public JvmMethodSignature f135267e = JvmMethodSignature.getDefaultInstance();

            /* renamed from: f */
            public JvmMethodSignature f135268f = JvmMethodSignature.getDefaultInstance();

            /* renamed from: g */
            public JvmMethodSignature f135269g = JvmMethodSignature.getDefaultInstance();

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36194b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                JvmPropertySignature jvmPropertySignature = null;
                try {
                    try {
                        JvmPropertySignature jvmPropertySignatureMo146696d = JvmPropertySignature.PARSER.mo146696d(c36227e, c36228f);
                        if (jvmPropertySignatureMo146696d != null) {
                            mo146712g(jvmPropertySignatureMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        JvmPropertySignature jvmPropertySignature2 = (JvmPropertySignature) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            jvmPropertySignature = jvmPropertySignature2;
                            if (jvmPropertySignature != null) {
                                mo146712g(jvmPropertySignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (jvmPropertySignature != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36194b m147247o() {
                return new C36194b();
            }

            /* renamed from: m */
            public JvmPropertySignature m147250m() {
                JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(this);
                int i11 = this.f135264b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                jvmPropertySignature.field_ = this.f135265c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                jvmPropertySignature.syntheticMethod_ = this.f135266d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                jvmPropertySignature.getter_ = this.f135267e;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                jvmPropertySignature.setter_ = this.f135268f;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                jvmPropertySignature.delegateMethod_ = this.f135269g;
                jvmPropertySignature.bitField0_ = i12;
                return jvmPropertySignature;
            }

            /* renamed from: r */
            public C36194b m147253r(JvmMethodSignature jvmMethodSignature) {
                if ((this.f135264b & 16) != 16 || this.f135269g == JvmMethodSignature.getDefaultInstance()) {
                    this.f135269g = jvmMethodSignature;
                } else {
                    this.f135269g = JvmMethodSignature.newBuilder(this.f135269g).mo146712g(jvmMethodSignature).m147238m();
                }
                this.f135264b |= 16;
                return this;
            }

            /* renamed from: s */
            public C36194b m147254s(JvmFieldSignature jvmFieldSignature) {
                if ((this.f135264b & 1) != 1 || this.f135265c == JvmFieldSignature.getDefaultInstance()) {
                    this.f135265c = jvmFieldSignature;
                } else {
                    this.f135265c = JvmFieldSignature.newBuilder(this.f135265c).mo146712g(jvmFieldSignature).m147226m();
                }
                this.f135264b |= 1;
                return this;
            }

            /* renamed from: v */
            public C36194b m147257v(JvmMethodSignature jvmMethodSignature) {
                if ((this.f135264b & 4) != 4 || this.f135267e == JvmMethodSignature.getDefaultInstance()) {
                    this.f135267e = jvmMethodSignature;
                } else {
                    this.f135267e = JvmMethodSignature.newBuilder(this.f135267e).mo146712g(jvmMethodSignature).m147238m();
                }
                this.f135264b |= 4;
                return this;
            }

            /* renamed from: w */
            public C36194b m147258w(JvmMethodSignature jvmMethodSignature) {
                if ((this.f135264b & 8) != 8 || this.f135268f == JvmMethodSignature.getDefaultInstance()) {
                    this.f135268f = jvmMethodSignature;
                } else {
                    this.f135268f = JvmMethodSignature.newBuilder(this.f135268f).mo146712g(jvmMethodSignature).m147238m();
                }
                this.f135264b |= 8;
                return this;
            }

            /* renamed from: x */
            public C36194b m147259x(JvmMethodSignature jvmMethodSignature) {
                if ((this.f135264b & 2) != 2 || this.f135266d == JvmMethodSignature.getDefaultInstance()) {
                    this.f135266d = jvmMethodSignature;
                } else {
                    this.f135266d = JvmMethodSignature.newBuilder(this.f135266d).mo146712g(jvmMethodSignature).m147238m();
                }
                this.f135264b |= 2;
                return this;
            }

            public C36194b() {
                m147248q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature build() {
                JvmPropertySignature jvmPropertySignatureM147250m = m147250m();
                if (jvmPropertySignatureM147250m.isInitialized()) {
                    return jvmPropertySignatureM147250m;
                }
                throw AbstractC36223a.a.m147482c(jvmPropertySignatureM147250m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36194b mo146800m() {
                return m147247o().mo146712g(m147250m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature getDefaultInstanceForType() {
                return JvmPropertySignature.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36194b mo146712g(JvmPropertySignature jvmPropertySignature) {
                if (jvmPropertySignature == JvmPropertySignature.getDefaultInstance()) {
                    return this;
                }
                if (jvmPropertySignature.hasField()) {
                    m147254s(jvmPropertySignature.getField());
                }
                if (jvmPropertySignature.hasSyntheticMethod()) {
                    m147259x(jvmPropertySignature.getSyntheticMethod());
                }
                if (jvmPropertySignature.hasGetter()) {
                    m147257v(jvmPropertySignature.getGetter());
                }
                if (jvmPropertySignature.hasSetter()) {
                    m147258w(jvmPropertySignature.getSetter());
                }
                if (jvmPropertySignature.hasDelegateMethod()) {
                    m147253r(jvmPropertySignature.getDelegateMethod());
                }
                m147460j(m147459f().m147508c(jvmPropertySignature.unknownFields));
                return this;
            }

            /* renamed from: q */
            private void m147248q() {
            }
        }

        public static C36194b newBuilder() {
            return C36194b.m147247o();
        }

        static {
            JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(true);
            defaultInstance = jvmPropertySignature;
            jvmPropertySignature.initFields();
        }

        public static JvmPropertySignature getDefaultInstance() {
            return defaultInstance;
        }

        public static C36194b newBuilder(JvmPropertySignature jvmPropertySignature) {
            return newBuilder().mo146712g(jvmPropertySignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public JvmPropertySignature getDefaultInstanceForType() {
            return defaultInstance;
        }

        public JvmMethodSignature getDelegateMethod() {
            return this.delegateMethod_;
        }

        public JvmFieldSignature getField() {
            return this.field_;
        }

        public JvmMethodSignature getGetter() {
            return this.getter_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<JvmPropertySignature> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147407s(1, this.field_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iM147407s += CodedOutputStream.m147407s(2, this.syntheticMethod_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iM147407s += CodedOutputStream.m147407s(3, this.getter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iM147407s += CodedOutputStream.m147407s(4, this.setter_);
            }
            if ((this.bitField0_ & 16) == 16) {
                iM147407s += CodedOutputStream.m147407s(5, this.delegateMethod_);
            }
            int size = iM147407s + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public JvmMethodSignature getSetter() {
            return this.setter_;
        }

        public JvmMethodSignature getSyntheticMethod() {
            return this.syntheticMethod_;
        }

        public boolean hasDelegateMethod() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasField() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasGetter() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasSetter() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasSyntheticMethod() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36194b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36194b toBuilder() {
            return newBuilder(this);
        }

        private JvmPropertySignature(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        private void initFields() {
            this.field_ = JvmFieldSignature.getDefaultInstance();
            this.syntheticMethod_ = JvmMethodSignature.getDefaultInstance();
            this.getter_ = JvmMethodSignature.getDefaultInstance();
            this.setter_ = JvmMethodSignature.getDefaultInstance();
            this.delegateMethod_ = JvmMethodSignature.getDefaultInstance();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.m147435d0(1, this.field_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.m147435d0(2, this.syntheticMethod_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.m147435d0(3, this.getter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.m147435d0(4, this.setter_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.m147435d0(5, this.delegateMethod_);
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private JvmPropertySignature(boolean z11) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        private JvmPropertySignature(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 10) {
                                JvmFieldSignature.C36190b builder = (this.bitField0_ & 1) == 1 ? this.field_.toBuilder() : null;
                                JvmFieldSignature jvmFieldSignature = (JvmFieldSignature) c36227e.m147565u(JvmFieldSignature.PARSER, c36228f);
                                this.field_ = jvmFieldSignature;
                                if (builder != null) {
                                    builder.mo146712g(jvmFieldSignature);
                                    this.field_ = builder.m147226m();
                                }
                                this.bitField0_ |= 1;
                            } else if (iM147539K == 18) {
                                JvmMethodSignature.C36192b builder2 = (this.bitField0_ & 2) == 2 ? this.syntheticMethod_.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature = (JvmMethodSignature) c36227e.m147565u(JvmMethodSignature.PARSER, c36228f);
                                this.syntheticMethod_ = jvmMethodSignature;
                                if (builder2 != null) {
                                    builder2.mo146712g(jvmMethodSignature);
                                    this.syntheticMethod_ = builder2.m147238m();
                                }
                                this.bitField0_ |= 2;
                            } else if (iM147539K == 26) {
                                JvmMethodSignature.C36192b builder3 = (this.bitField0_ & 4) == 4 ? this.getter_.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) c36227e.m147565u(JvmMethodSignature.PARSER, c36228f);
                                this.getter_ = jvmMethodSignature2;
                                if (builder3 != null) {
                                    builder3.mo146712g(jvmMethodSignature2);
                                    this.getter_ = builder3.m147238m();
                                }
                                this.bitField0_ |= 4;
                            } else if (iM147539K == 34) {
                                JvmMethodSignature.C36192b builder4 = (this.bitField0_ & 8) == 8 ? this.setter_.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) c36227e.m147565u(JvmMethodSignature.PARSER, c36228f);
                                this.setter_ = jvmMethodSignature3;
                                if (builder4 != null) {
                                    builder4.mo146712g(jvmMethodSignature3);
                                    this.setter_ = builder4.m147238m();
                                }
                                this.bitField0_ |= 8;
                            } else if (iM147539K != 42) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                JvmMethodSignature.C36192b builder5 = (this.bitField0_ & 16) == 16 ? this.delegateMethod_.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature4 = (JvmMethodSignature) c36227e.m147565u(JvmMethodSignature.PARSER, c36228f);
                                this.delegateMethod_ = jvmMethodSignature4;
                                if (builder5 != null) {
                                    builder5.mo146712g(jvmMethodSignature4);
                                    this.delegateMethod_ = builder5.m147238m();
                                }
                                this.bitField0_ |= 16;
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamM147388J.m147415I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.unknownFields = bVarM147505s.m147524i();
                            throw th3;
                        }
                        this.unknownFields = bVarM147505s.m147524i();
                        makeExtensionsImmutable();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StringTableTypes extends GeneratedMessageLite implements InterfaceC37340e {
        public static InterfaceC36238p<StringTableTypes> PARSER = new C36198a();
        private static final StringTableTypes defaultInstance;
        private int localNameMemoizedSerializedSize;
        private List<Integer> localName_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Record> record_;
        private final AbstractC36226d unknownFields;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Record extends GeneratedMessageLite implements InterfaceC37339d {
            public static InterfaceC36238p<Record> PARSER = new C36196a();
            private static final Record defaultInstance;
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private Operation operation_;
            private int predefinedIndex_;
            private int range_;
            private int replaceCharMemoizedSerializedSize;
            private List<Integer> replaceChar_;
            private Object string_;
            private int substringIndexMemoizedSerializedSize;
            private List<Integer> substringIndex_;
            private final AbstractC36226d unknownFields;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public enum Operation implements C36230h.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static C36230h.b<Operation> internalValueMap = new C36195a();
                private final int value;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$Operation$a */
                public static class C36195a implements C36230h.b<Operation> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.b
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Operation mo146694a(int i11) {
                        return Operation.valueOf(i11);
                    }
                }

                public static Operation valueOf(int i11) {
                    if (i11 == 0) {
                        return NONE;
                    }
                    if (i11 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i11 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.C36230h.a
                public final int getNumber() {
                    return this.value;
                }

                Operation(int i11, int i12) {
                    this.value = i12;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$a */
            public static class C36196a extends AbstractC36224b<Record> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Record mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                    return new Record(c36227e, c36228f);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$b */
            public static final class C36197b extends GeneratedMessageLite.AbstractC36213b<Record, C36197b> implements InterfaceC37339d {

                /* renamed from: b */
                public int f135270b;

                /* renamed from: d */
                public int f135272d;

                /* renamed from: g */
                public List<Integer> f135275g;

                /* renamed from: h */
                public List<Integer> f135276h;

                /* renamed from: c */
                public int f135271c = 1;

                /* renamed from: e */
                public Object f135273e = "";

                /* renamed from: f */
                public Operation f135274f = Operation.NONE;

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                public final boolean isInitialized() {
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C36197b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                    Record record = null;
                    try {
                        try {
                            Record recordMo146696d = Record.PARSER.mo146696d(c36227e, c36228f);
                            if (recordMo146696d != null) {
                                mo146712g(recordMo146696d);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e11) {
                            Record record2 = (Record) e11.getUnfinishedMessage();
                            try {
                                throw e11;
                            } catch (Throwable th2) {
                                th = th2;
                                record = record2;
                                if (record != null) {
                                    mo146712g(record);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (record != null) {
                        }
                        throw th;
                    }
                }

                /* renamed from: o */
                public static C36197b m147263o() {
                    return new C36197b();
                }

                /* renamed from: m */
                public Record m147266m() {
                    Record record = new Record(this);
                    int i11 = this.f135270b;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    record.range_ = this.f135271c;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    record.predefinedIndex_ = this.f135272d;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    record.string_ = this.f135273e;
                    if ((i11 & 8) == 8) {
                        i12 |= 8;
                    }
                    record.operation_ = this.f135274f;
                    if ((this.f135270b & 16) == 16) {
                        this.f135275g = Collections.unmodifiableList(this.f135275g);
                        this.f135270b &= -17;
                    }
                    record.substringIndex_ = this.f135275g;
                    if ((this.f135270b & 32) == 32) {
                        this.f135276h = Collections.unmodifiableList(this.f135276h);
                        this.f135270b &= -33;
                    }
                    record.replaceChar_ = this.f135276h;
                    record.bitField0_ = i12;
                    return record;
                }

                /* renamed from: p */
                public final void m147268p() {
                    if ((this.f135270b & 32) != 32) {
                        this.f135276h = new ArrayList(this.f135276h);
                        this.f135270b |= 32;
                    }
                }

                /* renamed from: q */
                public final void m147269q() {
                    if ((this.f135270b & 16) != 16) {
                        this.f135275g = new ArrayList(this.f135275g);
                        this.f135270b |= 16;
                    }
                }

                /* renamed from: w */
                public C36197b m147274w(int i11) {
                    this.f135270b |= 2;
                    this.f135272d = i11;
                    return this;
                }

                /* renamed from: x */
                public C36197b m147275x(int i11) {
                    this.f135270b |= 1;
                    this.f135271c = i11;
                    return this;
                }

                public C36197b() {
                    List<Integer> list = Collections.EMPTY_LIST;
                    this.f135275g = list;
                    this.f135276h = list;
                    m147264s();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
                /* renamed from: l, reason: merged with bridge method [inline-methods] */
                public Record build() {
                    Record recordM147266m = m147266m();
                    if (recordM147266m.isInitialized()) {
                        return recordM147266m;
                    }
                    throw AbstractC36223a.a.m147482c(recordM147266m);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: n, reason: merged with bridge method [inline-methods] */
                public C36197b mo146800m() {
                    return m147263o().mo146712g(m147266m());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public Record getDefaultInstanceForType() {
                    return Record.getDefaultInstance();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
                /* renamed from: t, reason: merged with bridge method [inline-methods] */
                public C36197b mo146712g(Record record) {
                    if (record == Record.getDefaultInstance()) {
                        return this;
                    }
                    if (record.hasRange()) {
                        m147275x(record.getRange());
                    }
                    if (record.hasPredefinedIndex()) {
                        m147274w(record.getPredefinedIndex());
                    }
                    if (record.hasString()) {
                        this.f135270b |= 4;
                        this.f135273e = record.string_;
                    }
                    if (record.hasOperation()) {
                        m147273v(record.getOperation());
                    }
                    if (!record.substringIndex_.isEmpty()) {
                        if (this.f135275g.isEmpty()) {
                            this.f135275g = record.substringIndex_;
                            this.f135270b &= -17;
                        } else {
                            m147269q();
                            this.f135275g.addAll(record.substringIndex_);
                        }
                    }
                    if (!record.replaceChar_.isEmpty()) {
                        if (this.f135276h.isEmpty()) {
                            this.f135276h = record.replaceChar_;
                            this.f135270b &= -33;
                        } else {
                            m147268p();
                            this.f135276h.addAll(record.replaceChar_);
                        }
                    }
                    m147460j(m147459f().m147508c(record.unknownFields));
                    return this;
                }

                /* renamed from: v */
                public C36197b m147273v(Operation operation) {
                    operation.getClass();
                    this.f135270b |= 8;
                    this.f135274f = operation;
                    return this;
                }

                /* renamed from: s */
                private void m147264s() {
                }
            }

            private void initFields() {
                this.range_ = 1;
                this.predefinedIndex_ = 0;
                this.string_ = "";
                this.operation_ = Operation.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                this.substringIndex_ = list;
                this.replaceChar_ = list;
            }

            public static C36197b newBuilder() {
                return C36197b.m147263o();
            }

            static {
                Record record = new Record(true);
                defaultInstance = record;
                record.initFields();
            }

            public static Record getDefaultInstance() {
                return defaultInstance;
            }

            public static C36197b newBuilder(Record record) {
                return newBuilder().mo146712g(record);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public Record getDefaultInstanceForType() {
                return defaultInstance;
            }

            public Operation getOperation() {
                return this.operation_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public InterfaceC36238p<Record> getParserForType() {
                return PARSER;
            }

            public int getPredefinedIndex() {
                return this.predefinedIndex_;
            }

            public int getRange() {
                return this.range_;
            }

            public int getReplaceCharCount() {
                return this.replaceChar_.size();
            }

            public List<Integer> getReplaceCharList() {
                return this.replaceChar_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public int getSerializedSize() {
                int i11 = this.memoizedSerializedSize;
                if (i11 != -1) {
                    return i11;
                }
                int iM147403o = (this.bitField0_ & 1) == 1 ? CodedOutputStream.m147403o(1, this.range_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    iM147403o += CodedOutputStream.m147403o(2, this.predefinedIndex_);
                }
                if ((this.bitField0_ & 8) == 8) {
                    iM147403o += CodedOutputStream.m147396h(3, this.operation_.getNumber());
                }
                int iM147404p = 0;
                for (int i12 = 0; i12 < this.substringIndex_.size(); i12++) {
                    iM147404p += CodedOutputStream.m147404p(this.substringIndex_.get(i12).intValue());
                }
                int iM147404p2 = iM147403o + iM147404p;
                if (!getSubstringIndexList().isEmpty()) {
                    iM147404p2 = iM147404p2 + 1 + CodedOutputStream.m147404p(iM147404p);
                }
                this.substringIndexMemoizedSerializedSize = iM147404p;
                int iM147404p3 = 0;
                for (int i13 = 0; i13 < this.replaceChar_.size(); i13++) {
                    iM147404p3 += CodedOutputStream.m147404p(this.replaceChar_.get(i13).intValue());
                }
                int iM147392d = iM147404p2 + iM147404p3;
                if (!getReplaceCharList().isEmpty()) {
                    iM147392d = iM147392d + 1 + CodedOutputStream.m147404p(iM147404p3);
                }
                this.replaceCharMemoizedSerializedSize = iM147404p3;
                if ((this.bitField0_ & 4) == 4) {
                    iM147392d += CodedOutputStream.m147392d(6, getStringBytes());
                }
                int size = iM147392d + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public String getString() {
                Object obj = this.string_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC36226d abstractC36226d = (AbstractC36226d) obj;
                String strM147519z = abstractC36226d.m147519z();
                if (abstractC36226d.mo147512n()) {
                    this.string_ = strM147519z;
                }
                return strM147519z;
            }

            public AbstractC36226d getStringBytes() {
                Object obj = this.string_;
                if (!(obj instanceof String)) {
                    return (AbstractC36226d) obj;
                }
                AbstractC36226d abstractC36226dM147504h = AbstractC36226d.m147504h((String) obj);
                this.string_ = abstractC36226dM147504h;
                return abstractC36226dM147504h;
            }

            public int getSubstringIndexCount() {
                return this.substringIndex_.size();
            }

            public List<Integer> getSubstringIndexList() {
                return this.substringIndex_;
            }

            public boolean hasOperation() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasPredefinedIndex() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasRange() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasString() {
                return (this.bitField0_ & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                byte b11 = this.memoizedIsInitialized;
                if (b11 == 1) {
                    return true;
                }
                if (b11 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36197b newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public C36197b toBuilder() {
                return newBuilder(this);
            }

            private Record(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
                super(abstractC36213b);
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = abstractC36213b.m147459f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.m147432a0(1, this.range_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.m147432a0(2, this.predefinedIndex_);
                }
                if ((this.bitField0_ & 8) == 8) {
                    codedOutputStream.m147424S(3, this.operation_.getNumber());
                }
                if (getSubstringIndexList().size() > 0) {
                    codedOutputStream.m147446o0(34);
                    codedOutputStream.m147446o0(this.substringIndexMemoizedSerializedSize);
                }
                for (int i11 = 0; i11 < this.substringIndex_.size(); i11++) {
                    codedOutputStream.m147433b0(this.substringIndex_.get(i11).intValue());
                }
                if (getReplaceCharList().size() > 0) {
                    codedOutputStream.m147446o0(42);
                    codedOutputStream.m147446o0(this.replaceCharMemoizedSerializedSize);
                }
                for (int i12 = 0; i12 < this.replaceChar_.size(); i12++) {
                    codedOutputStream.m147433b0(this.replaceChar_.get(i12).intValue());
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.m147420O(6, getStringBytes());
                }
                codedOutputStream.m147440i0(this.unknownFields);
            }

            private Record(boolean z11) {
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = AbstractC36226d.f135442a;
            }

            private Record(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
                CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
                boolean z11 = false;
                int i11 = 0;
                while (!z11) {
                    try {
                        try {
                            int iM147539K = c36227e.m147539K();
                            if (iM147539K != 0) {
                                if (iM147539K == 8) {
                                    this.bitField0_ |= 1;
                                    this.range_ = c36227e.m147563s();
                                } else if (iM147539K == 16) {
                                    this.bitField0_ |= 2;
                                    this.predefinedIndex_ = c36227e.m147563s();
                                } else if (iM147539K == 24) {
                                    int iM147558n = c36227e.m147558n();
                                    Operation operationValueOf = Operation.valueOf(iM147558n);
                                    if (operationValueOf == null) {
                                        codedOutputStreamM147388J.m147446o0(iM147539K);
                                        codedOutputStreamM147388J.m147446o0(iM147558n);
                                    } else {
                                        this.bitField0_ |= 8;
                                        this.operation_ = operationValueOf;
                                    }
                                } else if (iM147539K == 32) {
                                    if ((i11 & 16) != 16) {
                                        this.substringIndex_ = new ArrayList();
                                        i11 |= 16;
                                    }
                                    this.substringIndex_.add(Integer.valueOf(c36227e.m147563s()));
                                } else if (iM147539K == 34) {
                                    int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 16) != 16 && c36227e.m147551e() > 0) {
                                        this.substringIndex_ = new ArrayList();
                                        i11 |= 16;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.substringIndex_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j);
                                } else if (iM147539K == 40) {
                                    if ((i11 & 32) != 32) {
                                        this.replaceChar_ = new ArrayList();
                                        i11 |= 32;
                                    }
                                    this.replaceChar_.add(Integer.valueOf(c36227e.m147563s()));
                                } else if (iM147539K == 42) {
                                    int iM147554j2 = c36227e.m147554j(c36227e.m147530A());
                                    if ((i11 & 32) != 32 && c36227e.m147551e() > 0) {
                                        this.replaceChar_ = new ArrayList();
                                        i11 |= 32;
                                    }
                                    while (c36227e.m147551e() > 0) {
                                        this.replaceChar_.add(Integer.valueOf(c36227e.m147563s()));
                                    }
                                    c36227e.m147553i(iM147554j2);
                                } else if (iM147539K != 50) {
                                    if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                    }
                                } else {
                                    AbstractC36226d abstractC36226dM147556l = c36227e.m147556l();
                                    this.bitField0_ |= 4;
                                    this.string_ = abstractC36226dM147556l;
                                }
                            }
                            z11 = true;
                        } catch (Throwable th2) {
                            if ((i11 & 16) == 16) {
                                this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                            }
                            if ((i11 & 32) == 32) {
                                this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
                            }
                            try {
                                codedOutputStreamM147388J.m147415I();
                            } catch (IOException unused) {
                            } catch (Throwable th3) {
                                this.unknownFields = bVarM147505s.m147524i();
                                throw th3;
                            }
                            this.unknownFields = bVarM147505s.m147524i();
                            makeExtensionsImmutable();
                            throw th2;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                }
                if ((i11 & 16) == 16) {
                    this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                }
                if ((i11 & 32) == 32) {
                    this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
                }
                try {
                    codedOutputStreamM147388J.m147415I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.unknownFields = bVarM147505s.m147524i();
                    throw th4;
                }
                this.unknownFields = bVarM147505s.m147524i();
                makeExtensionsImmutable();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$a */
        public static class C36198a extends AbstractC36224b<StringTableTypes> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTableTypes mo146696d(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
                return new StringTableTypes(c36227e, c36228f);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$b */
        public static final class C36199b extends GeneratedMessageLite.AbstractC36213b<StringTableTypes, C36199b> implements InterfaceC37340e {

            /* renamed from: b */
            public int f135277b;

            /* renamed from: c */
            public List<Record> f135278c;

            /* renamed from: d */
            public List<Integer> f135279d;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            public final boolean isInitialized() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a.a, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C36199b mo146713h(C36227e c36227e, C36228f c36228f) throws Throwable {
                StringTableTypes stringTableTypes = null;
                try {
                    try {
                        StringTableTypes stringTableTypesMo146696d = StringTableTypes.PARSER.mo146696d(c36227e, c36228f);
                        if (stringTableTypesMo146696d != null) {
                            mo146712g(stringTableTypesMo146696d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e11) {
                        StringTableTypes stringTableTypes2 = (StringTableTypes) e11.getUnfinishedMessage();
                        try {
                            throw e11;
                        } catch (Throwable th2) {
                            th = th2;
                            stringTableTypes = stringTableTypes2;
                            if (stringTableTypes != null) {
                                mo146712g(stringTableTypes);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (stringTableTypes != null) {
                    }
                    throw th;
                }
            }

            /* renamed from: o */
            public static C36199b m147278o() {
                return new C36199b();
            }

            /* renamed from: m */
            public StringTableTypes m147281m() {
                StringTableTypes stringTableTypes = new StringTableTypes(this);
                if ((this.f135277b & 1) == 1) {
                    this.f135278c = Collections.unmodifiableList(this.f135278c);
                    this.f135277b &= -2;
                }
                stringTableTypes.record_ = this.f135278c;
                if ((this.f135277b & 2) == 2) {
                    this.f135279d = Collections.unmodifiableList(this.f135279d);
                    this.f135277b &= -3;
                }
                stringTableTypes.localName_ = this.f135279d;
                return stringTableTypes;
            }

            /* renamed from: p */
            public final void m147283p() {
                if ((this.f135277b & 2) != 2) {
                    this.f135279d = new ArrayList(this.f135279d);
                    this.f135277b |= 2;
                }
            }

            /* renamed from: q */
            public final void m147284q() {
                if ((this.f135277b & 1) != 1) {
                    this.f135278c = new ArrayList(this.f135278c);
                    this.f135277b |= 1;
                }
            }

            public C36199b() {
                List list = Collections.EMPTY_LIST;
                this.f135278c = list;
                this.f135279d = list;
                m147279s();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public StringTableTypes build() {
                StringTableTypes stringTableTypesM147281m = m147281m();
                if (stringTableTypesM147281m.isInitialized()) {
                    return stringTableTypesM147281m;
                }
                throw AbstractC36223a.a.m147482c(stringTableTypesM147281m);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: n, reason: merged with bridge method [inline-methods] */
            public C36199b mo146800m() {
                return m147278o().mo146712g(m147281m());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public StringTableTypes getDefaultInstanceForType() {
                return StringTableTypes.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.AbstractC36213b
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public C36199b mo146712g(StringTableTypes stringTableTypes) {
                if (stringTableTypes == StringTableTypes.getDefaultInstance()) {
                    return this;
                }
                if (!stringTableTypes.record_.isEmpty()) {
                    if (this.f135278c.isEmpty()) {
                        this.f135278c = stringTableTypes.record_;
                        this.f135277b &= -2;
                    } else {
                        m147284q();
                        this.f135278c.addAll(stringTableTypes.record_);
                    }
                }
                if (!stringTableTypes.localName_.isEmpty()) {
                    if (this.f135279d.isEmpty()) {
                        this.f135279d = stringTableTypes.localName_;
                        this.f135277b &= -3;
                    } else {
                        m147283p();
                        this.f135279d.addAll(stringTableTypes.localName_);
                    }
                }
                m147460j(m147459f().m147508c(stringTableTypes.unknownFields));
                return this;
            }

            /* renamed from: s */
            private void m147279s() {
            }
        }

        public static C36199b newBuilder() {
            return C36199b.m147278o();
        }

        static {
            StringTableTypes stringTableTypes = new StringTableTypes(true);
            defaultInstance = stringTableTypes;
            stringTableTypes.initFields();
        }

        public static StringTableTypes getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            List list = Collections.EMPTY_LIST;
            this.record_ = list;
            this.localName_ = list;
        }

        public static C36199b newBuilder(StringTableTypes stringTableTypes) {
            return newBuilder().mo146712g(stringTableTypes);
        }

        public static StringTableTypes parseDelimitedFrom(InputStream inputStream, C36228f c36228f) throws IOException {
            return PARSER.mo147483a(inputStream, c36228f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public StringTableTypes getDefaultInstanceForType() {
            return defaultInstance;
        }

        public List<Integer> getLocalNameList() {
            return this.localName_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public InterfaceC36238p<StringTableTypes> getParserForType() {
            return PARSER;
        }

        public List<Record> getRecordList() {
            return this.record_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public int getSerializedSize() {
            int i11 = this.memoizedSerializedSize;
            if (i11 != -1) {
                return i11;
            }
            int iM147407s = 0;
            for (int i12 = 0; i12 < this.record_.size(); i12++) {
                iM147407s += CodedOutputStream.m147407s(1, this.record_.get(i12));
            }
            int iM147404p = 0;
            for (int i13 = 0; i13 < this.localName_.size(); i13++) {
                iM147404p += CodedOutputStream.m147404p(this.localName_.get(i13).intValue());
            }
            int iM147404p2 = iM147407s + iM147404p;
            if (!getLocalNameList().isEmpty()) {
                iM147404p2 = iM147404p2 + 1 + CodedOutputStream.m147404p(iM147404p);
            }
            this.localNameMemoizedSerializedSize = iM147404p;
            int size = iM147404p2 + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36237o
        public final boolean isInitialized() {
            byte b11 = this.memoizedIsInitialized;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36199b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public C36199b toBuilder() {
            return newBuilder(this);
        }

        private StringTableTypes(GeneratedMessageLite.AbstractC36213b abstractC36213b) {
            super(abstractC36213b);
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC36213b.m147459f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.record_.size(); i11++) {
                codedOutputStream.m147435d0(1, this.record_.get(i11));
            }
            if (getLocalNameList().size() > 0) {
                codedOutputStream.m147446o0(42);
                codedOutputStream.m147446o0(this.localNameMemoizedSerializedSize);
            }
            for (int i12 = 0; i12 < this.localName_.size(); i12++) {
                codedOutputStream.m147433b0(this.localName_.get(i12).intValue());
            }
            codedOutputStream.m147440i0(this.unknownFields);
        }

        private StringTableTypes(boolean z11) {
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC36226d.f135442a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private StringTableTypes(C36227e c36227e, C36228f c36228f) throws InvalidProtocolBufferException {
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            AbstractC36226d.b bVarM147505s = AbstractC36226d.m147505s();
            CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(bVarM147505s, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iM147539K = c36227e.m147539K();
                        if (iM147539K != 0) {
                            if (iM147539K == 10) {
                                if ((i11 & 1) != 1) {
                                    this.record_ = new ArrayList();
                                    i11 |= 1;
                                }
                                this.record_.add(c36227e.m147565u(Record.PARSER, c36228f));
                            } else if (iM147539K == 40) {
                                if ((i11 & 2) != 2) {
                                    this.localName_ = new ArrayList();
                                    i11 |= 2;
                                }
                                this.localName_.add(Integer.valueOf(c36227e.m147563s()));
                            } else if (iM147539K != 42) {
                                if (!parseUnknownField(c36227e, codedOutputStreamM147388J, c36228f, iM147539K)) {
                                }
                            } else {
                                int iM147554j = c36227e.m147554j(c36227e.m147530A());
                                if ((i11 & 2) != 2 && c36227e.m147551e() > 0) {
                                    this.localName_ = new ArrayList();
                                    i11 |= 2;
                                }
                                while (c36227e.m147551e() > 0) {
                                    this.localName_.add(Integer.valueOf(c36227e.m147563s()));
                                }
                                c36227e.m147553i(iM147554j);
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.setUnfinishedMessage(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    if ((i11 & 1) == 1) {
                        this.record_ = Collections.unmodifiableList(this.record_);
                    }
                    if ((i11 & 2) == 2) {
                        this.localName_ = Collections.unmodifiableList(this.localName_);
                    }
                    try {
                        codedOutputStreamM147388J.m147415I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.unknownFields = bVarM147505s.m147524i();
                        throw th3;
                    }
                    this.unknownFields = bVarM147505s.m147524i();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((i11 & 1) == 1) {
                this.record_ = Collections.unmodifiableList(this.record_);
            }
            if ((i11 & 2) == 2) {
                this.localName_ = Collections.unmodifiableList(this.localName_);
            }
            try {
                codedOutputStreamM147388J.m147415I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.unknownFields = bVarM147505s.m147524i();
                throw th4;
            }
            this.unknownFields = bVarM147505s.m147524i();
            makeExtensionsImmutable();
        }
    }

    /* renamed from: a */
    public static void m147220a(C36228f c36228f) {
        c36228f.m147574a(f135244a);
        c36228f.m147574a(f135245b);
        c36228f.m147574a(f135246c);
        c36228f.m147574a(f135247d);
        c36228f.m147574a(f135248e);
        c36228f.m147574a(f135249f);
        c36228f.m147574a(f135250g);
        c36228f.m147574a(f135251h);
        c36228f.m147574a(f135252i);
        c36228f.m147574a(f135253j);
        c36228f.m147574a(f135254k);
        c36228f.m147574a(f135255l);
        c36228f.m147574a(f135256m);
        c36228f.m147574a(f135257n);
    }

    static {
        ProtoBuf.Constructor defaultInstance = ProtoBuf.Constructor.getDefaultInstance();
        JvmMethodSignature defaultInstance2 = JvmMethodSignature.getDefaultInstance();
        JvmMethodSignature defaultInstance3 = JvmMethodSignature.getDefaultInstance();
        WireFormat.FieldType fieldType = WireFormat.FieldType.MESSAGE;
        f135244a = GeneratedMessageLite.newSingularGeneratedExtension(defaultInstance, defaultInstance2, defaultInstance3, null, 100, fieldType, JvmMethodSignature.class);
        f135245b = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Function.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), null, 100, fieldType, JvmMethodSignature.class);
        ProtoBuf.Function defaultInstance4 = ProtoBuf.Function.getDefaultInstance();
        WireFormat.FieldType fieldType2 = WireFormat.FieldType.INT32;
        f135246c = GeneratedMessageLite.newSingularGeneratedExtension(defaultInstance4, 0, null, null, 101, fieldType2, Integer.class);
        f135247d = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), JvmPropertySignature.getDefaultInstance(), JvmPropertySignature.getDefaultInstance(), null, 100, fieldType, JvmPropertySignature.class);
        f135248e = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), 0, null, null, 101, fieldType2, Integer.class);
        f135249f = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f135250g = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), Boolean.FALSE, null, null, 101, WireFormat.FieldType.BOOL, Boolean.class);
        f135251h = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.TypeParameter.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f135252i = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), 0, null, null, 101, fieldType2, Integer.class);
        f135253j = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, fieldType, false, ProtoBuf.Property.class);
        f135254k = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), 0, null, null, 103, fieldType2, Integer.class);
        f135255l = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), 0, null, null, 104, fieldType2, Integer.class);
        f135256m = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), 0, null, null, 101, fieldType2, Integer.class);
        f135257n = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, fieldType, false, ProtoBuf.Property.class);
    }
}
