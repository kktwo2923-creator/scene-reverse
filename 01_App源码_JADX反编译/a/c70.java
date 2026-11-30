package a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.model.ExchangeResponse;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class c70 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f70a;
    public final w60 b;
    public final ta1 c;

    public c70(Activity activity, w60 w60Var, ta1 ta1Var) {
        xk1.A(activity, "activity");
        xk1.A(w60Var, "exchangeHandler");
        xk1.A(ta1Var, "progressBarDialog");
        this.f70a = activity;
        this.b = w60Var;
        this.c = ta1Var;
    }

    public static final void a(c70 c70Var, u80 u80Var, String str, ExchangeResponse exchangeResponse) {
        String string;
        c70Var.getClass();
        boolean exchanged = exchangeResponse.getExchanged();
        int i = 3;
        Activity activity = c70Var.f70a;
        if (exchanged) {
            String codeStr = exchangeResponse.getCodeStr();
            if (codeStr.length() <= 0) {
                c70Var.f(true);
                u80Var.a();
                int i2 = w80.f674a;
                String string2 = activity.getString(R.string.user_exchange_ok);
                xk1.z(string2, "activity.getString(R.string.user_exchange_ok)");
                nv1.H(activity, string2, new v60(c70Var, i));
                return;
            }
            f30 f30Var = f30.f142a;
            String g = f30.g(codeStr);
            if (am1.d2(g, "success")) {
                fq fqVar = Scene.e;
                nv1.E().edit().putString("random_id2", codeStr).apply();
                q30.K0(q30.b(za0.b), null, new y60(c70Var, null), 3);
                u80Var.a();
                int i3 = w80.f674a;
                String string3 = activity.getString(R.string.user_exchange_ok);
                xk1.z(string3, "activity.getString(R.string.user_exchange_ok)");
                nv1.G(activity, string3, c70Var.b(exchangeResponse), new v60(c70Var, 2));
                return;
            }
            int i4 = w80.f674a;
            String string4 = activity.getString(R.string.execute_fail);
            xk1.z(string4, "activity.getString(R.string.execute_fail)");
            nv1.a0(activity, string4, activity.getString(R.string.user_exchange_ok_error) + "\n\nResponse:\n" + exchangeResponse.getDetail() + "\n\n" + g, null, new nt(20), 8);
            return;
        }
        int i5 = 4;
        if (exchangeResponse.getActivated()) {
            String codeStr2 = exchangeResponse.getCodeStr();
            f30 f30Var2 = f30.f142a;
            String g2 = f30.g(codeStr2);
            if (am1.d2(g2, "success")) {
                fq fqVar2 = Scene.e;
                nv1.E().edit().putString("random_id2", codeStr2).apply();
                q30.K0(q30.b(za0.b), null, new z60(c70Var, null), 3);
                u80Var.a();
                int i6 = w80.f674a;
                String string5 = activity.getString(R.string.user_exchange_ok);
                xk1.z(string5, "activity.getString(R.string.user_exchange_ok)");
                String string6 = activity.getString(R.string.user_exchange_ok_old);
                xk1.z(string6, "activity.getString(R.string.user_exchange_ok_old)");
                nv1.G(activity, string5, string6, new v60(c70Var, i5));
                return;
            }
            int i7 = w80.f674a;
            String string7 = activity.getString(R.string.user_exchange_fail);
            xk1.z(string7, "activity.getString(R.string.user_exchange_fail)");
            nv1.a(activity, string7, activity.getString(R.string.user_exchange_ok_old_error) + "\n\nResponse:\n" + exchangeResponse.getDetail() + "\n\n" + g2, new nt(21));
            return;
        }
        if (!exchangeResponse.getFound()) {
            if (exchangeResponse.getFound()) {
                int i8 = w80.f674a;
                if (exchangeResponse.getError().length() > 0) {
                    string = exchangeResponse.getError();
                } else {
                    string = activity.getString(R.string.user_exchange_fail);
                    xk1.z(string, "activity.getString(R.string.user_exchange_fail)");
                }
                nv1.a(activity, string, wk1.f(activity.getString(R.string.user_exchange_unknown_error2), "\n\n", exchangeResponse.getDetail()), null);
                return;
            }
            int i9 = w80.f674a;
            String string8 = activity.getString(R.string.user_exchange_fail);
            xk1.z(string8, "activity.getString(R.string.user_exchange_fail)");
            String string9 = activity.getString(R.string.user_exchange_invalid_desc);
            xk1.z(string9, "activity.getString(R.str…er_exchange_invalid_desc)");
            nv1.a(activity, string8, string9, null);
            return;
        }
        if (exchangeResponse.getNumber() > exchangeResponse.getUsed()) {
            int i10 = w80.f674a;
            String string10 = activity.getString(R.string.user_exchange_valid);
            xk1.z(string10, "activity.getString(R.string.user_exchange_valid)");
            String b = c70Var.b(exchangeResponse);
            String string11 = activity.getString(R.string.user_exchange_now);
            xk1.z(string11, "activity.getString(R.string.user_exchange_now)");
            t80 t80Var = new t80(string11, new yc0(c70Var, u80Var, str, 23), 4);
            String string12 = activity.getString(R.string.btn_cancel);
            xk1.z(string12, "activity.getString(R.string.btn_cancel)");
            nv1.g(activity, string10, b, t80Var, new t80(string12, (Runnable) null, 6)).b(false);
            return;
        }
        if (exchangeResponse.getError().length() > 0 && exchangeResponse.getDevices().length() == 0) {
            int i11 = w80.f674a;
            String string13 = activity.getString(R.string.user_exchange_fail);
            xk1.z(string13, "activity.getString(R.string.user_exchange_fail)");
            nv1.a(activity, string13, exchangeResponse.getError(), null);
            return;
        }
        int i12 = w80.f674a;
        String string14 = activity.getString(R.string.user_exchange_exhaust);
        xk1.z(string14, "activity.getString(R.string.user_exchange_exhaust)");
        nv1.a(activity, string14, activity.getString(R.string.user_exchange_exhaust_desc2) + c70Var.b(exchangeResponse), null);
    }

    public final String b(ExchangeResponse exchangeResponse) {
        if (exchangeResponse.getNumber() <= 0) {
            return "";
        }
        String string = this.f70a.getString(R.string.user_exchange_exhaust_desc);
        xk1.z(string, "activity.getString(R.str…er_exchange_exhaust_desc)");
        return wk1.f(dl1.m(new Object[]{Integer.valueOf(exchangeResponse.getNumber()), Integer.valueOf(exchangeResponse.getUsed())}, 2, string, "format(this, *args)"), "\n", exchangeResponse.getDevices());
    }

    public final void c() {
        Activity activity = this.f70a;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_key_code, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.dialog_text);
        TextView textView = (TextView) inflate.findViewById(R.id.account);
        View findViewById = inflate.findViewById(R.id.login);
        View findViewById2 = inflate.findViewById(R.id.payment);
        fq fqVar = Scene.e;
        String F = nv1.F("order_id", "");
        if (F != null && F.length() != 0) {
            editText.setText(F);
        }
        textView.setText("• " + nv1.E().getString("user_name", ""));
        ed1 ed1Var = new ed1();
        int i = w80.f674a;
        String string = activity.getString(R.string.user_verify);
        xk1.z(string, "activity.getString(R.string.user_verify)");
        u80 k = nv1.k(activity, inflate, new t80(string, (Runnable) new yc0(editText, this, ed1Var, 22), false));
        ed1Var.c = k;
        k.b(false);
        findViewById.setOnClickListener(new t60(this, ed1Var));
        findViewById2.setOnClickListener(new t60(ed1Var, this));
    }

    public final void d() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://fa.hsfaka.net/orderquery"));
            intent.addFlags(268435456);
            this.f70a.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void e(boolean z) {
        fq fqVar = Scene.e;
        nv1.M(new v4(this, z));
    }

    public final void f(boolean z) {
        if (ga1.f().length() > 0) {
            e(true);
            fq fqVar = Scene.e;
            q30.K0(q30.b(za0.b), null, new a70(this, nv1.E().getString("random_id2", ""), z, null), 3);
            return;
        }
        int i = w80.f674a;
        Activity activity = this.f70a;
        String string = activity.getString(R.string.user_sn_null);
        xk1.z(string, "activity.getString(R.string.user_sn_null)");
        String string2 = activity.getString(R.string.user_sn_root2);
        xk1.z(string2, "activity.getString(R.string.user_sn_root2)");
        nv1.a(activity, string, string2, null);
    }
}
