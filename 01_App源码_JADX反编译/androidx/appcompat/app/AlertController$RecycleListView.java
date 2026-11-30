package androidx.appcompat.app;

import a.mb1;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;

/* loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {
    public final int c;
    public final int d;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mb1.t);
        this.d = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.c = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
