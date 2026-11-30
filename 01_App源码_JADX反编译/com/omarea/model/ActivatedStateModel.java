package com.omarea.model;

import a.xk1;

/* loaded from: classes.dex */
public final class ActivatedStateModel {
    private boolean activated;
    private boolean permanent;
    private String text = "";
    private String type = "";
    private String typeName = "";

    public final boolean getActivated() {
        return this.activated;
    }

    public final boolean getPermanent() {
        return this.permanent;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final void setActivated(boolean z) {
        this.activated = z;
    }

    public final void setPermanent(boolean z) {
        this.permanent = z;
    }

    public final void setText(String str) {
        xk1.A(str, "<set-?>");
        this.text = str;
    }

    public final void setType(String str) {
        xk1.A(str, "<set-?>");
        this.type = str;
    }

    public final void setTypeName(String str) {
        xk1.A(str, "<set-?>");
        this.typeName = str;
    }
}
