// sub_303b70 at 0x303b70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_303b70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_303c18:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_303b98:
    w3 = *(void*)(x0 + 0x14);
    if (((w3 >> 5) & 1) == 0) {
        (*x3)(x1, x2, x2, *(void*)(x26));
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("cset x0, eq");
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_40 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = *(void*)(x0 + 8);
        x26 = *(void*)(x0 + 0x18);
        if (x26 == 0) {
            x0 = sub_35cf60();
            sub_3502f0(xzr, "", 0x1c, x0, x1);
            x0 = sub_362d90();
            x0 += 0xec0;
            sub_364d90(x0, x0);
            goto label_303c18;
        } else {
            goto label_303b98;
        }
    }
}

