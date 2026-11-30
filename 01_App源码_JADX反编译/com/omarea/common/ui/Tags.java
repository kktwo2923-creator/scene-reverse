package com.omarea.common.ui;

import a.au1;
import a.av0;
import a.pb1;
import a.rq;
import a.xk1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Tags extends LinearLayout {
    public pb1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tags(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_tags, (ViewGroup) this, true);
    }

    public final pb1 a(String[] strArr, int i) {
        xk1.A(strArr, "options");
        removeAllViews();
        LayoutInflater from = LayoutInflater.from(getContext());
        ArrayList arrayList = new ArrayList();
        au1 au1Var = new au1((Iterator) new rq(0, strArr).b());
        int i2 = 0;
        while (au1Var.hasNext()) {
            av0 av0Var = (av0) au1Var.next();
            CompoundButton compoundButton = (CompoundButton) from.inflate(R.layout.view_tag, (ViewGroup) this, false).findViewById(R.id.tag);
            if (av0Var.f31a > 0) {
                ViewGroup.LayoutParams layoutParams = compoundButton.getLayoutParams();
                xk1.y(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginStart((int) ((4.0f * getResources().getDisplayMetrics().density) + 0.5f));
                compoundButton.setLayoutParams(layoutParams2);
            }
            addView(compoundButton);
            compoundButton.setText((CharSequence) av0Var.b);
            if (i2 == i) {
                compoundButton.setChecked(true);
            }
            arrayList.add(compoundButton);
            i2++;
        }
        Iterator it = arrayList.iterator();
        xk1.z(it, "items.iterator()");
        pb1 pb1Var = new pb1(it);
        this.c = pb1Var;
        return pb1Var;
    }

    public final int getCheckedIndex() {
        pb1 pb1Var = this.c;
        xk1.x(pb1Var);
        return pb1Var.c();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        setAlpha(z ? 1.0f : 0.5f);
    }
}
