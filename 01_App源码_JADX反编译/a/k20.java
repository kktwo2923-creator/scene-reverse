package a;

import android.util.Base64;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFastShare;
import com.omarea.vtools.activities.ActivityFiles;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class k20 extends ks0 implements wr0 {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k20(int i, Object obj) {
        super(1, obj, f30.class, "onPipeOutput", "onPipeOutput(Ljava/lang/String;)V");
        this.k = i;
        if (i == 1) {
            super(1, obj, SeekBar.class, "defaultFormatter", "defaultFormatter(I)Ljava/lang/String;");
            return;
        }
        if (i == 2) {
            super(1, obj, ActivityFastShare.class, "onAppsSelected", "onAppsSelected(Ljava/util/List;)V");
            return;
        }
        if (i == 3) {
            super(1, obj, ActivityFastShare.class, "onAppsSelected", "onAppsSelected(Ljava/util/List;)V");
            return;
        }
        if (i == 4) {
            super(1, obj, ActivityFastShare.class, "onFolderSelected", "onFolderSelected(Ljava/lang/String;)V");
        } else if (i != 5) {
        } else {
            super(1, obj, ActivityFiles.class, "open", "open(Lcom/omarea/common/net/RootFileInfo;)V");
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.k;
        Object obj2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                j((String) obj);
                break;
            case 1:
                int intValue = ((Number) obj).intValue();
                int i2 = SeekBar.i;
                ((SeekBar) obj2).getClass();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                List list = (List) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(list, "p0");
                        ActivityFastShare.p((ActivityFastShare) obj2, list);
                        break;
                    default:
                        xk1.A(list, "p0");
                        ActivityFastShare.p((ActivityFastShare) obj2, list);
                        break;
                }
            case 3:
                List list2 = (List) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(list2, "p0");
                        ActivityFastShare.p((ActivityFastShare) obj2, list2);
                        break;
                    default:
                        xk1.A(list2, "p0");
                        ActivityFastShare.p((ActivityFastShare) obj2, list2);
                        break;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                j((String) obj);
                break;
            default:
                ff1 ff1Var = (ff1) obj;
                xk1.A(ff1Var, "p0");
                ex0[] ex0VarArr = ActivityFiles.C;
                al v = ((ActivityFiles) obj2).v();
                if (v != null) {
                    v.v(ff1Var);
                    break;
                }
                break;
        }
        return ur1Var;
    }

    public final void j(String str) {
        Integer Z1;
        Integer Z12;
        int i = this.k;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "p0");
                f30 f30Var = f30.f142a;
                ((f30) obj).getClass();
                int j2 = am1.j2(str, ":", 0, false, 6);
                String substring = str.substring(0, j2);
                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = str.substring(j2 + 1);
                xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                byte[] decode = Base64.decode(substring2, 11);
                xk1.z(decode, "decode(content, Base64.N…DDING or Base64.URL_SAFE)");
                f30.w(substring, new String(decode, gv.f197a));
                break;
            default:
                xk1.A(str, "p0");
                ActivityFastShare activityFastShare = (ActivityFastShare) obj;
                ex0[] ex0VarArr = ActivityFastShare.P;
                activityFastShare.E();
                activityFastShare.B(true);
                ex0[] ex0VarArr2 = ActivityFastShare.P;
                String value = ((SelectView) activityFastShare.w.a(ex0VarArr2[19])).getValue();
                int intValue = (value == null || (Z12 = yl1.Z1(value)) == null) ? 5 : Z12.intValue();
                String value2 = ((SelectView) activityFastShare.x.a(ex0VarArr2[20])).getValue();
                activityFastShare.L = q30.K0(q30.b(za0.b), null, new j7(activityFastShare, str, intValue, (value2 == null || (Z1 = yl1.Z1(value2)) == null) ? 80 : Z1.intValue(), null), 3);
                break;
        }
    }
}
