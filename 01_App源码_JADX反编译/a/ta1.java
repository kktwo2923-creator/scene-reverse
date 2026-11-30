package a;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class ta1 {
    public static final LinkedHashMap e = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Activity f579a;
    public final String b;
    public u80 c;
    public TextView d;

    public ta1(Activity activity, String str) {
        xk1.A(activity, "context");
        this.f579a = activity;
        this.b = str;
        a();
    }

    public static /* synthetic */ void c(ta1 ta1Var) {
        String string = ta1Var.f579a.getString(R.string.execute_wait);
        xk1.z(string, "context.getString(R.string.execute_wait)");
        ta1Var.b(string);
    }

    public final void a() {
        try {
            u80 u80Var = this.c;
            if (u80Var != null) {
                xk1.x(u80Var);
                u80Var.a();
                this.c = null;
            }
        } catch (Exception unused) {
        }
        String str = this.b;
        if (str != null) {
            LinkedHashMap linkedHashMap = e;
            if (linkedHashMap.containsKey(str)) {
                linkedHashMap.remove(str);
            }
        }
    }

    public final void b(String str) {
        xk1.A(str, "text");
        TextView textView = this.d;
        if (textView == null || this.c == null) {
            a();
            Activity activity = this.f579a;
            View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_loading, (ViewGroup) null);
            View findViewById = inflate.findViewById(R.id.dialog_text);
            xk1.x(findViewById);
            TextView textView2 = (TextView) findViewById;
            this.d = textView2;
            textView2.setText(str);
            int i = w80.f674a;
            this.c = nv1.m(activity, inflate, false);
        } else {
            textView.setText(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            LinkedHashMap linkedHashMap = e;
            if (linkedHashMap.containsKey(str2)) {
                linkedHashMap.remove(str2);
            }
            u80 u80Var = this.c;
            if (u80Var != null) {
                linkedHashMap.put(str2, u80Var);
            }
        }
    }
}
