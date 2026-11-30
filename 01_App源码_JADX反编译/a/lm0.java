package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lm0 {
    public static final /* synthetic */ lm0[] c = {new lm0("TEMPERATURE", 0), new lm0("LOAD", 1), new lm0("CAPACITY", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    lm0 EF5;

    public static lm0 valueOf(String str) {
        return (lm0) Enum.valueOf(lm0.class, str);
    }

    public static lm0[] values() {
        return (lm0[]) c.clone();
    }
}
