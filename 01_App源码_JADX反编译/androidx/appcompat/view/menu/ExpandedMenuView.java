package androidx.appcompat.view.menu;

import a.n21;
import a.o21;
import a.q31;
import a.ql;
import a.w21;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements n21, q31, AdapterView.OnItemClickListener {
    public static final int[] d = {R.attr.background, R.attr.divider};
    public o21 c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        ql qlVar = new ql(context, context.obtainStyledAttributes(attributeSet, d, R.attr.listViewStyle, 0));
        if (qlVar.C(0)) {
            setBackgroundDrawable(qlVar.l(0));
        }
        if (qlVar.C(1)) {
            setDivider(qlVar.l(1));
        }
        qlVar.K();
    }

    @Override // a.q31
    public final void d(o21 o21Var) {
        this.c = o21Var;
    }

    @Override // a.n21
    public final boolean e(w21 w21Var) {
        return this.c.q(w21Var, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        e((w21) getAdapter().getItem(i));
    }
}
