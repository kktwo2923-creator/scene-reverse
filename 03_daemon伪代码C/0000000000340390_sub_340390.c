// sub_340390 at 0x340390, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340390()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3403c4:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 0x18)[0]; x3 = *(void*)(x26 + 0x18)[1];
            x27 = *(void*)(x3);
            sub_365130("-therm-step 0 mtktscpu-sysrst  0 m", 0x11);
            goto label_3403c4;
        }
    }
}

