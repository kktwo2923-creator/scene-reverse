package a;

import android.content.res.Configuration;
import android.os.LocaleList;

/* loaded from: classes.dex */
public abstract class fn {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static g01 b(Configuration configuration) {
        return g01.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(g01 g01Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(((i01) g01Var.f168a).f232a.toLanguageTags()));
    }

    public static void d(Configuration configuration, g01 g01Var) {
        configuration.setLocales(LocaleList.forLanguageTags(((i01) g01Var.f168a).f232a.toLanguageTags()));
    }
}
