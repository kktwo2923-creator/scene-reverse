package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rv0 implements z51 {
    public int c;
    public int d;
    public Object e = new ArrayList();
    public Object f;

    public rv0(Context context, XmlResourceParser xmlResourceParser) {
        this.d = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), eb1.g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.c = obtainStyledAttributes.getResourceId(index, this.c);
            } else if (index == 1) {
                this.d = obtainStyledAttributes.getResourceId(index, this.d);
                String resourceTypeName = context.getResources().getResourceTypeName(this.d);
                context.getResources().getResourceName(this.d);
                if ("layout".equals(resourceTypeName)) {
                    oy oyVar = new oy();
                    this.f = oyVar;
                    oyVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.d, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    @Override // a.z51
    public final lx1 u(View view, lx1 lx1Var) {
        int i = lx1Var.f364a.f(7).b;
        int i2 = this.c;
        Object obj = this.e;
        if (i2 >= 0) {
            View view2 = (View) obj;
            view2.getLayoutParams().height = this.c + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        View view3 = (View) obj;
        view3.setPadding(view3.getPaddingLeft(), this.d + i, view3.getPaddingRight(), view3.getPaddingBottom());
        return lx1Var;
    }
}
