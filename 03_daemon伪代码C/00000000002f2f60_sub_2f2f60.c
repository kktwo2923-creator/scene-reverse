// sub_2f2f60 at 0x2f2f60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f2f60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e6500 = w2;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e6501 = w2;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e6502 = w2;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e6503 = w2;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e6505 = w2;
    x2 = *(uint64_t*)0x6e5988;
    __asm("cset x2, ne");
    *(uint64_t*)0x6e7506 = w2;
    x2 = *(uint64_t*)0x6e6988;
    __asm("cset x3, ne");
    *(uint64_t*)0x6e7508 = w3;
    x3 = *(uint64_t*)0x6e6988;
    __asm("cset x3, ne");
    *(uint64_t*)0x6e7504 = w3;
    x3 = *(uint64_t*)0x6e6988;
    __asm("cset x3, ne");
    *(uint64_t*)0x6e7509 = w3;
    x3 = *(uint64_t*)0x6e6988;
    if (((w3 >> 8) & 1) == 0) {
        x0 = xzr;
    } else {
        if (x1 != 7) {
label_2f308c:
            x0 = 1;
        } else {
            w1 = *(void*)(x0);
            x3 = 0x72646e61;
            if (w1 != w3) {
                goto label_2f308c;
            } else {
                w1 = *(void*)(x0 + 4);
                x3 = 0x696f;
                if (w1 == w3) {
                    w0 = *(void*)(x0 + 6);
                    __asm("cset x0, ne");
                } else {
                    goto label_2f308c;
                }
            }
        }
    }
    *(uint64_t*)0x6e7507 = w0;
    if (((w2 >> 11) & 1) != 0) {
        sub_2f3150();
        x0 = stack_8;
        __asm("lsr x1, x0, #0x18");
        __asm("ubfx x1, x1, #0x0, #0x8");
        if (w1 == 0x41) {
            __asm("ubfx x1, x0, #0x4, #0xc");
            if (w1 > 0xd49 /* unsigned */) {
                if (w1 == 0xd4f) {
label_2f3118:
                    x0 = 1;
                    *(uint64_t*)0x6e750a = w0;
                } else {
                    __asm("ubfx x0, x0, #0x4, #0xc");
                    x0 -= 0xd83;
                    __asm("ubfx x0, x0, #0x0, #0x10");
                    if (w0 <= 1 /* unsigned */) {
                        goto label_2f3118;
                    } else {
                        if (w1 == 0xd8e) {
                            goto label_2f3118;
                        }
                    }
                }
            } else {
                if (w1 == 0xd0c) {
                    goto label_2f3118;
                } else {
                    if (w1 == 0xd40) {
                        goto label_2f3118;
                    } else {
                        if (w1 == 0xd49) {
                            goto label_2f3118;
                        } else {
                        }
                    }
                }
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

