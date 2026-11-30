package a;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract /* synthetic */ class dl1 {
    public static /* synthetic */ String A(int i) {
        switch (i) {
            case 1:
                return "POWER_CONNECTED";
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return "POWER_DISCONNECTED";
            case 3:
                return "BATTERY_LOW";
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return "BATTERY_CAPACITY_CHANGED";
            case 5:
                return "BATTERY_CHANGED";
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return "BATTERY_FULL";
            case 7:
                return "CHARGE_CONFIG_CHANGED";
            case 8:
                return "SCREEN_ON";
            case 9:
                return "SCREEN_OFF";
            case 10:
                return "APP_SWITCH";
            case 11:
                return "BOOT_COMPLETED";
            case 12:
                return "TIMER";
            case 13:
                return "SERVICE_DEBUG";
            case 14:
                return "SERVICE_UPDATE";
            case 15:
                return "STATE_RESUME";
            case 16:
                return "SCENE_MODE_ACTION";
            case 17:
                return "SCENE_CONFIG";
            case 18:
                return "SCENE_APP_CONFIG";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String B(int i) {
        if (i == 1) {
            return "User";
        }
        if (i == 2) {
            return "System";
        }
        if (i == 3) {
            return "Backup";
        }
        throw null;
    }

    public static /* synthetic */ int C(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String D(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return "HORIZONTAL_DIMENSION";
            case 3:
                return "VERTICAL_DIMENSION";
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return "LEFT";
            case 5:
                return "RIGHT";
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return "TOP";
            case 7:
                return "BOTTOM";
            case 8:
                return "BASELINE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int E(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("User")) {
            return 1;
        }
        if (str.equals("System")) {
            return 2;
        }
        if (str.equals("Backup")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.omarea.vtools.fragments.FragmentAppList.AppType.".concat(str));
    }

    public static /* synthetic */ long a(int i) {
        if (i == 1) {
            return 0L;
        }
        if (i == 2) {
            return 1L;
        }
        if (i == 3) {
            return 2L;
        }
        if (i == 4) {
            return 3L;
        }
        if (i == 5) {
            return 4L;
        }
        throw null;
    }

    public static /* synthetic */ int b(int i) {
        switch (i) {
            case 1:
                return 2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return 8;
            case 3:
                return 16;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return 1;
            case 5:
                return 4;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return 32;
            case 7:
                return 128;
            default:
                throw null;
        }
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static String d(int i, String str) {
        return i + str;
    }

    public static String e(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.C());
        return sb.toString();
    }

    public static String f(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String g(String str, tm0 tm0Var, String str2) {
        return str + tm0Var + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String k(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String l(Locale locale, String str, String str2, Locale locale2, String str3) {
        xk1.z(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        xk1.z(lowerCase, str3);
        return lowerCase;
    }

    public static String m(Object[] objArr, int i, String str, String str2) {
        String format = String.format(str, Arrays.copyOf(objArr, i));
        xk1.z(format, str2);
        return format;
    }

    public static /* synthetic */ Iterator n() {
        try {
            return Arrays.asList(new bm()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void o(pm pmVar, int i, String str, int i2) {
        String string = pmVar.getString(i);
        xk1.z(string, str);
        nv1.Y(string, i2);
    }

    public static void p(final u80 u80Var, final oa0 oa0Var, final int i, View view) {
        view.setOnClickListener(new View.OnClickListener() { // from class: a.la0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                oa0 oa0Var2 = oa0Var;
                u80 u80Var2 = u80Var;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.e();
                        break;
                    case 1:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.o();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.t();
                        break;
                    case 3:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.s();
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.v();
                        break;
                    case 5:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.w();
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.f();
                        break;
                    case 7:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        Boolean bool = oa0Var2.e.updated;
                        xk1.z(bool, "app.updated");
                        oa0Var2.r(bool.booleanValue());
                        break;
                    case 8:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.j();
                        break;
                    case 9:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        Boolean bool2 = oa0Var2.e.updated;
                        xk1.z(bool2, "app.updated");
                        oa0Var2.r(bool2.booleanValue());
                        break;
                    case 10:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.g();
                        break;
                    case 11:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.t();
                        break;
                    case 12:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.w();
                        break;
                    case 13:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.h();
                        break;
                    case 14:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.t();
                        break;
                    case 15:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.j();
                        break;
                    case 16:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.o();
                        break;
                    case 17:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.s();
                        break;
                    case 18:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.v();
                        break;
                    case 19:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.w();
                        break;
                    case 20:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.f();
                        break;
                    case 21:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.e();
                        break;
                    case 22:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        oa0Var2.q();
                        break;
                    default:
                        xk1.A(u80Var2, "$dialog");
                        xk1.A(oa0Var2, "this$0");
                        u80Var2.a();
                        boolean z = xk1.L0() && !xk1.D;
                        Activity activity = oa0Var2.f127a;
                        if (z || !e60.m() || !e60.n("/system/app")) {
                            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_trans_mode, (ViewGroup) null);
                            ((TextView) inflate.findViewById(R.id.confirm_message)).setText(activity.getString(R.string.apps_op_transfer_warning));
                            SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.trans_create_module);
                            switchOptionItemView.setEnabled(z);
                            switchOptionItemView.setChecked(z);
                            pb1 pb1Var = new pb1((SwitchOptionItemView) inflate.findViewById(R.id.trans_system_app), (SwitchOptionItemView) inflate.findViewById(R.id.trans_priv_app));
                            int i3 = w80.f674a;
                            u80 m = nv1.m(oa0Var2.f127a, inflate, true);
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new ja0(m, pb1Var, switchOptionItemView, z, oa0Var2));
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 24));
                            break;
                        } else {
                            int i4 = w80.f674a;
                            String string = activity.getString(R.string.apps_op_magisk_clash);
                            xk1.z(string, "context.getString(R.string.apps_op_magisk_clash)");
                            String string2 = activity.getString(R.string.apps_op_magisk_clash_desc);
                            xk1.z(string2, "context.getString(R.stri…pps_op_magisk_clash_desc)");
                            nv1.G(activity, string, string2, null);
                            break;
                        }
                        break;
                }
            }
        });
    }

    public static void q(xw0 xw0Var, String str, n1 n1Var, int i, String str2) {
        xk1.A(xw0Var, str);
        xw0Var.o(n1Var.q(i), str2);
    }

    public static void r(Context context, int i, Context context2, int i2) {
        Toast.makeText(context2, context.getString(i), i2).show();
    }

    public static /* synthetic */ void s(Parcelable parcelable) {
        if (parcelable != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void t(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void u(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str + str2 + str3);
    }

    public static void v(Object[] objArr, int i, String str, String str2, TextView textView) {
        String format = String.format(str, Arrays.copyOf(objArr, i));
        xk1.z(format, str2);
        textView.setText(format);
    }

    public static boolean w(String str) {
        return new File(str).exists();
    }

    public static /* synthetic */ Iterator x() {
        try {
            return Arrays.asList(new am()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ void y(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ String z(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return "LEFT";
            case 3:
                return "TOP";
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }
}
