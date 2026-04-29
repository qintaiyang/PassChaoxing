package io.noties.markwon.html.jsoup.parser;

import io.noties.markwon.ext.latex.C34207e;
import io.noties.markwon.html.jsoup.parser.Token;
import java.io.IOException;
import kotlin.text.C36700v0;
import p563f2.C32947a;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
enum TokeniserState {
    Data { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.1
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != '&') {
                    if (cM137679q != '<') {
                        if (cM137679q != 65535) {
                            c34295c.m137702l(c34293a.m137667e());
                            return;
                        } else {
                            c34295c.m137701k(new Token.C34222e());
                            return;
                        }
                    }
                    c34295c.m137691a(TokeniserState.TagOpen);
                    return;
                }
                c34295c.m137691a(TokeniserState.CharacterReferenceInData);
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137700j(c34293a.m137666d());
        }
    },
    CharacterReferenceInData { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.2
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            TokeniserState.readCharRef(c34295c, TokeniserState.Data);
        }
    },
    Rcdata { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.3
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != '&') {
                    if (cM137679q != '<') {
                        if (cM137679q != 65535) {
                            c34295c.m137702l(c34293a.m137675m(C36700v0.f136560d, C36700v0.f136561e, 0));
                            return;
                        } else {
                            c34295c.m137701k(new Token.C34222e());
                            return;
                        }
                    }
                    c34295c.m137691a(TokeniserState.RcdataLessthanSign);
                    return;
                }
                c34295c.m137691a(TokeniserState.CharacterReferenceInRcdata);
                return;
            }
            c34295c.m137709s(this);
            c34293a.m137664a();
            c34295c.m137700j((char) 65533);
        }
    },
    CharacterReferenceInRcdata { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.4
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            TokeniserState.readCharRef(c34295c, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.5
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.readData(c34295c, c34293a, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.6
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.readData(c34295c, c34293a, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.7
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != 65535) {
                    c34295c.m137702l(c34293a.m137673k((char) 0));
                    return;
                } else {
                    c34295c.m137701k(new Token.C34222e());
                    return;
                }
            }
            c34295c.m137709s(this);
            c34293a.m137664a();
            c34295c.m137700j((char) 65533);
        }
    },
    TagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.8
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != '!') {
                if (cM137679q != '/') {
                    if (cM137679q != '?') {
                        if (c34293a.m137657C()) {
                            c34295c.m137697g(true);
                            c34295c.m137714x(TokeniserState.TagName);
                            return;
                        } else {
                            c34295c.m137709s(this);
                            c34295c.m137700j(C36700v0.f136561e);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137691a(TokeniserState.BogusComment);
                    return;
                }
                c34295c.m137691a(TokeniserState.EndTagOpen);
                return;
            }
            c34295c.m137691a(TokeniserState.MarkupDeclarationOpen);
        }
    },
    EndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.9
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137680r()) {
                c34295c.m137708r(this);
                c34295c.m137702l("</");
                c34295c.m137714x(TokeniserState.Data);
            } else if (c34293a.m137657C()) {
                c34295c.m137697g(false);
                c34295c.m137714x(TokeniserState.TagName);
            } else if (c34293a.m137685w(C36700v0.f136562f)) {
                c34295c.m137709s(this);
                c34295c.m137691a(TokeniserState.Data);
            } else {
                c34295c.m137709s(this);
                c34295c.m137691a(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.10
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            c34295c.f129770i.m137643j(c34293a.m137672j());
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != '/') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                                    c34295c.f129770i.m137642i(cM137666d);
                                    return;
                                }
                            } else {
                                c34295c.m137708r(this);
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        } else {
                            c34295c.m137707q();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    } else {
                        c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                }
                c34295c.m137714x(TokeniserState.BeforeAttributeName);
                return;
            }
            c34295c.f129770i.m137643j(TokeniserState.replacementStr);
        }
    },
    RcdataLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.11
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137685w('/')) {
                c34295c.m137698h();
                c34295c.m137691a(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (c34293a.m137657C() && c34295c.m137692b() != null) {
                if (!c34293a.m137678p("</" + c34295c.m137692b())) {
                    c34295c.f129770i = c34295c.m137697g(false).m137648o(c34295c.m137692b());
                    c34295c.m137707q();
                    c34293a.m137663J();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
            }
            c34295c.m137702l("<");
            c34295c.m137714x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.12
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137657C()) {
                c34295c.m137697g(false);
                c34295c.f129770i.m137642i(c34293a.m137679q());
                c34295c.f129769h.append(c34293a.m137679q());
                c34295c.m137691a(TokeniserState.RCDATAEndTagName);
                return;
            }
            c34295c.m137702l("</");
            c34295c.m137714x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.13
        private void anythingElse(C34295c c34295c, C34293a c34293a) {
            c34295c.m137702l("</" + c34295c.f129769h.toString());
            c34293a.m137663J();
            c34295c.m137714x(TokeniserState.Rcdata);
        }

        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137657C()) {
                String strM137670h = c34293a.m137670h();
                c34295c.f129770i.m137643j(strM137670h);
                c34295c.f129769h.append(strM137670h);
                return;
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '/') {
                    if (cM137666d != '>') {
                        anythingElse(c34295c, c34293a);
                        return;
                    } else if (c34295c.m137712v()) {
                        c34295c.m137707q();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    } else {
                        anythingElse(c34295c, c34293a);
                        return;
                    }
                }
                if (c34295c.m137712v()) {
                    c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                    return;
                } else {
                    anythingElse(c34295c, c34293a);
                    return;
                }
            }
            if (c34295c.m137712v()) {
                c34295c.m137714x(TokeniserState.BeforeAttributeName);
            } else {
                anythingElse(c34295c, c34293a);
            }
        }
    },
    RawtextLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.14
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137685w('/')) {
                c34295c.m137698h();
                c34295c.m137691a(TokeniserState.RawtextEndTagOpen);
            } else {
                c34295c.m137700j(C36700v0.f136561e);
                c34295c.m137714x(TokeniserState.Rawtext);
            }
        }
    },
    RawtextEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.15
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            TokeniserState.readEndTag(c34295c, c34293a, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.16
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.handleDataEndTag(c34295c, c34293a, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.17
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '!') {
                if (cM137666d != '/') {
                    c34295c.m137702l("<");
                    c34293a.m137663J();
                    c34295c.m137714x(TokeniserState.ScriptData);
                    return;
                } else {
                    c34295c.m137698h();
                    c34295c.m137714x(TokeniserState.ScriptDataEndTagOpen);
                    return;
                }
            }
            c34295c.m137702l("<!");
            c34295c.m137714x(TokeniserState.ScriptDataEscapeStart);
        }
    },
    ScriptDataEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.18
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            TokeniserState.readEndTag(c34295c, c34293a, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.19
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.handleDataEndTag(c34295c, c34293a, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.20
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (!c34293a.m137685w('-')) {
                c34295c.m137714x(TokeniserState.ScriptData);
            } else {
                c34295c.m137700j('-');
                c34295c.m137691a(TokeniserState.ScriptDataEscapeStartDash);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.21
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (!c34293a.m137685w('-')) {
                c34295c.m137714x(TokeniserState.ScriptData);
            } else {
                c34295c.m137700j('-');
                c34295c.m137691a(TokeniserState.ScriptDataEscapedDashDash);
            }
        }
    },
    ScriptDataEscaped { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.22
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137680r()) {
                c34295c.m137708r(this);
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != '-') {
                    if (cM137679q != '<') {
                        c34295c.m137702l(c34293a.m137675m('-', C36700v0.f136561e, 0));
                        return;
                    } else {
                        c34295c.m137691a(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                c34295c.m137700j('-');
                c34295c.m137691a(TokeniserState.ScriptDataEscapedDash);
                return;
            }
            c34295c.m137709s(this);
            c34293a.m137664a();
            c34295c.m137700j((char) 65533);
        }
    },
    ScriptDataEscapedDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.23
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137680r()) {
                c34295c.m137708r(this);
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '<') {
                        c34295c.m137700j(cM137666d);
                        c34295c.m137714x(TokeniserState.ScriptDataEscaped);
                        return;
                    } else {
                        c34295c.m137714x(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                c34295c.m137700j(cM137666d);
                c34295c.m137714x(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137700j((char) 65533);
            c34295c.m137714x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedDashDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.24
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137680r()) {
                c34295c.m137708r(this);
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '<') {
                        if (cM137666d != '>') {
                            c34295c.m137700j(cM137666d);
                            c34295c.m137714x(TokeniserState.ScriptDataEscaped);
                            return;
                        } else {
                            c34295c.m137700j(cM137666d);
                            c34295c.m137714x(TokeniserState.ScriptData);
                            return;
                        }
                    }
                    c34295c.m137714x(TokeniserState.ScriptDataEscapedLessthanSign);
                    return;
                }
                c34295c.m137700j(cM137666d);
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137700j((char) 65533);
            c34295c.m137714x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.25
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137657C()) {
                c34295c.m137698h();
                c34295c.f129769h.append(c34293a.m137679q());
                c34295c.m137702l("<" + c34293a.m137679q());
                c34295c.m137691a(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (c34293a.m137685w('/')) {
                c34295c.m137698h();
                c34295c.m137691a(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                c34295c.m137700j(C36700v0.f136561e);
                c34295c.m137714x(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.26
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137657C()) {
                c34295c.m137697g(false);
                c34295c.f129770i.m137642i(c34293a.m137679q());
                c34295c.f129769h.append(c34293a.m137679q());
                c34295c.m137691a(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            c34295c.m137702l("</");
            c34295c.m137714x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.27
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.handleDataEndTag(c34295c, c34293a, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.28
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(c34295c, c34293a, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.29
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != '-') {
                    if (cM137679q != '<') {
                        if (cM137679q != 65535) {
                            c34295c.m137702l(c34293a.m137675m('-', C36700v0.f136561e, 0));
                            return;
                        } else {
                            c34295c.m137708r(this);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137700j(cM137679q);
                    c34295c.m137691a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                c34295c.m137700j(cM137679q);
                c34295c.m137691a(TokeniserState.ScriptDataDoubleEscapedDash);
                return;
            }
            c34295c.m137709s(this);
            c34293a.m137664a();
            c34295c.m137700j((char) 65533);
        }
    },
    ScriptDataDoubleEscapedDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.30
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '<') {
                        if (cM137666d != 65535) {
                            c34295c.m137700j(cM137666d);
                            c34295c.m137714x(TokeniserState.ScriptDataDoubleEscaped);
                            return;
                        } else {
                            c34295c.m137708r(this);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137700j(cM137666d);
                    c34295c.m137714x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                c34295c.m137700j(cM137666d);
                c34295c.m137714x(TokeniserState.ScriptDataDoubleEscapedDashDash);
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137700j((char) 65533);
            c34295c.m137714x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.31
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '<') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137700j(cM137666d);
                                c34295c.m137714x(TokeniserState.ScriptDataDoubleEscaped);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137700j(cM137666d);
                        c34295c.m137714x(TokeniserState.ScriptData);
                        return;
                    }
                    c34295c.m137700j(cM137666d);
                    c34295c.m137714x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                c34295c.m137700j(cM137666d);
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137700j((char) 65533);
            c34295c.m137714x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.32
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (!c34293a.m137685w('/')) {
                c34295c.m137714x(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            c34295c.m137700j('/');
            c34295c.m137698h();
            c34295c.m137691a(TokeniserState.ScriptDataDoubleEscapeEnd);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.33
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            TokeniserState.handleDataDoubleEscapeTag(c34295c, c34293a, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.34
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != '\"' && cM137666d != '\'') {
                        if (cM137666d != '/') {
                            if (cM137666d != 65535) {
                                if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                                    switch (cM137666d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            c34295c.m137707q();
                                            c34295c.m137714x(TokeniserState.Data);
                                            break;
                                        default:
                                            c34295c.f129770i.m137650q();
                                            c34293a.m137663J();
                                            c34295c.m137714x(TokeniserState.AttributeName);
                                            break;
                                    }
                                    return;
                                }
                                return;
                            }
                            c34295c.m137708r(this);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                        c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129770i.m137650q();
                    c34295c.f129770i.m137636c(cM137666d);
                    c34295c.m137714x(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129770i.m137650q();
            c34293a.m137663J();
            c34295c.m137714x(TokeniserState.AttributeName);
        }
    },
    AttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.35
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            c34295c.f129770i.m137637d(c34293a.m137676n(TokeniserState.attributeNameCharsSorted));
            char cM137666d = c34293a.m137666d();
            if (cM137666d == 0) {
                c34295c.m137709s(this);
                c34295c.f129770i.m137636c((char) 65533);
                return;
            }
            if (cM137666d != ' ') {
                if (cM137666d != '\"' && cM137666d != '\'') {
                    if (cM137666d == '/') {
                        c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (cM137666d == 65535) {
                        c34295c.m137708r(this);
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                        switch (cM137666d) {
                            case '<':
                                break;
                            case '=':
                                c34295c.m137714x(TokeniserState.BeforeAttributeValue);
                                break;
                            case '>':
                                c34295c.m137707q();
                                c34295c.m137714x(TokeniserState.Data);
                                break;
                            default:
                                c34295c.f129770i.m137636c(cM137666d);
                                break;
                        }
                        return;
                    }
                }
                c34295c.m137709s(this);
                c34295c.f129770i.m137636c(cM137666d);
                return;
            }
            c34295c.m137714x(TokeniserState.AfterAttributeName);
        }
    },
    AfterAttributeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.36
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != '\"' && cM137666d != '\'') {
                        if (cM137666d != '/') {
                            if (cM137666d != 65535) {
                                if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                                    switch (cM137666d) {
                                        case '<':
                                            break;
                                        case '=':
                                            c34295c.m137714x(TokeniserState.BeforeAttributeValue);
                                            break;
                                        case '>':
                                            c34295c.m137707q();
                                            c34295c.m137714x(TokeniserState.Data);
                                            break;
                                        default:
                                            c34295c.f129770i.m137650q();
                                            c34293a.m137663J();
                                            c34295c.m137714x(TokeniserState.AttributeName);
                                            break;
                                    }
                                    return;
                                }
                                return;
                            }
                            c34295c.m137708r(this);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                        c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129770i.m137650q();
                    c34295c.f129770i.m137636c(cM137666d);
                    c34295c.m137714x(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129770i.m137636c((char) 65533);
            c34295c.m137714x(TokeniserState.AttributeName);
        }
    },
    BeforeAttributeValue { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.37
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != '\"') {
                        if (cM137666d != '`') {
                            if (cM137666d != 65535) {
                                if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                                    if (cM137666d != '&') {
                                        if (cM137666d != '\'') {
                                            switch (cM137666d) {
                                                case '<':
                                                case '=':
                                                    break;
                                                case '>':
                                                    c34295c.m137709s(this);
                                                    c34295c.m137707q();
                                                    c34295c.m137714x(TokeniserState.Data);
                                                    break;
                                                default:
                                                    c34293a.m137663J();
                                                    c34295c.m137714x(TokeniserState.AttributeValue_unquoted);
                                                    break;
                                            }
                                            return;
                                        }
                                        c34295c.m137714x(TokeniserState.AttributeValue_singleQuoted);
                                        return;
                                    }
                                    c34293a.m137663J();
                                    c34295c.m137714x(TokeniserState.AttributeValue_unquoted);
                                    return;
                                }
                                return;
                            }
                            c34295c.m137708r(this);
                            c34295c.m137707q();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                        c34295c.m137709s(this);
                        c34295c.f129770i.m137638e(cM137666d);
                        c34295c.m137714x(TokeniserState.AttributeValue_unquoted);
                        return;
                    }
                    c34295c.m137714x(TokeniserState.AttributeValue_doubleQuoted);
                    return;
                }
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129770i.m137638e((char) 65533);
            c34295c.m137714x(TokeniserState.AttributeValue_unquoted);
        }
    },
    AttributeValue_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.38
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            String strM137675m = c34293a.m137675m(TokeniserState.attributeDoubleValueCharsSorted);
            if (strM137675m.length() > 0) {
                c34295c.f129770i.m137639f(strM137675m);
            } else {
                c34295c.f129770i.m137652t();
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d == 0) {
                c34295c.m137709s(this);
                c34295c.f129770i.m137638e((char) 65533);
                return;
            }
            if (cM137666d == '\"') {
                c34295c.m137714x(TokeniserState.AfterAttributeValue_quoted);
                return;
            }
            if (cM137666d != '&') {
                if (cM137666d != 65535) {
                    c34295c.f129770i.m137638e(cM137666d);
                    return;
                } else {
                    c34295c.m137708r(this);
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
            }
            int[] iArrM137694d = c34295c.m137694d(Character.valueOf(C36700v0.f136558b), true);
            if (iArrM137694d != null) {
                c34295c.f129770i.m137641h(iArrM137694d);
            } else {
                c34295c.f129770i.m137638e(C36700v0.f136560d);
            }
        }
    },
    AttributeValue_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.39
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            String strM137675m = c34293a.m137675m(TokeniserState.attributeSingleValueCharsSorted);
            if (strM137675m.length() > 0) {
                c34295c.f129770i.m137639f(strM137675m);
            } else {
                c34295c.f129770i.m137652t();
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d == 0) {
                c34295c.m137709s(this);
                c34295c.f129770i.m137638e((char) 65533);
                return;
            }
            if (cM137666d == 65535) {
                c34295c.m137708r(this);
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            if (cM137666d != '&') {
                if (cM137666d != '\'') {
                    c34295c.f129770i.m137638e(cM137666d);
                    return;
                } else {
                    c34295c.m137714x(TokeniserState.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrM137694d = c34295c.m137694d('\'', true);
            if (iArrM137694d != null) {
                c34295c.f129770i.m137641h(iArrM137694d);
            } else {
                c34295c.f129770i.m137638e(C36700v0.f136560d);
            }
        }
    },
    AttributeValue_unquoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.40
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            String strM137676n = c34293a.m137676n(TokeniserState.attributeValueUnquoted);
            if (strM137676n.length() > 0) {
                c34295c.f129770i.m137639f(strM137676n);
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d == 0) {
                c34295c.m137709s(this);
                c34295c.f129770i.m137638e((char) 65533);
                return;
            }
            if (cM137666d != ' ') {
                if (cM137666d != '\"' && cM137666d != '`') {
                    if (cM137666d == 65535) {
                        c34295c.m137708r(this);
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                        if (cM137666d == '&') {
                            int[] iArrM137694d = c34295c.m137694d(Character.valueOf(C36700v0.f136562f), true);
                            if (iArrM137694d != null) {
                                c34295c.f129770i.m137641h(iArrM137694d);
                                return;
                            } else {
                                c34295c.f129770i.m137638e(C36700v0.f136560d);
                                return;
                            }
                        }
                        if (cM137666d != '\'') {
                            switch (cM137666d) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    c34295c.m137707q();
                                    c34295c.m137714x(TokeniserState.Data);
                                    break;
                                default:
                                    c34295c.f129770i.m137638e(cM137666d);
                                    break;
                            }
                            return;
                        }
                    }
                }
                c34295c.m137709s(this);
                c34295c.f129770i.m137638e(cM137666d);
                return;
            }
            c34295c.m137714x(TokeniserState.BeforeAttributeName);
        }
    },
    AfterAttributeValue_quoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.41
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '/') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.m137709s(this);
                            c34293a.m137663J();
                            c34295c.m137714x(TokeniserState.BeforeAttributeName);
                            return;
                        } else {
                            c34295c.m137708r(this);
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137707q();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.SelfClosingStartTag);
                return;
            }
            c34295c.m137714x(TokeniserState.BeforeAttributeName);
        }
    },
    SelfClosingStartTag { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.42
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '>') {
                if (cM137666d != 65535) {
                    c34295c.m137709s(this);
                    c34293a.m137663J();
                    c34295c.m137714x(TokeniserState.BeforeAttributeName);
                    return;
                } else {
                    c34295c.m137708r(this);
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
            }
            c34295c.f129770i.f129742i = true;
            c34295c.m137707q();
            c34295c.m137714x(TokeniserState.Data);
        }
    },
    BogusComment { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.43
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            c34293a.m137663J();
            Token.C34220c c34220c = new Token.C34220c();
            c34220c.f129729c = true;
            c34220c.f129728b.append(c34293a.m137673k(C36700v0.f136562f));
            c34295c.m137701k(c34220c);
            c34295c.m137691a(TokeniserState.Data);
        }
    },
    MarkupDeclarationOpen { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.44
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137683u(C33144d.f127409i)) {
                c34295c.m137695e();
                c34295c.m137714x(TokeniserState.CommentStart);
            } else if (c34293a.m137684v("DOCTYPE")) {
                c34295c.m137714x(TokeniserState.Doctype);
            } else if (c34293a.m137683u("[CDATA[")) {
                c34295c.m137698h();
                c34295c.m137714x(TokeniserState.CdataSection);
            } else {
                c34295c.m137709s(this);
                c34295c.m137691a(TokeniserState.BogusComment);
            }
        }
    },
    CommentStart { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.45
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129775n.f129728b.append(cM137666d);
                            c34295c.m137714x(TokeniserState.Comment);
                            return;
                        } else {
                            c34295c.m137708r(this);
                            c34295c.m137705o();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137709s(this);
                    c34295c.m137705o();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.CommentStartDash);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129775n.f129728b.append((char) 65533);
            c34295c.m137714x(TokeniserState.Comment);
        }
    },
    CommentStartDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.46
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129775n.f129728b.append(cM137666d);
                            c34295c.m137714x(TokeniserState.Comment);
                            return;
                        } else {
                            c34295c.m137708r(this);
                            c34295c.m137705o();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    }
                    c34295c.m137709s(this);
                    c34295c.m137705o();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.CommentStartDash);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129775n.f129728b.append((char) 65533);
            c34295c.m137714x(TokeniserState.Comment);
        }
    },
    Comment { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.47
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137679q = c34293a.m137679q();
            if (cM137679q != 0) {
                if (cM137679q != '-') {
                    if (cM137679q != 65535) {
                        c34295c.f129775n.f129728b.append(c34293a.m137675m('-', 0));
                        return;
                    }
                    c34295c.m137708r(this);
                    c34295c.m137705o();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137691a(TokeniserState.CommentEndDash);
                return;
            }
            c34295c.m137709s(this);
            c34293a.m137664a();
            c34295c.f129775n.f129728b.append((char) 65533);
        }
    },
    CommentEndDash { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.48
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != 65535) {
                        StringBuilder sb2 = c34295c.f129775n.f129728b;
                        sb2.append('-');
                        sb2.append(cM137666d);
                        c34295c.m137714x(TokeniserState.Comment);
                        return;
                    }
                    c34295c.m137708r(this);
                    c34295c.m137705o();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.CommentEnd);
                return;
            }
            c34295c.m137709s(this);
            StringBuilder sb3 = c34295c.f129775n.f129728b;
            sb3.append('-');
            sb3.append((char) 65533);
            c34295c.m137714x(TokeniserState.Comment);
        }
    },
    CommentEnd { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.49
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '!') {
                    if (cM137666d != '-') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                StringBuilder sb2 = c34295c.f129775n.f129728b;
                                sb2.append(C33144d.f127409i);
                                sb2.append(cM137666d);
                                c34295c.m137714x(TokeniserState.Comment);
                                return;
                            }
                            c34295c.m137708r(this);
                            c34295c.m137705o();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                        c34295c.m137705o();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129775n.f129728b.append('-');
                    return;
                }
                c34295c.m137709s(this);
                c34295c.m137714x(TokeniserState.CommentEndBang);
                return;
            }
            c34295c.m137709s(this);
            StringBuilder sb3 = c34295c.f129775n.f129728b;
            sb3.append(C33144d.f127409i);
            sb3.append((char) 65533);
            c34295c.m137714x(TokeniserState.Comment);
        }
    },
    CommentEndBang { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.50
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '-') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            StringBuilder sb2 = c34295c.f129775n.f129728b;
                            sb2.append("--!");
                            sb2.append(cM137666d);
                            c34295c.m137714x(TokeniserState.Comment);
                            return;
                        }
                        c34295c.m137708r(this);
                        c34295c.m137705o();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137705o();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.f129775n.f129728b.append("--!");
                c34295c.m137714x(TokeniserState.CommentEndDash);
                return;
            }
            c34295c.m137709s(this);
            StringBuilder sb3 = c34295c.f129775n.f129728b;
            sb3.append("--!");
            sb3.append((char) 65533);
            c34295c.m137714x(TokeniserState.Comment);
        }
    },
    Doctype { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.51
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '>') {
                    if (cM137666d != 65535) {
                        c34295c.m137709s(this);
                        c34295c.m137714x(TokeniserState.BeforeDoctypeName);
                        return;
                    }
                    c34295c.m137708r(this);
                }
                c34295c.m137709s(this);
                c34295c.m137696f();
                c34295c.f129774m.f129734f = true;
                c34295c.m137706p();
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            c34295c.m137714x(TokeniserState.BeforeDoctypeName);
        }
    },
    BeforeDoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.52
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137657C()) {
                c34295c.m137696f();
                c34295c.m137714x(TokeniserState.DoctypeName);
                return;
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != 65535) {
                        if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                            c34295c.m137696f();
                            c34295c.f129774m.f129730b.append(cM137666d);
                            c34295c.m137714x(TokeniserState.DoctypeName);
                            return;
                        }
                        return;
                    }
                    c34295c.m137708r(this);
                    c34295c.m137696f();
                    c34295c.f129774m.f129734f = true;
                    c34295c.m137706p();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                return;
            }
            c34295c.m137709s(this);
            c34295c.m137696f();
            c34295c.f129774m.f129730b.append((char) 65533);
            c34295c.m137714x(TokeniserState.DoctypeName);
        }
    },
    DoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.53
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            if (c34293a.m137657C()) {
                c34295c.f129774m.f129730b.append(c34293a.m137670h());
                return;
            }
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != ' ') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r') {
                                c34295c.f129774m.f129730b.append(cM137666d);
                                return;
                            }
                        } else {
                            c34295c.m137708r(this);
                            c34295c.f129774m.f129734f = true;
                            c34295c.m137706p();
                            c34295c.m137714x(TokeniserState.Data);
                            return;
                        }
                    } else {
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                }
                c34295c.m137714x(TokeniserState.AfterDoctypeName);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129774m.f129730b.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.54
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) {
            if (c34293a.m137680r()) {
                c34295c.m137708r(this);
                c34295c.f129774m.f129734f = true;
                c34295c.m137706p();
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            if (c34293a.m137687y('\t', '\n', '\r', '\f', C34207e.f129636e)) {
                c34293a.m137664a();
                return;
            }
            if (c34293a.m137685w(C36700v0.f136562f)) {
                c34295c.m137706p();
                c34295c.m137691a(TokeniserState.Data);
                return;
            }
            if (c34293a.m137684v("PUBLIC")) {
                c34295c.f129774m.f129731c = "PUBLIC";
                c34295c.m137714x(TokeniserState.AfterDoctypePublicKeyword);
            } else if (c34293a.m137684v("SYSTEM")) {
                c34295c.f129774m.f129731c = "SYSTEM";
                c34295c.m137714x(TokeniserState.AfterDoctypeSystemKeyword);
            } else {
                c34295c.m137709s(this);
                c34295c.f129774m.f129734f = true;
                c34295c.m137691a(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.55
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137714x(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137709s(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.m137714x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137709s(this);
                c34295c.m137714x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            c34295c.m137714x(TokeniserState.BeforeDoctypePublicIdentifier);
        }
    },
    BeforeDoctypePublicIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.56
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137714x(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137709s(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137714x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137714x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.57
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '\"') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129774m.f129732d.append(cM137666d);
                            return;
                        }
                        c34295c.m137708r(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129774m.f129734f = true;
                    c34295c.m137706p();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129774m.f129732d.append((char) 65533);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.58
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '\'') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129774m.f129732d.append(cM137666d);
                            return;
                        }
                        c34295c.m137708r(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129774m.f129734f = true;
                    c34295c.m137706p();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129774m.f129732d.append((char) 65533);
        }
    },
    AfterDoctypePublicIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.59
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137714x(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137709s(this);
                c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            c34295c.m137714x(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.60
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137714x(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137709s(this);
                c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.61
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137709s(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137709s(this);
                c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            c34295c.m137714x(TokeniserState.BeforeDoctypeSystemIdentifier);
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.62
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '\"') {
                    if (cM137666d != '\'') {
                        if (cM137666d != '>') {
                            if (cM137666d != 65535) {
                                c34295c.m137709s(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137714x(TokeniserState.BogusDoctype);
                                return;
                            } else {
                                c34295c.m137708r(this);
                                c34295c.f129774m.f129734f = true;
                                c34295c.m137706p();
                                c34295c.m137714x(TokeniserState.Data);
                                return;
                            }
                        }
                        c34295c.m137709s(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                c34295c.m137714x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.63
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '\"') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129774m.f129733e.append(cM137666d);
                            return;
                        }
                        c34295c.m137708r(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129774m.f129734f = true;
                    c34295c.m137706p();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129774m.f129733e.append((char) 65533);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.64
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != 0) {
                if (cM137666d != '\'') {
                    if (cM137666d != '>') {
                        if (cM137666d != 65535) {
                            c34295c.f129774m.f129733e.append(cM137666d);
                            return;
                        }
                        c34295c.m137708r(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                    c34295c.m137709s(this);
                    c34295c.f129774m.f129734f = true;
                    c34295c.m137706p();
                    c34295c.m137714x(TokeniserState.Data);
                    return;
                }
                c34295c.m137714x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            c34295c.m137709s(this);
            c34295c.f129774m.f129733e.append((char) 65533);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.65
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '>') {
                    if (cM137666d != 65535) {
                        c34295c.m137709s(this);
                        c34295c.m137714x(TokeniserState.BogusDoctype);
                        return;
                    } else {
                        c34295c.m137708r(this);
                        c34295c.f129774m.f129734f = true;
                        c34295c.m137706p();
                        c34295c.m137714x(TokeniserState.Data);
                        return;
                    }
                }
                c34295c.m137706p();
                c34295c.m137714x(TokeniserState.Data);
            }
        }
    },
    BogusDoctype { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.66
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '>') {
                if (cM137666d != 65535) {
                    return;
                }
                c34295c.m137706p();
                c34295c.m137714x(TokeniserState.Data);
                return;
            }
            c34295c.m137706p();
            c34295c.m137714x(TokeniserState.Data);
        }
    },
    CdataSection { // from class: io.noties.markwon.html.jsoup.parser.TokeniserState.67
        @Override // io.noties.markwon.html.jsoup.parser.TokeniserState
        public void read(C34295c c34295c, C34293a c34293a) throws IOException {
            c34295c.f129769h.append(c34293a.m137674l("]]>"));
            if (c34293a.m137683u("]]>") || c34293a.m137680r()) {
                c34295c.m137701k(new Token.C34218a(c34295c.f129769h.toString()));
                c34295c.m137714x(TokeniserState.Data);
            }
        }
    };

    private static final char eof = 65535;
    static final char nullChar = 0;
    private static final char replacementChar = 65533;
    static final char[] attributeSingleValueCharsSorted = {0, C36700v0.f136560d, '\''};
    static final char[] attributeDoubleValueCharsSorted = {0, C36700v0.f136558b, C36700v0.f136560d};
    static final char[] attributeNameCharsSorted = {0, '\t', '\n', '\f', '\r', C34207e.f129636e, C36700v0.f136558b, '\'', '/', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', C34207e.f129636e, C36700v0.f136558b, C36700v0.f136560d, '\'', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f, '`'};
    private static final String replacementStr = String.valueOf((char) 65533);

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(C34295c c34295c, TokeniserState tokeniserState) {
        int[] iArrM137694d = c34295c.m137694d(null, false);
        if (iArrM137694d == null) {
            c34295c.m137700j(C36700v0.f136560d);
        } else {
            c34295c.m137704n(iArrM137694d);
        }
        c34295c.m137714x(tokeniserState);
    }

    public abstract void read(C34295c c34295c, C34293a c34293a);

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(C34295c c34295c, C34293a c34293a, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        if (c34293a.m137657C()) {
            String strM137670h = c34293a.m137670h();
            c34295c.f129769h.append(strM137670h);
            c34295c.m137702l(strM137670h);
            return;
        }
        char cM137666d = c34293a.m137666d();
        if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ' && cM137666d != '/' && cM137666d != '>') {
            c34293a.m137663J();
            c34295c.m137714x(tokeniserState2);
        } else {
            if (c34295c.f129769h.toString().equals("script")) {
                c34295c.m137714x(tokeniserState);
            } else {
                c34295c.m137714x(tokeniserState2);
            }
            c34295c.m137700j(cM137666d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(C34295c c34295c, C34293a c34293a, TokeniserState tokeniserState) throws IOException {
        if (c34293a.m137657C()) {
            String strM137670h = c34293a.m137670h();
            c34295c.f129770i.m137643j(strM137670h);
            c34295c.f129769h.append(strM137670h);
            return;
        }
        if (c34295c.m137712v() && !c34293a.m137680r()) {
            char cM137666d = c34293a.m137666d();
            if (cM137666d != '\t' && cM137666d != '\n' && cM137666d != '\f' && cM137666d != '\r' && cM137666d != ' ') {
                if (cM137666d != '/') {
                    if (cM137666d != '>') {
                        c34295c.f129769h.append(cM137666d);
                    } else {
                        c34295c.m137707q();
                        c34295c.m137714x(Data);
                        return;
                    }
                } else {
                    c34295c.m137714x(SelfClosingStartTag);
                    return;
                }
            } else {
                c34295c.m137714x(BeforeAttributeName);
                return;
            }
        }
        c34295c.m137702l("</" + c34295c.f129769h.toString());
        c34295c.m137714x(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readData(C34295c c34295c, C34293a c34293a, TokeniserState tokeniserState, TokeniserState tokeniserState2) throws IOException {
        char cM137679q = c34293a.m137679q();
        if (cM137679q != 0) {
            if (cM137679q != '<') {
                if (cM137679q != 65535) {
                    c34295c.m137702l(c34293a.m137675m(C36700v0.f136561e, 0));
                    return;
                } else {
                    c34295c.m137701k(new Token.C34222e());
                    return;
                }
            }
            c34295c.m137691a(tokeniserState2);
            return;
        }
        c34295c.m137709s(tokeniserState);
        c34293a.m137664a();
        c34295c.m137700j((char) 65533);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(C34295c c34295c, C34293a c34293a, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (c34293a.m137657C()) {
            c34295c.m137697g(false);
            c34295c.m137714x(tokeniserState);
        } else {
            c34295c.m137702l("</");
            c34295c.m137714x(tokeniserState2);
        }
    }
}
