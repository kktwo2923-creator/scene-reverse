package a;

import com.omarea.Scene;
import com.omarea.model.AccountPoints;
import com.omarea.model.AccountPointsResponse;
import com.omarea.vtools.R;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public final class gq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;
    public final /* synthetic */ AccountPointsResponse h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq0(zq0 zq0Var, AccountPointsResponse accountPointsResponse, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
        this.h = accountPointsResponse;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gq0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        xk1.B1(obj);
        ex0[] ex0VarArr = zq0.v0;
        zq0 zq0Var = this.g;
        zq0Var.V().a();
        if (!zq0Var.C) {
            AccountPointsResponse accountPointsResponse = this.h;
            if (accountPointsResponse != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(zq0Var.m(R.string.user_points_total) + accountPointsResponse.getTotal() + "\n");
                sb.append(zq0Var.m(R.string.user_points_used) + accountPointsResponse.getConsume() + "\n");
                sb.append(zq0Var.m(R.string.user_points_free) + accountPointsResponse.getFree() + "\n\n");
                sb.append(zq0Var.m(R.string.user_points_detail) + "\n");
                AccountPoints[] records = accountPointsResponse.getRecords();
                int length = records.length;
                for (int i = 0; i < length; i++) {
                    AccountPoints accountPoints = records[i];
                    sb.append(accountPoints.getRemark());
                    sb.append("\t\t");
                    sb.append(accountPoints.getIntegral() > 0 ? wk1.d("+", accountPoints.getIntegral()) : String.valueOf(accountPoints.getIntegral()));
                    sb.append("\t\t");
                    String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(accountPoints.getTime()));
                    xk1.z(format, "simpleDateFormat.format(Date(timestamp))");
                    String substring = format.substring(0, 10);
                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(substring);
                    String[] strArr = {accountPoints.getSerial_id(), accountPoints.getSerial_no(), accountPoints.getDevice_id()};
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 3) {
                            str = null;
                            break;
                        }
                        str = strArr[i2];
                        if (!(str == null || str.length() == 0)) {
                            break;
                        }
                        i2++;
                    }
                    if (str != null) {
                        sb.append("    ");
                        sb.append(str);
                        sb.append("");
                    }
                    sb.append("\n");
                }
                int i3 = w80.f674a;
                xm0 L = zq0Var.L();
                String m = zq0Var.m(R.string.user_current_account);
                xk1.z(m, "getString(R.string.user_current_account)");
                String sb2 = sb.toString();
                xk1.z(sb2, "str.toString()");
                String m2 = zq0Var.m(R.string.btn_confirm);
                xk1.z(m2, "getString(R.string.btn_confirm)");
                t80 t80Var = new t80(m2, new ad0(1), 4);
                String m3 = zq0Var.m(R.string.user_log_out);
                xk1.z(m3, "getString(R.string.user_log_out)");
                nv1.g(L, m, sb2, t80Var, new t80(m3, new nx(17, zq0Var), 4));
            } else {
                fq fqVar = Scene.e;
                String m4 = zq0Var.m(R.string.user_points_failure);
                xk1.z(m4, "getString(R.string.user_points_failure)");
                nv1.Y(m4, 0);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        gq0 gq0Var = (gq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        gq0Var.e(ur1Var);
        return ur1Var;
    }
}
