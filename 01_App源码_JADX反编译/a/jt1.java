package a;

import android.view.View;
import com.omarea.vtools.R;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class jt1 {
    public static void a(View view, ot1 ot1Var) {
        sk1 sk1Var = (sk1) view.getTag(R.id.tag_unhandled_key_listeners);
        if (sk1Var == null) {
            sk1Var = new sk1();
            view.setTag(R.id.tag_unhandled_key_listeners, sk1Var);
        }
        Objects.requireNonNull(ot1Var);
        View.OnUnhandledKeyEventListener it1Var = new it1();
        sk1Var.put(ot1Var, it1Var);
        view.addOnUnhandledKeyEventListener(it1Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, ot1 ot1Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        sk1 sk1Var = (sk1) view.getTag(R.id.tag_unhandled_key_listeners);
        if (sk1Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) sk1Var.getOrDefault(ot1Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
