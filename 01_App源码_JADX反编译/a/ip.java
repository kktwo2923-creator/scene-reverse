package a;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class ip {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final sk1 h = new sk1();

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f253a = new Object[2];

    public qm a(Context context, AttributeSet attributeSet) {
        return new qm(context, attributeSet);
    }

    public sm b(Context context, AttributeSet attributeSet) {
        return new sm(context, attributeSet, com.omarea.vtools.R.attr.buttonStyle);
    }

    public um c(Context context, AttributeSet attributeSet) {
        return new um(context, attributeSet, com.omarea.vtools.R.attr.checkboxStyle);
    }

    public zn d(Context context, AttributeSet attributeSet) {
        return new zn(context, attributeSet);
    }

    public yo e(Context context, AttributeSet attributeSet) {
        return new yo(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String concat;
        sk1 sk1Var = h;
        Constructor constructor = (Constructor) sk1Var.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            sk1Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f253a);
    }

    public final void g(TextView textView, String str) {
        if (textView != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
