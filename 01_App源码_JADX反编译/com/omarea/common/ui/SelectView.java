package com.omarea.common.ui;

import a.ac0;
import a.as0;
import a.bb1;
import a.mj1;
import a.mw;
import a.p20;
import a.qj1;
import a.rj1;
import a.ww;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class SelectView extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public as0 c;
    public final qj1 d;
    public final TextView e;
    public final ImageView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        qj1 qj1Var = new qj1(this);
        this.d = qj1Var;
        LayoutInflater.from(getContext()).inflate(R.layout.view_select, (ViewGroup) this, true);
        View findViewById = findViewById(R.id.select_label);
        xk1.z(findViewById, "findViewById(R.id.select_label)");
        this.e = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.select_arrow);
        xk1.z(findViewById2, "findViewById(R.id.select_arrow)");
        this.f = (ImageView) findViewById2;
        qj1Var.f = new p20(2, this);
        qj1Var.d = new rj1(0, this);
        ac0 ac0Var = new ac0(1, qj1Var);
        View view = qj1Var.f491a;
        view.setOnTouchListener(ac0Var);
        view.setOnClickListener(new mw(11, qj1Var));
        a();
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, bb1.f);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…, R.styleable.SelectView)");
        setPopupWidth(obtainStyledAttributes.getDimensionPixelSize(0, 0));
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.enabled});
        xk1.z(obtainStyledAttributes2, "context.obtainStyledAttr…(android.R.attr.enabled))");
        boolean z = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setEnabled(z);
    }

    public final void a() {
        mj1 selectedItem = getSelectedItem();
        TextView textView = this.e;
        if (selectedItem == null) {
            textView.setText((CharSequence) null);
        } else {
            textView.setText(selectedItem.f378a);
        }
    }

    public final as0 getOnItemSelected() {
        return this.c;
    }

    public final CharSequence getPlaceholder() {
        return this.e.getHint();
    }

    public final int getPopupWidth() {
        return this.d.b;
    }

    public final mj1 getSelectedItem() {
        qj1 qj1Var = this.d;
        return (mj1) ww.z2(qj1Var.h, qj1Var.i);
    }

    public final String getValue() {
        qj1 qj1Var = this.d;
        mj1 mj1Var = (mj1) ww.z2(qj1Var.h, qj1Var.i);
        if (mj1Var != null) {
            return mj1Var.c;
        }
        return null;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        PopupWindow popupWindow;
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.5f);
        setClickable(z);
        setFocusable(z);
        this.e.setEnabled(z);
        this.f.setEnabled(z);
        if (z || (popupWindow = this.d.k) == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void setItems(List<mj1> list) {
        xk1.A(list, "items");
        this.d.b(list);
        a();
    }

    public final void setOnItemSelected(as0 as0Var) {
        this.c = as0Var;
    }

    public final void setPlaceholder(CharSequence charSequence) {
        this.e.setHint(charSequence);
    }

    public final void setPopupWidth(int i) {
        this.d.b = i;
    }

    public final void setValue(String str) {
        qj1 qj1Var = this.d;
        int i = -1;
        if (str != null) {
            Iterator it = qj1Var.h.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (xk1.g(((mj1) it.next()).c, str)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        qj1Var.i = i;
        a();
    }
}
