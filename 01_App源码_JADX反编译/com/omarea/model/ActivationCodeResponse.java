package com.omarea.model;

import a.wk1;
import a.xk1;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ActivationCodeResponse implements Serializable {
    private boolean expired;
    private long expiry_time;
    private boolean pass;
    private String error = "";
    private String code = "";
    private String sign = "";
    private String sign2 = "";
    private String type = "";
    private String detail = "";
    private String account = "";

    public final String getAccount() {
        return this.account;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCodeStr() {
        if (this.sign2.length() <= 0) {
            return wk1.f(this.code, "|", this.sign);
        }
        return this.code + "|" + this.sign + "|" + this.sign2;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final long getExpiry_time() {
        return this.expiry_time;
    }

    public final boolean getPass() {
        return this.pass;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getSign2() {
        return this.sign2;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAccount(String str) {
        xk1.A(str, "<set-?>");
        this.account = str;
    }

    public final void setCode(String str) {
        xk1.A(str, "<set-?>");
        this.code = str;
    }

    public final void setDetail(String str) {
        xk1.A(str, "<set-?>");
        this.detail = str;
    }

    public final void setError(String str) {
        xk1.A(str, "<set-?>");
        this.error = str;
    }

    public final void setExpired(boolean z) {
        this.expired = z;
    }

    public final void setExpiry_time(long j) {
        this.expiry_time = j;
    }

    public final void setPass(boolean z) {
        this.pass = z;
    }

    public final void setSign(String str) {
        xk1.A(str, "<set-?>");
        this.sign = str;
    }

    public final void setSign2(String str) {
        xk1.A(str, "<set-?>");
        this.sign2 = str;
    }

    public final void setType(String str) {
        xk1.A(str, "<set-?>");
        this.type = str;
    }
}
