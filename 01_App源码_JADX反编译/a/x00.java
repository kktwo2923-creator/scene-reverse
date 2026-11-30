package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x00 {
    public static final /* synthetic */ x00[] c = {new x00("TEMPERATURE", 0), new x00("LOAD", 1), new x00("CAPACITY", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    x00 EF5;

    public static x00 valueOf(String str) {
        return (x00) Enum.valueOf(x00.class, str);
    }

    public static x00[] values() {
        return (x00[]) c.clone();
    }
}
