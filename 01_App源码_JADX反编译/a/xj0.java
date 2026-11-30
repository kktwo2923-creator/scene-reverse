package a;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.omarea.Scene;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class xj0 {
    public static boolean e;

    /* renamed from: a, reason: collision with root package name */
    public final Context f715a;
    public final View b;
    public final WindowManager.LayoutParams c;
    public final WindowManager d;

    public xj0(Context context) {
        xk1.A(context, "context");
        AccessibilitySceneMode accessibilitySceneMode = Scene.f;
        context = accessibilitySceneMode != null ? accessibilitySceneMode : context;
        this.f715a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_quickly_grant, (ViewGroup) null);
        xk1.z(inflate, "from(mContext).inflate(R…t.fw_quickly_grant, null)");
        this.b = inflate;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.screenOrientation = -1;
        if (context instanceof AccessibilityService) {
            layoutParams.type = 2032;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = -3;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.flags = 1064;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        this.c = layoutParams;
        Object systemService = context.getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.d = (WindowManager) systemService;
    }

    public final void a() {
        if (e) {
            this.d.removeView(this.b);
            e = false;
        }
    }

    public final void b(String str, String str2) {
        if (e) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.c;
        View view = this.b;
        this.d.addView(view, layoutParams);
        e = true;
        t40 Z1 = new pp(this.f715a, 0, 6, 0).Z1(str);
        q30.K0(q30.b(za0.b), null, new wj0(Z1, str2, this, null), 3);
        view.setOnKeyListener(new cj0(2, this));
        view.setOnTouchListener(new ac0(3, this));
        view.findViewById(R.id.btn_confirm).setOnClickListener(new vh(this, str, str2, 25));
        view.findViewById(R.id.btn_cancel).setOnClickListener(new ma0(3, this));
    }
}
