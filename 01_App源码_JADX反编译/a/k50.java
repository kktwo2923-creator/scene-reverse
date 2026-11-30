package a;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class k50 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f303a;
    public final String b = "screen_dpi";
    public final String c = "screen_ratio";
    public final String d = "screen_width";
    public final float e = 1.7777778f;
    public final int f = 320;
    public final int g = 720;

    public k50(xm0 xm0Var) {
        this.f303a = xm0Var;
    }

    public final void a(Point point, DisplayMetrics displayMetrics, boolean z) {
        fq fqVar = Scene.e;
        SharedPreferences E = nv1.E();
        String str = this.c;
        if (z || !E.contains(str)) {
            E.edit().putFloat(str, point.y / point.x).commit();
        }
        String str2 = this.d;
        String str3 = this.b;
        if (!z && E.contains(str3) && E.contains(str2)) {
            return;
        }
        E.edit().putInt(str3, displayMetrics.densityDpi).commit();
        E.edit().putInt(str2, point.x).commit();
    }

    public final int b(int i) {
        fq fqVar = Scene.e;
        SharedPreferences E = nv1.E();
        int i2 = (E.getInt(this.b, this.f) * i) / E.getInt(this.d, this.g);
        if (i2 > 960) {
            return 960;
        }
        if (i2 < 160) {
            return 160;
        }
        return i2;
    }

    public final int c(int i) {
        fq fqVar = Scene.e;
        return (int) (nv1.E().getFloat(this.c, this.e) * i);
    }

    public final void d(Display display, xm0 xm0Var) {
        View inflate = LayoutInflater.from(xm0Var).inflate(R.layout.dialog_addin_dpi, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.dialog_addin_dpi_dpiinput);
        xk1.z(findViewById, "dialog.findViewById(R.id…ialog_addin_dpi_dpiinput)");
        final EditText editText = (EditText) findViewById;
        View findViewById2 = inflate.findViewById(R.id.dialog_addin_dpi_width);
        xk1.z(findViewById2, "dialog.findViewById(R.id.dialog_addin_dpi_width)");
        final EditText editText2 = (EditText) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.dialog_addin_dpi_height);
        xk1.z(findViewById3, "dialog.findViewById(R.id.dialog_addin_dpi_height)");
        final EditText editText3 = (EditText) findViewById3;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        Point point = new Point();
        display.getRealSize(point);
        a(point, displayMetrics, false);
        editText.setText(String.valueOf(displayMetrics.densityDpi));
        editText2.setText(String.valueOf(point.x));
        editText3.setText(String.valueOf(point.y));
        ((Button) inflate.findViewById(R.id.dialog_dpi_720)).setOnClickListener(new ag(editText2, this, editText3, editText, displayMetrics, point, 1));
        final int i = 0;
        ((Button) inflate.findViewById(R.id.dialog_dpi_1080)).setOnClickListener(new View.OnClickListener() { // from class: a.h50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                EditText editText4 = editText;
                k50 k50Var = this;
                EditText editText5 = editText3;
                EditText editText6 = editText2;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1080));
                        editText5.setText(String.valueOf(k50Var.c(1080)));
                        editText4.setText(String.valueOf(k50Var.b(1080)));
                        break;
                    case 1:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1440));
                        editText5.setText(String.valueOf(k50Var.c(1440)));
                        editText4.setText(String.valueOf(k50Var.b(1440)));
                        break;
                    default:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(2160));
                        editText5.setText(String.valueOf(k50Var.c(2160)));
                        editText4.setText(String.valueOf(k50Var.b(2160)));
                        break;
                }
            }
        });
        final int i2 = 1;
        ((Button) inflate.findViewById(R.id.dialog_dpi_2k)).setOnClickListener(new View.OnClickListener() { // from class: a.h50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                EditText editText4 = editText;
                k50 k50Var = this;
                EditText editText5 = editText3;
                EditText editText6 = editText2;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1080));
                        editText5.setText(String.valueOf(k50Var.c(1080)));
                        editText4.setText(String.valueOf(k50Var.b(1080)));
                        break;
                    case 1:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1440));
                        editText5.setText(String.valueOf(k50Var.c(1440)));
                        editText4.setText(String.valueOf(k50Var.b(1440)));
                        break;
                    default:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(2160));
                        editText5.setText(String.valueOf(k50Var.c(2160)));
                        editText4.setText(String.valueOf(k50Var.b(2160)));
                        break;
                }
            }
        });
        final int i3 = 2;
        ((Button) inflate.findViewById(R.id.dialog_dpi_4k)).setOnClickListener(new View.OnClickListener() { // from class: a.h50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i3;
                EditText editText4 = editText;
                k50 k50Var = this;
                EditText editText5 = editText3;
                EditText editText6 = editText2;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1080));
                        editText5.setText(String.valueOf(k50Var.c(1080)));
                        editText4.setText(String.valueOf(k50Var.b(1080)));
                        break;
                    case 1:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(1440));
                        editText5.setText(String.valueOf(k50Var.c(1440)));
                        editText4.setText(String.valueOf(k50Var.b(1440)));
                        break;
                    default:
                        xk1.A(editText6, "$widthInput");
                        xk1.A(editText5, "$heightInput");
                        xk1.A(k50Var, "this$0");
                        xk1.A(editText4, "$dpiInput");
                        editText6.setText(String.valueOf(2160));
                        editText5.setText(String.valueOf(k50Var.c(2160)));
                        editText4.setText(String.valueOf(k50Var.b(2160)));
                        break;
                }
            }
        });
        int i4 = w80.f674a;
        String string = xm0Var.getString(R.string.addin_dpi);
        xk1.z(string, "context.getString(R.string.addin_dpi)");
        ((Button) inflate.findViewById(R.id.dialog_dpi_reset)).setOnClickListener(new a9(nv1.i(xm0Var, string, "", inflate, new w1(editText, editText2, editText3, this, 5), new nt(19)), this, display, point, displayMetrics, 6));
    }
}
