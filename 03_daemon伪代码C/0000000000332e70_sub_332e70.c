// sub_332e70 at 0x332e70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332e70()
{
    stack_b0 = x30;
    stack_8 = x29;
    x0 = *(void*)(x28 + 0x30);
    x27 = *(void*)(x0);
    x0 += 0x525;
    w0 = *(void*)(x0);
    __asm("ubfx x0, x0, #0x0, #0x8");
    if (w0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_a0 = x28;
        x0 = sp + 0x58;
        x1 += 0xe60;
        0 = *(void*)(x1)[0]; 0 = *(void*)(x1)[1];
        *(void*)(x0)[0] = 0; *(void*)(x0)[1] = 0;
        0 = *(void*)(x1 + 0x20)[0]; 0 = *(void*)(x1 + 0x20)[1];
        *(void*)(x0 + 0x20)[0] = 0; *(void*)(x0 + 0x20)[1] = 0;
        x25 = *(uint64_t*)0x6e5ea0;
        *(void*)(x0 + 0x40) = x25;
        x0 = stack_58[0]; x1 = stack_58[1];
        x2 = stack_68[0]; x3 = stack_68[1];
        x4 = stack_78[0]; x5 = stack_78[1];
        x6 = stack_88;
        stack_10[0] = x1; stack_10[1] = x2;
        stack_20[0] = x3; stack_20[1] = x4;
        stack_30[0] = x5; stack_30[1] = x6;
        sub_2f9e40(x0);
        x0 = stack_40[0]; x1 = stack_40[1];
        x2 = stack_50;
        if (x2 != 0) {
label_332f04:
            sub_334430("", 0x44);
        } else {
            x2 = stack_90;
            if (x2 != x0) {
                goto label_332f04;
            } else {
                x2 = stack_98;
                if (x2 != x1) {
                    goto label_332f04;
                }
            }
        }
        x0 = stack_a0;
        x0 = *(void*)(x0 + 0x30);
        x27 = *(void*)(x0);
        x0 += 0x525;
        *(void*)(x0) = wzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

