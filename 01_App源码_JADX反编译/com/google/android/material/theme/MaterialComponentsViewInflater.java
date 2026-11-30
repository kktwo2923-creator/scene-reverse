package com.google.android.material.theme;

import a.d21;
import a.h21;
import a.ip;
import a.k11;
import a.lb1;
import a.q30;
import a.qm;
import a.sm;
import a.um;
import a.vx;
import a.xk1;
import a.yo;
import a.z11;
import a.zn;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends ip {
    @Override // a.ip
    public final qm a(Context context, AttributeSet attributeSet) {
        return new k11(context, attributeSet);
    }

    @Override // a.ip
    public final sm b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // a.ip
    public final um c(Context context, AttributeSet attributeSet) {
        return new z11(context, attributeSet);
    }

    @Override // a.ip
    public final zn d(Context context, AttributeSet attributeSet) {
        d21 d21Var = new d21(xk1.Q1(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = d21Var.getContext();
        TypedArray T0 = q30.T0(context2, attributeSet, lb1.r, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (T0.hasValue(0)) {
            vx.c(d21Var, q30.S(context2, T0, 0));
        }
        d21Var.h = T0.getBoolean(1, false);
        T0.recycle();
        return d21Var;
    }

    @Override // a.ip
    public final yo e(Context context, AttributeSet attributeSet) {
        h21 h21Var = new h21(xk1.Q1(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = h21Var.getContext();
        if (q30.m1(R.attr.textAppearanceLineHeightEnabled, context2, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = lb1.u;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int m = h21.m(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (m == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, lb1.t);
                    int m2 = h21.m(h21Var.getContext(), obtainStyledAttributes3, 1, 2);
                    obtainStyledAttributes3.recycle();
                    if (m2 >= 0) {
                        h21Var.setLineHeight(m2);
                    }
                }
            }
        }
        return h21Var;
    }
}
