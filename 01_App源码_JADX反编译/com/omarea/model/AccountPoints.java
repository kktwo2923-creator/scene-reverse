package com.omarea.model;

import a.xk1;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class AccountPoints implements Serializable {
    private String device_id;
    private int integral;
    private String remark = "";
    private String serial_id;
    private String serial_no;
    private long time;

    public final String getDevice_id() {
        return this.device_id;
    }

    public final int getIntegral() {
        return this.integral;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSerial_id() {
        return this.serial_id;
    }

    public final String getSerial_no() {
        return this.serial_no;
    }

    public final long getTime() {
        return this.time;
    }

    public final void setDevice_id(String str) {
        this.device_id = str;
    }

    public final void setIntegral(int i) {
        this.integral = i;
    }

    public final void setRemark(String str) {
        xk1.A(str, "<set-?>");
        this.remark = str;
    }

    public final void setSerial_id(String str) {
        this.serial_id = str;
    }

    public final void setSerial_no(String str) {
        this.serial_no = str;
    }

    public final void setTime(long j) {
        this.time = j;
    }
}
