package com.omarea.model;

import a.wk1;
import a.xk1;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ExchangeResponse implements Serializable {
    private boolean activated;
    private boolean exchanged;
    private boolean found;
    private int number;
    private int used;
    private String devices = "";
    private String error = "";
    private String deviceCode = "";
    private String sign = "";
    private String sign2 = "";
    private String detail = "";

    public final boolean getActivated() {
        return this.activated;
    }

    public final String getCodeStr() {
        if (this.deviceCode.length() <= 0 || this.sign.length() <= 0) {
            return "";
        }
        if (this.sign2.length() <= 0) {
            return wk1.f(this.deviceCode, "|", this.sign);
        }
        return this.deviceCode + "|" + this.sign + "|" + this.sign2;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getDeviceCode() {
        return this.deviceCode;
    }

    public final String getDevices() {
        return this.devices;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getExchanged() {
        return this.exchanged;
    }

    public final boolean getFound() {
        return this.found;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getSign2() {
        return this.sign2;
    }

    public final int getUsed() {
        return this.used;
    }

    public final void setActivated(boolean z) {
        this.activated = z;
    }

    public final void setDetail(String str) {
        xk1.A(str, "<set-?>");
        this.detail = str;
    }

    public final void setDeviceCode(String str) {
        xk1.A(str, "<set-?>");
        this.deviceCode = str;
    }

    public final void setDevices(String str) {
        xk1.A(str, "<set-?>");
        this.devices = str;
    }

    public final void setError(String str) {
        xk1.A(str, "<set-?>");
        this.error = str;
    }

    public final void setExchanged(boolean z) {
        this.exchanged = z;
    }

    public final void setFound(boolean z) {
        this.found = z;
    }

    public final void setNumber(int i) {
        this.number = i;
    }

    public final void setSign(String str) {
        xk1.A(str, "<set-?>");
        this.sign = str;
    }

    public final void setSign2(String str) {
        xk1.A(str, "<set-?>");
        this.sign2 = str;
    }

    public final void setUsed(int i) {
        this.used = i;
    }
}
