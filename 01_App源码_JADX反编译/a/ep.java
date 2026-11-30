package a;

import android.text.StaticLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class ep {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) fp.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
