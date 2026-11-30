package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class wt {

    /* renamed from: a, reason: collision with root package name */
    public final rm f688a;
    public final rm b;

    public wt(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(q30.p1(R.attr.materialCalendarStyle, context, v11.class.getCanonicalName()).data, lb1.o);
        rm.b(context, obtainStyledAttributes.getResourceId(3, 0));
        rm.b(context, obtainStyledAttributes.getResourceId(1, 0));
        rm.b(context, obtainStyledAttributes.getResourceId(2, 0));
        rm.b(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList S = q30.S(context, obtainStyledAttributes, 6);
        this.f688a = rm.b(context, obtainStyledAttributes.getResourceId(8, 0));
        rm.b(context, obtainStyledAttributes.getResourceId(7, 0));
        this.b = rm.b(context, obtainStyledAttributes.getResourceId(9, 0));
        new Paint().setColor(S.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
