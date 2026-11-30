package com.omarea.model;

import a.jw0;
import a.xk1;

/* loaded from: classes.dex */
public final class DeviceBindInfo {
    private boolean current;
    public String id;
    public jw0 item;
    public String name;

    public final boolean getCurrent() {
        return this.current;
    }

    public final String getId() {
        String str = this.id;
        if (str != null) {
            return str;
        }
        xk1.C1("id");
        throw null;
    }

    public final jw0 getItem() {
        jw0 jw0Var = this.item;
        if (jw0Var != null) {
            return jw0Var;
        }
        xk1.C1("item");
        throw null;
    }

    public final String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        xk1.C1("name");
        throw null;
    }

    public final void setCurrent(boolean z) {
        this.current = z;
    }

    public final void setId(String str) {
        xk1.A(str, "<set-?>");
        this.id = str;
    }

    public final void setItem(jw0 jw0Var) {
        xk1.A(jw0Var, "<set-?>");
        this.item = jw0Var;
    }

    public final void setName(String str) {
        xk1.A(str, "<set-?>");
        this.name = str;
    }
}
