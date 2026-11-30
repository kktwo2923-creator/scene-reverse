package a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class j11 extends ArrayAdapter {
    public ColorStateList c;
    public ColorStateList d;
    public final /* synthetic */ k11 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j11(k11 k11Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.e = k11Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        k11 k11Var = this.e;
        ColorStateList colorStateList2 = k11Var.m;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.d = colorStateList;
        if (k11Var.l != 0 && k11Var.m != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{yw.b(k11Var.m.getColorForState(iArr3, 0), k11Var.l), yw.b(k11Var.m.getColorForState(iArr2, 0), k11Var.l), k11Var.l});
        }
        this.c = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            k11 k11Var = this.e;
            Drawable drawable = null;
            if (k11Var.getText().toString().contentEquals(textView.getText()) && k11Var.l != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(k11Var.l);
                if (this.d != null) {
                    ib0.h(colorDrawable, this.c);
                    drawable = new RippleDrawable(this.d, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.q(textView, drawable);
        }
        return view2;
    }
}
