package a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.omarea.ui.NavItem;

/* loaded from: classes.dex */
public final class vx0 implements LayoutInflater.Factory2 {
    public final Context c;
    public final fe1 d;

    public vx0(Context context, fe1 fe1Var) {
        xk1.A(context, "context");
        xk1.A(fe1Var, "override");
        this.c = context;
        this.d = fe1Var;
    }

    public final String a(AttributeSet attributeSet, String str) {
        int attributeResourceValue;
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xk1.g(str, attributeSet.getAttributeName(i)) && (attributeResourceValue = attributeSet.getAttributeResourceValue(i, 0)) != 0) {
                return this.c.getResources().getResourceEntryName(attributeResourceValue);
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        xk1.A(str, "name");
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        return onCreateView(str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View createView;
        xk1.A(str, "name");
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        LayoutInflater from = LayoutInflater.from(context);
        Integer num = null;
        if (am1.d2(str, ".")) {
            createView = from.createView(str, null, attributeSet);
            xk1.z(createView, "{\n            inflater.c…e, null, attrs)\n        }");
        } else {
            try {
                createView = from.createView(str, xk1.g(str, "WebView") ? "android.webkit." : "android.widget.", attributeSet);
            } catch (ClassNotFoundException unused) {
                createView = from.createView(str, "android.view.", attributeSet);
            }
            xk1.z(createView, "{\n            val prefix…)\n            }\n        }");
        }
        boolean z = createView instanceof TextView;
        fe1 fe1Var = this.d;
        if (z || (createView instanceof NavItem)) {
            try {
                String a2 = a(attributeSet, "text");
                String str2 = a2 != null ? (String) fe1Var.b.get(a2) : null;
                if (str2 != null) {
                    if (createView instanceof TextView) {
                        ((TextView) createView).setText(str2);
                    } else if (createView instanceof NavItem) {
                        ((NavItem) createView).setText(str2);
                    }
                }
            } catch (Throwable th) {
                xk1.R(th);
            }
            if (createView instanceof EditText) {
                try {
                    String a3 = a(attributeSet, "hint");
                    String str3 = a3 != null ? (String) fe1Var.b.get(a3) : null;
                    if (str3 != null) {
                        ((EditText) createView).setHint(str3);
                    }
                } catch (Throwable th2) {
                    xk1.R(th2);
                }
            }
        } else if (createView instanceof ImageView) {
            int attributeCount = attributeSet.getAttributeCount();
            int i = 0;
            while (true) {
                if (i >= attributeCount) {
                    break;
                }
                if (xk1.g("tint", attributeSet.getAttributeName(i))) {
                    String attributeValue = attributeSet.getAttributeValue(i);
                    xk1.z(attributeValue, "value");
                    if (am1.z2(attributeValue, "#")) {
                        num = Integer.valueOf(Color.parseColor(attributeValue));
                        break;
                    }
                    boolean z2 = am1.z2(attributeValue, "?");
                    Context context2 = this.c;
                    if (z2) {
                        String substring = attributeValue.substring(1);
                        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                        int parseInt = Integer.parseInt(substring);
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(parseInt, typedValue, true);
                        num = Integer.valueOf(typedValue.data);
                        break;
                    }
                    if (am1.z2(attributeValue, "@")) {
                        String substring2 = attributeValue.substring(1);
                        xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                        int parseInt2 = Integer.parseInt(substring2);
                        Object obj = gz.f201a;
                        num = Integer.valueOf(fz.a(context2, parseInt2));
                        break;
                    }
                }
                i++;
            }
            if (num != null) {
                ImageView imageView = (ImageView) createView;
                int intValue = num.intValue();
                if (((intValue >> 24) & 255) == 0) {
                    intValue = Color.argb(255, (intValue >> 16) & 255, (intValue >> 8) & 255, intValue & 255);
                }
                imageView.setImageTintList(ColorStateList.valueOf(intValue));
            }
        } else if (createView instanceof Spinner) {
            String a4 = a(attributeSet, "entries");
            String[] strArr = a4 != null ? (String[]) fe1Var.c.get(a4) : null;
            if (strArr != null) {
                ((Spinner) createView).setAdapter((SpinnerAdapter) new ArrayAdapter(context, R.layout.simple_spinner_dropdown_item, strArr));
            }
        }
        return createView;
    }
}
