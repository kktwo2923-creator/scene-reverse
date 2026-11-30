// sub_325500 at 0x325500, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325500()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325600:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3255b8:
    x5 = x3 + 0x18;
    *(void*)(x5 + (x2 << 3)) = x1;
    x1 = *(void*)(x3 + 16);
    x1 += 1;
    *(void*)(x3 + 16) = x1;
    if (((w4 >> 0) & 1) != 0) {
        w1 = *(uint64_t*)0x6e6600;
        if (w1 == 1) {
            x1 = 1;
            *(void*)(x0 + 0x851) = w1;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_30 = x1;
    x2 = *(void*)(x0 + 8);
    if (x2 == 0) {
        sub_3254a0();
        x1 = stack_28;
        x3 = *(void*)(x1 + 8);
        x0 = x1;
        x1 = stack_30;
        x4 = xzr;
    } else {
        x3 = *(void*)(x2 + 16);
        if (x3 != 0xfd) {
            x4 = xzr;
            x3 = x2;
        } else {
            x3 = *(void*)(x0 + 16);
            *(void*)(x0 + 8)[0] = x3; *(void*)(x0 + 8)[1] = x2;
            x2 = *(void*)(x3 + 16);
            if (x2 == 0xfd) {
                sub_325ed0(x3, x1, x2);
                x1 = 1;
                x2 = stack_28;
                x0 = sub_325c40(x0, w1);
                x1 = stack_28;
                *(void*)(x1 + 8) = x0;
                x2 = stack_10;
                x3 = x0;
                x0 = x1;
                x1 = stack_30;
            }
            __asm("cset x4, eq");
        }
    }
    x2 = *(void*)(x3 + 16);
    if (x2 >= 0xfd /* unsigned */) {
        sub_36bea0(0xfd);
        goto label_325600;
    }
    goto label_3255b8;
}

