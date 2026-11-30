package com.omarea.common.ui;

import a.rz0;
import a.xk1;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class AdapterLinearLayout extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public BaseAdapter c;
    public final rz0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.d = new rz0(4, this);
        setOrientation(1);
    }

    public final void a() {
        removeAllViews();
        BaseAdapter baseAdapter = this.c;
        if (baseAdapter == null) {
            return;
        }
        int count = baseAdapter.getCount();
        for (int i = 0; i < count; i++) {
            addView(baseAdapter.getView(i, null, this));
        }
        requestLayout();
    }

    public final BaseAdapter getAdapter() {
        return this.c;
    }

    public final void setAdapter(BaseAdapter baseAdapter) {
        BaseAdapter baseAdapter2 = this.c;
        rz0 rz0Var = this.d;
        if (baseAdapter2 != null) {
            baseAdapter2.unregisterDataSetObserver(rz0Var);
        }
        this.c = baseAdapter;
        if (baseAdapter != null) {
            baseAdapter.registerDataSetObserver(rz0Var);
        }
        a();
    }
}
