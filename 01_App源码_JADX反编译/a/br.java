package a;

import android.content.Context;
import com.omarea.Scene;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

/* loaded from: classes.dex */
public final class br extends om1 implements as0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(boolean z, Context context, kz kzVar) {
        super(2, kzVar);
        this.g = z;
        this.h = context;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new br(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        boolean z = this.g;
        xk1.B1(obj);
        try {
            URLConnection openConnection = new URL("https://vtools.oss-cn-beijing.aliyuncs.com/addin/auto-skip-config-v1.json").openConnection();
            openConnection.setConnectTimeout(15000);
            openConnection.setReadTimeout(20000);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append("\n");
            }
            String sb2 = sb.toString();
            xk1.z(sb2, "stringBuilder.toString()");
            int length = sb2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = xk1.H(sb2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    }
                    length--;
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            hw0 hw0Var = new hw0(sb2.subSequence(i, length + 1).toString());
            List list = hw0Var.f227a;
            if (z) {
                fq fqVar = Scene.e;
                nv1.Y("从云端获得 " + list.size() + " 条(自动跳过)数据", 0);
            }
            g3 g3Var = new g3(this.h, 1);
            try {
                g3Var.getWritableDatabase().execSQL("delete from auto_skip_ids", new String[0]);
            } catch (Exception unused) {
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                jw0 c = hw0Var.c(i2);
                try {
                    g3Var.getWritableDatabase().execSQL("insert into auto_skip_ids(activity, viewId) values (?, ?)", new Object[]{c.h("activity"), c.h("viewId")});
                } catch (Exception unused2) {
                }
            }
        } catch (Exception unused3) {
            if (z) {
                fq fqVar2 = Scene.e;
                nv1.Y("获取云端配置数据失败~", 0);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        br brVar = (br) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        brVar.e(ur1Var);
        return ur1Var;
    }
}
