package androidx.constraintlayout.widget;

import a.dy;
import a.eb1;
import a.mr;
import a.py;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Barrier extends dy {
    public int i;
    public int j;
    public mr k;

    public Barrier(Context context) {
        super(context);
        this.c = new int[32];
        this.h = new HashMap();
        this.e = context;
        e(null);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    @Override // a.dy
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        mr mrVar = new mr();
        mrVar.f0 = 0;
        mrVar.g0 = true;
        mrVar.h0 = 0;
        this.k = mrVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, eb1.b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.k.g0 = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.k.h0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.f = this.k;
        g();
    }

    @Override // a.dy
    public final void f(py pyVar, boolean z) {
        int i = this.i;
        this.j = i;
        if (z) {
            if (i == 5) {
                this.j = 1;
            } else if (i == 6) {
                this.j = 0;
            }
        } else if (i == 5) {
            this.j = 0;
        } else if (i == 6) {
            this.j = 1;
        }
        if (pyVar instanceof mr) {
            ((mr) pyVar).f0 = this.j;
        }
    }

    public int getMargin() {
        return this.k.h0;
    }

    public int getType() {
        return this.i;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.k.g0 = z;
    }

    public void setDpMargin(int i) {
        this.k.h0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.k.h0 = i;
    }

    public void setType(int i) {
        this.i = i;
    }
}
