// sub_340030 at 0x340030, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340030()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_340064:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 8);
            x27 = *(void*)(x2);
            sub_365130("", 12);
            goto label_340064;
        }
    }
}

