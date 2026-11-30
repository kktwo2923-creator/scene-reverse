package a;

import android.widget.EditText;
import com.omarea.vtools.activities.ActivityAddin;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class p60 {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f454a;
    public final String b = "persist.vtools.device.backuped";
    public final String c = "persist.vtools.brand";
    public final String d = "persist.vtools.model";
    public final String e = "persist.vtools.product";
    public final String f = "persist.vtools.device";
    public final String g = "persist.vtools.manufacturer";
    public final String h = "ro.product.brand";
    public final String i = "ro.product.name";
    public final String j = "ro.product.model";
    public final String k = "ro.product.manufacturer";
    public final String l = "ro.product.device";
    public EditText m;
    public EditText n;
    public EditText o;
    public EditText p;
    public EditText q;

    public p60(ActivityAddin activityAddin) {
        this.f454a = activityAddin;
    }

    public static String a(String str, String str2) {
        String obj;
        String property;
        xk1.A(str, "prop");
        try {
            property = System.getProperty(str);
        } catch (Exception unused) {
        }
        if (property != null && property.length() != 0) {
            obj = am1.E2(property).toString();
            return (!xk1.g(obj, "null") || xk1.g(obj, "")) ? str2 : obj;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("get-prop", str, null);
        obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
        if (xk1.g(obj, "null")) {
        }
    }

    public final void b(String str) {
        Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
        xk1.z(compile, "compile(pattern)");
        if (compile.matcher(str).matches()) {
            List w2 = am1.w2(str, new String[]{"@"}, 0, 6);
            EditText editText = this.m;
            if (editText == null) {
                xk1.C1("editModel");
                throw null;
            }
            editText.setText((CharSequence) w2.get(0));
            EditText editText2 = this.n;
            if (editText2 == null) {
                xk1.C1("editBrand");
                throw null;
            }
            editText2.setText((CharSequence) w2.get(1));
            EditText editText3 = this.q;
            if (editText3 == null) {
                xk1.C1("editManufacturer");
                throw null;
            }
            editText3.setText((CharSequence) w2.get(2));
            EditText editText4 = this.o;
            if (editText4 == null) {
                xk1.C1("editProductName");
                throw null;
            }
            editText4.setText((CharSequence) w2.get(3));
            EditText editText5 = this.p;
            if (editText5 != null) {
                editText5.setText((CharSequence) w2.get(4));
            } else {
                xk1.C1("editDevice");
                throw null;
            }
        }
    }
}
