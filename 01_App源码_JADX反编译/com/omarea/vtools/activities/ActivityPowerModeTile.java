package com.omarea.vtools.activities;

import a.a41;
import a.d4;
import a.fq;
import a.jt0;
import a.nv1;
import a.pm;
import a.wf1;
import a.xk1;
import a.ym1;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.scene_mode.ReceiverSceneMode;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityPowerModeTile extends pm {
    public final ym1 c = new ym1(d4.j);
    public final ym1 d = new ym1(new wf1(23, this));

    @Override // a.pm, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xk1.A(context, "newBase");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
            context = context.createConfigurationContext(configuration);
            xk1.z(context, "context.createConfigurationContext(config)");
        }
        super.attachBaseContext(context);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (a41.d()) {
            if (((Boolean) this.d.a()).booleanValue()) {
                ym1 ym1Var = jt0.c;
                if (jt0.b().length() > 0) {
                    fq fqVar = Scene.e;
                    sendBroadcast(new Intent(nv1.u(), (Class<?>) ReceiverSceneMode.class));
                }
            }
            fq fqVar2 = Scene.e;
            nv1.Y("性能调节未启用", 0);
        } else {
            Toast.makeText(this, getString(R.string.not_support_config), 0).show();
        }
        finish();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        finishAffinity();
    }
}
