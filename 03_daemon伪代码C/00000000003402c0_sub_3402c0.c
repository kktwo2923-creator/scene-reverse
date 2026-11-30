// sub_3402c0 at 0x3402c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3402c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3402f4:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 8)[0]; x3 = *(void*)(x26 + 8)[1];
            x27 = *(void*)(x3);
            sub_365130("-therm-step 0 mtktscpu-sysrst  0 m", 0x11);
            goto label_3402f4;
        }
    }
}

